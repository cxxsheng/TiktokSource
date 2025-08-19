package com.ss.android.ugc.aweme.im.abtest;

import X.C0UUE;
import X.C1723450uqC;
import X.C1748730vUy;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_enable_report_message_optimize")
/* loaded from: classes29.dex */
public final class IMAbReportBtnOptimizeExperiment {

    @Group(isDefault = true, value = "线上对照")
    public static final C1748730vUy LIZ = new C1748730vUy(false, false, false, false, false, false, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(162));

    public static C1748730vUy LIZ() {
        return (C1748730vUy) LIZIZ.getValue();
    }

    @JvmStatic
    public static final boolean LIZIZ(IMUser iMUser, String str) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII == null) {
            return false;
        }
        if (!IMAbReportBtnOptimizeSettings.LIZIZ(conversationLJII) && !IMAbReportBtnOptimizeSettings.LIZ(conversationLJII) && !IMAbReportBtnOptimizeSettings.LIZJ(conversationLJII, iMUser)) {
            return IMAbReportServiceSettings.LIZLLL(iMUser, str);
        }
        return LIZ().LIZLLL();
    }

    @JvmStatic
    public static final boolean LIZJ(Conversation conversation, IMUser iMUser) {
        if (!IMAbReportBtnOptimizeSettings.LIZIZ(conversation) && !IMAbReportBtnOptimizeSettings.LIZ(conversation) && !IMAbReportBtnOptimizeSettings.LIZJ(conversation, iMUser)) {
            C0UUE c0uue = IMAbReportServiceSettings.LIZ;
            if (conversation != null) {
                if (IMAbReportServiceSettings.LIZ(conversation) || IMAbReportServiceSettings.LIZJ(conversation, iMUser) || IMAbReportServiceSettings.LIZIZ(conversation)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return LIZ().LJ();
    }

    @JvmStatic
    public static final boolean LIZLLL(IMUser iMUser, String str) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII == null) {
            return false;
        }
        if (!IMAbReportBtnOptimizeSettings.LIZIZ(conversationLJII) && !IMAbReportBtnOptimizeSettings.LIZ(conversationLJII) && !IMAbReportBtnOptimizeSettings.LIZJ(conversationLJII, iMUser)) {
            return IMAbReportServiceSettings.LIZLLL(iMUser, str);
        }
        return LIZ().LJI();
    }

    @JvmStatic
    public static final boolean LJ(IMUser iMUser, String str) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII == null) {
            return false;
        }
        if (!IMAbReportBtnOptimizeSettings.LIZIZ(conversationLJII) && !IMAbReportBtnOptimizeSettings.LIZ(conversationLJII) && !IMAbReportBtnOptimizeSettings.LIZJ(conversationLJII, iMUser)) {
            return IMAbReportServiceSettings.LIZLLL(iMUser, str);
        }
        return LIZ().LJFF();
    }
}
