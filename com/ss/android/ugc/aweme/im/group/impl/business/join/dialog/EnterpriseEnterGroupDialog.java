package com.ss.android.ugc.aweme.im.group.impl.business.join.dialog;

import X.AbstractC1837100xnV;
import X.C1836950xnG;
import X.C1837130xnY;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;

/* loaded from: classes31.dex */
public final class EnterpriseEnterGroupDialog extends IMEnterGroupDialog {
    public static final C1836950xnG Companion = new Object() { // from class: X.0xnG
    };

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.IMEnterGroupDialog
    public int getDialogType() {
        return 3;
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.IMEnterGroupDialog
    public String getSceneType() {
        return "enterprise_group_panel";
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.IMEnterGroupDialog
    public void setDefaultUIWhenLoading() {
        MutableLiveData<Integer> mutableLiveData;
        AbstractC1837100xnV viewModel = getViewModel();
        if (viewModel != null && (mutableLiveData = viewModel.E) != null) {
            mutableLiveData.setValue(5);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.IMEnterGroupDialog
    public void initViewModel() {
        AbstractC1837100xnV abstractC1837100xnV;
        if (getHost() != null && (abstractC1837100xnV = (AbstractC1837100xnV) ViewModelProviders.of(this).get(C1837130xnY.class)) != null) {
            setViewModel(abstractC1837100xnV);
            AbstractC1837100xnV viewModel = getViewModel();
            if (viewModel != null) {
                viewModel.hl1(getDialogParams(), getActivity());
            }
        }
    }
}
