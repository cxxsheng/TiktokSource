package com.ss.videoarch.strategy.strategy.smartStrategy;

import com.ss.videoarch.strategy.dataCenter.config.model.StrategyConfigInfo;
import org.json.JSONArray;

/* loaded from: classes3.dex */
public class TransportParamRecommend extends BaseSmartStrategy {
    public static volatile TransportParamRecommend sInstance;

    public static TransportParamRecommend inst() {
        if (sInstance == null) {
            synchronized (TransportParamRecommend.class) {
                if (sInstance == null) {
                    sInstance = new TransportParamRecommend();
                }
            }
        }
        return sInstance;
    }

    public TransportParamRecommend() {
        this.mStrategyName = "live_stream_strategy_trans_params";
        this.mProjectKey = "2";
        StrategyConfigInfo strategyConfigInfo = this.mStrategyConfigInfo;
        if (strategyConfigInfo != null) {
            strategyConfigInfo.mStrategyName = "live_stream_strategy_trans_params";
            strategyConfigInfo.mDefaultInputFeatureList = new JSONArray().put("NETWORK-NetworkLevel").put("NETWORK-RTT").put("NETWORK-VodDownloadSpeed").put("NETWORK-BestMtuLength").put("NETWORK-PacketLossRate").put("PLAY-Bitrate").put("PLAY-NeptuneName").put("PLAY-HistoryBandwidth").put("CLOUD-DefaultRecommendResult").put("CLOUD-MinMultiple").put("CLOUD-MaxMultiple").put("CLOUD-MinBandWidth").put("CLOUD-MaxBandWidth");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ab  */
    @Override // com.ss.videoarch.strategy.strategy.smartStrategy.BaseSmartStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject runLocalStrategy(org.json.JSONObject r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.strategy.strategy.smartStrategy.TransportParamRecommend.runLocalStrategy(org.json.JSONObject):org.json.JSONObject");
    }
}
