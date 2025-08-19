package com.ss.android.ugc.pendant_base.quick.ecom;

import X.C866003Jv;
import X.C920503c0;
import X.C920603c1;
import X.C920703c2;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.ALambdaS885S0100000_1;

/* loaded from: classes12.dex */
public final class EcomPendantBottomTextPresenter extends QPresenter {
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C920603c1 c920603c1LIZ;
        MutableLiveData<String> mutableLiveData;
        FragmentActivity fragmentActivityLIZ = C920703c2.LIZ(getQContext());
        if (fragmentActivityLIZ == null) {
            return;
        }
        FragmentActivity fragmentActivityLIZ2 = C920703c2.LIZ(getQContext());
        if (fragmentActivityLIZ2 != null) {
            c920603c1LIZ = (C920603c1) ViewModelProviders.of(fragmentActivityLIZ2).get(C920603c1.class);
        } else {
            c920603c1LIZ = C920503c0.LIZ();
        }
        if (c920603c1LIZ != null && (mutableLiveData = c920603c1LIZ.a) != null) {
            mutableLiveData.observe(fragmentActivityLIZ, new C866003Jv(new ALambdaS885S0100000_1(this, 339)));
        }
    }
}
