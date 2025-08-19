package com.bytedance.livesdk.profile.viewmodel;

import X.AbstractC930990aE2;
import X.C0UUH;
import X.C779610UbM;
import X.C926250a6O;
import X.C930680aDX;
import X.C930750aDe;
import X.C930970aE0;
import X.C931050aE8;
import X.C931150aEI;
import X.InterfaceC931010aE4;
import Y.AConsumerS109S0100000_22;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem;
import com.bytedance.livesdk.profile.api.VSProfileProgramApi;
import com.bytedance.livesdk.profile.model.VSProfileHeadInfoData;
import com.bytedance.livesdk.profile.model.VSProgramAlbumResponse;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS12S0101100_22;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS49S0100100_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class VSProgramViewModel extends ViewModel {
    public static final /* synthetic */ int D = 0;
    public final CompositeDisposable A;
    public boolean B;
    public C930680aDX C;
    public final LifecycleOwner a;
    public MutableLiveData<C930970aE0> b;
    public MutableLiveData<C779610UbM> c;
    public MutableLiveData<C0UUH> d;
    public final MutableLiveData<String> e;
    public final MutableLiveData<Boolean> f;
    public InterfaceC931010aE4 g;
    public C931050aE8 h;
    public VSProfileHeadInfoData i;
    public boolean j;
    public final MutableLiveData<Boolean> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f7915m;
    public String n;
    public String o;
    public String p;
    public long q;
    public String r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7916t;
    public AbstractC930990aE2 u;
    public long v;
    public boolean w;
    public boolean x;
    public int y;
    public long z;

    public final boolean al1() {
        Boolean value = this.f.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.f.removeObservers(this.a);
        this.b.removeObservers(this.a);
        this.d.removeObservers(this.a);
        this.l = false;
    }

    public final void loadMore() {
        if (!this.x && this.w && this.n != null) {
            this.x = true;
            Disposable disposableSubscribe = Yk1().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 292), 123), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 293), 123));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.A.add(disposableSubscribe);
        }
    }

    public final Observable<VSProgramAlbumResponse> Yk1() {
        int i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = 0;
        if (!(this.u instanceof C931150aEI) && this.v != 0) {
            i = 50;
        } else {
            i = 18;
        }
        VSProfileProgramApi.LIZ.getClass();
        VSProfileProgramApi vSProfileProgramApi = C926250a6O.LIZIZ;
        String str = this.n;
        String str2 = this.o;
        long j2 = this.v;
        if (this.w) {
            j = 1;
        }
        Observable<VSProgramAlbumResponse> observableDoOnError = vSProfileProgramApi.queryProgramAlbum(str, str2, i, j2, j, this.z).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS109S0100000_22((Function1) new ALambdaS12S0101100_22(this, jCurrentTimeMillis, i, 0), 123)).doOnError(new AConsumerS109S0100000_22((Function1) new ALambdaS12S0101100_22(i, jCurrentTimeMillis, this, 1), 123));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }

    public final int bl1(AlbumItem albumItem) {
        if (albumItem == null || !this.s) {
            return 0;
        }
        long j = this.q;
        if (j == 0 || j != C930750aDe.LIZIZ(albumItem)) {
            return 0;
        }
        return 1;
    }

    public final void dl1(boolean z) {
        if (!Intrinsics.areEqual(Boolean.valueOf(z), this.f.getValue())) {
            this.f.setValue(Boolean.valueOf(z));
        }
    }

    public VSProgramViewModel(LifecycleOwner fg) {
        Intrinsics.checkNotNullParameter(fg, "fg");
        this.a = fg;
        this.b = new MutableLiveData<>();
        this.c = new MutableLiveData<>();
        this.d = new MutableLiveData<>();
        this.e = new MutableLiveData<>();
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(Boolean.FALSE);
        this.f = mutableLiveData;
        this.k = new MutableLiveData<>();
        this.r = "";
        this.w = true;
        this.A = new CompositeDisposable();
        this.B = true;
    }

    public final void Zk1(String uid, Function1<? super Integer, Unit> onStateAction) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(onStateAction, "onStateAction");
        long jCurrentTimeMillis = System.currentTimeMillis();
        VSProfileProgramApi.LIZ.getClass();
        Disposable disposableSubscribe = C926250a6O.LIZIZ.queryHeadInfo(uid).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS109S0100000_22((Function1) new ALambdaS49S0100100_22(this, jCurrentTimeMillis, 4), 123)).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 291), 123), new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, (VSProgramViewModel) onStateAction, (Function1<? super Integer, Unit>) 61), 123));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.A.add(disposableSubscribe);
    }

    public final void cl1(String uid, String str, Function1<? super Integer, Unit> onStateAction) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(onStateAction, "onStateAction");
        this.B = false;
        onStateAction.invoke(0);
        this.n = uid;
        this.o = str;
        this.x = true;
        this.v = 0L;
        Disposable disposableSubscribe = Yk1().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, (VSProgramViewModel) onStateAction, (Function1<? super Integer, Unit>) 62), 123), new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, (VSProgramViewModel) onStateAction, (Function1<? super Integer, Unit>) 63), 123));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.A.add(disposableSubscribe);
    }
}
