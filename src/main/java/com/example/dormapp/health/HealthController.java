package com.example.dormapp.health;

import java.util.Map;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// サーバーと DB が動いているかを確かめるための API
// GET /api/health → { "status": "ok", "database": "2026-12-17T13:00:00" }
@RestController
public class HealthController {

	private final JdbcClient jdbc;

	public HealthController(JdbcClient jdbc) {
		this.jdbc = jdbc;
	}

	@GetMapping("/api/health")
	public Map<String, String> health() {
		// Oracle に現在時刻を聞く（つながっていなければ例外になる）
		String now = jdbc.sql("SELECT TO_CHAR(SYSTIMESTAMP, 'YYYY-MM-DD\"T\"HH24:MI:SS') FROM DUAL")
				.query(String.class)
				.single();
		return Map.of("status", "ok", "database", now);
	}
}
