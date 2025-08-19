package com.bytedance.android.shopping.feed;

import X.C0DSO;
import X.C343690DSq;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.shopping.feed.SearchDataCenter;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SearchDataCenter {
    public boolean LIZIZ;
    public final MutableLiveData<C343690DSq> LIZ = new MutableLiveData<>();
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(369));

    public final void LIZ(String str) {
        Observable<C0DSO> observableObserveOn;
        if (str == null || this.LIZIZ) {
            return;
        }
        Observable<C0DSO> observableSubscribeOn = ((SearchWordApi) this.LIZJ.getValue()).getSuggestWord("90206", "search_product_detail", str).subscribeOn(Schedulers.io());
        if (observableSubscribeOn != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new Observer<C0DSO>() { // from class: X.0DSM
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // io.reactivex.Observer
                public final void onNext(C0DSO c0dso) {
                    C0DSP c0dsp;
                    List<C0DSN> listLIZ;
                    C0DSN c0dsn;
                    String strLIZ;
                    C0DSO t2 = c0dso;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    List<C0DSP> listLIZ2 = t2.LIZ();
                    if (listLIZ2 != null && (c0dsp = (C0DSP) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ2)) != null && (listLIZ = c0dsp.LIZ()) != null && (c0dsn = (C0DSN) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null) {
                        SearchDataCenter searchDataCenter = this.a;
                        String strLIZJ = c0dsn.LIZJ();
                        String strLIZ2 = c0dsn.LIZ();
                        if (strLIZJ != null && strLIZ2 != null) {
                            MutableLiveData<C343690DSq> mutableLiveData = searchDataCenter.LIZ;
                            String strLIZIZ = t2.LIZIZ();
                            C0DSQ c0dsqLIZIZ = c0dsn.LIZIZ();
                            if (c0dsqLIZIZ != null) {
                                strLIZ = c0dsqLIZIZ.LIZ();
                            } else {
                                strLIZ = null;
                            }
                            mutableLiveData.setValue(new C343690DSq(strLIZJ, strLIZ2, strLIZIZ, strLIZ));
                        }
                    }
                }
            });
        }
        this.LIZIZ = true;
    }
}
