package com.ss.android.ugc.aweme.rewarded_ad.draw.v1.presenter;

import X.C870403Ln;
import X.C920103bw;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DrawPendantTextPresenter extends QPresenter {
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        FragmentActivity activity = getQContext().activity();
        Intrinsics.checkNotNullParameter(activity, "activity");
        ((C920103bw) ViewModelProviders.of(activity).get(C920103bw.class)).a.observe(getQContext().activity(), new C870403Ln(new ALambdaS885S0100000_1(this, 255)));
        FragmentActivity activity2 = getQContext().activity();
        Intrinsics.checkNotNullParameter(activity2, "activity");
        ((C920103bw) ViewModelProviders.of(activity2).get(C920103bw.class)).b.observe(getQContext().activity(), new C870403Ln(new ALambdaS885S0100000_1(this, 256)));
    }
}
