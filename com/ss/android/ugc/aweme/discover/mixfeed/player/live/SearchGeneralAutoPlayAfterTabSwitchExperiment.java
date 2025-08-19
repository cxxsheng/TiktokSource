package com.ss.android.ugc.aweme.discover.mixfeed.player.live;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("search_general_auto_play_after_tab_switch")
/* loaded from: classes.dex */
public final class SearchGeneralAutoPlayAfterTabSwitchExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchGeneralAutoPlayAfterTabSwitchExperiment$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchGeneralAutoPlayAfterTabSwitchExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "search_general_auto_play_after_tab_switch", 31744, false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.pl.l.SearchGeneralAutoPlayAfterTabSwitchExperiment$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
