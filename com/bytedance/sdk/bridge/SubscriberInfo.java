package com.bytedance.sdk.bridge;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes26.dex */
public class SubscriberInfo {
    public final Map<String, BridgeMethodInfo> mMethodInfoMap = new ConcurrentHashMap();

    public Collection<BridgeMethodInfo> getMethodInfos() {
        return this.mMethodInfoMap.values();
    }

    public boolean hasBridgeMethod(String str) {
        return this.mMethodInfoMap.containsKey(str);
    }

    public BridgeMethodInfo getMethodInfo(String str) {
        return this.mMethodInfoMap.get(str);
    }

    public void putMethodInfo(String str, BridgeMethodInfo bridgeMethodInfo) {
        try {
            this.mMethodInfoMap.put(str, bridgeMethodInfo);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.br.SubscriberInfo", "putMethodInfo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
