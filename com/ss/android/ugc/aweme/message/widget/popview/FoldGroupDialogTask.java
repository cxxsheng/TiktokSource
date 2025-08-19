package com.ss.android.ugc.aweme.message.widget.popview;

import X.AbstractC19824212ab;
import X.C0FQE;
import X.C112J;
import X.C1750190vXK;
import X.C1750380vXd;
import X.C1754050vdY;
import X.C226500nM;
import Y.AConsumerS129S0100000_42;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImFoldedBoxExp;
import com.ss.android.ugc.aweme.im.sdk.module.session.view.ColdLaunchGuideDialog;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class FoldGroupDialogTask extends AbstractC19824212ab<DialogFragment> {
    public ColdLaunchGuideDialog e;

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentManager supportFragmentManager = null;
        if (this.e == null || context.LIZJ() == null) {
            return null;
        }
        ColdLaunchGuideDialog coldLaunchGuideDialog = this.e;
        if (coldLaunchGuideDialog != null) {
            FragmentActivity fragmentActivityLIZJ = context.LIZJ();
            if (fragmentActivityLIZJ != null) {
                supportFragmentManager = fragmentActivityLIZJ.getSupportFragmentManager();
            }
            Intrinsics.checkNotNull(supportFragmentManager);
            coldLaunchGuideDialog.show(supportFragmentManager, "FoldNoticeGuideDialog");
        }
        return this.e;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!ABImFoldedBoxExp.needColdLaunchDialog()) {
            return false;
        }
        if (C1754050vdY.LJ().LIZ.getBoolean("key_can_get_recom_fold_group", false)) {
            IMKevaConfig.Companion.getClass();
            if (C226500nM.LIZ <= C1750190vXK.LIZ().getColdLaunchFetchVersion(C0FQE.LIZ())) {
                return false;
            }
        }
        return true;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1750380vXd.LIZ.getRecomFoldGroups(String.valueOf(ABImFoldedBoxExp.INSTANCE.getValue())).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(this, 309), 74), new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(this, 310), 74));
    }
}
