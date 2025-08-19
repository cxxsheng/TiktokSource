package com.ss.android.ugc.aweme.shortvideo.payment.presenter;

import X.C0TGR;
import X.C1373670lk2;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class QualificationVerificationBottomPresenter extends QFragmentPresenter {
    public C0TGR a;
    public final Lazy b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QualificationVerificationBottomPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(fragment, 576));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        C0TGR c0tgr;
        if ((qModel instanceof C0TGR) && (c0tgr = (C0TGR) qModel) != null) {
            this.a = c0tgr;
            View viewViewNullable = getQuery().find(R.id.s6t).viewNullable();
            if (viewViewNullable != null) {
                C1373670lk2.LIZLLL(viewViewNullable, new ALambdaS860S0100000_29(this, 694));
            }
        }
    }
}
