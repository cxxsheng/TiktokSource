package com.ss.android.ugc.aweme.share.popview;

import X.AbstractC19824012aZ;
import X.C112J;
import X.C1301950jsM;
import X.C16EX;
import android.app.Dialog;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.following.fans.notice.FansToolsPublishedDialog;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FansToolsDialogTask extends AbstractC19824012aZ<Dialog> {
    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ALambdaS922S0100000_38 aLambdaS922S0100000_38 = new ALambdaS922S0100000_38(this, 856);
        Lazy lazy = PublishSuccessPopViewUtils.LIZ;
        PublishSuccessPopViewUtils.LJFF().requestFansToolUserFlowInfo(aLambdaS922S0100000_38);
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        Aweme awemeLIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        AbsActivity absActivityLIZIZ = PublishSuccessPopViewUtils.LIZIZ(context);
        if (absActivityLIZIZ != null && (awemeLIZJ = PublishSuccessPopViewUtils.LIZJ(PublishSuccessPopViewUtils.LIZLLL())) != null) {
            FansToolsPublishedDialog fansToolsPublishedDialogLJIILIIL = C1301950jsM.LIZ.LJIILIIL(absActivityLIZIZ, awemeLIZJ);
            if (fansToolsPublishedDialogLJIILIIL != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(fansToolsPublishedDialogLJIILIIL);
            }
            return fansToolsPublishedDialogLJIILIIL;
        }
        return null;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Aweme awemeLIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        C16EX c16exLIZLLL = PublishSuccessPopViewUtils.LIZLLL();
        if (c16exLIZLLL == null || (awemeLIZJ = PublishSuccessPopViewUtils.LIZJ(c16exLIZLLL)) == null) {
            return false;
        }
        return PublishSuccessPopViewUtils.LJIIJ(context, PublishSuccessPopViewUtils.LJFF().shouldShowFansToolsDialog(c16exLIZLLL, awemeLIZJ), false);
    }
}
