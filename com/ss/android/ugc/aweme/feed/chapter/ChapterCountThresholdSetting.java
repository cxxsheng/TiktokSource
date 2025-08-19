package com.ss.android.ugc.aweme.feed.chapter;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("chapter_count_threshold")
/* loaded from: classes.dex */
public final class ChapterCountThresholdSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ChapterCountThresholdSetting$count$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.chapter.ChapterCountThresholdSetting$count$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Integer.valueOf(SettingsManager.getInstance().getIntValue("chapter_count_threshold", 3));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.cha3.ChapterCountThresholdSetting$count$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                Lazy lazy = ChapterCountThresholdSetting.LIZ;
                objCreateFailure = 3;
            }
            return (Integer) objCreateFailure;
        }
    });
}
