package com.ss.android.ugc.aweme.pinch.component;

import X.C1328480kZ9;
import X.C1656930t6u;
import X.C1658750t9q;
import X.C1658760t9r;
import X.C1658770t9s;
import X.C1658800t9v;
import X.C1659760tBT;
import X.C1690660tzJ;
import X.InterfaceC1658780t9t;
import X.InterfaceC1658790t9u;
import X.InterfaceC1659530tB6;
import X.InterfaceC1659860tBd;
import X.InterfaceC1669210tQi;
import X.InterfaceC1670850tTM;
import X.InterfaceC20106713f4;
import X.InterfaceC861103Hy;
import Y.AConsumerS120S0100000_33;
import Y.AOSubscribeS774S0100000_29;
import Y.AObjectS144S0100000_4;
import Y.AObjectS170S0100000_33;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeExecutor;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PinchControlComponent extends AbsFeedComponent {
    public IPinchViewModel j;
    public C1659760tBT k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public String f11560m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PinchControlComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void handleSingleClick() {
        IPinchViewModel iPinchViewModel = this.j;
        if (iPinchViewModel != null) {
            iPinchViewModel.yZ("");
        }
    }

    public final void LJL() {
        IPinchViewModel iPinchViewModel = this.j;
        if (iPinchViewModel != null) {
            iPinchViewModel.V30(getFragment(), new AObjectS170S0100000_33(this, 329));
        }
        CleanModeExecutor.INSTANCE.observeHolderClean(LJJLIIJ(), getEventType(), new AObjectS170S0100000_33(this, 330));
        IPinchViewModel iPinchViewModel2 = this.j;
        if (iPinchViewModel2 != null) {
            iPinchViewModel2.NB(new AObjectS144S0100000_4(this, 254));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        this.a.feedMobContext().LJIILIIL((C1658800t9v) this.r.getValue());
        Fragment fragment = getFragment();
        if (fragment != null) {
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(fragment);
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC1658780t9t.class, (C1658770t9s) this.o.getValue());
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC1659860tBd.class, (C1658760t9r) this.p.getValue());
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC1670850tTM.class, (C1658760t9r) this.p.getValue());
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC1658790t9u.class, (C1658750t9q) this.q.getValue());
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC20106713f4.class, (C1656930t6u) this.l.getValue());
        }
        super.onDestroyView();
    }

    public final <T extends InterfaceC861103Hy> T LJJZ(Class<T> cls) {
        Fragment fragment = getFragment();
        if (fragment != null) {
            return (T) C1328480kZ9.LIZ(fragment).getAbility(cls);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        IPinchViewModel pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(LJJLIIJ(), getEventType());
        if (pinchViewModel != null) {
            pinchViewModel.TM((Observer) this.n.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        IPinchViewModel pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(LJJLIIJ(), getEventType());
        if (pinchViewModel != null) {
            pinchViewModel.TI0(getFragment(), (Observer) this.n.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        VideoItemParams videoItemParams;
        String eventType;
        super.onPageSelected(i);
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null && (videoItemParams = currentViewHolder.getVideoItemParams()) != null && (eventType = videoItemParams.getEventType()) != null && !Intrinsics.areEqual(eventType, this.f11560m)) {
            this.f11560m = eventType;
            this.j = FeedPinchService.INSTANCE.getPinchViewModel(LJJLIIJ(), this.f11560m);
            LJL();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinchControlComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 870));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 869));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 868));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 865));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 867));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 866));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        this.f11560m = getEventType();
        Observable.create(new AOSubscribeS774S0100000_29(this, 6)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 530), 69), new AConsumerS120S0100000_33((Function1) AFLambdaS383S0000000_25.get$arr$(465), 69));
    }
}
