package com.ss.videoarch.strategy.strategy.smartStrategy;

import android.util.Pair;
import com.ss.videoarch.strategy.dataCenter.config.model.StrategyConfigInfo;
import com.ss.videoarch.strategy.dataCenter.strategyData.StrategySQLMonitorLog;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class StartPlayBufferStrategy extends BaseSmartStrategy {
    public static double ATTENUATION_COEFFICIENT_DEFAULT = 0.1d;
    public static long DEFAULT_MAX_BANDWIDTH = 80000;
    public static double DEFAULT_MAX_MULTIPLE = 15.0d;
    public static long DEFAULT_MIN_BANDWIDTH = 0;
    public static double DEFAULT_MIN_MULTIPLE = 1.05d;
    public static int START_PLAY_BUFERR_THRES_MAX_DEFAULT = 1000;
    public static int START_PLAY_BUFERR_THRES_MIN_DEFAULT = 600;
    public static int WEIGHTED_MEAN_STALL_COUNT_THRES = 20;
    public static volatile StartPlayBufferStrategy sInstance;
    public int FIRST_START_PLAY_RETRY_COUNT;
    public StrategySQLMonitorLog mStartPlayBufferMonitor;
    public int mMinStartPlayBuffer = START_PLAY_BUFERR_THRES_MIN_DEFAULT;
    public int mMaxStartPlayBuffer = START_PLAY_BUFERR_THRES_MAX_DEFAULT;
    public double mCoefficient = ATTENUATION_COEFFICIENT_DEFAULT;
    public int mAttenuationTimeOffset = 1000;
    public int[] mNetworkLevel = {8, 7, 6, 5, 4, 3, 2};
    public ConcurrentHashMap<Integer, Pair> mNetWorkLevelAndStartPlayBufferMap = new ConcurrentHashMap<>();
    public String mLastSessionId = null;
    public JSONObject mResult = null;
    public double mMinmultiple = DEFAULT_MIN_MULTIPLE;
    public double mMaxmultiple = DEFAULT_MAX_MULTIPLE;
    public long mMinBandWidth = DEFAULT_MIN_BANDWIDTH;
    public long mMaxBandWidth = DEFAULT_MAX_BANDWIDTH;
    public int[] mNetworkAllLevel = {1, 2, 3, 4, 5, 6, 7, 8};
    public JSONObject mDownloadSpeedInfo = new JSONObject();

    public static StartPlayBufferStrategy inst() {
        if (sInstance == null) {
            synchronized (StartPlayBufferStrategy.class) {
                if (sInstance == null) {
                    sInstance = new StartPlayBufferStrategy();
                }
            }
        }
        return sInstance;
    }

    public StartPlayBufferStrategy() {
        this.mStrategyName = "live_stream_strategy_start_play_buffer";
        this.mProjectKey = "2";
        StrategyConfigInfo strategyConfigInfo = this.mStrategyConfigInfo;
        if (strategyConfigInfo != null) {
            strategyConfigInfo.mStrategyName = "live_stream_strategy_start_play_buffer";
            strategyConfigInfo.mDefaultInputFeatureList = new JSONArray().put("NETWORK-NetworkLevel").put("PLAY-RetryTotalCount").put("PLAY-StallTotalCount").put("PLAY-LastRetryTotalCount").put("PLAY-LastStallTotalCount").put("PLAY-LastEndTS");
        }
    }

    public void computeBufferOffset() {
        int[] iArr;
        JSONObject jSONObject = this.mStrategyConfigInfo.mInputSettingsParam;
        if (jSONObject != null) {
            this.mMinStartPlayBuffer = jSONObject.optInt("MinStartPlayBuffer", this.mMinStartPlayBuffer);
            this.mMaxStartPlayBuffer = this.mStrategyConfigInfo.mInputSettingsParam.optInt("MaxStartPlayBuffer", this.mMaxStartPlayBuffer);
            this.mCoefficient = this.mStrategyConfigInfo.mInputSettingsParam.optDouble("AttenuationCoefficient", this.mCoefficient);
            this.mAttenuationTimeOffset = this.mStrategyConfigInfo.mInputSettingsParam.optInt("AttenuationTimeOffset", this.mAttenuationTimeOffset);
        }
        double dCbrt = 0.0d;
        int i = 0;
        double dCbrt2 = 0.0d;
        while (true) {
            if (i >= this.mNetworkLevel.length) {
                break;
            }
            dCbrt2 += Math.cbrt(8 - r1[i]);
            i++;
        }
        int i2 = this.mMaxStartPlayBuffer;
        int i3 = this.mMinStartPlayBuffer;
        int i4 = i2 - i3;
        int i5 = 1;
        while (true) {
            iArr = this.mNetworkLevel;
            if (i5 >= iArr.length) {
                break;
            }
            dCbrt += Math.cbrt(8 - iArr[i5]);
            int i6 = (int) (this.mMinStartPlayBuffer + ((dCbrt / dCbrt2) * i4));
            this.mNetWorkLevelAndStartPlayBufferMap.put(Integer.valueOf(this.mNetworkLevel[i5 - 1]), new Pair(Integer.valueOf(i3), Integer.valueOf(i6)));
            i5++;
            i3 = i6;
        }
        if (i5 == iArr.length) {
            this.mNetWorkLevelAndStartPlayBufferMap.put(Integer.valueOf(this.mNetworkLevel[i5 - 1]), new Pair(Integer.valueOf(i3), Integer.valueOf(this.mMaxStartPlayBuffer)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00de A[PHI: r8 r9
      0x00de: PHI (r8v2 int) = (r8v1 int), (r8v5 int), (r8v5 int) binds: [B:21:0x003d, B:33:0x006a, B:35:0x0074] A[DONT_GENERATE, DONT_INLINE]
      0x00de: PHI (r9v2 int) = (r9v1 int), (r9v4 int), (r9v4 int) binds: [B:21:0x003d, B:33:0x006a, B:35:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.videoarch.strategy.strategy.smartStrategy.BaseSmartStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject runLocalStrategy(org.json.JSONObject r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.strategy.strategy.smartStrategy.StartPlayBufferStrategy.runLocalStrategy(org.json.JSONObject):org.json.JSONObject");
    }
}
