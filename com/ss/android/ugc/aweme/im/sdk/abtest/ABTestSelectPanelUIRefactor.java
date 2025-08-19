package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C08HY;
import X.C1838840xqJ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.im.group.api.model.common.GroupUserCapability;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("im_share_use_new_vertical_panel_style")
/* loaded from: classes31.dex */
public final class ABTestSelectPanelUIRefactor {
    public static final int LIZ = UExKt.LIZIZ(BalanceExecutionNormalLow.ID);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ABTestSelectPanelUIRefactor$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.ABTestSelectPanelUIRefactor$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "im_share_use_new_vertical_panel_style", 31744, false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.ABTestSelectPanelUIRefactor$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Boolean.valueOf(booleanValue);
        }
    });

    public static boolean LIZ() {
        if (((Boolean) LIZIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(boolean z) {
        if (z) {
            return LIZ();
        }
        return true;
    }

    public static boolean LIZJ(boolean z) {
        if (!z || (((Number) ABTestSelectPanelUIRefactorOpt.LIZ.getValue()).intValue() == 1 && LIZ())) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(boolean z) {
        if (LIZJ(z)) {
            C1838840xqJ.LIZIZ.LIZJ().LJFF();
            if (C08HY.LIZ.LIZ(GroupUserCapability.SHARE_PANEL_WITH_MY_GROUP)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
