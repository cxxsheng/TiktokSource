package com.ss.android.ugc.aweme.c2feed.component;

import X.C098S;
import X.C1227850hwq;
import X.C1328480kZ9;
import X.C1659870tBe;
import X.C1I11;
import X.InterfaceC1297170jke;
import X.InterfaceC1659530tB6;
import X.InterfaceC1659860tBd;
import X.InterfaceC1669210tQi;
import X.InterfaceC1670850tTM;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedC2RecommendEntryDragActiveComponent extends AbsFeedComponent implements ActivityStack.OnAppBackGroundListener {
    public Observer<C1I11> j;
    public final Lazy k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedC2RecommendEntryDragActiveComponent";
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        Boolean value;
        IFeedViewHolder currentViewHolderP;
        FeedItemFragmentVM feedVM;
        QLiveData<Boolean> qLiveData;
        FeedItemFragmentVM feedVM2;
        QLiveData<Boolean> qLiveData2;
        IFeedViewHolder currentViewHolderP2 = this.a.getCurrentViewHolderP();
        if (currentViewHolderP2 != null && (feedVM2 = currentViewHolderP2.getFeedVM()) != null && (qLiveData2 = feedVM2.u4) != null) {
            value = qLiveData2.getValue();
        } else {
            value = null;
        }
        if (C098S.LIZIZ(value) && (currentViewHolderP = this.a.getCurrentViewHolderP()) != null && (feedVM = currentViewHolderP.getFeedVM()) != null && (qLiveData = feedVM.w4) != null) {
            qLiveData.postValue(Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        Fragment fragment = getFragment();
        if (fragment != null) {
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(fragment);
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC1659860tBd.class, (C1659870tBe) this.k.getValue());
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC1670850tTM.class, (C1659870tBe) this.k.getValue());
        }
        ActivityStack.removeAppBackGroundListener(this);
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<C1I11> observer = this.j;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJJ(observer);
        this.j = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedC2RecommendEntryDragActiveComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(feedContext, 156));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Observer<C1I11> observerLJ;
        Fragment fragment = getFragment();
        if (fragment != null) {
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(fragment);
            interfaceC1669210tQiLIZ.LIZIZ(InterfaceC1659860tBd.class, (C1659870tBe) this.k.getValue());
            interfaceC1669210tQiLIZ.LIZIZ(InterfaceC1670850tTM.class, (C1659870tBe) this.k.getValue());
        }
        ActivityStack.addAppBackGroundListener(this);
        FragmentActivity nullableActivity = getNullableActivity();
        if (nullableActivity != null) {
            C1227850hwq c1227850hwq = new C1227850hwq(nullableActivity);
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke() { // from class: X.0tTj
                @Override // X.InterfaceC1297170jke
                public final void onChange(C1I11 windowSizeUpdate) {
                    Boolean value;
                    IFeedViewHolder currentViewHolderP;
                    FeedItemFragmentVM feedVM;
                    QLiveData<Boolean> qLiveData;
                    FeedItemFragmentVM feedVM2;
                    QLiveData<Boolean> qLiveData2;
                    Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                    IFeedViewHolder currentViewHolderP2 = this.LIZ.a.getCurrentViewHolderP();
                    if (currentViewHolderP2 != null && (feedVM2 = currentViewHolderP2.getFeedVM()) != null && (qLiveData2 = feedVM2.u4) != null) {
                        value = qLiveData2.getValue();
                    } else {
                        value = null;
                    }
                    if (C098S.LIZIZ(value) && (currentViewHolderP = this.LIZ.a.getCurrentViewHolderP()) != null && (feedVM = currentViewHolderP.getFeedVM()) != null && (qLiveData = feedVM.w4) != null) {
                        qLiveData.postValue(Boolean.TRUE);
                    }
                }
            };
            duxWindowAdaptManager.getClass();
            observerLJ = DuxWindowAdaptManager.LJ(c1227850hwq, false, interfaceC1297170jke);
        } else {
            observerLJ = null;
        }
        this.j = observerLJ;
    }
}
