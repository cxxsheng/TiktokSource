package com.ss.android.ugc.aweme.mix.flow;

import X.AbstractC554310Lhq;
import X.C1699630uDm;
import X.C1699740uDx;
import X.C439601gd;
import X.C554320Lhr;
import X.C554370Lhw;
import Y.AConsumerS120S0100000_33;
import Y.AFunctionS465S0100000_33;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.mix.api.RecCompilationV2Api;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class RecommendCompilationFlowV2 extends AbstractC554310Lhq<RecCompilationFlowSet> {
    public final C1699630uDm u;
    public final String v;
    public final C1699740uDx w;
    public long x;
    public final CompositeDisposable y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ll1(HashMap<String, Object> map) {
    }

    @Override // X.AbstractC554310Lhq, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.y.dispose();
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final C554370Lhw ql1() {
        return new RecCompilationFlowSet(this.u.LIZ);
    }

    public final Observable<C439601gd> Fl1() {
        String str;
        User user;
        RecCompilationV2Api recCompilationV2Api = (RecCompilationV2Api) this.z.getValue();
        MixStruct mixStructLIZ = this.u.LIZ();
        String uid = null;
        if (mixStructLIZ != null && (user = mixStructLIZ.author) != null) {
            uid = user.getUid();
        }
        String str2 = "";
        if (uid == null) {
            uid = "";
        }
        long j = this.x;
        C1699740uDx c1699740uDx = this.w;
        int i = c1699740uDx.LIZ;
        int i2 = c1699740uDx.LIZIZ;
        MixStruct mixStructLIZ2 = this.u.LIZ();
        if (mixStructLIZ2 == null || (str = mixStructLIZ2.mixId) == null) {
            str = "";
        }
        String str3 = this.v;
        if (str3 != null) {
            str2 = str3;
        }
        Observable<C439601gd> observableObserveOn = recCompilationV2Api.getRecommendCompilation(uid, j, i, i2, str, str2, this.w.LIZJ).subscribeOn(Schedulers.io()).flatMap(new AFunctionS465S0100000_33(new ALambdaS917S0100000_33(this, 394), 12)).doOnError(new AConsumerS120S0100000_33((Function1) AFLambdaS383S0000000_25.get$arr$(449), 59)).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void kl1(HashMap<String, Object> map) {
        Disposable disposableSubscribe = Fl1().subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 390), 59), new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 391), 59), new Action() { // from class: X.0uEQ
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        });
        if (disposableSubscribe != null) {
            this.y.add(disposableSubscribe);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ml1(HashMap<String, Object> map) {
        Disposable disposableSubscribe = Fl1().subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 392), 59), new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 393), 59), new Action() { // from class: X.0uER
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        });
        if (disposableSubscribe != null) {
            this.y.add(disposableSubscribe);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendCompilationFlowV2(C1699630uDm shareState, String str, C1699740uDx flowConfig) {
        super(new C554320Lhr(false, false, false, false, 27));
        Intrinsics.checkNotNullParameter(shareState, "shareState");
        Intrinsics.checkNotNullParameter(flowConfig, "flowConfig");
        this.u = shareState;
        this.v = str;
        this.w = flowConfig;
        this.y = new CompositeDisposable();
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(339));
    }
}
