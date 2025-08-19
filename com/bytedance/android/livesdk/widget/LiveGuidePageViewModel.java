package com.bytedance.android.livesdk.widget;

import X.C06X3;
import X.C1627510sLS;
import X.C1664506Wy;
import X.InterfaceC1664406Wx;
import Y.AActionS571S0100000_3;
import Y.AConsumerS91S0100000_3;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveGuidePageViewModel extends C1627510sLS {
    public static final /* synthetic */ int i = 0;
    public final CompositeDisposable b;
    public MutableLiveData<C06X3> c;
    public InterfaceC1664406Wx d;
    public Disposable e;
    public C06X3 f;
    public InterfaceC1664406Wx g;
    public final Lazy h;

    public LiveGuidePageViewModel() throws Throwable {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.b = compositeDisposable;
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(391));
        Disposable disposableSubscribe = Yk1().subscribe(new AActionS571S0100000_3(this, 20));
        if (disposableSubscribe != null) {
            compositeDisposable.add(disposableSubscribe);
        }
    }

    public final void al1() {
        if (this.f != null) {
            ALogger.d("LiveGuidePage", "waiting guide page  is not null");
            this.d = this.g;
            if (this.c == null) {
                this.c = new MutableLiveData<>();
            }
            MutableLiveData<C06X3> mutableLiveData = this.c;
            if (mutableLiveData != null) {
                mutableLiveData.postValue(this.f);
            }
            if (new SSettingKey<Boolean>() { // from class: X.06Wz
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                this.f = null;
                this.g = null;
            }
        }
    }

    public final void el1(boolean z) {
        if (((Boolean) this.h.getValue()).booleanValue()) {
            RxBus.LIZJ().LIZ(new C1664506Wy(z));
        }
    }

    public final void bl1(long j) {
        Disposable disposableSubscribe;
        Observable<Long> observableObserveOn = Observable.timer(j, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread());
        if (observableObserveOn != null) {
            disposableSubscribe = observableObserveOn.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 948), 623));
        } else {
            disposableSubscribe = null;
        }
        this.e = disposableSubscribe;
    }

    public final void dl1(String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("guide page load error : ");
        sb.append(errorMsg);
        ALogger.e("LiveGuidePage", StringBuilderCache.release(sb));
        InterfaceC1664406Wx interfaceC1664406Wx = this.d;
        if (interfaceC1664406Wx != null) {
            interfaceC1664406Wx.LIZJ(errorMsg);
        }
        if (this.c == null) {
            this.c = new MutableLiveData<>();
        }
        el1(false);
        MutableLiveData<C06X3> mutableLiveData = this.c;
        if (mutableLiveData != null) {
            mutableLiveData.postValue(null);
        }
    }

    public final void cl1(C06X3 info, InterfaceC1664406Wx interfaceC1664406Wx) {
        MutableLiveData<C06X3> mutableLiveData;
        C06X3 value;
        Intrinsics.checkNotNullParameter(info, "info");
        if (this.c == null) {
            this.c = new MutableLiveData<>();
        }
        MutableLiveData<C06X3> mutableLiveData2 = this.c;
        if (mutableLiveData2 != null && mutableLiveData2.getValue() != null && (mutableLiveData = this.c) != null && (value = mutableLiveData.getValue()) != null && value.equals(info)) {
            return;
        }
        MutableLiveData<C06X3> mutableLiveData3 = this.c;
        if (mutableLiveData3 != null && mutableLiveData3.getValue() != null) {
            this.f = info;
            this.g = interfaceC1664406Wx;
            return;
        }
        if (this.c == null) {
            this.c = new MutableLiveData<>();
        }
        this.d = interfaceC1664406Wx;
        MutableLiveData<C06X3> mutableLiveData4 = this.c;
        if (mutableLiveData4 == null) {
            return;
        }
        mutableLiveData4.postValue(info);
    }
}
