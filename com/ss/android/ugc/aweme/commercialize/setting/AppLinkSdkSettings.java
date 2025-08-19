package com.ss.android.ugc.aweme.commercialize.setting;

import X.C2319031FjG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("applink_sdk_settings")
/* loaded from: classes.dex */
public final class AppLinkSdkSettings {

    @Group
    public static final JsonObject LIZ = new JsonObject();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((AppLinkSdkSettings$appLinkJSONObject$2) new Function0<JsonObject>() { // from class: com.ss.android.ugc.aweme.commercialize.setting.AppLinkSdkSettings$appLinkJSONObject$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JsonObject invoke() {
            try {
                if (C2319031FjG.LJ()) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.add("applink_enable_init_optimize", new JsonPrimitive((Number) 1));
                    return jsonObject;
                }
                JsonObject jsonObject2 = (JsonObject) ABManager.getInstance().getValueSafely(true, "applink_sdk_settings", 31744, JsonObject.class, AppLinkSdkSettings.LIZ);
                if (jsonObject2 == null) {
                    return new JsonObject();
                }
                return jsonObject2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.set.AppLinkSdkSettings$appLinkJSONObject$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                JsonObject jsonObject3 = AppLinkSdkSettings.LIZ;
                return AppLinkSdkSettings.LIZ;
            }
        }
    });
}
