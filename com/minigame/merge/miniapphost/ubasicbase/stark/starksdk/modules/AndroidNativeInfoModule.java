package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import X.C472780IZd;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class AndroidNativeInfoModule implements IBridgeModule {
    public final BdpAppContext LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public String LJ;

    public final BdpAppContext getAppContext() {
        return this.LIZ;
    }

    public final String getConfig() {
        return this.LJ;
    }

    @UNBridgeMethod(sync = true)
    public final String getAndroidNativeFlagInfo() throws JSONException {
        getSettings();
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAndroidNativeFlagInfo + ");
        sb.append(this.LJ);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        return this.LJ;
    }

    public final void getSettings() throws JSONException {
        JSONObject jSONObjectLIZIZ;
        String str = this.LJ;
        if ((str == null || str.length() == 0) && (jSONObjectLIZIZ = C472780IZd.LIZIZ(this.LIZJ)) != null) {
            boolean zOptBoolean = jSONObjectLIZIZ.optBoolean("nativeCallJsFlag");
            String strOptString = jSONObjectLIZIZ.optString("unitySDKVersion");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("nativeCallJsFlag", zOptBoolean);
            jSONObject.put("unitySDKVersion", strOptString);
            JSONObject jSONObjectLIZ = C472780IZd.LIZ(this.LIZLLL);
            if (jSONObjectLIZ != null) {
                jSONObject.put("exceptApiList", jSONObjectLIZ.optJSONArray("exceptApiList"));
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "result.toString()");
            this.LJ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
    }

    public final void setConfig(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJ = str;
    }

    public AndroidNativeInfoModule(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
        this.LIZIZ = "AndroidNativeInfoModule";
        this.LIZJ = "mgl_unity_native_jscall_flag";
        this.LIZLLL = "mgl_unity_native_jscall_exceptapilist";
        this.LJ = "";
    }
}
