package com.ss.android.ugc.aweme.goldbooster.large_font;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("ug_dylite_pendant_large_font_adaptation")
/* loaded from: classes.dex */
public final class UgLargeFontExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((UgLargeFontExperiment$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.goldbooster.large_font.UgLargeFontExperiment$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = false;
            try {
                boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "ug_dylite_pendant_large_font_adaptation", 31744, false);
                Lazy lazy = UgLargeFontExperiment.LIZ;
                ALog.i("UgLargeFontExperiment", "experiment value=" + booleanValue);
                z = booleanValue;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.large_font.UgLargeFontExperiment$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy2 = UgLargeFontExperiment.LIZ;
                ALog.e("UgLargeFontExperiment", "get value failed, t=" + th);
            }
            return Boolean.valueOf(z);
        }
    });
}
