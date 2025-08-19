package com.ss.android.ugc.aweme.sidebar.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("home_sidebar_leftmost_channel_scroll_hot_area")
/* loaded from: classes.dex */
public final class HomeSideBarLeftTabScrollAllScreen {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarLeftTabScrollAllScreen$mEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "home_sidebar_leftmost_channel_scroll_hot_area", 31744, false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.set.HomeSideBarLeftTabScrollAllScreen$mEnable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = HomeSideBarLeftTabScrollAllScreen.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
