package com.ss.android.ugc.aweme.challenge.ui.select.recommend;

import X.C1332070kew;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public final class ChallengeRecommendPresenter extends BaseListPresenter<C1332070kew> {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(90));
    public Disposable b;
    public boolean c;

    @Override // X.C2244551CmQ
    public final void unBindModel() {
        super.unBindModel();
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
    }
}
