package com.ss.android.ugc.aweme.watchlater.quick.presenter;

import X.C1499105n8;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterRecommendVM;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;

/* loaded from: classes6.dex */
public abstract class AbstractWatchLaterPresenter extends QPresenter {
    public final Lazy a = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 732));
    public final Lazy b = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 731));
    public final Lazy c = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 730));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 733));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 734));
    public final Lazy f = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 735));

    public abstract void T(FragmentActivity fragmentActivity);

    public final C1499105n8 U() {
        return (C1499105n8) this.b.getValue();
    }

    public final C2Feed V() {
        return (C2Feed) this.a.getValue();
    }

    public final WatchLaterDataFlow W() {
        return (WatchLaterDataFlow) this.e.getValue();
    }

    public final WatchLaterRecommendVM X() {
        return (WatchLaterRecommendVM) this.f.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        FragmentActivity fragmentActivity = (FragmentActivity) getQContext().activityNullable();
        if (fragmentActivity != null) {
            T(fragmentActivity);
        }
    }
}
