package com.ss.android.ugc.aweme.dpf.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.dpf.experiment.SmartJITAB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class SmartJITAB {
    public static final /* synthetic */ int LIZ = 0;

    @ABKey("douyin_aot_profile_dump_ab")
    public static final class AOTProfileProfileDumpAB {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SmartJITAB$AOTProfileProfileDumpAB$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.dpf.experiment.SmartJITAB$AOTProfileProfileDumpAB$isEnable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                Object objCreateFailure;
                try {
                    objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "douyin_aot_profile_dump_ab", 31744, false));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dp.ex.SmartJITAB$AOTProfileProfileDumpAB$isEnable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Lazy lazy = SmartJITAB.AOTProfileProfileDumpAB.LIZ;
                Boolean bool = Boolean.FALSE;
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = bool;
                }
                return (Boolean) objCreateFailure;
            }
        });
    }

    @ABKey("douyin_jit_profile_dump_report_ab")
    public static final class JITProfileDumpReportAB {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SmartJITAB$JITProfileDumpReportAB$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.dpf.experiment.SmartJITAB$JITProfileDumpReportAB$isEnable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                Object objCreateFailure;
                try {
                    objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "douyin_jit_profile_dump_report_ab", 31744, false));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dp.ex.SmartJITAB$JITProfileDumpReportAB$isEnable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Lazy lazy = SmartJITAB.JITProfileDumpReportAB.LIZ;
                Boolean bool = Boolean.FALSE;
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = bool;
                }
                return (Boolean) objCreateFailure;
            }
        });
    }

    @ABKey("douyin_smart_jit_session_config_ab")
    public static final class SmartJITSessionConfig {

        @Group(isDefault = true, value = "关")
        public static final JsonObject LIZ = new JsonObject();
        public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SmartJITAB$SmartJITSessionConfig$value$2) new Function0<JsonObject>() { // from class: com.ss.android.ugc.aweme.dpf.experiment.SmartJITAB$SmartJITSessionConfig$value$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ JsonObject invoke() {
                ABManager aBManager = ABManager.getInstance();
                JsonObject jsonObject = SmartJITAB.SmartJITSessionConfig.LIZ;
                JsonObject jsonObject2 = (JsonObject) aBManager.getValueSafely(true, "douyin_smart_jit_session_config_ab", 31744, JsonObject.class, jsonObject);
                if (jsonObject2 == null) {
                    JsonObject jsonObject3 = SmartJITAB.SmartJITSessionConfig.LIZ;
                    return jsonObject;
                }
                return jsonObject2;
            }
        });
    }
}
