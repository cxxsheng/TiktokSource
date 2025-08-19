package com.ss.android.ugc.aweme.sidebar.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("hp_sidebar_wallet_cell_style")
/* loaded from: classes.dex */
public final class HomeSideBarWalletStyle {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarWalletStyle$uiStyle$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "hp_sidebar_wallet_cell_style", 31744, 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.set.HomeSideBarWalletStyle$uiStyle$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = HomeSideBarWalletStyle.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
