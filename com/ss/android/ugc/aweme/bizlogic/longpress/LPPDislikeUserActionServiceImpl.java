package com.ss.android.ugc.aweme.bizlogic.longpress;

import X.AnonymousClass1164;
import X.C10W6;
import X.C19421610rr;
import X.C19423010s5;
import X.C19423110s6;
import X.InterfaceC1093480eS7;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.ILPPBizActionService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.recommend.reduce.ReduceRecommendDialog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LPPDislikeUserActionServiceImpl implements ILPPBizActionService {
    public static volatile LPPDislikeUserActionServiceImpl LIZ;

    public static LPPDislikeUserActionServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (LPPDislikeUserActionServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LPPDislikeUserActionServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.ILPPBizActionService
    public final void LIZ(InterfaceC1093480eS7 provider) throws Throwable {
        Intrinsics.checkNotNullParameter(provider, "provider");
        C19421610rr c19421610rr = new C19421610rr(provider.LIZIZ(), provider.LIZ(), provider.LIZLLL());
        ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38(c19421610rr, 114);
        if (c19421610rr.LIZIZ != null && (Intrinsics.areEqual(c19421610rr.LIZJ, "homepage_familiar") || Intrinsics.areEqual(c19421610rr.LIZJ, "homepage_hot"))) {
            Aweme aweme = c19421610rr.LIZIZ;
            Intrinsics.checkNotNull(aweme);
            if (aweme.isFamiliar() && !C10W6.LJIIL(c19421610rr.LIZIZ)) {
                int i = C19423010s5.LIZLLL;
                C19423110s6.LIZ().LIZIZ();
                C19423110s6.LIZ().LJFF();
                if (!AnonymousClass1164.LIZIZ.LJIIJJI().LJIIIIZZ().isRecUserNewSetting()) {
                    C19423010s5 c19423010s5LIZ = C19423110s6.LIZ();
                    Intrinsics.areEqual(c19421610rr.LIZJ, "homepage_hot");
                    if (c19423010s5LIZ.LIZ() && (ActivityStack.getTopActivity() instanceof IMainActivity)) {
                        Activity topActivity = ActivityStack.getTopActivity();
                        Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
                        ReduceRecommendDialog reduceRecommendDialog = new ReduceRecommendDialog(topActivity, Intrinsics.areEqual(c19421610rr.LIZJ, "homepage_hot"), 0);
                        reduceRecommendDialog.setCallBack(aLambdaS869S0100000_38);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(reduceRecommendDialog);
                        return;
                    }
                }
            }
        }
        DmtToast.makeNeutralToast(c19421610rr.LIZ, R.string.__res_0x7f11b464).show();
        aLambdaS869S0100000_38.invoke();
    }
}
