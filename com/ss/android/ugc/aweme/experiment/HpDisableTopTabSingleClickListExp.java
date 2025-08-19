package com.ss.android.ugc.aweme.experiment;

import X.AnonymousClass0271;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("hp_disable_top_tab_single_click_list")
/* loaded from: classes.dex */
public final class HpDisableTopTabSingleClickListExp {
    public static final Lazy LIZ;

    static {
        new AnonymousClass0271(true, null);
        LIZ = LazyKt__LazyJVMKt.lazy((HpDisableTopTabSingleClickListExp$value$2) new Function0<AnonymousClass0271>() { // from class: com.ss.android.ugc.aweme.experiment.HpDisableTopTabSingleClickListExp$value$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ AnonymousClass0271 invoke() {
                try {
                    ABManager aBManager = ABManager.getInstance();
                    Lazy lazy = HpDisableTopTabSingleClickListExp.LIZ;
                    AnonymousClass0271 anonymousClass0271 = (AnonymousClass0271) aBManager.getValueSafely(true, "hp_disable_top_tab_single_click_list", 31744, AnonymousClass0271.class, null);
                    if (anonymousClass0271 == null) {
                        Lazy lazy2 = HpDisableTopTabSingleClickListExp.LIZ;
                        return null;
                    }
                    return anonymousClass0271;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.HpDisableTopTabSingleClickListExp$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Lazy lazy3 = HpDisableTopTabSingleClickListExp.LIZ;
                    return null;
                }
            }
        });
    }

    public static boolean LIZ() {
        AnonymousClass0271 anonymousClass0271 = (AnonymousClass0271) LIZ.getValue();
        if (anonymousClass0271 != null && anonymousClass0271.LIZ()) {
            return true;
        }
        return false;
    }
}
