package com.ss.android.ugc.tools.infosticker.view.internal.provider;

import X.AbstractC1354770lFY;
import X.C1354140lEX;
import X.C403690FlU;
import X.C693630R2o;
import X.InterfaceC1354120lEV;
import X.InterfaceC1354150lEY;
import X.InterfaceC1359130lMa;
import X.InterfaceC2307201FCp;
import Y.AConsumerS116S0100000_29;
import Y.AFunctionS462S0100000_29;
import Y.AObjectS166S0100000_29;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.scene.Scene;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffectModel;
import com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel;
import com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerStateViewModel;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.repository.api.ICukaieRawDataFixedIterator;
import com.ss.android.ugc.tools.view.base.HumbleViewModel;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class InfoStickerProviderListViewModel extends HumbleViewModel implements InterfaceC1354120lEV<ProviderEffect>, InterfaceC1359130lMa<ProviderEffect> {
    public final LifecycleOwner a;
    public final InterfaceC1354150lEY b;
    public final InterfaceC2307201FCp c;
    public final MutableLiveData<String> d;
    public final TrendListViewModel e;
    public final C1354140lEX f;
    public SearchListViewModel g;
    public C1354140lEX h;
    public boolean i;
    public String j;
    public final MutableLiveData<List<ProviderEffect>> k;
    public final MutableLiveData<CommonUiState> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<CommonUiState> f14085m;
    public final MutableLiveData<Object> n;
    public final MutableLiveData<Map<ProviderEffect, Pair<CommonDataState, Integer>>> o;
    public final MutableLiveData<C693630R2o<List<ProviderEffect>>> p;
    public final MutableLiveData<C693630R2o<List<ProviderEffect>>> q;
    public final MutableLiveData<String> r;
    public final AObjectS166S0100000_29 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS166S0100000_29 f14086t;
    public final AObjectS166S0100000_29 u;
    public final AObjectS166S0100000_29 v;
    public final AObjectS166S0100000_29 w;
    public final AObjectS166S0100000_29 x;
    public final AObjectS166S0100000_29 y;

    @Override // com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public static final class SearchListViewModel extends BaseInfoStickerListViewModel<ProviderEffect> {
        public final InterfaceC1354150lEY e;
        public final String f;
        public final InterfaceC2307201FCp g;
        public ICukaieRawDataFixedIterator<ProviderEffect, ProviderEffectModel> h;
        public long i;
        public final MutableLiveData<Object> j;

        @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            super.onStateChanged(lifecycleOwner, event);
        }

        @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel, X.InterfaceC1354430lF0
        public final LiveData<Object> getExtraData() {
            return this.j;
        }

        @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel
        public final Single<List<ProviderEffect>> Yk1() {
            ICukaieRawDataFixedIterator<ProviderEffect, ProviderEffectModel> iCukaieRawDataFixedIteratorLIZ = this.e.LIZ(this.f);
            this.h = iCukaieRawDataFixedIteratorLIZ;
            this.i = System.currentTimeMillis();
            InterfaceC2307201FCp interfaceC2307201FCp = this.g;
            if (interfaceC2307201FCp != null) {
                interfaceC2307201FCp.LJIIL(this.f);
            }
            Single map = iCukaieRawDataFixedIteratorLIZ.LIZ().doOnSuccess(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 1214), BuildConfig.VERSION_CODE)).map(new AFunctionS462S0100000_29((Function1) AFLambdaS362S0000000_9.get$arr$(626), 33));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            return map;
        }

        @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel
        public final Single<List<ProviderEffect>> Zk1() {
            Single<Pair<List<ProviderEffect>, ProviderEffectModel>> singleLIZ;
            Single<Pair<List<ProviderEffect>, ProviderEffectModel>> singleDoOnSuccess;
            Single map;
            ICukaieRawDataFixedIterator<ProviderEffect, ProviderEffectModel> iCukaieRawDataFixedIterator = this.h;
            if (iCukaieRawDataFixedIterator != null && (singleLIZ = iCukaieRawDataFixedIterator.LIZ()) != null && (singleDoOnSuccess = singleLIZ.doOnSuccess(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 1215), BuildConfig.VERSION_CODE))) != null && (map = singleDoOnSuccess.map(new AFunctionS462S0100000_29((Function1) AFLambdaS362S0000000_9.get$arr$(627), 33))) != null) {
                return map;
            }
            Single<List<ProviderEffect>> singleError = Single.error(new IllegalStateException("Illegal method invoke order, should request data before request more."));
            Intrinsics.checkNotNullExpressionValue(singleError, "error(...)");
            return singleError;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SearchListViewModel(LifecycleOwner lifecycleOwner, InterfaceC1354150lEY repository, InterfaceC2307201FCp interfaceC2307201FCp, String keyWord) {
            super(lifecycleOwner);
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            Intrinsics.checkNotNullParameter(repository, "repository");
            Intrinsics.checkNotNullParameter(keyWord, "keyWord");
            this.e = repository;
            this.f = keyWord;
            this.g = interfaceC2307201FCp;
            this.j = new MutableLiveData<>();
        }
    }

    public static final class TrendListViewModel extends BaseInfoStickerListViewModel<ProviderEffect> {
        public final InterfaceC1354150lEY e;
        public final InterfaceC2307201FCp f;
        public ICukaieRawDataFixedIterator<ProviderEffect, ProviderEffectModel> g;
        public long h;
        public final MutableLiveData<Object> i;

        @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            super.onStateChanged(lifecycleOwner, event);
        }

        @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel, X.InterfaceC1354430lF0
        public final LiveData<Object> getExtraData() {
            return this.i;
        }

        @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel
        public final Single<List<ProviderEffect>> Yk1() {
            ICukaieRawDataFixedIterator<ProviderEffect, ProviderEffectModel> iCukaieRawDataFixedIteratorLIZJ = this.e.LIZJ();
            this.g = iCukaieRawDataFixedIteratorLIZJ;
            this.h = System.currentTimeMillis();
            Single map = iCukaieRawDataFixedIteratorLIZJ.LIZ().doOnSuccess(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 1216), BuildConfig.VERSION_CODE)).map(new AFunctionS462S0100000_29((Function1) AFLambdaS362S0000000_9.get$arr$(628), 33));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            return map;
        }

        @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel
        public final Single<List<ProviderEffect>> Zk1() {
            Single<Pair<List<ProviderEffect>, ProviderEffectModel>> singleLIZ;
            Single<Pair<List<ProviderEffect>, ProviderEffectModel>> singleDoOnSuccess;
            Single map;
            ICukaieRawDataFixedIterator<ProviderEffect, ProviderEffectModel> iCukaieRawDataFixedIterator = this.g;
            if (iCukaieRawDataFixedIterator != null && (singleLIZ = iCukaieRawDataFixedIterator.LIZ()) != null && (singleDoOnSuccess = singleLIZ.doOnSuccess(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 1217), BuildConfig.VERSION_CODE))) != null && (map = singleDoOnSuccess.map(new AFunctionS462S0100000_29((Function1) AFLambdaS362S0000000_9.get$arr$(629), 33))) != null) {
                return map;
            }
            Single<List<ProviderEffect>> singleError = Single.error(new IllegalStateException("Illegal method invoke order, should request data before request more."));
            Intrinsics.checkNotNullExpressionValue(singleError, "error(...)");
            return singleError;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TrendListViewModel(Scene lifecycleOwner, InterfaceC1354150lEY repository, InterfaceC2307201FCp interfaceC2307201FCp) {
            super(lifecycleOwner);
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            Intrinsics.checkNotNullParameter(repository, "repository");
            this.e = repository;
            this.f = interfaceC2307201FCp;
            this.i = new MutableLiveData<>();
        }
    }

    @Override // X.InterfaceC1359130lMa
    public final MutableLiveData Iu() {
        return this.q;
    }

    @Override // X.InterfaceC1354430lF0
    public final LiveData<CommonUiState> LJIILIIL() {
        return this.l;
    }

    @Override // X.InterfaceC1359130lMa
    public final MutableLiveData WZ0() {
        return this.p;
    }

    @Override // X.InterfaceC1354430lF0
    public final LiveData<CommonUiState> c31() {
        return this.f14085m;
    }

    @Override // X.InterfaceC1354430lF0
    public final LiveData<Object> getExtraData() {
        return this.n;
    }

    @Override // X.InterfaceC1354430lF0
    public final LiveData<List<ProviderEffect>> getListData() {
        return this.k;
    }

    @Override // X.InterfaceC1354120lEV
    public final MutableLiveData i1() {
        return this.r;
    }

    @Override // X.InterfaceC1354120lEV
    public final MutableLiveData ma() {
        return this.d;
    }

    @Override // X.InterfaceC1359130lMa
    public final MutableLiveData p11() {
        return this.o;
    }

    @Override // X.InterfaceC1354430lF0
    public final void LJLIL() {
        if (this.i) {
            this.e.LJLIL();
            return;
        }
        SearchListViewModel searchListViewModel = this.g;
        if (searchListViewModel == null) {
            return;
        }
        searchListViewModel.LJLIL();
    }

    @Override // X.InterfaceC1354430lF0
    public final void Z81() {
        if (this.i) {
            this.e.Z81();
            return;
        }
        SearchListViewModel searchListViewModel = this.g;
        if (searchListViewModel == null) {
            return;
        }
        searchListViewModel.Z81();
    }

    public final void bl1() {
        if (this.i) {
            return;
        }
        al1(this.g, this.h);
        Zk1(this.e, this.f);
        this.d.setValue(C403690FlU.LIZ(this.e.i.getValue()));
        this.i = true;
    }

    @Override // X.InterfaceC1354430lF0
    public final void Ww0(AbstractC1354770lFY meta) {
        Intrinsics.checkNotNullParameter(meta, "meta");
    }

    @Override // X.InterfaceC1359130lMa
    public final void A50(ProviderEffect sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (this.i) {
            this.f.A50(sticker);
            return;
        }
        C1354140lEX c1354140lEX = this.h;
        if (c1354140lEX == null) {
            return;
        }
        c1354140lEX.A50(sticker);
    }

    public final void Yk1(String str) {
        Object value;
        MutableLiveData<Object> mutableLiveData;
        LiveData liveData;
        LiveData liveData2;
        LiveData liveData3;
        if (str != null && str.length() != 0) {
            if (this.i || !Intrinsics.areEqual(this.j, str)) {
                if (this.i) {
                    al1(this.e, this.f);
                }
                if (!Intrinsics.areEqual(this.j, str)) {
                    if (!this.i) {
                        al1(this.g, this.h);
                    }
                    C1354140lEX c1354140lEX = this.h;
                    if (c1354140lEX != null && (liveData3 = c1354140lEX.b) != null) {
                        liveData3.removeObserver(this.x);
                    }
                    C1354140lEX c1354140lEX2 = this.h;
                    if (c1354140lEX2 != null && (liveData2 = c1354140lEX2.c) != null) {
                        liveData2.removeObserver(this.y);
                    }
                    SearchListViewModel searchListViewModel = this.g;
                    if (searchListViewModel != null) {
                        searchListViewModel.onDestroy();
                    }
                    C1354140lEX c1354140lEX3 = this.h;
                    if (c1354140lEX3 != null) {
                        c1354140lEX3.onDestroy();
                    }
                    SearchListViewModel searchListViewModel2 = new SearchListViewModel(this.a, this.b, this.c, str);
                    searchListViewModel2.LJLIL();
                    this.g = searchListViewModel2;
                    C1354140lEX c1354140lEX4 = new C1354140lEX(this.a, this.b);
                    this.h = c1354140lEX4;
                    LiveData liveData4 = c1354140lEX4.b;
                    if (liveData4 != null) {
                        liveData4.observe(this.a, this.x);
                    }
                    C1354140lEX c1354140lEX5 = this.h;
                    if (c1354140lEX5 != null && (liveData = c1354140lEX5.c) != null) {
                        liveData.observe(this.a, this.y);
                    }
                } else {
                    MutableLiveData<String> mutableLiveData2 = this.d;
                    SearchListViewModel searchListViewModel3 = this.g;
                    if (searchListViewModel3 != null && (mutableLiveData = searchListViewModel3.j) != null) {
                        value = mutableLiveData.getValue();
                    } else {
                        value = null;
                    }
                    mutableLiveData2.setValue(C403690FlU.LIZ(value));
                }
                Zk1(this.g, this.h);
                this.i = false;
                this.j = str;
            }
        } else {
            bl1();
        }
        this.r.setValue(str);
    }

    public final void al1(BaseInfoStickerListViewModel baseInfoStickerListViewModel, InterfaceC1359130lMa interfaceC1359130lMa) {
        LiveData liveData;
        if (baseInfoStickerListViewModel != null) {
            LiveData liveData2 = baseInfoStickerListViewModel.a;
            if (liveData2 != null) {
                liveData2.removeObserver(this.s);
            }
            MutableLiveData<CommonUiState> mutableLiveData = baseInfoStickerListViewModel.b;
            if (mutableLiveData != null) {
                mutableLiveData.removeObserver(this.f14086t);
            }
            LiveData<CommonUiState> liveDataC31 = baseInfoStickerListViewModel.c31();
            if (liveDataC31 != null) {
                liveDataC31.removeObserver(this.u);
            }
            LiveData<Object> extraData = baseInfoStickerListViewModel.getExtraData();
            if (extraData != null) {
                extraData.removeObserver(this.v);
            }
        }
        if (interfaceC1359130lMa != null && (liveData = ((BaseInfoStickerStateViewModel) interfaceC1359130lMa).a) != null) {
            liveData.removeObserver(this.w);
        }
    }

    public final void cl1(MutableLiveData<C693630R2o<List<ProviderEffect>>> mutableLiveData, List<? extends ProviderEffect> list) {
        List arrayList;
        List<ProviderEffect> listConsumeContent;
        C693630R2o<List<ProviderEffect>> value = mutableLiveData.getValue();
        if (value == null || (listConsumeContent = value.consumeContent()) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) listConsumeContent)) == null) {
            arrayList = new ArrayList();
        }
        arrayList.addAll(list);
        mutableLiveData.setValue(new C693630R2o<>(arrayList));
    }

    public final void Zk1(BaseInfoStickerListViewModel baseInfoStickerListViewModel, InterfaceC1359130lMa interfaceC1359130lMa) {
        LiveData liveData;
        if (baseInfoStickerListViewModel != null) {
            LiveData liveData2 = baseInfoStickerListViewModel.a;
            if (liveData2 != null) {
                liveData2.observe(this.a, this.s);
            }
            MutableLiveData<CommonUiState> mutableLiveData = baseInfoStickerListViewModel.b;
            if (mutableLiveData != null) {
                mutableLiveData.observe(this.a, this.f14086t);
            }
            LiveData<CommonUiState> liveDataC31 = baseInfoStickerListViewModel.c31();
            if (liveDataC31 != null) {
                liveDataC31.observe(this.a, this.u);
            }
            LiveData<Object> extraData = baseInfoStickerListViewModel.getExtraData();
            if (extraData != null) {
                extraData.observe(this.a, this.v);
            }
        }
        if (interfaceC1359130lMa != null && (liveData = ((BaseInfoStickerStateViewModel) interfaceC1359130lMa).a) != null) {
            liveData.observe(this.a, this.w);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfoStickerProviderListViewModel(Scene lifecycleOwner, InterfaceC1354150lEY repository) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.a = lifecycleOwner;
        this.b = repository;
        this.c = null;
        this.d = new MutableLiveData<>();
        this.e = new TrendListViewModel(lifecycleOwner, repository, null);
        C1354140lEX c1354140lEX = new C1354140lEX(lifecycleOwner, repository);
        this.f = c1354140lEX;
        this.j = "";
        this.k = new MutableLiveData<>();
        this.l = new MutableLiveData<>();
        this.f14085m = new MutableLiveData<>();
        this.n = new MutableLiveData<>();
        this.o = new MutableLiveData<>();
        this.p = new MutableLiveData<>();
        this.q = new MutableLiveData<>();
        this.r = new MutableLiveData<>();
        this.s = new AObjectS166S0100000_29(this, 267);
        this.f14086t = new AObjectS166S0100000_29(this, 269);
        this.u = new AObjectS166S0100000_29(this, 268);
        this.v = new AObjectS166S0100000_29(this, 265);
        this.w = new AObjectS166S0100000_29(this, 271);
        AObjectS166S0100000_29 aObjectS166S0100000_29 = new AObjectS166S0100000_29(this, 270);
        this.x = aObjectS166S0100000_29;
        AObjectS166S0100000_29 aObjectS166S0100000_292 = new AObjectS166S0100000_29(this, 266);
        this.y = aObjectS166S0100000_292;
        if ("".length() == 0) {
            bl1();
        } else {
            Yk1("");
        }
        c1354140lEX.b.observe(lifecycleOwner, aObjectS166S0100000_29);
        c1354140lEX.c.observe(lifecycleOwner, aObjectS166S0100000_292);
    }
}
