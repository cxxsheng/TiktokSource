package com.ss.android.ugc.aweme.cmtmanager.qpresenter;

import X.AbstractC1049180dIf;
import X.C1046170dDo;
import X.C862603In;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CmtRootPresenter extends AbstractC1049180dIf {
    @Override // X.AbstractC1049180dIf
    public final void LJJIJIIJIL(CmtModel model, View view) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(view, "view");
        getQuery().LJIIJ(R.id._00j_res_0x7f0aafa7).LJJIJLIJ(8);
    }

    @Override // X.AbstractC1049180dIf
    public final void LJJIJ(LifecycleOwner lifecycleOwner, CmtModel modelSnapshot) {
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(modelSnapshot, "modelSnapshot");
        C1046170dDo c1046170dDo = modelSnapshot.a;
        if (c1046170dDo != null && (mutableLiveData = c1046170dDo.LIZJ) != null) {
            mutableLiveData.observe(lifecycleOwner, new C862603In(new ALambdaS903S0100000_19(this, 431)));
        }
    }
}
