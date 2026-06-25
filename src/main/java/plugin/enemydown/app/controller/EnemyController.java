package plugin.enemydown.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import plugin.enemydown.app.mapper.data.SpawnEnemy;
import plugin.enemydown.app.service.EnemyService;
import plugin.enemydown.app.service.ScoreService;

import java.util.List;

@RestController
public class EnemyController {

    @Autowired
    private EnemyService enemyService;

    @RequestMapping(value = "/enemyList", method = RequestMethod.GET)
    public List<SpawnEnemy> enemyList(){
        return enemyService.searchEnemy();
    }
}
