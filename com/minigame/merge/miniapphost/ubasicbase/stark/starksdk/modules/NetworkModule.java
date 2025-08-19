package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import X.C0JNH;
import X.C0JNK;
import X.C0JNZ;
import X.C2228681C4p;
import X.C472780IZd;
import X.C495110JNa;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnNetworkStatusChangeApiInvokeParamBuilder;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.UNBridge;
import com.bytedance.unbridge.UNBridgeContext;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unbridge.annotation.UNBridgeParam;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.NetworkModule;
import com.tt.miniapp.monitor.NetworkLevelMonitor;
import com.tt.miniapp.monitor.NetworkMonitor;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.keys.Settings;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class NetworkModule implements IBridgeModule {
    public final BdpAppContext LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public boolean LIZLLL;
    public final C495110JNa LJ;
    public final C0JNZ LJFF;

    public final BdpAppContext getAppContext() {
        return this.LIZ;
    }

    public final void onDestroy() {
        BdpLogger.d(this.LIZIZ, " onDestroy");
        NetworkMonitor.INSTANCE.unregister(this.LJ);
        NetworkLevelMonitor.INSTANCE.unRegister(this.LJFF);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0JNZ, com.tt.miniapp.monitor.NetworkLevelMonitor$OnNetworkLevelChangeListener] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0JNa, com.tt.miniapp.monitor.NetworkMonitor$OnNetworkChangeListener] */
    public NetworkModule(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
        this.LIZIZ = "NetworkModule";
        this.LIZJ = 3;
        ?? r5 = new NetworkMonitor.OnNetworkChangeListener() { // from class: X.0JNa
            @Override // com.tt.miniapp.monitor.NetworkMonitor.OnNetworkChangeListener
            public final void onNetworkChange(boolean z, String networkType) {
                Intrinsics.checkNotNullParameter(networkType, "networkType");
                OnNetworkStatusChangeApiInvokeParamBuilder onNetworkStatusChangeApiInvokeParamBuilderCreate = OnNetworkStatusChangeApiInvokeParamBuilder.create();
                onNetworkStatusChangeApiInvokeParamBuilderCreate.isConnected(Boolean.valueOf(z));
                onNetworkStatusChangeApiInvokeParamBuilderCreate.networkType(networkType);
                JSONObject json = onNetworkStatusChangeApiInvokeParamBuilderCreate.build().toJson().toJson();
                String str = this.a.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onNetworkChange -->");
                sb.append(json);
                BdpLogger.d(str, StringBuilderCache.release(sb));
                UNBridge.call("onNetworkStatusChange", json);
            }
        };
        this.LJ = r5;
        ?? r4 = new NetworkLevelMonitor.OnNetworkLevelChangeListener() { // from class: X.0JNZ
            @Override // com.tt.miniapp.monitor.NetworkLevelMonitor.OnNetworkLevelChangeListener
            public final void onNetworkLevelChange(int i) throws JSONException {
                boolean z;
                if (i <= this.a.LIZJ) {
                    z = true;
                } else {
                    z = false;
                }
                String newNetType = NetUtil.getNewNetType(HostAppInfoUtil.getHostApplication());
                if (i <= 1) {
                    newNetType = "none";
                }
                String str = this.a.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onNetworkLevelChange, networkLevel -->");
                sb.append(i);
                sb.append(", isWeak -->");
                sb.append(z);
                sb.append(", lastWeakNetResult -->");
                sb.append(this.a.LIZLLL);
                sb.append(", newNetType-->");
                sb.append(newNetType);
                BdpLogger.d(str, StringBuilderCache.release(sb));
                if (z == this.a.LIZLLL && Integer.valueOf(i).equals(Boolean.valueOf(this.a.LIZLLL))) {
                    return;
                }
                NetworkModule networkModule = this.a;
                networkModule.LIZLLL = z;
                Intrinsics.checkNotNullExpressionValue(newNetType, "newNetType");
                networkModule.getClass();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("networkType", newNetType);
                jSONObject.put("weakNet", z);
                String str2 = this.a.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onNetworkLevelChange -->");
                sb2.append(jSONObject);
                BdpLogger.d(str2, StringBuilderCache.release(sb2));
                UNBridge.call("onNetworkLevelChange", jSONObject);
            }
        };
        this.LJFF = r4;
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ("mgl_unity_native_jscall_flag");
        if (jSONObjectLIZIZ == null || !jSONObjectLIZIZ.optBoolean("nativeCallJsFlag", false)) {
            BdpLogger.d("NetworkModule", "init, current link is not useJsCall");
            this.LIZJ = MiniAppSettingsHelper.getSettingsNonNull((Enum<?>[]) new Enum[]{Settings.BDP_NETWORK_WEAK_CONFIG}).optInt("weakNetWorkLevel", 3);
            NetworkMonitor.INSTANCE.register(r5);
            NetworkLevelMonitor.INSTANCE.register(r4);
        }
    }

    @UNBridgeMethod(mixCall = true)
    public final int request(@UNBridgeParam final UNBridgeContext context, @UNBridgeParam("requestOption") JSONObject requestOption) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestOption, "requestOption");
        C0JNK c0jnk = new C0JNK();
        String strOptString = requestOption.optString("url", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "requestOption.optString(\"url\", \"\")");
        c0jnk.LIZ(strOptString);
        String str = c0jnk.LIZ;
        if (str != null && str.length() != 0) {
            JSONObject jSONObjectOptJSONObject = requestOption.optJSONObject("header");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            c0jnk.LIZJ = jSONObjectOptJSONObject;
            String strOptString2 = requestOption.optString("method", "GET");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "requestOption.optString(\"method\", \"GET\")");
            c0jnk.LIZIZ = strOptString2;
            String strOptString3 = requestOption.optString("data", "");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "requestOption.optString(\"data\", \"\")");
            c0jnk.LIZLLL = strOptString3;
            String strOptString4 = requestOption.optString("responseType", "text");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "requestOption.optString(\"responseType\", \"text\")");
            c0jnk.LJI = strOptString4;
            c0jnk.LJFF = requestOption.optBoolean("withCommonParams", false);
            c0jnk.LJIIIZ = requestOption.optBoolean("appendHostCookie", false);
            c0jnk.LJ = requestOption.optBoolean("useTTNet", false);
            c0jnk.LJIIIIZZ = requestOption.optBoolean("useCloud", false);
            return C2228681C4p.LIZIZ(this.LIZ, c0jnk, new C0JNH() { // from class: X.0JNY
                @Override // X.C0JNH
                public final void onResult(C0JNI requestResult) {
                    Intrinsics.checkNotNullParameter(requestResult, "requestResult");
                    context.callBackResult(requestResult.LIZ);
                }
            });
        }
        context.callBackFailed(-1, "url is null");
        return -1;
    }
}
