package com.ss.android.ugc.aweme.sticker.generic.search;

import X.AbstractC1825360xUZ;
import X.C0G6P;
import X.C1825330xUW;
import X.C1825370xUa;
import X.C705340Rer;
import X.InterfaceC709010Rkm;
import Y.AObjectS149S0100000_9;
import Y.AObjectS173S0100000_36;
import Y.AObjectS354S0200000_36;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectPanelActions;
import com.ss.android.ugc.aweme.sticker.generic.view.internal.viewmodel.GenericEffectListViewModel;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchPropMobEvent;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class SearchGenericEffectViewModel extends GenericEffectListViewModel implements ISearchGenericEffectViewModel {
    public final MutableLiveData<C1825330xUW<GenericEffectPanelModel>> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Triple<String, String, List<Pair<String, Long>>>> f12765m;
    public final MutableLiveData<SearchPropMobEvent> n;
    public final MutableLiveData<String> o;
    public C0G6P p;
    public long q;
    public final MutableLiveData<Boolean> r;
    public final MutableLiveData<String> s;

    /* renamed from: t, reason: collision with root package name */
    public AbstractC1825360xUZ f12766t;
    public final MutableLiveData u;
    public final MutableLiveData v;
    public final MutableLiveData w;
    public final MutableLiveData x;
    public boolean y;

    public SearchGenericEffectViewModel() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.internal.viewmodel.GenericEffectListViewModel, X.InterfaceC1825220xUL
    public final void loadData(String categoryKey) {
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.internal.viewmodel.GenericEffectListViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1825430xUg
    public final MutableLiveData G3() {
        return this.s;
    }

    @Override // X.InterfaceC1825430xUg
    public final LiveData<String> QZ() {
        return this.x;
    }

    @Override // X.InterfaceC1825430xUg
    public final AbstractC1825360xUZ U41() {
        return this.f12766t;
    }

    @Override // X.InterfaceC1825430xUg
    public final MutableLiveData b51() {
        return this.u;
    }

    @Override // X.InterfaceC1825430xUg
    public final LiveData<SearchPropMobEvent> getMobData() {
        return this.w;
    }

    @Override // X.InterfaceC1825430xUg
    public final LiveData<Triple<String, String, List<Pair<String, Long>>>> hE0() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.internal.viewmodel.GenericEffectListViewModel
    public final InterfaceC709010Rkm<GenericEffectPanelModel> al1() {
        return new InterfaceC709010Rkm<GenericEffectPanelModel>() { // from class: X.03C8
            public final HashMap<String, Integer> LIZ = new HashMap<>();

            @Override // X.InterfaceC709010Rkm
            public final int Zg(GenericEffectPanelModel genericEffectPanelModel) {
                String effectId;
                Integer num;
                GenericEffectPanelModel genericEffectPanelModel2 = genericEffectPanelModel;
                if (genericEffectPanelModel2 != null && (effectId = genericEffectPanelModel2.getEffectId()) != null && effectId.length() != 0 && (num = this.LIZ.get(genericEffectPanelModel2.getEffectId())) != null) {
                    return num.intValue();
                }
                return -1;
            }

            @Override // X.InterfaceC709010Rkm
            public final void LIZ(int i, List list) {
                Intrinsics.checkNotNullParameter(list, "list");
                if (list.isEmpty()) {
                    this.LIZ.clear();
                    return;
                }
                int i2 = 0;
                for (Object obj : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    int i4 = i2 + i;
                    String effectId = ((GenericEffectPanelModel) obj).getEffectId();
                    if (effectId != null && effectId.length() > 0) {
                        this.LIZ.put(effectId, Integer.valueOf(i4));
                    }
                    i2 = i3;
                }
            }
        };
    }

    @Override // X.InterfaceC1825430xUg
    public final void wn() {
        this.s.setValue("");
        C1825370xUa c1825370xUa = C1825370xUa.LIZ;
        Intrinsics.checkNotNullParameter(c1825370xUa, "<set-?>");
        this.f12766t = c1825370xUa;
    }

    @Override // X.InterfaceC1825430xUg
    public final void dd0(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.s.setValue(keyword);
    }

    @Override // X.InterfaceC1825430xUg
    public final void setEnterMethod(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.o.setValue(enterMethod);
    }

    @Override // X.InterfaceC1825430xUg
    public final void Jw0(C0G6P request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.s.setValue(request.LIZJ);
        this.p = request;
        this.q = System.currentTimeMillis();
        this.b.LJIJJ().LJII(request);
    }

    public final void bl1(String str) {
        String effectId;
        IGenericEffectRepository iGenericEffectRepositoryLJIJJ = this.b.LJIJJ();
        GenericEffectPanelModel currentEffect = this.b.getCurrentEffect();
        if (currentEffect == null || (effectId = currentEffect.getEffectId()) == null) {
            effectId = "";
        }
        MapsKt__MapsJVMKt.mapOf(TuplesKt.to("from_id", effectId));
        iGenericEffectRepositoryLJIJJ.LJIIIZ();
        System.currentTimeMillis();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchGenericEffectViewModel(LifecycleOwner lifecycleOwner, IGenericEffectDataManager genericEffectDataManager, GenericEffectPanelActions uiAction, C705340Rer c705340Rer, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        super(lifecycleOwner, genericEffectDataManager, uiAction);
        c705340Rer = (i & 8) != 0 ? null : c705340Rer;
        z = (i & 16) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(genericEffectDataManager, "genericEffectDataManager");
        Intrinsics.checkNotNullParameter(uiAction, "uiAction");
        MutableLiveData<C1825330xUW<GenericEffectPanelModel>> mutableLiveData = new MutableLiveData<>();
        this.l = mutableLiveData;
        MutableLiveData<Triple<String, String, List<Pair<String, Long>>>> mutableLiveData2 = new MutableLiveData<>();
        this.f12765m = mutableLiveData2;
        new MutableLiveData();
        new MutableLiveData();
        MutableLiveData<SearchPropMobEvent> mutableLiveData3 = new MutableLiveData<>();
        this.n = mutableLiveData3;
        MutableLiveData<String> mutableLiveData4 = new MutableLiveData<>();
        this.o = mutableLiveData4;
        this.r = new MutableLiveData<>();
        this.s = new MutableLiveData<>();
        this.f12766t = C1825370xUa.LIZ;
        this.u = mutableLiveData;
        this.v = mutableLiveData2;
        this.w = mutableLiveData3;
        this.x = mutableLiveData4;
        genericEffectDataManager.LIZIZ().LJI().observe(lifecycleOwner, new AObjectS173S0100000_36(this, 79));
        genericEffectDataManager.LIZIZ().LIZJ().observe(lifecycleOwner, new AObjectS149S0100000_9(this, 19));
        if (z) {
            if (c705340Rer != null) {
                c705340Rer.observe(lifecycleOwner, new AObjectS354S0200000_36(this, genericEffectDataManager, 0));
                return;
            }
            return;
        }
        bl1(genericEffectDataManager.getConfigure().LIZ);
    }
}
