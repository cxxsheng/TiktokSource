package com.ss.android.ugc.aweme.bullet.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("preserve_data_optimize")
/* loaded from: classes.dex */
public final class PreserveDataOptimizeSwitch {
    public static final PreserveDataOptimizeSwitch INSTANCE = new PreserveDataOptimizeSwitch();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PreserveDataOptimizeSwitch$ENABLE$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.bullet.settings.PreserveDataOptimizeSwitch$ENABLE$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("preserve_data_optimize", false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.set1.PreserveDataOptimizeSwitch$ENABLE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            PreserveDataOptimizeSwitch.INSTANCE.getClass();
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            return (Boolean) objCreateFailure;
        }
    });

    public final boolean getENABLE() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
