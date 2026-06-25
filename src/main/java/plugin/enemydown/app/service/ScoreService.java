package plugin.enemydown.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import plugin.enemydown.app.mapper.PlayerScoreMapper;
import plugin.enemydown.app.mapper.data.PlayerScore;

import java.util.List;

@Service
public class ScoreService {

    @Autowired
    private PlayerScoreMapper playerScoreMapper;

    public List<PlayerScore> searchScore(){
        return playerScoreMapper.selectScoreList();
    }
}
