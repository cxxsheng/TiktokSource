package com.ss.android.ugc.aweme.userservice.component;

import X.C08CP;
import X.C1655810t56;
import X.C556160Lkp;
import X.C818150VwQ;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class UserServicePresenter extends C818150VwQ {
    public FeedItemFragmentVM a;
    public C1655810t56 b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1046));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1047));

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LIZIZ((Observer) this.c.getValue());
        iUserService.LJIILLIIL((Observer) this.d.getValue());
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        this.b = (C1655810t56) getQContext().vmOfFragment(C1655810t56.class, fragment);
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        Fragment fragment;
        if (ViewLeakFixV3.LIZ()) {
            fragment = this.videoItemParams.feedItemFragment;
        } else {
            fragment = this.videoItemParams.fragment;
        }
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJJ(C08CP.LIZ(new ALambdaS897S0100000_13(fragment, 657)), (Observer) this.c.getValue());
        iUserService.LJFF(C08CP.LIZ(new ALambdaS897S0100000_13(fragment, 658)), (Observer) this.d.getValue());
    }
}
