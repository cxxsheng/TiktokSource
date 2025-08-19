package com.ss.android.ugc.aweme.favorites.ui;

import X.C1920630zyE;
import X.C19270310Kk;
import Y.AConsumerS97S0100000_9;
import com.ss.android.ugc.aweme.utils.BaseViewModel;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS114S0101000_9;
import kotlin.jvm.internal.ALambdaS63S0201000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CollectPrivacyStatusManageViewModel extends BaseViewModel {
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public volatile boolean i;

    public CollectPrivacyStatusManageViewModel() {
        Lazy lazy = CollectPrivacyStatusManageRepository.LIZ;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(224));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 58));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(225));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 59));
    }

    public final void cl1(List list) {
        this.i = true;
        C19270310Kk c19270310Kk = C19270310Kk.LIZIZ;
        String value = c19270310Kk.LJIJJ().LIZIZ(list);
        Lazy lazy = CollectPrivacyStatusManageRepository.LIZ;
        Intrinsics.checkNotNullParameter(value, "value");
        Observable observable = c19270310Kk.LIZJ().LIZJ(value).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).toObservable();
        Intrinsics.checkNotNullExpressionValue(observable, "toObservable(...)");
        Disposable disposableSubscribe = observable.subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS63S0201000_9(list, (List<C1920630zyE>) 1, (int) this, (CollectPrivacyStatusManageViewModel) 2), 19), new AConsumerS97S0100000_9((Function1) new ALambdaS114S0101000_9(this, 1, 5), 19));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        Yk1(disposableSubscribe);
    }
}
