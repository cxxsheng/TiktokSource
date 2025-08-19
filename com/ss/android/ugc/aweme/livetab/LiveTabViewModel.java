package com.ss.android.ugc.aweme.livetab;

import X.C1119570f8C;
import X.C1290240jZT;
import X.C2124908Ea;
import X.C2252831Czm;
import X.InterfaceC2252891Czs;
import Y.AConsumerS135S0100000_48;
import Y.AFunctionS479S0100000_48;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.livetab.api.LiveTabApi;
import com.ss.android.ugc.aweme.profile.model.ProfileTabItem;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS112S0110000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class LiveTabViewModel extends ViewModel {
    public static final /* synthetic */ int o = 0;
    public final LifecycleOwner a;
    public final MutableLiveData<Boolean> b;
    public final CompositeDisposable c;
    public C2252831Czm d;
    public ProfileTabItem e;
    public boolean f;
    public boolean g;
    public int h;
    public int i;
    public String j;
    public User k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11093m;
    public InterfaceC2252891Czs n;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        clearData();
    }

    public final boolean Yk1() {
        Boolean value = this.b.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    public final void clearData() {
        this.f11093m = true;
        this.f = true;
        this.d = null;
        this.e = null;
        this.h = 0;
        this.i = 0;
        this.g = false;
        this.k = null;
        this.l = false;
        this.n = null;
        this.c.clear();
    }

    public final void al1(boolean z) {
        if (!Intrinsics.areEqual(Boolean.valueOf(z), this.b.getValue())) {
            this.b.setValue(Boolean.valueOf(z));
        }
    }

    public LiveTabViewModel(LiveTabFragment lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = lifecycleOwner;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(Boolean.FALSE);
        this.b = mutableLiveData;
        this.c = new CompositeDisposable();
        this.f = true;
        this.f11093m = true;
    }

    public final void Zk1(boolean z) {
        String uid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestTabData, isLoadMore(");
        sb.append(z);
        sb.append(')');
        C2124908Ea.LIZ(this, StringBuilderCache.release(sb));
        if (this.g || (!this.f && z)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("request fail! isLoading(");
            sb2.append(this.g);
            sb2.append("), hasMore(");
            sb2.append(this.f);
            sb2.append(')');
            C2124908Ea.LIZ(this, StringBuilderCache.release(sb2));
            return;
        }
        this.g = true;
        if (!z) {
            this.i = 0;
            this.h = 0;
            InterfaceC2252891Czs interfaceC2252891Czs = this.n;
            if (interfaceC2252891Czs != null) {
                interfaceC2252891Czs.onLoading();
            }
            this.f11093m = false;
        }
        LiveTabApi.LIZ.getClass();
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("https://");
        LiveOuterService.LLLLLLIL().LLL().getClass();
        sb3.append(Live.getLiveDomain());
        IBuilder iBuilderCreateBuilder = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb3));
        LiveOuterService.LLLLLLIL().LLL().getClass();
        Object objCreate = iBuilderCreateBuilder.addConverterFactory(new C1290240jZT(C1119570f8C.LIZ)).build().create(LiveTabApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LiveTabApi liveTabApi = (LiveTabApi) objCreate;
        User user = this.k;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        Observable observableObserveOn = liveTabApi.getLiveTab(uid, this.h, 10).subscribeOn(Schedulers.io()).map(new AFunctionS479S0100000_48((Function1) AFLambdaS407S0000000_48.get$arr$(91), 19)).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        Disposable disposableSubscribe = observableObserveOn.subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS112S0110000_48(this, z, 6), 49), new AConsumerS135S0100000_48((Function1) new ALambdaS112S0110000_48(this, z, 7), 49));
        if (disposableSubscribe != null) {
            this.c.add(disposableSubscribe);
        }
    }
}
