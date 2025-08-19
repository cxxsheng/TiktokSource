package com.ss.android.ugc.tools.infosticker.view.internal.main1;

import X.AbstractC1354770lFY;
import X.C1354760lFX;
import X.InterfaceC1354160lEZ;
import X.InterfaceC1354200lEd;
import X.InterfaceC1354240lEh;
import Y.AConsumerS116S0100000_29;
import Y.AFunctionS462S0100000_29;
import Y.AObjectS84S0200000_29;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes24.dex */
public final class InfoStickerListNewViewModel extends BaseInfoStickerListViewModel<InfoStickerEffect> implements InterfaceC1354240lEh<EffectCategoryModel, InfoStickerEffect> {
    public final LifecycleOwner e;
    public final InterfaceC1354160lEZ f;
    public final InterfaceC1354200lEd g;
    public final Function1<InfoStickerEffect, Boolean> h;
    public final boolean i;
    public final MutableLiveData<List<Pair<EffectCategoryModel, List<InfoStickerEffect>>>> j;
    public final MutableLiveData<List<Pair<EffectCategoryModel, List<InfoStickerEffect>>>> k;
    public final MutableLiveData<List<InfoStickerEffect>> l;

    /* renamed from: m, reason: collision with root package name */
    public C1354760lFX f14084m;

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1354240lEh
    public final MutableLiveData w1() {
        return this.j;
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel
    public final Single<List<InfoStickerEffect>> Zk1() throws NoSuchMethodException {
        throw new NoSuchMethodException("Category sticker list does not support load more action.");
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel
    public final Single<List<InfoStickerEffect>> Yk1() {
        if (this.i) {
            this.a.observe(this.e, new AObjectS84S0200000_29(new Ref.BooleanRef(), this, 6));
        }
        InterfaceC1354200lEd interfaceC1354200lEd = this.g;
        C1354760lFX c1354760lFX = this.f14084m;
        if (c1354760lFX != null) {
            Single<List<InfoStickerEffect>> singleFirstOrError = interfaceC1354200lEd.LIZ(c1354760lFX).doOnNext(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 1208), BalanceExecutionNormalLow.ID)).map(new AFunctionS462S0100000_29((Function1) new ALambdaS913S0100000_29(this, 1209), 32)).firstOrError();
            Intrinsics.checkNotNullExpressionValue(singleFirstOrError, "firstOrError(...)");
            return singleFirstOrError;
        }
        "ListMeta not fetched yet".toString();
        throw new IllegalArgumentException("ListMeta not fetched yet");
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel, X.InterfaceC1354430lF0
    public final void Ww0(AbstractC1354770lFY meta) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        if (meta instanceof C1354760lFX) {
            this.f14084m = (C1354760lFX) meta;
            LJLIL();
        }
    }

    public final void al1(String creationId, String str) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        InterfaceC1354160lEZ interfaceC1354160lEZ = this.f;
        if (str == null) {
            str = "";
        }
        Disposable disposableSubscribe = interfaceC1354160lEZ.LIZIZ(1, creationId, str).LIZ().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 1210), BalanceExecutionNormalLow.ID), new AConsumerS116S0100000_29((Function1) AFLambdaS358S0000000_6.get$arr$(301), BalanceExecutionNormalLow.ID));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        CompositeDisposable compositeDisposable = this.d;
        if (compositeDisposable == null) {
            compositeDisposable = new CompositeDisposable();
            this.d = compositeDisposable;
        }
        compositeDisposable.add(disposableSubscribe);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfoStickerListNewViewModel(LifecycleOwner lifecycleOwner, InterfaceC1354160lEZ recommendRepository, InterfaceC1354200lEd repository, Function1<? super InfoStickerEffect, Boolean> dataFilter, boolean z) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(recommendRepository, "recommendRepository");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(dataFilter, "dataFilter");
        this.e = lifecycleOwner;
        this.f = recommendRepository;
        this.g = repository;
        this.h = dataFilter;
        this.i = z;
        this.j = new MutableLiveData<>();
        this.k = new MutableLiveData<>();
        this.l = new MutableLiveData<>();
    }
}
