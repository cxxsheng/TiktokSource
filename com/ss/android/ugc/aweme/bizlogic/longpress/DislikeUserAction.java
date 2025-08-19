package com.ss.android.ugc.aweme.bizlogic.longpress;

import X.AnonymousClass1164;
import X.C10W6;
import X.C19423010s5;
import X.C19423110s6;
import android.app.Activity;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.recommend.reduce.ReduceRecommendDialog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class DislikeUserAction extends OptionAction {
    public final ActionsManager h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DislikeUserAction(ActionsManager actionsManager) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        this.h = actionsManager;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZ(View v) throws Throwable {
        Intrinsics.checkNotNullParameter(v, "v");
        ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38(this, 113);
        ActionsManager actionsManager = this.h;
        if (actionsManager.b != null && (Intrinsics.areEqual(actionsManager.c, "homepage_familiar") || Intrinsics.areEqual(this.h.c, "homepage_hot"))) {
            Aweme aweme = this.b;
            Intrinsics.checkNotNull(aweme);
            if (aweme.isFamiliar() && !C10W6.LJIIL(this.b)) {
                int i = C19423010s5.LIZLLL;
                C19423110s6.LIZ().LIZIZ();
                C19423110s6.LIZ().LJFF();
                if (!AnonymousClass1164.LIZIZ.LJIIJJI().LJIIIIZZ().isRecUserNewSetting()) {
                    C19423010s5 c19423010s5LIZ = C19423110s6.LIZ();
                    Intrinsics.areEqual(this.h.c, "homepage_hot");
                    if (c19423010s5LIZ.LIZ() && (ActivityStack.getTopActivity() instanceof IMainActivity)) {
                        Activity topActivity = ActivityStack.getTopActivity();
                        Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
                        ReduceRecommendDialog reduceRecommendDialog = new ReduceRecommendDialog(topActivity, Intrinsics.areEqual(this.h.c, "homepage_hot"), 0);
                        reduceRecommendDialog.setCallBack(aLambdaS869S0100000_38);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(reduceRecommendDialog);
                        return;
                    }
                }
            }
        }
        DmtToast.makeNeutralToast(v.getContext(), R.string.__res_0x7f11b464).show();
        aLambdaS869S0100000_38.invoke();
    }
}
