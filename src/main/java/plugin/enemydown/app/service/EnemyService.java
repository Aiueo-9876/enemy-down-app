package plugin.enemydown.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import plugin.enemydown.app.mapper.SpawnEnemyMapper;
import plugin.enemydown.app.mapper.data.SpawnEnemy;

import java.util.List;

@Service
public class EnemyService {

    @Autowired
    private SpawnEnemyMapper spawnEnemyMapper;

    public List<SpawnEnemy> searchEnemy(){
        return spawnEnemyMapper.selectEnemyList();
    }
}
