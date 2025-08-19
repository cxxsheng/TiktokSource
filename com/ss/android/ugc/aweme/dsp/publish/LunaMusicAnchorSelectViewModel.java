package com.ss.android.ugc.aweme.dsp.publish;

import X.C1020003s3;
import X.C1363370lTQ;
import X.C19883912kE;
import X.C2194581Ao1;
import X.C2194711AoE;
import X.C2194981Aof;
import Y.AConsumerS133S0100000_46;
import Y.AFunctionS477S0100000_46;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.ss.android.ugc.aweme.dsp.common.api.IMusicDspApi;
import com.ss.android.ugc.aweme.dsp.common.utils.RxJavaExtensionKt;
import com.ss.android.ugc.aweme.dsp.publish.PublishLunaMusicAnchorSelectFragment;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LunaMusicAnchorSelectViewModel extends C1363370lTQ {
    public static final /* synthetic */ int w = 0;
    public final MutableLiveData<C2194981Aof> c;
    public final MutableLiveData d;
    public final MutableLiveData<C2194581Ao1> e;
    public final MutableLiveData f;
    public final MutableLiveData<List<C2194581Ao1>> g;
    public final MutableLiveData h;
    public final MutableLiveData<List<C2194581Ao1>> i;
    public final MutableLiveData j;
    public final MutableLiveData<Boolean> k;
    public final MutableLiveData l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f9646m;
    public final MutableLiveData n;
    public final MutableLiveData<PublishLunaMusicAnchorSelectFragment.Companion.LoadMoreStatus> o;
    public final MutableLiveData p;
    public Disposable q;
    public Disposable r;
    public Disposable s;

    /* renamed from: t, reason: collision with root package name */
    public C2194711AoE f9647t;
    public final AtomicBoolean u;
    public String v;

    @Override // X.C1363370lTQ, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Disposable disposable = this.q;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.r;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.s;
        if (disposable3 != null) {
            disposable3.dispose();
        }
    }

    public LunaMusicAnchorSelectViewModel() {
        MutableLiveData<C2194981Aof> mutableLiveData = new MutableLiveData<>();
        this.c = mutableLiveData;
        this.d = mutableLiveData;
        MutableLiveData<C2194581Ao1> mutableLiveData2 = new MutableLiveData<>();
        this.e = mutableLiveData2;
        this.f = mutableLiveData2;
        MutableLiveData<List<C2194581Ao1>> mutableLiveData3 = new MutableLiveData<>();
        this.g = mutableLiveData3;
        this.h = mutableLiveData3;
        MutableLiveData<List<C2194581Ao1>> mutableLiveData4 = new MutableLiveData<>();
        this.i = mutableLiveData4;
        this.j = mutableLiveData4;
        MutableLiveData<Boolean> mutableLiveData5 = new MutableLiveData<>();
        this.k = mutableLiveData5;
        this.l = mutableLiveData5;
        MutableLiveData<Boolean> mutableLiveData6 = new MutableLiveData<>();
        this.f9646m = mutableLiveData6;
        this.n = mutableLiveData6;
        MutableLiveData<PublishLunaMusicAnchorSelectFragment.Companion.LoadMoreStatus> mutableLiveData7 = new MutableLiveData<>();
        this.o = mutableLiveData7;
        this.p = mutableLiveData7;
        this.u = new AtomicBoolean(false);
    }

    public final void Yk1() {
        this.f9647t = null;
        Disposable disposable = this.r;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.s;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        String str = this.v;
        if (this.g.getValue() != null) {
            MutableLiveData<List<C2194581Ao1>> mutableLiveData = this.g;
            mutableLiveData.postValue(mutableLiveData.getValue());
        } else if (str == null) {
            this.g.postValue(CollectionsKt__CollectionsKt.emptyList());
        } else {
            this.k.setValue(Boolean.TRUE);
            this.q = RxExtKt.io2main(C19883912kE.LIZ.getPublishAnchorRecommendTrack(str)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 370), 64), new AConsumerS133S0100000_46((Function1) new ALambdaS913S0100000_29(this, 298), 64));
        }
    }

    public final void Zk1() {
        C2194711AoE c2194711AoE = this.f9647t;
        if (c2194711AoE != null && c2194711AoE.LIZ.length() != 0) {
            Disposable disposable = this.r;
            if (disposable != null && !disposable.isDisposed()) {
                return;
            }
            Disposable disposable2 = this.s;
            if (disposable2 != null && !disposable2.isDisposed()) {
                return;
            }
            this.o.postValue(PublishLunaMusicAnchorSelectFragment.Companion.LoadMoreStatus.LOADING);
            IMusicDspApi iMusicDspApi = C19883912kE.LIZ;
            IMusicDspApi iMusicDspApi2 = C19883912kE.LIZ;
            String str = c2194711AoE.LIZ;
            String strValueOf = String.valueOf(c2194711AoE.LIZLLL);
            String str2 = c2194711AoE.LJ;
            if (str2 == null) {
                str2 = "";
            }
            this.s = RxExtKt.io2main(iMusicDspApi2.searchTrackForPublishAnchor(str, strValueOf, str2, c2194711AoE.LIZJ, "", "")).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 371), 64), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 372), 64));
        }
    }

    public final void al1(long j, String keyword) {
        String str;
        long j2;
        boolean z;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (C1020003s3.LIZIZ(keyword)) {
            return;
        }
        C2194711AoE c2194711AoE = this.f9647t;
        if (c2194711AoE != null) {
            str = c2194711AoE.LIZ;
        } else {
            str = null;
        }
        boolean zLIZ = C1020003s3.LIZ(str, keyword);
        C2194711AoE c2194711AoE2 = this.f9647t;
        if (c2194711AoE2 != null) {
            j2 = c2194711AoE2.LIZIZ;
        } else {
            j2 = Long.MAX_VALUE;
        }
        if (j >= j2) {
            z = true;
        } else {
            z = false;
        }
        if (!this.u.get() && zLIZ) {
            return;
        }
        if (this.u.get() && zLIZ && z) {
            return;
        }
        this.f9647t = null;
        Disposable disposable = this.r;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.s;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        C2194711AoE c2194711AoE3 = new C2194711AoE(keyword, j);
        this.f9647t = c2194711AoE3;
        this.u.set(true);
        this.k.setValue(Boolean.TRUE);
        Observable observableDelay = Observable.just(keyword).delay(j, TimeUnit.MILLISECONDS);
        Intrinsics.checkNotNullExpressionValue(observableDelay, "delay(...)");
        Observable observableFlatMap = RxExtKt.io2main(observableDelay).flatMap(new AFunctionS477S0100000_46(new ALambdaS518S0200000_46(this, c2194711AoE3, 97), 18));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        Disposable disposableSubscribe = RxJavaExtensionKt.LIZJ(observableFlatMap).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 373), 64), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 374), 64));
        this.r = disposableSubscribe;
        if (disposableSubscribe != null) {
            this.a.add(disposableSubscribe);
        }
    }
}
