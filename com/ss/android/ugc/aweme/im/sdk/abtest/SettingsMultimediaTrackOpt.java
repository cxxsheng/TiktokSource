package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_multimedia_track_opt")
/* loaded from: classes.dex */
public final class SettingsMultimediaTrackOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SettingsMultimediaTrackOpt$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.SettingsMultimediaTrackOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            Lazy lazy = SettingsMultimediaTrackOpt.LIZ;
            try {
                objCreateFailure = Integer.valueOf(SettingsManager.getInstance().getIntValue("im_multimedia_track_opt", 7));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ab.SettingsMultimediaTrackOpt$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = 7;
            }
            return (Integer) objCreateFailure;
        }
    });

    public static boolean LIZ() {
        if ((((Number) LIZ.getValue()).intValue() & 1) == 1) {
            return true;
        }
        return false;
    }
}
