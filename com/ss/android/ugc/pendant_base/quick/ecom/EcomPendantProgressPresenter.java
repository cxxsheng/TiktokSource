package com.ss.android.ugc.pendant_base.quick.ecom;

import X.C03MJ;
import X.C811390VlW;
import X.C920303by;
import X.C920403bz;
import X.C920703c2;
import X.C993903nq;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.ALambdaS885S0100000_1;

/* loaded from: classes12.dex */
public final class EcomPendantProgressPresenter extends QPresenter {
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C993903nq c993903nqLIZ;
        C811390VlW c811390VlWLIZ;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Float> mutableLiveData2;
        FragmentActivity fragmentActivityLIZ = C920703c2.LIZ(getQContext());
        if (fragmentActivityLIZ == null) {
            return;
        }
        FragmentActivity fragmentActivityLIZ2 = C920703c2.LIZ(getQContext());
        if (fragmentActivityLIZ2 != null) {
            c993903nqLIZ = C920303by.LIZIZ(fragmentActivityLIZ2);
        } else {
            c993903nqLIZ = C920303by.LIZ();
        }
        if (c993903nqLIZ != null && (mutableLiveData2 = c993903nqLIZ.c) != null) {
            mutableLiveData2.observe(fragmentActivityLIZ, new C03MJ(new ALambdaS885S0100000_1(this, 340)));
        }
        FragmentActivity fragmentActivityLIZ3 = C920703c2.LIZ(getQContext());
        if (fragmentActivityLIZ3 != null) {
            c811390VlWLIZ = (C811390VlW) ViewModelProviders.of(fragmentActivityLIZ3).get(C811390VlW.class);
        } else {
            c811390VlWLIZ = C920403bz.LIZ();
        }
        if (c811390VlWLIZ != null && (mutableLiveData = c811390VlWLIZ.c) != null) {
            mutableLiveData.observe(fragmentActivityLIZ, new C03MJ(new ALambdaS885S0100000_1(this, 341)));
        }
    }
}
