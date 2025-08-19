package com.ss.android.ugc.aweme.playable.feed.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("feed_playable_reload_count")
/* loaded from: classes.dex */
public final class FeedPlayableReloadCount {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedPlayableReloadCount$count$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.playable.feed.settings.FeedPlayableReloadCount$count$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Integer.valueOf(SettingsManager.getInstance().getIntValue("feed_playable_reload_count", 3));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla5.f.set1.FeedPlayableReloadCount$count$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                Lazy lazy = FeedPlayableReloadCount.LIZ;
                objCreateFailure = 3;
            }
            return (Integer) objCreateFailure;
        }
    });
}
