package com.ss.android.ugc.aweme.im.group.impl.business.join.dialog;

import X.AbstractC1837100xnV;
import X.C1834790xjm;
import X.C1837050xnQ;
import X.C1837080xnT;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;

/* loaded from: classes31.dex */
public final class OpenPlatformEnterGroupDialog extends ConfirmEnterGroupDialog {
    public static final C1834790xjm Companion = new Object() { // from class: X.0xjm
    };
    public boolean finishWithOuterActivity;

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.ConfirmEnterGroupDialog, com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.IMEnterGroupDialog
    public int getDialogType() {
        return 7;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        FragmentActivity activity;
        super.dismiss();
        if (this.finishWithOuterActivity && !getJoinGroupSuccess() && (activity = getActivity()) != null) {
            activity.finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.IMEnterGroupDialog, androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        FragmentActivity activity;
        super.dismissAllowingStateLoss();
        if (this.finishWithOuterActivity && !getJoinGroupSuccess() && (activity = getActivity()) != null) {
            activity.finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.ConfirmEnterGroupDialog, com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.IMEnterGroupDialog
    public void initViewModel() {
        AbstractC1837100xnV abstractC1837100xnV;
        boolean z;
        if (getHost() != null && (abstractC1837100xnV = (AbstractC1837100xnV) ViewModelProviders.of(this).get(C1837080xnT.class)) != null) {
            setViewModel(abstractC1837100xnV);
            AbstractC1837100xnV viewModel = getViewModel();
            if (viewModel != null) {
                viewModel.hl1(getDialogParams(), getActivity());
            }
            C1837050xnQ dialogParams = getDialogParams();
            if (dialogParams != null) {
                z = dialogParams.LJJ;
            } else {
                z = false;
            }
            this.finishWithOuterActivity = z;
        }
    }
}
