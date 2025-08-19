package com.ss.android.ugc.tools.infosticker.view.internal.search;

import X.AbstractC1354770lFY;
import X.C1354130lEW;
import X.C693630R2o;
import X.InterfaceC1354160lEZ;
import X.InterfaceC1354460lF3;
import X.InterfaceC1359130lMa;
import Y.AConsumerS116S0100000_29;
import Y.AFunctionS462S0100000_29;
import Y.AObjectS166S0100000_29;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel;
import com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerStateViewModel;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.repository.api.ICukaieRawDataFixedIterator;
import com.ss.android.ugc.tools.view.base.HumbleViewModel;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.ss.ugc.effectplatform.model.net.InfoStickerListModel;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class InfoStickerSearchListViewModel extends HumbleViewModel implements InterfaceC1354460lF3<InfoStickerEffect>, InterfaceC1359130lMa<InfoStickerEffect> {
    public final AObjectS166S0100000_29 A;
    public final LifecycleOwner a;
    public final InterfaceC1354160lEZ b;
    public final String c;
    public final String d;
    public final Function1<InfoStickerEffect, Boolean> e;
    public final MutableLiveData<String> f;
    public final RecommendListModel g;
    public final C1354130lEW h;
    public PersonalizedSearchListViewModel i;
    public C1354130lEW j;
    public boolean k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<List<InfoStickerEffect>> f14087m;
    public final MutableLiveData<CommonUiState> n;
    public final MutableLiveData<CommonUiState> o;
    public final MutableLiveData<Object> p;
    public final MutableLiveData<Map<InfoStickerEffect, Pair<CommonDataState, Integer>>> q;
    public final MutableLiveData<C693630R2o<List<InfoStickerEffect>>> r;
    public final MutableLiveData<C693630R2o<List<InfoStickerEffect>>> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<String> f14088t;
    public final AObjectS166S0100000_29 u;
    public final AObjectS166S0100000_29 v;
    public final AObjectS166S0100000_29 w;
    public final AObjectS166S0100000_29 x;
    public final AObjectS166S0100000_29 y;
    public final AObjectS166S0100000_29 z;

    @Override // X.InterfaceC1354430lF0
    public final LiveData<Object> getExtraData() {
        return null;
    }

    @Override // com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public static final class PersonalizedSearchListViewModel extends BaseInfoStickerListViewModel<InfoStickerEffect> {
        public final InterfaceC1354160lEZ e;
        public final String f;
        public final String g;
        public final String h;
        public final Function1<InfoStickerEffect, Boolean> i;
        public ICukaieRawDataFixedIterator<InfoStickerEffect, InfoStickerListModel> j;
        public final MutableLiveData<Object> k;
        public final MutableLiveData<CommonUiState> l;

        @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            super.onStateChanged(lifecycleOwner, event);
        }

        @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel, X.InterfaceC1354430lF0
        public final LiveData<CommonUiState> c31() {
            return this.l;
        }

        @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel, X.InterfaceC1354430lF0
        public final LiveData<Object> getExtraData() {
            return this.k;
        }

        @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel
        public final Single<List<InfoStickerEffect>> Yk1() {
            InterfaceC1354160lEZ interfaceC1354160lEZ = this.e;
            String str = this.g;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = this.h;
            if (str3 != null) {
                str2 = str3;
            }
            ICukaieRawDataFixedIterator<InfoStickerEffect, InfoStickerListModel> iCukaieRawDataFixedIteratorLIZ = interfaceC1354160lEZ.LIZ(str, str2, this.f);
            this.j = iCukaieRawDataFixedIteratorLIZ;
            Single map = iCukaieRawDataFixedIteratorLIZ.LIZ().doOnSuccess(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 1220), 191)).map(new AFunctionS462S0100000_29((Function1) new ALambdaS893S0100000_9(this, 1175), 34));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            return map;
        }

        @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel
        public final Single<List<InfoStickerEffect>> Zk1() {
            Single<Pair<List<InfoStickerEffect>, InfoStickerListModel>> singleLIZ;
            Single<Pair<List<InfoStickerEffect>, InfoStickerListModel>> singleDoOnSuccess;
            Single map;
            ICukaieRawDataFixedIterator<InfoStickerEffect, InfoStickerListModel> iCukaieRawDataFixedIterator = this.j;
            if (iCukaieRawDataFixedIterator != null && (singleLIZ = iCukaieRawDataFixedIterator.LIZ()) != null && (singleDoOnSuccess = singleLIZ.doOnSuccess(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 1221), 191))) != null && (map = singleDoOnSuccess.map(new AFunctionS462S0100000_29((Function1) AFLambdaS362S0000000_9.get$arr$(630), 34))) != null) {
                return map;
            }
            Single<List<InfoStickerEffect>> singleError = Single.error(new IllegalStateException("Illegal method invoke order, should request data before request more."));
            Intrinsics.checkNotNullExpressionValue(singleError, "error(...)");
            return singleError;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public PersonalizedSearchListViewModel(LifecycleOwner lifecycleOwner, InterfaceC1354160lEZ repository, String keyWord, String str, String str2, Function1<? super InfoStickerEffect, Boolean> dataFilter) {
            super(lifecycleOwner);
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            Intrinsics.checkNotNullParameter(repository, "repository");
            Intrinsics.checkNotNullParameter(keyWord, "keyWord");
            Intrinsics.checkNotNullParameter(dataFilter, "dataFilter");
            this.e = repository;
            this.f = keyWord;
            this.g = str;
            this.h = str2;
            this.i = dataFilter;
            this.k = new MutableLiveData<>();
            this.l = new MutableLiveData<>();
        }
    }

    public static final class RecommendListModel extends BaseInfoStickerListViewModel<InfoStickerEffect> {
        public final InterfaceC1354160lEZ e;
        public final String f;
        public final String g;
        public ICukaieRawDataFixedIterator<InfoStickerEffect, InfoStickerListModel> h;
        public final MutableLiveData<Object> i;
        public final MutableLiveData<CommonUiState> j;

        @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            super.onStateChanged(lifecycleOwner, event);
        }

        @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel, X.InterfaceC1354430lF0
        public final LiveData<CommonUiState> c31() {
            return this.j;
        }

        @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel, X.InterfaceC1354430lF0
        public final LiveData<Object> getExtraData() {
            return this.i;
        }

        @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel
        public final Single<List<InfoStickerEffect>> Yk1() {
            InterfaceC1354160lEZ interfaceC1354160lEZ = this.e;
            String str = this.f;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = this.g;
            if (str3 != null) {
                str2 = str3;
            }
            ICukaieRawDataFixedIterator<InfoStickerEffect, InfoStickerListModel> iCukaieRawDataFixedIteratorLIZIZ = interfaceC1354160lEZ.LIZIZ(2, str, str2);
            this.h = iCukaieRawDataFixedIteratorLIZIZ;
            Single map = iCukaieRawDataFixedIteratorLIZIZ.LIZ().doOnSuccess(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 1222), 191)).map(new AFunctionS462S0100000_29((Function1) AFLambdaS362S0000000_9.get$arr$(631), 34));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            return map;
        }

        @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel
        public final Single<List<InfoStickerEffect>> Zk1() {
            Single<Pair<List<InfoStickerEffect>, InfoStickerListModel>> singleLIZ;
            Single<Pair<List<InfoStickerEffect>, InfoStickerListModel>> singleDoOnSuccess;
            Single map;
            ICukaieRawDataFixedIterator<InfoStickerEffect, InfoStickerListModel> iCukaieRawDataFixedIterator = this.h;
            if (iCukaieRawDataFixedIterator != null && (singleLIZ = iCukaieRawDataFixedIterator.LIZ()) != null && (singleDoOnSuccess = singleLIZ.doOnSuccess(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 1223), 191))) != null && (map = singleDoOnSuccess.map(new AFunctionS462S0100000_29((Function1) AFLambdaS362S0000000_9.get$arr$(632), 34))) != null) {
                return map;
            }
            Single<List<InfoStickerEffect>> singleError = Single.error(new IllegalStateException("Illegal method invoke order, should request data before request more."));
            Intrinsics.checkNotNullExpressionValue(singleError, "error(...)");
            return singleError;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecommendListModel(LifecycleOwner lifecycleOwner, InterfaceC1354160lEZ repository, String str, String str2) {
            super(lifecycleOwner);
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            Intrinsics.checkNotNullParameter(repository, "repository");
            this.e = repository;
            this.f = str;
            this.g = str2;
            this.i = new MutableLiveData<>();
            this.j = new MutableLiveData<>();
        }
    }

    @Override // X.InterfaceC1354460lF3
    public final MutableLiveData G3() {
        return this.f14088t;
    }

    @Override // X.InterfaceC1359130lMa
    public final MutableLiveData Iu() {
        return this.s;
    }

    @Override // X.InterfaceC1354430lF0
    public final LiveData<CommonUiState> LJIILIIL() {
        return this.n;
    }

    @Override // X.InterfaceC1359130lMa
    public final MutableLiveData WZ0() {
        return this.r;
    }

    @Override // X.InterfaceC1354430lF0
    public final LiveData<CommonUiState> c31() {
        return this.o;
    }

    @Override // X.InterfaceC1354430lF0
    public final LiveData<List<InfoStickerEffect>> getListData() {
        return this.f14087m;
    }

    @Override // X.InterfaceC1354460lF3
    public final MutableLiveData ma() {
        return this.f;
    }

    @Override // X.InterfaceC1359130lMa
    public final MutableLiveData p11() {
        return this.q;
    }

    @Override // X.InterfaceC1354460lF3
    public final void I7() {
        this.l = "";
    }

    @Override // X.InterfaceC1354430lF0
    public final void LJLIL() {
        if (this.k) {
            this.g.LJLIL();
            return;
        }
        PersonalizedSearchListViewModel personalizedSearchListViewModel = this.i;
        if (personalizedSearchListViewModel == null) {
            return;
        }
        personalizedSearchListViewModel.LJLIL();
    }

    @Override // X.InterfaceC1354430lF0
    public final void Z81() {
        if (this.k) {
            this.g.Z81();
            return;
        }
        PersonalizedSearchListViewModel personalizedSearchListViewModel = this.i;
        if (personalizedSearchListViewModel == null) {
            return;
        }
        personalizedSearchListViewModel.Z81();
    }

    @Override // X.InterfaceC1354460lF3
    public final void Jg() {
        this.k = true;
        Zk1(this.i, this.j);
        Yk1(this.g, this.h);
        this.f.setValue(InfoStickerSearchListViewModelKt.LIZ(this.g.i.getValue()));
    }

    @Override // X.InterfaceC1354430lF0
    public final void Ww0(AbstractC1354770lFY meta) {
        Intrinsics.checkNotNullParameter(meta, "meta");
    }

    @Override // X.InterfaceC1359130lMa
    public final void A50(InfoStickerEffect sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (this.k) {
            this.h.A50(sticker);
            return;
        }
        C1354130lEW c1354130lEW = this.j;
        if (c1354130lEW == null) {
            return;
        }
        c1354130lEW.A50(sticker);
    }

    @Override // X.InterfaceC1354460lF3
    public final boolean q8(String str) {
        Object value;
        MutableLiveData<Object> mutableLiveData;
        LiveData liveData;
        LiveData liveData2;
        LiveData liveData3;
        boolean z = false;
        boolean z2 = true;
        if (str != null && str.length() != 0) {
            if (this.k || !Intrinsics.areEqual(this.l, str)) {
                this.g.j.setValue(CommonUiState.NONE);
                Zk1(this.g, this.h);
                if (!Intrinsics.areEqual(this.l, str)) {
                    if (!this.k) {
                        Zk1(this.i, this.j);
                    }
                    C1354130lEW c1354130lEW = this.j;
                    if (c1354130lEW != null && (liveData3 = c1354130lEW.b) != null) {
                        liveData3.removeObserver(this.z);
                    }
                    C1354130lEW c1354130lEW2 = this.j;
                    if (c1354130lEW2 != null && (liveData2 = c1354130lEW2.c) != null) {
                        liveData2.removeObserver(this.A);
                    }
                    PersonalizedSearchListViewModel personalizedSearchListViewModel = this.i;
                    if (personalizedSearchListViewModel != null) {
                        personalizedSearchListViewModel.onDestroy();
                    }
                    C1354130lEW c1354130lEW3 = this.j;
                    if (c1354130lEW3 != null) {
                        c1354130lEW3.onDestroy();
                    }
                    PersonalizedSearchListViewModel personalizedSearchListViewModel2 = new PersonalizedSearchListViewModel(this.a, this.b, str, this.c, this.d, this.e);
                    personalizedSearchListViewModel2.LJLIL();
                    this.i = personalizedSearchListViewModel2;
                    C1354130lEW c1354130lEW4 = new C1354130lEW(this.a, this.b);
                    this.j = c1354130lEW4;
                    LiveData liveData4 = c1354130lEW4.b;
                    if (liveData4 != null) {
                        liveData4.observe(this.a, this.z);
                    }
                    C1354130lEW c1354130lEW5 = this.j;
                    if (c1354130lEW5 != null && (liveData = c1354130lEW5.c) != null) {
                        liveData.observe(this.a, this.A);
                    }
                } else {
                    MutableLiveData<String> mutableLiveData2 = this.f;
                    PersonalizedSearchListViewModel personalizedSearchListViewModel3 = this.i;
                    if (personalizedSearchListViewModel3 != null && (mutableLiveData = personalizedSearchListViewModel3.k) != null) {
                        value = mutableLiveData.getValue();
                    } else {
                        value = null;
                    }
                    mutableLiveData2.setValue(InfoStickerSearchListViewModelKt.LIZ(value));
                }
                Yk1(this.i, this.j);
                this.k = false;
                this.l = str;
                z = true;
            }
            z2 = z;
        } else if (!this.k) {
            PersonalizedSearchListViewModel personalizedSearchListViewModel4 = this.i;
            if (personalizedSearchListViewModel4 != null) {
                personalizedSearchListViewModel4.l.setValue(CommonUiState.NONE);
            }
            Jg();
            this.l = "";
            this.k = true;
        }
        this.f14088t.setValue(str);
        return z2;
    }

    public final void Zk1(BaseInfoStickerListViewModel baseInfoStickerListViewModel, InterfaceC1359130lMa interfaceC1359130lMa) {
        LiveData liveData;
        if (baseInfoStickerListViewModel != null) {
            LiveData liveData2 = baseInfoStickerListViewModel.a;
            if (liveData2 != null) {
                liveData2.removeObserver(this.u);
            }
            MutableLiveData<CommonUiState> mutableLiveData = baseInfoStickerListViewModel.b;
            if (mutableLiveData != null) {
                mutableLiveData.removeObserver(this.v);
            }
            LiveData<CommonUiState> liveDataC31 = baseInfoStickerListViewModel.c31();
            if (liveDataC31 != null) {
                liveDataC31.removeObserver(this.w);
            }
            LiveData<Object> extraData = baseInfoStickerListViewModel.getExtraData();
            if (extraData != null) {
                extraData.removeObserver(this.x);
            }
        }
        if (interfaceC1359130lMa != null && (liveData = ((BaseInfoStickerStateViewModel) interfaceC1359130lMa).a) != null) {
            liveData.removeObserver(this.y);
        }
    }

    public final void al1(MutableLiveData<C693630R2o<List<InfoStickerEffect>>> mutableLiveData, List<InfoStickerEffect> list) {
        List arrayList;
        List<InfoStickerEffect> listConsumeContent;
        if (list.isEmpty()) {
            return;
        }
        C693630R2o<List<InfoStickerEffect>> value = mutableLiveData.getValue();
        if (value == null || (listConsumeContent = value.consumeContent()) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) listConsumeContent)) == null) {
            arrayList = new ArrayList();
        }
        arrayList.addAll(list);
        mutableLiveData.setValue(new C693630R2o<>(arrayList));
    }

    public final void Yk1(BaseInfoStickerListViewModel baseInfoStickerListViewModel, InterfaceC1359130lMa interfaceC1359130lMa) {
        LiveData liveData;
        if (baseInfoStickerListViewModel != null) {
            LiveData liveData2 = baseInfoStickerListViewModel.a;
            if (liveData2 != null) {
                liveData2.observe(this.a, this.u);
            }
            MutableLiveData<CommonUiState> mutableLiveData = baseInfoStickerListViewModel.b;
            if (mutableLiveData != null) {
                mutableLiveData.observe(this.a, this.v);
            }
            LiveData<CommonUiState> liveDataC31 = baseInfoStickerListViewModel.c31();
            if (liveDataC31 != null) {
                liveDataC31.observe(this.a, this.w);
            }
            LiveData<Object> extraData = baseInfoStickerListViewModel.getExtraData();
            if (extraData != null) {
                extraData.observe(this.a, this.x);
            }
        }
        if (interfaceC1359130lMa != null && (liveData = ((BaseInfoStickerStateViewModel) interfaceC1359130lMa).a) != null) {
            liveData.observe(this.a, this.y);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfoStickerSearchListViewModel(LifecycleOwner lifecycleOwner, InterfaceC1354160lEZ repository, String str, String str2, Function1<? super InfoStickerEffect, Boolean> dataFilter) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(dataFilter, "dataFilter");
        this.a = lifecycleOwner;
        this.b = repository;
        this.c = str;
        this.d = str2;
        this.e = dataFilter;
        this.f = new MutableLiveData<>();
        this.g = new RecommendListModel(lifecycleOwner, repository, str, str2);
        C1354130lEW c1354130lEW = new C1354130lEW(lifecycleOwner, repository);
        this.h = c1354130lEW;
        this.l = "";
        this.f14087m = new MutableLiveData<>();
        this.n = new MutableLiveData<>();
        this.o = new MutableLiveData<>();
        this.p = new MutableLiveData<>();
        this.q = new MutableLiveData<>();
        this.r = new MutableLiveData<>();
        this.s = new MutableLiveData<>();
        this.f14088t = new MutableLiveData<>();
        this.u = new AObjectS166S0100000_29(this, 274);
        this.v = new AObjectS166S0100000_29(this, 276);
        this.w = new AObjectS166S0100000_29(this, 275);
        this.x = new AObjectS166S0100000_29(this, 272);
        this.y = new AObjectS166S0100000_29(this, 278);
        AObjectS166S0100000_29 aObjectS166S0100000_29 = new AObjectS166S0100000_29(this, 277);
        this.z = aObjectS166S0100000_29;
        AObjectS166S0100000_29 aObjectS166S0100000_292 = new AObjectS166S0100000_29(this, 273);
        this.A = aObjectS166S0100000_292;
        if (!this.k) {
            PersonalizedSearchListViewModel personalizedSearchListViewModel = this.i;
            if (personalizedSearchListViewModel != null) {
                personalizedSearchListViewModel.l.setValue(CommonUiState.NONE);
            }
            Jg();
            this.l = "";
            this.k = true;
        }
        c1354130lEW.b.observe(lifecycleOwner, aObjectS166S0100000_29);
        c1354130lEW.c.observe(lifecycleOwner, aObjectS166S0100000_292);
    }
}
