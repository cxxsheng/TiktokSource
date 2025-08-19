package com.ss.videoarch.strategy.strategy.smartStrategy;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.dataCenter.config.LSSettings;
import com.ss.videoarch.strategy.dataCenter.config.model.StrategyConfigInfo;
import com.ss.videoarch.strategy.dataCenter.strategyData.StrategySQLMonitorLog;
import com.ss.videoarch.strategy.utils.VeLSUtils;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class TopNHostStrategy extends BaseSmartStrategy {
    public static volatile TopNHostStrategy sInstance;
    public StrategySQLMonitorLog mTopnStrategyMonitor;
    public Map<String, Integer> mDBHostCacheInfos = new ConcurrentHashMap();
    public long mCurOptStartTime = 0;
    public String mCurOptName = "";
    public boolean mHasClear = false;
    public int mEnable = -1;
    public int mTopnCount = 0;
    public String mParams = "";

    private native void nativeAddDomainUsedCount(String str, int i);

    private native void nativeClearRecords();

    private native String nativeRunStrategy();

    private JSONObject _runStrategy() {
        return super.runStrategy();
    }

    public static TopNHostStrategy inst() {
        if (sInstance == null) {
            synchronized (TopNHostStrategy.class) {
                if (sInstance == null) {
                    sInstance = new TopNHostStrategy();
                }
            }
        }
        return sInstance;
    }

    public void clearMDBHostCacheInfos() {
        if (LSSettings.inst().mEnableMgrTopN == 1) {
            if (VeLSUtils.isLoadSoSuccess()) {
                nativeClearRecords();
            }
        } else {
            this.mDBHostCacheInfos.clear();
            this.mHasClear = true;
        }
    }

    public TopNHostStrategy() {
        this.mStrategyName = "live_stream_strategy_topn_host";
        StrategyConfigInfo strategyConfigInfo = this.mStrategyConfigInfo;
        if (strategyConfigInfo != null) {
            strategyConfigInfo.mStrategyName = "live_stream_strategy_topn_host";
        }
        this.mProjectKey = "2";
        this.mTopnStrategyMonitor = new StrategySQLMonitorLog();
    }

    @Override // com.ss.videoarch.strategy.strategy.smartStrategy.BaseSmartStrategy
    public JSONObject runStrategy() {
        if (LSSettings.inst().mEnableMgrTopN == 1) {
            if (VeLSUtils.isLoadSoSuccess()) {
                String strNativeRunStrategy = nativeRunStrategy();
                if (!TextUtils.isEmpty(strNativeRunStrategy) && !Objects.equals(strNativeRunStrategy, "none")) {
                    try {
                        return new JSONObject(strNativeRunStrategy);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.sma11.TopNHostStrategy", "runStrategy", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return null;
                    }
                }
            }
            return null;
        }
        return _runStrategy();
    }

    private JSONObject _runSmartStrategy(JSONObject jSONObject) {
        return super.runSmartStrategy(jSONObject);
    }

    @Override // com.ss.videoarch.strategy.strategy.smartStrategy.BaseSmartStrategy
    public JSONObject runLocalStrategy(JSONObject jSONObject) {
        if (LSSettings.inst().mEnableMgrTopN == 1) {
            return null;
        }
        return _runLocalStrategy(jSONObject);
    }

    @Override // com.ss.videoarch.strategy.strategy.smartStrategy.BaseSmartStrategy
    public JSONObject runSmartStrategy(JSONObject jSONObject) {
        if (LSSettings.inst().mEnableMgrTopN == 1) {
            return null;
        }
        return _runSmartStrategy(jSONObject);
    }

    public Set<String> parseDomainResult(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject == null) {
            return null;
        }
        HashSet hashSet = new HashSet();
        if (jSONObject.has("host_name") && (jSONArrayOptJSONArray = jSONObject.optJSONArray("host_name")) != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                hashSet.add(jSONArrayOptJSONArray.optString(i));
            }
        }
        return hashSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x010a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.json.JSONObject _runLocalStrategy(org.json.JSONObject r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.strategy.strategy.smartStrategy.TopNHostStrategy._runLocalStrategy(org.json.JSONObject):org.json.JSONObject");
    }

    public void addDomainUsedCount(String str, int i) {
        Integer num;
        if (LSSettings.inst().mEnableMgrTopN == 1) {
            if (VeLSUtils.isLoadSoSuccess()) {
                nativeAddDomainUsedCount(str, i);
            }
        } else {
            if (this.mDBHostCacheInfos.containsKey(str) && (num = this.mDBHostCacheInfos.get(str)) != null) {
                i += num.intValue();
            }
            this.mDBHostCacheInfos.put(str, Integer.valueOf(i));
        }
    }
}
