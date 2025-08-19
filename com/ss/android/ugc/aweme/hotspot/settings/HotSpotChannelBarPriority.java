package com.ss.android.ugc.aweme.hotspot.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("hot_spot_cache_bar_priority")
/* loaded from: classes.dex */
public final class HotSpotChannelBarPriority {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((HotSpotChannelBarPriority$priority$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.hotspot.settings.HotSpotChannelBarPriority$priority$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            Lazy lazy = HotSpotChannelBarPriority.LIZ;
            try {
                objCreateFailure = Integer.valueOf(SettingsManager.getInstance().getIntValue("hot_spot_cache_bar_priority", 62900));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.set1.HotSpotChannelBarPriority$priority$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = 62900;
            }
            return (Integer) objCreateFailure;
        }
    });
}
