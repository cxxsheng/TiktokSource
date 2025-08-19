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

@SettingsKey("enable_hot_spot_cache_bar_change_priority")
/* loaded from: classes.dex */
public final class HotSpotChannelBarPrioritySwitch {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((HotSpotChannelBarPrioritySwitch$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.hotspot.settings.HotSpotChannelBarPrioritySwitch$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            Lazy lazy = HotSpotChannelBarPrioritySwitch.LIZ;
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_hot_spot_cache_bar_change_priority", false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.set1.HotSpotChannelBarPrioritySwitch$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            return (Boolean) objCreateFailure;
        }
    });
}
