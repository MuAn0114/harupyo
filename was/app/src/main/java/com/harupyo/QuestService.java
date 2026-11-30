package com.harupyo;

import java.time.LocalDate;
import java.util.*;
import org.springframework.stereotype.Service;

@Service
public class QuestService {
 private final QuestRepository repository;
 public QuestService(QuestRepository repository) { this.repository=repository; }
 private void validateDate(String date) { try { LocalDate.parse(date); } catch(Exception e) { throw new IllegalArgumentException("날짜를 확인해주세요."); } }
 public List<Map<String,Object>> find(String date) { validateDate(date); return repository.find(date); }
 public void add(QuestRequest q) {
  if(q==null||q.game==null||q.title==null||q.game.trim().isEmpty()||q.title.trim().isEmpty()||q.game.length()>50||q.title.length()>120) throw new IllegalArgumentException("게임 이름과 퀘스트를 확인해주세요.");
  repository.add(q.game.trim(),q.title.trim());
 }
 public int delete(long id) { return repository.delete(id); }
 public boolean check(long id,QuestCheckRequest c) { validateDate(c.date); if(!repository.exists(id)) return false; repository.check(id,c.date,c.completed); return true; }
}
