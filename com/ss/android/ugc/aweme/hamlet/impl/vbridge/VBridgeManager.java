package com.ss.android.ugc.aweme.hamlet.impl.vbridge;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.utils.VBridgeLogger;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class VBridgeManager {
    public static String TUNNEL_FE = "tunnel_fe_native";
    public static String TUNNEL_UNITY = "tunnel_unity_native";

    public static void setDebug(boolean z) {
        VBridgeLogger.DEBUG = z;
    }

    public static void registerModule(IVBridgeModule iVBridgeModule) {
        if (iVBridgeModule == null) {
            VBridgeLogger.e("registered module can't be null.");
            return;
        }
        try {
            VBridge.getInstance(iVBridgeModule.getBridgeTunnel()).registerModule(iVBridgeModule);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.vbridge.VBridgeManager", "registerModule", "java/lang/Exception", ProfileManager.VERSION);
            VBridgeLogger.e("registerModule exception: ".concat(iVBridgeModule.getClass().getName()), e);
        }
    }

    public static void call(String str, String str2) {
        VBridge.getInstance(str).call(str2);
    }

    public static void handleMsgFromRemote(String str, JSONObject jSONObject) {
        VBridge.getInstance(str).handleMsgFromRemote(jSONObject);
    }

    public static void initTunnel(String str, IRemoteCall iRemoteCall) {
        VBridge.getInstance(str).setRemoteCall(iRemoteCall);
    }

    public static void setCallbackTimeout(String str, long j) {
        VBridge.getInstance(str).setCallbackTimeout(j);
    }

    public static void unListen(String str, String str2) {
        VBridge.getInstance(str).unListen(str2);
    }

    public static void sendEvent(String str, Map<String, Object> map) {
        VBridge.getInstance(TUNNEL_UNITY).sendEvent(str, map);
        VBridge.getInstance(TUNNEL_FE).sendEvent(str, map);
    }

    public static void registerAPI(String str, IVBridgeAPI iVBridgeAPI) {
        try {
            VBridge.getInstance(str).registerAPI(iVBridgeAPI);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.vbridge.VBridgeManager", "registerAPI", "java/lang/Exception", ProfileManager.VERSION);
            VBridgeLogger.e(O.C("registerAPI exception: ", iVBridgeAPI.getName()), e);
        }
    }

    public static IVBridgeModule getBridgeInstance(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            return (IVBridgeModule) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str2).getConstructor(String.class).newInstance(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.vbridge.VBridgeManager", "getBridgeInstance", "java/lang/Exception", ProfileManager.VERSION);
            VBridgeLogger.e("getBridgeInstance", e);
            return null;
        }
    }

    public static void listen(String str, String str2, VBridgeEventCallback vBridgeEventCallback) {
        VBridge.getInstance(str).listen(str2, vBridgeEventCallback);
    }

    public static void call(String str, String str2, Map<String, Object> map) {
        VBridge.getInstance(str).call(str2, map);
    }

    public static void unListen(String str, String str2, VBridgeEventCallback vBridgeEventCallback) {
        VBridge.getInstance(str).unListen(str2, vBridgeEventCallback);
    }

    public static IVBridgeModule getBridgeInstance(String str, String str2, IApplicationProvider iApplicationProvider) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            return (IVBridgeModule) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str2).getConstructor(String.class, IApplicationProvider.class).newInstance(str, iApplicationProvider);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.vbridge.VBridgeManager", "getBridgeInstance", "java/lang/Exception", ProfileManager.VERSION);
            VBridgeLogger.e("getBridgeInstance", e);
            return null;
        }
    }

    public static void call(String str, String str2, Map<String, Object> map, VBridgeCallback vBridgeCallback) {
        VBridge.getInstance(str).call(str2, map, vBridgeCallback);
    }
}
