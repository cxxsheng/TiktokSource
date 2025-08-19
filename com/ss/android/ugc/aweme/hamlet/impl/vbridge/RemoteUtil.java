package com.ss.android.ugc.aweme.hamlet.impl.vbridge;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.utils.VBridgeLogger;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class RemoteUtil {
    public static void callRemoteBridge(String str, JSONObject jSONObject) {
        realCallRemoteBridge(str, jSONObject);
    }

    public static void realCallRemoteBridge(String str, JSONObject jSONObject) {
        if (VBridge.getCurrentRemoteCall(str) == null) {
            VBridgeLogger.e("realCallRemoteBridge, must set engine call");
            return;
        }
        try {
            VBridge.getCurrentRemoteCall(str).callRemote(jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.vbridge.RemoteUtil", "realCallRemoteBridge", "java/lang/Throwable", ProfileManager.VERSION);
            VBridgeLogger.e("realCallRemoteBridge", th);
        }
    }
}
