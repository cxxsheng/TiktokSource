package com.ss.android.ugc.aweme.sticker.view.internal.search;

import X.AbstractC1825360xUZ;
import X.C0G6P;
import X.C1825330xUW;
import X.C1825370xUa;
import X.C1825380xUb;
import X.C1825390xUc;
import X.C1826940xX7;
import X.C373760EeJ;
import X.C695640RAh;
import X.C705340Rer;
import X.C707800Rip;
import X.InterfaceC1825450xUi;
import X.InterfaceC691960QyN;
import X.InterfaceC700130RRo;
import X.InterfaceC708930Rke;
import X.InterfaceC709010Rkm;
import Y.AObjectS120S0300000_9;
import Y.AObjectS149S0100000_9;
import Y.AObjectS173S0100000_36;
import Y.AObjectS354S0200000_36;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerSearchSugRepo;
import com.ss.android.ugc.aweme.sticker.repository.api.StickerSugResponse;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.SearchEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.net.SearchEffectResponseV2;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class SearchStickerViewModel extends C707800Rip implements InterfaceC1825450xUi {
    public AbstractC1825360xUZ A;
    public final MutableLiveData B;
    public final MutableLiveData C;
    public final MutableLiveData D;
    public final MutableLiveData E;
    public final MutableLiveData F;
    public boolean G;
    public final IStickerSearchSugRepo p;
    public final MutableLiveData<C1825330xUW<Effect>> q;
    public final MutableLiveData<Triple<String, String, List<Pair<String, Long>>>> r;
    public final MutableLiveData<StickerSugResponse> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<SearchPropMobEvent> f12867t;
    public final MutableLiveData<C373760EeJ<Effect>> u;
    public final MutableLiveData<String> v;
    public C0G6P w;
    public long x;
    public final MutableLiveData<Boolean> y;
    public final MutableLiveData<String> z;

    @Override // X.C707800Rip, X.InterfaceC1825220xUL
    public void loadData(String categoryKey) {
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
    }

    @Override // X.C707800Rip, com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1825430xUg
    public final MutableLiveData G3() {
        return this.z;
    }

    @Override // X.InterfaceC1825430xUg
    public final LiveData<String> QZ() {
        return this.F;
    }

    @Override // X.InterfaceC1825430xUg
    public final AbstractC1825360xUZ U41() {
        return this.A;
    }

    @Override // X.InterfaceC1825430xUg
    public final MutableLiveData Up() {
        return this.E;
    }

    @Override // X.InterfaceC1825430xUg
    public final MutableLiveData b51() {
        return this.B;
    }

    @Override // X.InterfaceC1825430xUg
    public final LiveData<SearchPropMobEvent> getMobData() {
        return this.D;
    }

    @Override // X.InterfaceC1825430xUg
    public final LiveData<Triple<String, String, List<Pair<String, Long>>>> hE0() {
        return this.C;
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel
    public final InterfaceC709010Rkm<Effect> Zk1() {
        return new InterfaceC709010Rkm<Effect>() { // from class: X.03C7
            public final HashMap<String, Integer> LIZ = new HashMap<>();

            @Override // X.InterfaceC709010Rkm
            public final int Zg(Effect effect) {
                Integer num;
                Effect effect2 = effect;
                if (effect2 != null && (num = this.LIZ.get(effect2.getId())) != null) {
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
                    this.LIZ.put(((Effect) obj).getId(), Integer.valueOf(i2 + i));
                    i2 = i3;
                }
            }
        };
    }

    @Override // X.InterfaceC1825430xUg
    public final void wn() {
        this.z.setValue("");
        C1825370xUa c1825370xUa = C1825370xUa.LIZ;
        Intrinsics.checkNotNullParameter(c1825370xUa, "<set-?>");
        this.A = c1825370xUa;
    }

    @Override // X.InterfaceC1825430xUg
    public final void dd0(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.z.setValue(keyword);
    }

    @Override // X.InterfaceC1825430xUg
    public final void setEnterMethod(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.v.setValue(enterMethod);
    }

    public void Jw0(C0G6P request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.z.setValue(request.LIZJ);
        this.w = request;
        this.x = System.currentTimeMillis();
        getStickerDataManager().LJJIJIIJIL().LJII(request);
    }

    public final void el1(String str) {
        String effectId;
        IStickerRepository iStickerRepositoryLJJIJIIJIL = getStickerDataManager().LJJIJIIJIL();
        Effect currentEffect = getStickerDataManager().getCurrentEffect();
        if (currentEffect == null || (effectId = currentEffect.getEffectId()) == null) {
            effectId = "";
        }
        iStickerRepositoryLJJIJIIJIL.LJIL(str, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("effect_id", effectId)));
        System.currentTimeMillis();
    }

    public void dl1(LiveDataWrapper<SearchEffectResponseV2> wrapper) {
        List<Effect> effectList;
        SearchEffectModel data;
        String search_id;
        boolean zAreEqual;
        String search_id2;
        String str;
        String search_id3;
        String search_id4;
        SearchEffectModel data2;
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        SearchEffectResponseV2 searchEffectResponseV2 = wrapper.LIZ;
        if (searchEffectResponseV2 != null && (data2 = searchEffectResponseV2.getData()) != null) {
            effectList = data2.getEffectList();
        } else {
            effectList = null;
        }
        List listLIZ = C695640RAh.LIZ(effectList);
        if (listLIZ == null) {
            listLIZ = new ArrayList();
        }
        if (this.n) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZ) {
                if (!((Effect) obj).isBusiness()) {
                    arrayList.add(obj);
                }
            }
            listLIZ = arrayList;
        }
        String str2 = "0";
        if (searchEffectResponseV2 != null && searchEffectResponseV2.getStatus_code() == 0) {
            this.i.setValue(CommonUiState.NONE);
            Effect currentEffect = getStickerDataManager().getCurrentEffect();
            List<? extends Effect> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZ);
            if (currentEffect != null) {
                Iterator<T> it = mutableList.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    int i2 = i + 1;
                    if (Intrinsics.areEqual(((Effect) it.next()).getEffectId(), currentEffect.getEffectId())) {
                        mutableList.remove(i);
                        mutableList.add(0, currentEffect);
                        break;
                    }
                    i = i2;
                }
            }
            bl1(mutableList);
            SearchEffectModel data3 = searchEffectResponseV2.getData();
            if (data3 != null) {
                zAreEqual = Intrinsics.areEqual(data3.getUse_hot(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            String str3 = "";
            if (zAreEqual) {
                MutableLiveData<C1825330xUW<Effect>> mutableLiveData = this.q;
                SearchEffectModel data4 = searchEffectResponseV2.getData();
                if (data4 == null || (search_id4 = data4.getSearch_id()) == null) {
                    search_id4 = "0";
                }
                String value = this.z.getValue();
                if (value != null) {
                    str3 = value;
                }
                mutableLiveData.setValue(new C1825330xUW<>(search_id4, str3, mutableList, true));
                C0G6P c0g6p = this.w;
                if (c0g6p != null && c0g6p.LJIIIIZZ) {
                    this.y.setValue(Boolean.TRUE);
                }
                C1825390xUc c1825390xUc = C1825390xUc.LIZ;
                Intrinsics.checkNotNullParameter(c1825390xUc, "<set-?>");
                this.A = c1825390xUc;
            } else {
                MutableLiveData<C1825330xUW<Effect>> mutableLiveData2 = this.q;
                SearchEffectModel data5 = searchEffectResponseV2.getData();
                if (data5 == null || (search_id2 = data5.getSearch_id()) == null) {
                    search_id2 = "0";
                }
                String value2 = this.z.getValue();
                if (value2 != null) {
                    str3 = value2;
                }
                mutableLiveData2.setValue(new C1825330xUW<>(search_id2, str3, mutableList, false));
                C1825380xUb c1825380xUb = C1825380xUb.LIZ;
                Intrinsics.checkNotNullParameter(c1825380xUb, "<set-?>");
                this.A = c1825380xUb;
            }
            C0G6P c0g6p2 = this.w;
            if (c0g6p2 != null) {
                if (c0g6p2.LJI) {
                    str = "search_rec";
                } else if (c0g6p2.LJIIIZ) {
                    str = "click_keyboard";
                } else if (c0g6p2.LJIIIIZZ) {
                    str = "search_button";
                } else if (c0g6p2.LJIIJ) {
                    str = "sug";
                } else {
                    str = "search_immediate";
                }
                SearchEffectModel data6 = searchEffectResponseV2.getData();
                if (data6 == null || (search_id3 = data6.getSearch_id()) == null) {
                    search_id3 = "0";
                }
                SearchEffectModel data7 = searchEffectResponseV2.getData();
                if (data7 == null || !Intrinsics.areEqual(data7.getUse_hot(), Boolean.TRUE)) {
                    str2 = ProfileManager.VERSION;
                }
                this.f12867t.setValue(new C1826940xX7(str, c0g6p2.LIZJ, search_id3, str2, String.valueOf(System.currentTimeMillis() - this.x)));
            }
            SearchEffectModel data8 = searchEffectResponseV2.getData();
            if (data8 != null) {
                data8.setEffectList(mutableList);
                return;
            }
            return;
        }
        this.i.setValue(CommonUiState.ERROR);
        C0G6P c0g6p3 = this.w;
        if (c0g6p3 == null) {
            return;
        }
        if (searchEffectResponseV2 != null && (data = searchEffectResponseV2.getData()) != null && (search_id = data.getSearch_id()) != null) {
            str2 = search_id;
        }
        this.f12867t.setValue(new C1826940xX7("", c0g6p3.LIZJ, str2, "0", String.valueOf(System.currentTimeMillis() - this.x)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchStickerViewModel(LifecycleOwner lifecycleOwner, InterfaceC700130RRo stickerDataManager, InterfaceC691960QyN clickController, InterfaceC708930Rke tagHandler, C705340Rer<Boolean> c705340Rer, boolean z, boolean z2, IStickerSearchSugRepo iStickerSearchSugRepo) {
        super(lifecycleOwner, stickerDataManager, clickController, tagHandler, null, z2, 16);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(clickController, "clickController");
        Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
        this.p = iStickerSearchSugRepo;
        MutableLiveData<C1825330xUW<Effect>> mutableLiveData = new MutableLiveData<>();
        this.q = mutableLiveData;
        MutableLiveData<Triple<String, String, List<Pair<String, Long>>>> mutableLiveData2 = new MutableLiveData<>();
        this.r = mutableLiveData2;
        this.s = new MutableLiveData<>();
        new MutableLiveData();
        MutableLiveData<SearchPropMobEvent> mutableLiveData3 = new MutableLiveData<>();
        this.f12867t = mutableLiveData3;
        this.u = new MutableLiveData<>();
        MutableLiveData<String> mutableLiveData4 = new MutableLiveData<>();
        this.v = mutableLiveData4;
        MutableLiveData<Boolean> mutableLiveData5 = new MutableLiveData<>();
        this.y = mutableLiveData5;
        this.z = new MutableLiveData<>();
        this.A = C1825370xUa.LIZ;
        this.B = mutableLiveData;
        this.C = mutableLiveData2;
        this.D = mutableLiveData3;
        this.E = mutableLiveData5;
        this.F = mutableLiveData4;
        stickerDataManager.LJJIJIIJIL().LJIIIZ().LJII().observe(lifecycleOwner, new AObjectS173S0100000_36(this, 106));
        stickerDataManager.LJJIJIIJIL().LJIIIZ().LIZJ().observe(lifecycleOwner, new AObjectS149S0100000_9(this, 22));
        stickerDataManager.LJJIJIIJIL().LJIIIZ().LJIIJ().observe(lifecycleOwner, new AObjectS173S0100000_36(this, 107));
        stickerDataManager.LJJIJIIJIL().LJIIIZ().LJIJ(false, true, null, false, null, false).observe(lifecycleOwner, new AObjectS120S0300000_9(stickerDataManager, lifecycleOwner, this, 0));
        if (z) {
            if (c705340Rer != null) {
                c705340Rer.observe(lifecycleOwner, new AObjectS354S0200000_36(this, stickerDataManager, 1));
                return;
            }
            return;
        }
        el1(stickerDataManager.getConfigure().LIZ);
    }
}
