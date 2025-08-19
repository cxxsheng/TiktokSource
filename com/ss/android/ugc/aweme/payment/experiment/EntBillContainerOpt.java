package com.ss.android.ugc.aweme.payment.experiment;

import X.C18BY;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("ent_bill_playlet_fmp_opt")
/* loaded from: classes40.dex */
public final class EntBillContainerOpt {

    @Group(isDefault = true, value = "配置")
    public static final C18BY LIZ = new C18BY();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(782));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(781));

    public static boolean LIZ(long j) throws NumberFormatException {
        try {
            long j2 = Long.parseLong((String) LIZJ.getValue());
            if (j2 > 0) {
                if (j >= j2 || j == 0) {
                    return true;
                }
                return false;
            }
            return false;
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.ex.EntBillContainerOpt", "isveval", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return false;
        }
    }
}
