package com.ss.android.ugc.aweme.feed.presenter;

import X.C788760Uq7;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.experiment.InnerFeedBootModuleAddOpt;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedColdBootModuleAddPresenter extends QPresenter {
    public final C788760Uq7 a;
    public QModel b;
    public boolean c;
    public final Function1<QUIModule, Unit> d;
    public final Lazy e;

    public FeedColdBootModuleAddPresenter(C788760Uq7 feedRootModuleContext) {
        Intrinsics.checkNotNullParameter(feedRootModuleContext, "feedRootModuleContext");
        this.a = feedRootModuleContext;
        this.d = new ALambdaS903S0100000_19(this, 461);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 451));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        this.b = qModel;
        if (!this.c) {
            FeedRootModuleConfig feedRootModuleConfig = this.a.LIZIZ;
            if (feedRootModuleConfig.LJJIJLIJ || feedRootModuleConfig.LJJIL || feedRootModuleConfig.LJJIZ) {
                getQContext().getUiManager().getUnBindFinishListeners().add(this.d);
                if (InnerFeedBootModuleAddOpt.LIZJ(this.a.LIZLLL.LIZIZ())) {
                    getQContext().lifecycleOwner().getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0UoB
                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            if (event == Lifecycle.Event.ON_DESTROY) {
                                onDestroy();
                            }
                        }

                        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                        public final void onDestroy() {
                            InnerFeedBootModuleAddOpt.ConfigInfo configInfo = InnerFeedBootModuleAddOpt.LIZ;
                            BaseFeedPageParams baseFeedPageParam = this.a.a.LIZLLL;
                            Intrinsics.checkNotNullParameter(baseFeedPageParam, "baseFeedPageParam");
                            InnerFeedBootModuleAddOpt.LIZJ.remove(baseFeedPageParam);
                            InnerFeedBootModuleAddOpt.LIZLLL.remove(baseFeedPageParam);
                            InnerFeedBootModuleAddOpt.LJ.remove(baseFeedPageParam);
                        }
                    });
                }
            }
            this.c = true;
        }
    }
}
