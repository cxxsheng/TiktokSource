package com.ss.android.ugc.aweme.snackbar_control;

import X.C372101Pw;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("snack_bar_global_intercept")
/* loaded from: classes.dex */
public final class SnackBarGlobalInterceptSettings {
    public static final SnackBarGlobalInterceptSettings LIZ = new SnackBarGlobalInterceptSettings();

    @Group(isDefault = true, value = "默认值")
    public static final C372101Pw LIZIZ = new C372101Pw(null);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((SnackBarGlobalInterceptSettings$config$2) new Function0<C372101Pw>() { // from class: com.ss.android.ugc.aweme.snackbar_control.SnackBarGlobalInterceptSettings$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C372101Pw invoke() {
            try {
                return (C372101Pw) SettingsManager.getInstance().getValueSafely("snack_bar_global_intercept", C372101Pw.class, SnackBarGlobalInterceptSettings.LIZIZ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.snackbar_control.SnackBarGlobalInterceptSettings$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                return SnackBarGlobalInterceptSettings.LIZIZ;
            }
        }
    });
}
