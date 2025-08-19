package com.ss.android.ugc.aweme.sidebar.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("home_sidebar_playlet_fetch_delay")
/* loaded from: classes.dex */
public final class SideBarPlayletFetchDataDelay {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SideBarPlayletFetchDataDelay$delayTime$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.sidebar.setting.SideBarPlayletFetchDataDelay$delayTime$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 20;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "home_sidebar_playlet_fetch_delay", 31744, 20);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.set.SideBarPlayletFetchDataDelay$delayTime$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = SideBarPlayletFetchDataDelay.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });
}
