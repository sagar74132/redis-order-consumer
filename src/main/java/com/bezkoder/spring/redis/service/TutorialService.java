package com.bezkoder.spring.redis.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import com.bezkoder.spring.redis.model.Tutorial;
import com.bezkoder.spring.redis.repository.TutorialRepository;

@Service
@EnableCaching
public class TutorialService {

  @Autowired
  TutorialRepository tutorialRepository;

  @Autowired
  private RedisTemplate<String, Object> redisTemplate;

  @Cacheable("tutorials")
  public List<Tutorial> findAll() {
    doLongRunningTask();

    return tutorialRepository.findAll();
  }

  @Cacheable("tutorials")
  public List<Tutorial> findByTitleContaining(String title) {
    doLongRunningTask();

    return tutorialRepository.findByTitleContaining(title);
  }

  @Cacheable("tutorial")
  public Optional<Tutorial> findById(long id) {
    doLongRunningTask();

    return tutorialRepository.findById(id);
  }

  public Tutorial save(Tutorial tutorial) {
    return tutorialRepository.save(tutorial);
  }

  @CacheEvict(value = "tutorial", key = "#tutorial.id")
  public Tutorial update(Tutorial tutorial) {
    return tutorialRepository.save(tutorial);
  }

  @CacheEvict(value = "tutorial", key = "#id")
  public void deleteById(long id) {
    tutorialRepository.deleteById(id);
  }

  @CacheEvict(value = { "tutorial", "tutorials", "published_tutorials" }, allEntries = true)
  public void deleteAll() {
    tutorialRepository.deleteAll();
  }

  @Cacheable("published_tutorials")
  public List<Tutorial> findByPublished(boolean isPublished) {
    doLongRunningTask();

    return tutorialRepository.findByPublished(isPublished);
  }

  @CacheEvict(value = "tutorial", key = "#id")
  public Optional<Tutorial> updateStock(long id, Integer quantity) {
    Tutorial tutorialData = tutorialRepository.findById(id).orElseThrow(
            () -> {
              throw new RuntimeException("Tutorial not found with id " + id);
            }
    );

    tutorialData.setStock(tutorialData.getStock() - quantity);
    tutorialRepository.save(tutorialData);

    return tutorialRepository.findById(id);
  }

  private void doLongRunningTask() {
    try {
      Thread.sleep(3000);
    } catch (InterruptedException e) {
      e.printStackTrace();
    }
  }

  public Map<String, Object> getAllRedisKeys() {
    Map<String, Object> redisData = new HashMap<>();
    try {
      java.util.Set<String> keys = redisTemplate.keys("*");
      if (keys != null) {
        for (String key : keys) {
          Object value = redisTemplate.opsForValue().get(key);
          redisData.put(key, value);
        }
      }
    } catch (Exception e) {
      redisData.put("error", "Failed to retrieve Redis data: " + e.getMessage());
    }
    return redisData;
  }
}
