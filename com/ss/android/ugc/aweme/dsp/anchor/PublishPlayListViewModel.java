package com.ss.android.ugc.aweme.dsp.anchor;

import X.C1363370lTQ;
import X.C19883912kE;
import X.C2188401Ae3;
import X.C2189431Afi;
import X.C2190341AhB;
import Y.AConsumerS133S0100000_46;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.ss.android.ugc.aweme.apibean.BannerStruct;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS111S0110000_46;
import kotlin.jvm.internal.ALambdaS68S0210000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PublishPlayListViewModel extends C1363370lTQ {
    public static final int u = C2188401Ae3.LIZ();
    public volatile long d;
    public final MutableLiveData<SongListInfo> k;
    public final MutableLiveData l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f9579m;
    public final MutableLiveData n;
    public final MutableLiveData<BannerStruct> o;
    public final MutableLiveData p;
    public final MutableLiveData<Boolean> q;
    public final MutableLiveData r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9580t;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(262));
    public final MutableLiveData<ArrayList<SongListInfo>> e = new MutableLiveData<>();
    public final MutableLiveData<Boolean> f = new MutableLiveData<>();
    public final MutableLiveData<Integer> g = new MutableLiveData<>();
    public final MutableLiveData<Boolean> h = new MutableLiveData<>();
    public final MutableLiveData<Boolean> i = new MutableLiveData<>();
    public final MutableLiveData<Boolean> j = new MutableLiveData<>();

    @Override // X.C1363370lTQ, androidx.lifecycle.ViewModel
    public final void onCleared() {
        EventCenter.unregisterJsEventSubscriber("dsp_playlist_campaign", (C2190341AhB) this.f9580t.getValue());
    }

    public PublishPlayListViewModel() {
        MutableLiveData<SongListInfo> mutableLiveData = new MutableLiveData<>();
        this.k = mutableLiveData;
        this.l = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>(Boolean.FALSE);
        this.f9579m = mutableLiveData2;
        this.n = mutableLiveData2;
        MutableLiveData<BannerStruct> mutableLiveData3 = new MutableLiveData<>(null);
        this.o = mutableLiveData3;
        this.p = mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4 = new MutableLiveData<>();
        this.q = mutableLiveData4;
        this.r = mutableLiveData4;
        this.f9580t = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 349));
    }

    public final void Yk1(String str, boolean z) {
        this.d = 0L;
        if (z && this.p.getValue() == 0) {
            this.f9579m.postValue(Boolean.FALSE);
            Disposable disposableSubscribe = C19883912kE.LIZ.getBannerList(null, null, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 226), 37), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 227), 37));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            C2189431Afi.LIZ(disposableSubscribe, this);
        }
        Zk1(str, false);
    }

    public final void Zk1(String str, boolean z) {
        if (z) {
            Integer value = this.g.getValue();
            if (value != null && value.intValue() == 1) {
                return;
            }
        } else if (Intrinsics.areEqual(this.f.getValue(), Boolean.TRUE)) {
            return;
        }
        ArrayList<SongListInfo> value2 = this.e.getValue();
        Disposable disposableSubscribe = RxExtKt.io2main(C19883912kE.LIZ.getMixedSongList(str, u, Long.valueOf(this.d), 0, 0L, CameraPositionSearchWaitTime.DEFAULT)).doOnSubscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS111S0110000_46(z, this, 7), 37)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS68S0210000_46(z, (boolean) this, (PublishPlayListViewModel) value2, (ArrayList<SongListInfo>) 3), 37), new AConsumerS133S0100000_46((Function1) new ALambdaS111S0110000_46(z, this, 8), 37));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C2189431Afi.LIZ(disposableSubscribe, this);
    }
}
