package com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.viewmodel;

import X.C1046970dF6;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.model.KolVideoParams;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoListRepository;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.viewmodel.ECKolVideoDoubleListVM;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.viewmodel.LoadState;
import com.ss.android.ugc.aweme.commerce.sdk.feed.kolvideo.ECKolVideoListResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ECKolVideoDoubleListVM extends ViewModel {
    public int e;
    public boolean f;
    public String h;
    public KolVideoParams i;
    public final MutableLiveData<Pair<Boolean, List<Aweme>>> a = new MutableLiveData<>();
    public final Map<String, Integer> b = new LinkedHashMap();
    public final MutableLiveData<LoadState> c = new MutableLiveData<>();
    public final MutableLiveData<Pair<Boolean, Boolean>> d = new MutableLiveData<>();
    public boolean g = true;

    public final void Zk1(final boolean z) {
        String productId;
        KolVideoParams kolVideoParams = this.i;
        if (kolVideoParams != null) {
            productId = kolVideoParams.getProductId();
        } else {
            productId = null;
        }
        if (!this.f) {
            if ((z || this.g) && !TextUtils.isEmpty(productId)) {
                boolean zBooleanValue = true;
                this.f = true;
                if (z) {
                    this.e = 0;
                } else {
                    MutableLiveData<Pair<Boolean, Boolean>> mutableLiveData = this.d;
                    Boolean bool = Boolean.TRUE;
                    Pair<Boolean, Boolean> value = mutableLiveData.getValue();
                    if (value != null) {
                        zBooleanValue = value.getSecond().booleanValue();
                    }
                    mutableLiveData.postValue(new Pair<>(bool, Boolean.valueOf(zBooleanValue)));
                }
                this.c.postValue(LoadState.LOADING);
                KolVideoListRepository kolVideoListRepository = KolVideoListRepository.a;
                C1046970dF6 c1046970dF6 = new C1046970dF6(productId, this.h, this.e);
                kolVideoListRepository.getClass();
                KolVideoListRepository.LJJI(c1046970dF6).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<ECKolVideoListResponse>() { // from class: X.0ctt
                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable e) {
                        boolean zBooleanValue2;
                        Intrinsics.checkNotNullParameter(e, "e");
                        ECKolVideoDoubleListVM eCKolVideoDoubleListVM = this.a;
                        eCKolVideoDoubleListVM.f = false;
                        MutableLiveData<Pair<Boolean, Boolean>> mutableLiveData2 = eCKolVideoDoubleListVM.d;
                        Boolean bool2 = Boolean.FALSE;
                        Pair<Boolean, Boolean> value2 = mutableLiveData2.getValue();
                        if (value2 != null) {
                            zBooleanValue2 = value2.getSecond().booleanValue();
                        } else {
                            zBooleanValue2 = true;
                        }
                        mutableLiveData2.postValue(new Pair<>(bool2, Boolean.valueOf(zBooleanValue2)));
                        this.a.c.postValue(LoadState.FAILED);
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(ECKolVideoListResponse eCKolVideoListResponse) {
                        Pair<Boolean, List<Aweme>> value2;
                        ECKolVideoListResponse t2 = eCKolVideoListResponse;
                        Intrinsics.checkNotNullParameter(t2, "t");
                        List<Aweme> listLIZLLL = t2.LIZLLL();
                        if (t2.getStatusCode() == 0) {
                            if (listLIZLLL != null && (!listLIZLLL.isEmpty())) {
                                ArrayList arrayList = new ArrayList();
                                boolean z2 = z;
                                ECKolVideoDoubleListVM eCKolVideoDoubleListVM = this.a;
                                if (!z2 && (value2 = eCKolVideoDoubleListVM.a.getValue()) != null) {
                                    arrayList.addAll(value2.getSecond());
                                }
                                arrayList.addAll(listLIZLLL);
                                this.a.a.postValue(new Pair<>(Boolean.valueOf(z), arrayList));
                            }
                            this.a.g = t2.LIZ();
                            this.a.d.postValue(new Pair<>(Boolean.FALSE, Boolean.valueOf(t2.LIZ())));
                            this.a.c.postValue(LoadState.LOADED);
                            Map<String, Integer> mapLIZIZ = t2.LIZIZ();
                            if (mapLIZIZ != null) {
                                this.a.b.putAll(mapLIZIZ);
                            }
                            if (listLIZLLL != null) {
                                Iterator<T> it = listLIZLLL.iterator();
                                while (it.hasNext()) {
                                    AwemeService.LJIJI().LLIIIZ((Aweme) it.next());
                                }
                            }
                            this.a.e++;
                        }
                        this.a.f = false;
                    }
                });
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Yk1(kotlin.coroutines.Continuation<? super kotlin.Pair<? extends java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>, java.lang.Boolean>> r12) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.viewmodel.ECKolVideoDoubleListVM.Yk1(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
