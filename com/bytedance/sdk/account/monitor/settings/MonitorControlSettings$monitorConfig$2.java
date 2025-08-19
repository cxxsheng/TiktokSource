package com.bytedance.sdk.account.monitor.settings;

import X.C0VYC;
import X.C20315314Ui;
import X.C20315414Uj;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.UInt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.UStringsKt;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final /* synthetic */ class MonitorControlSettings$monitorConfig$2 extends FunctionReference implements Function1<JSONObject, C20315314Ui> {
    public MonitorControlSettings$monitorConfig$2(MonitorControlSettings monitorControlSettings) {
        super(1, monitorControlSettings);
    }

    @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
    public final String getName() {
        return "parseMonitorConfig";
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinClass(MonitorControlSettings.class);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final String getSignature() {
        return "parseMonitorConfig(Lorg/json/JSONObject;)Lcom/bytedance/sdk/account/monitor/settings/MonitorConfig;";
    }

    @Override // kotlin.jvm.functions.Function1
    public final C20315314Ui invoke(JSONObject jSONObject) {
        Object obj = this.receiver;
        C20315314Ui c20315314UiLIZ = null;
        if (jSONObject != null) {
            obj.getClass();
            if (jSONObject.length() != 0) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("event_config");
                if (jSONObjectOptJSONObject != null) {
                    String configVersion = jSONObject.optString("config_version", "<no version>");
                    boolean zOptBoolean = jSONObject.optBoolean("enable_monitor_config", true);
                    Lazy lazy = MonitorControlSettings.LJII;
                    KProperty[] kPropertyArr = MonitorControlSettings.LJI;
                    int iM2013unboximpl = 0;
                    String it = jSONObject.optString("sample_seed", String.valueOf(((Number) lazy.getValue()).intValue()));
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    if (StringsKt__StringsKt.startsWith$default((CharSequence) it, '-', false, 2, (Object) null)) {
                        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(it);
                        if (intOrNull != null) {
                            iM2013unboximpl = intOrNull.intValue();
                            UInt.m1961constructorimpl(iM2013unboximpl);
                        }
                    } else {
                        UInt uIntOrNull = UStringsKt.toUIntOrNull(it);
                        if (uIntOrNull != null) {
                            iM2013unboximpl = uIntOrNull.m2013unboximpl();
                        }
                    }
                    try {
                        Intrinsics.checkExpressionValueIsNotNull(configVersion, "configVersion");
                        c20315314UiLIZ = C20315414Uj.LIZ(iM2013unboximpl, jSONObjectOptJSONObject, configVersion, zOptBoolean);
                        return c20315314UiLIZ;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.sd.ac.mon.set1.MonitorControlSettings", "parseMonitorConfig", "java/lang/Exception", ProfileManager.VERSION);
                        C0VYC.LIZJ("AccountMonitorSettings", "parse monitor config failed", e);
                        return c20315314UiLIZ;
                    }
                }
                IAccountMonitorDefaultConfigService iAccountMonitorDefaultConfigService = (IAccountMonitorDefaultConfigService) MonitorControlSettings.LJIIIIZZ.getValue(obj, MonitorControlSettings.LJI[1]);
                if (iAccountMonitorDefaultConfigService == null) {
                    return null;
                }
                return iAccountMonitorDefaultConfigService.getDefaultMonitorConfig();
            }
        }
        obj.getClass();
        IAccountMonitorDefaultConfigService iAccountMonitorDefaultConfigService2 = (IAccountMonitorDefaultConfigService) MonitorControlSettings.LJIIIIZZ.getValue(obj, MonitorControlSettings.LJI[1]);
        if (iAccountMonitorDefaultConfigService2 == null) {
            return null;
        }
        return iAccountMonitorDefaultConfigService2.getDefaultMonitorConfig();
    }
}
