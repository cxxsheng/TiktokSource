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

@SettingsKey("feed_playable_send_click_event_switch")
/* loaded from: classes.dex */
public final class FeedPlayableSendClickEventSwitch {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedPlayableSendClickEventSwitch$switch$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.playable.feed.settings.FeedPlayableSendClickEventSwitch$switch$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("feed_playable_send_click_event_switch", true));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla5.f.set1.FeedPlayableSendClickEventSwitch$switch$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                Lazy lazy = FeedPlayableSendClickEventSwitch.LIZ;
                objCreateFailure = Boolean.TRUE;
            }
            return (Boolean) objCreateFailure;
        }
    });
}
