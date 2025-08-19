package com.ss.android.ugc.aweme.projectscreen_api.multi_device.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@ABKey("multi_cast_scan_login")
/* loaded from: classes.dex */
public final class MultiCastScanExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MultiCastScanExperiment$config$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.projectscreen_api.multi_device.experiment.MultiCastScanExperiment$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "multi_cast_scan_login", 31744, "{\"enable\": false,\"enablePortrait\": false,\"enableLandscape\": false}");
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MultiCastScanExperiment$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.projectscreen_api.multi_device.experiment.MultiCastScanExperiment$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zOptBoolean = false;
            try {
                Object value = MultiCastScanExperiment.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                zOptBoolean = new JSONObject((String) value).optBoolean("enable", false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.mul10.ex.MultiCastScanExperiment$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((MultiCastScanExperiment$enablePortrait$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.projectscreen_api.multi_device.experiment.MultiCastScanExperiment$enablePortrait$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zOptBoolean = false;
            try {
                Object value = MultiCastScanExperiment.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                zOptBoolean = new JSONObject((String) value).optBoolean("enablePortrait", false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.mul10.ex.MultiCastScanExperiment$enablePortrait$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((MultiCastScanExperiment$enableLandscape$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.projectscreen_api.multi_device.experiment.MultiCastScanExperiment$enableLandscape$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zOptBoolean = false;
            try {
                Object value = MultiCastScanExperiment.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                zOptBoolean = new JSONObject((String) value).optBoolean("enableLandscape", false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.mul10.ex.MultiCastScanExperiment$enableLandscape$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });
}
