package com.bytedance.sdk.bdlynx.base.ability;

import X.C19834512cG;
import X.InterfaceC19830712be;
import X.InterfaceC19831312bk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class BDLynxEvent {
    public static final Lazy<InterfaceC19831312bk> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(290));
    public final JSONObject LIZ;

    public final void LIZ() {
        Intrinsics.checkNotNullParameter(this, "event");
        try {
            LIZIZ.getValue().LJI();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.bdl1.ba.abi.BDLynxEvent$Companion", "r", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public BDLynxEvent(String eventName) throws JSONException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        JSONObject jSONObject = new JSONObject();
        this.LIZ = jSONObject;
        Lazy lazy = BDLynxHostInfo.LIZ;
        jSONObject.put(Constants.APP_ID, ((InterfaceC19830712be) lazy.getValue()).getAppId());
        jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, ((InterfaceC19830712be) lazy.getValue()).getVersionName());
        jSONObject.put("app_name", ((InterfaceC19830712be) lazy.getValue()).getAppName());
        jSONObject.put("lynx_version", C19834512cG.LIZ);
        jSONObject.put("bdlynx_version", "3.3.4-pgo");
        jSONObject.put("core_js_version", "1.0.0");
        jSONObject.put("bd_core_js_version", "1.0.0");
    }
}
