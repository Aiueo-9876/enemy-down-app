package plugin.enemydown.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import plugin.enemydown.app.DuplicateConfigException;
import plugin.enemydown.app.mapper.GameConfigMapper;
import plugin.enemydown.app.mapper.data.GameConfig;
import plugin.enemydown.app.mapper.data.SpawnEnemy;

import java.util.List;

@Service
public class ConfigService {

    @Autowired
    private GameConfigMapper mapper;

    public List<GameConfig> searchConfig() {
        return mapper.selectConfigList();
    }

    public GameConfig searchConfig(String difficulty) {
        return mapper.selectConfig(difficulty);
    }

    public List<SpawnEnemy> searchSpawnEnemyList(String difficulty) {
        return mapper.selectSpawnEnemyList(difficulty);
    }

    public void registerConfig(GameConfig config) throws Exception{
        GameConfig existsConfig = searchConfig(config.getDifficulty());
        if(existsConfig != null){
            throw new DuplicateConfigException("Duplicate Config Error");
        }
        mapper.insertConfig(config);
    }

    public List<SpawnEnemy> updateEnemyScore(SpawnEnemy enemy){
        mapper.updateEnemyScore(enemy);
        return mapper.selectSpawnEnemyList(enemy.getDifficulty());
    }
}
