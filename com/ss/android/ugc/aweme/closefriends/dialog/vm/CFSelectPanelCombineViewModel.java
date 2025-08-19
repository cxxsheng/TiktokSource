package com.ss.android.ugc.aweme.closefriends.dialog.vm;

import X.C03WC;
import X.C1032100cr7;
import X.C1033440ctH;
import X.C1DCZ;
import X.C381860ErN;
import Y.AConsumerS125S0100000_38;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService;
import com.ss.android.ugc.aweme.socialrelation.read.query.LocalizedDataSupportNetworkQueryImpl;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS421S0000000_8;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CFSelectPanelCombineViewModel extends ViewModel {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f8912t = 0;
    public final CompositeDisposable a = new CompositeDisposable();
    public final MutableLiveData<String> b;
    public final MutableLiveData<Integer> c;
    public final MutableLiveData<Boolean> d;
    public final MutableLiveData<Unit> e;
    public final MutableLiveData<C1032100cr7> f;
    public final MutableLiveData<List<C1033440ctH>> g;
    public final MutableLiveData<Integer> h;
    public final List<C1033440ctH> i;
    public final List<C1033440ctH> j;
    public final List<C1033440ctH> k;
    public final MutableLiveData l;

    /* renamed from: m, reason: collision with root package name */
    public final List<C1033440ctH> f8913m;
    public final MutableLiveData n;
    public final MutableLiveData o;
    public final MutableLiveData p;
    public final MutableLiveData q;
    public final MutableLiveData r;
    public final MutableLiveData s;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a.clear();
    }

    public CFSelectPanelCombineViewModel() {
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        this.b = mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2 = new MutableLiveData<>(-1);
        this.c = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        this.d = mutableLiveData3;
        MutableLiveData<Unit> mutableLiveData4 = new MutableLiveData<>();
        this.e = mutableLiveData4;
        MutableLiveData<C1032100cr7> mutableLiveData5 = new MutableLiveData<>();
        this.f = mutableLiveData5;
        MutableLiveData<List<C1033440ctH>> mutableLiveData6 = new MutableLiveData<>();
        this.g = mutableLiveData6;
        MutableLiveData<Integer> mutableLiveData7 = new MutableLiveData<>();
        this.h = mutableLiveData7;
        this.i = new ArrayList();
        this.j = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.k = arrayList;
        this.l = mutableLiveData6;
        this.f8913m = arrayList;
        this.n = mutableLiveData7;
        this.o = mutableLiveData;
        this.p = mutableLiveData2;
        this.q = mutableLiveData3;
        this.r = mutableLiveData5;
        this.s = mutableLiveData4;
    }

    public final void Yk1() {
        Observable observableSubscribeOn = CloseFriendsDataService.INSTANCE.LJIIJJI().subscribeOn(Schedulers.io());
        LocalizedDataSupportNetworkQueryImpl localizedDataSupportNetworkQueryImplLIZIZ = C1DCZ.LIZIZ.LIZLLL().LIZIZ();
        C381860ErN c381860ErN = new C381860ErN("moment query");
        c381860ErN.LIZIZ = true;
        Observable observableSubscribeOn2 = localizedDataSupportNetworkQueryImplLIZIZ.LJFF(c381860ErN).LIZ.subscribeOn(Schedulers.io());
        final AFLambdaS421S0000000_8 aFLambdaS421S0000000_8 = AFLambdaS421S0000000_8.get$arr$(81);
        C03WC.LIZ(Observable.zip(observableSubscribeOn, observableSubscribeOn2, new BiFunction(aFLambdaS421S0000000_8) { // from class: X.117h
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS421S0000000_8, "function");
                this.LIZ = aFLambdaS421S0000000_8;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 186), 26)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 187), 26), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 188), 26)), this.a);
    }
}
