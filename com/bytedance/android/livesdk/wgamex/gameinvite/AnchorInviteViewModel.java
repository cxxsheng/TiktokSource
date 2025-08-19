package com.bytedance.android.livesdk.wgamex.gameinvite;

import X.AbstractC21237917x8;
import X.C12M5;
import X.C1637570sbg;
import X.C1989907k6;
import X.C21237617x5;
import X.C21238017x9;
import X.C21238117xA;
import X.C2479009gn;
import X.C2518909nE;
import X.C941030aUE;
import X.C945080aal;
import Y.AConsumerS130S0100000_43;
import Y.AConsumerS93S0100000_5;
import Y.AFunctionS474S0100000_42;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.ALambdaS66S0100100_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AnchorInviteViewModel extends ViewModel {
    public static final /* synthetic */ int i = 0;
    public long a;
    public long b;
    public long c;
    public C21238017x9 d;
    public AbstractC21237917x8 e;
    public final BehaviorSubject<AbstractC21237917x8> f;
    public Disposable g;
    public final Lazy h;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        ((CompositeDisposable) this.h.getValue()).clear();
    }

    public final void Yk1() {
        Observable<C12M5<GameStatusResponse>> observableStatus = ((GameInviteRetrofitApi) LiveClient.get().getService(GameInviteRetrofitApi.class)).status(this.b, 0L, 0L);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableStatus.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5(this, 52), RxUtil.LIZIZ);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        ((CompositeDisposable) this.h.getValue()).add(disposableSubscribe);
    }

    public AnchorInviteViewModel() {
        C21238117xA c21238117xA = new C21238117xA();
        this.e = c21238117xA;
        BehaviorSubject<AbstractC21237917x8> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(c21238117xA);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.f = behaviorSubjectCreateDefault;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS341S0000000_43.get$arr$(85));
        this.h = lazy;
        Disposable disposableSubscribe = RxUtilKt.LIZLLL(behaviorSubjectCreateDefault).observeOn(Schedulers.io()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 400), 221));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        ((CompositeDisposable) lazy.getValue()).add(disposableSubscribe);
    }

    public final Observable<C1989907k6> Zk1(long j) {
        Observable<C941030aUE<GameInviteResponse>> observableInvite = ((GameInviteRetrofitApi) LiveClient.get().getService(GameInviteRetrofitApi.class)).invite(this.b, 2, j, this.a);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Observable<C1989907k6> map = observableInvite.compose(new C945080aal()).map(new AFunctionS474S0100000_42(new ALambdaS66S0100100_43(j, this, 1), 4));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public final AbstractC21237917x8 al1(C2518909nE c2518909nE, C2479009gn c2479009gn) {
        AbstractC21237917x8 abstractC21237917x8LIZ = C21237617x5.LIZ(c2518909nE, c2479009gn);
        this.e = abstractC21237917x8LIZ;
        this.f.onNext(abstractC21237917x8LIZ);
        return this.e;
    }
}
