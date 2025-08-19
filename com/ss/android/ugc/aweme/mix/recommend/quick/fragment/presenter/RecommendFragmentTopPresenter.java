package com.ss.android.ugc.aweme.mix.recommend.quick.fragment.presenter;

import X.C094Z;
import X.C846803Cl;
import X.C931403dl;
import Y.ACListenerS50S0100000_13;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS885S0100000_1;

/* loaded from: classes12.dex */
public final class RecommendFragmentTopPresenter extends QPresenter {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 347));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 628));

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        MutableLiveData<Pair<Boolean, String>> mutableLiveData;
        getQuery().find(R.id.phz).gone();
        getQuery().find(R.id.via).visible();
        getQuery().find(R.id.back_btn).gone();
        getQuery().find(R.id.vh9).clickListener(new ACListenerS50S0100000_13(this, 224));
        C094Z.LIZLLL((TextView) getQuery().find(R.id.via).viewNullable(), 14.0f, 1.15f, 1.3f);
        C094Z.LIZIZ(getQuery().find(R.id.vh9).viewNullable(), 48, 48, 1.15f, 1.3f);
        C846803Cl c846803Cl = (C846803Cl) this.a.getValue();
        if (c846803Cl != null && (mutableLiveData = c846803Cl.b) != null) {
            mutableLiveData.observe(QPresenterKt.getActivity(this), new C931403dl(new ALambdaS885S0100000_1(this, 224)));
        }
    }
}
