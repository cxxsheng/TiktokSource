package com.ss.videoarch.strategy.strategy.networkStrategy;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.LiveStrategyManager;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class MultiPath {
    public String TAG;
    public ReentrantLock mLock;
    public JSONObject mMetrics;
    public JSONObject mMultiPathInfo;

    public static class MultiPathInstance {
        public static final MultiPath mInstance = new MultiPath();
    }

    public static MultiPath getInstance() {
        return MultiPathInstance.mInstance;
    }

    public MultiPath() {
        this.TAG = "MultiPath";
        this.mMultiPathInfo = new JSONObject();
        this.mMetrics = new JSONObject();
        this.mLock = new ReentrantLock();
    }

    private void sendMultiPathInfoToLiveIO() {
        JSONObject multiPathInfo;
        if (LiveStrategyManager.inst().isLiveIOStarted() && (multiPathInfo = getMultiPathInfo(null)) != null) {
            LiveStrategyManager.inst().setConfigToLiveIO(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(multiPathInfo));
        }
    }

    public JSONObject getMultiPathInfo(JSONObject jSONObject) {
        if (jSONObject == null) {
            this.mLock.lock();
            JSONObject jSONObject2 = this.mMultiPathInfo;
            this.mLock.unlock();
            return jSONObject2;
        }
        return null;
    }

    public void setMultiPathInfo(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.mLock.lock();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                this.mMultiPathInfo.put(next, jSONObject.get(next));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.networkStrategy.MultiPath", "setMultiPathInfo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.mLock.unlock();
        sendMultiPathInfoToLiveIO();
    }

    public void notifyMultiPathChange(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.mLock.lock();
        try {
            if (jSONObject.has("needAccess") && jSONObject.optInt("needAccess") == 1) {
                LiveStrategyManager.inst().fireNotifyToPlayer("MultiPathNeedAccess", null, "");
                this.mMultiPathInfo.put("multipath_need_access", 1);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.networkStrategy.MultiPath", "notifyMultiPathChange", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.mLock.unlock();
        if (jSONObject.has("liveio_started") && jSONObject.optInt("liveio_started") == 1) {
            sendMultiPathInfoToLiveIO();
        }
    }
}
