package com.ss.videoarch.strategy.strategy.smartStrategy;

import com.GlobalProxyLancet;
import com.ss.videoarch.strategy.LiveStrategyManager;
import com.ss.videoarch.strategy.dataCenter.config.model.StrategyConfigInfo;
import com.ss.videoarch.strategy.strategy.liveio.LiveIOEngine;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class CharacterFetchStrategy extends BaseSmartStrategy {
    public static volatile CharacterFetchStrategy sInstance;

    public CharacterFetchStrategy() {
        this.mStrategyName = "live_stream_strategy_character_fetch";
        this.mProjectKey = "2";
        StrategyConfigInfo strategyConfigInfo = this.mStrategyConfigInfo;
        if (strategyConfigInfo != null) {
            strategyConfigInfo.mStrategyName = "live_stream_strategy_character_fetch";
        }
    }

    public static CharacterFetchStrategy inst() {
        if (sInstance == null) {
            synchronized (CharacterFetchStrategy.class) {
                if (sInstance == null) {
                    sInstance = new CharacterFetchStrategy();
                }
            }
        }
        return sInstance;
    }

    @Override // com.ss.videoarch.strategy.strategy.smartStrategy.BaseSmartStrategy
    public JSONObject runLocalStrategy(JSONObject jSONObject) {
        LiveIOEngine liveIOEngine = LiveStrategyManager.mLiveIOEngine;
        if (liveIOEngine != null && jSONObject != null) {
            liveIOEngine.notifyCharacterChange(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        return jSONObject;
    }
}
