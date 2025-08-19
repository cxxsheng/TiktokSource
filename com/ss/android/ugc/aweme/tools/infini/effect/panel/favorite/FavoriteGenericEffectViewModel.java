package com.ss.android.ugc.aweme.tools.infini.effect.panel.favorite;

import X.C0G8Q;
import X.C0GZY;
import X.C1825690xV6;
import X.C1825700xV7;
import X.C1826830xWw;
import X.C414480G6x;
import X.C422910GbO;
import X.C709000Rkl;
import X.InterfaceC709010Rkm;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectPanelActions;
import com.ss.android.ugc.aweme.sticker.generic.view.internal.viewmodel.GenericEffectListViewModel;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository;
import com.ss.android.ugc.aweme.sticker.utils.ToolsStickerLocalCache;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FavoriteGenericEffectViewModel extends GenericEffectListViewModel {
    public static final /* synthetic */ int x = 0;
    public final IStickerRepository l;

    /* renamed from: m, reason: collision with root package name */
    public int f13299m;
    public int n;
    public Pair<Long, Boolean> o;
    public LoadingEvent p;
    public final LifecycleCoroutineScope q;
    public final MutableLiveData<List<GenericEffectPanelModel>> r;
    public final MutableLiveData<List<GenericEffectPanelModel>> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<List<GenericEffectPanelModel>> f13300t;
    public final MutableLiveData<List<GenericEffectPanelModel>> u;
    public final MutableLiveData<Boolean> v;
    public final MutableLiveData<Boolean> w;

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.internal.viewmodel.GenericEffectListViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.internal.viewmodel.GenericEffectListViewModel
    public final InterfaceC709010Rkm<GenericEffectPanelModel> al1() {
        return new C1825700xV7();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class LoadingEvent {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoadingEvent[] $VALUES;
        public static final LoadingEvent CHANGE;
        public static final LoadingEvent LOAD;
        public static final LoadingEvent LOAD_MORE;
        public static final LoadingEvent NONE;

        public static EnumEntries<LoadingEvent> getEntries() {
            return $ENTRIES;
        }

        public static LoadingEvent[] values() {
            return (LoadingEvent[]) $VALUES.clone();
        }

        static {
            LoadingEvent loadingEvent = new LoadingEvent("NONE", 0);
            NONE = loadingEvent;
            LoadingEvent loadingEvent2 = new LoadingEvent("LOAD", 1);
            LOAD = loadingEvent2;
            LoadingEvent loadingEvent3 = new LoadingEvent("LOAD_MORE", 2);
            LOAD_MORE = loadingEvent3;
            LoadingEvent loadingEvent4 = new LoadingEvent("CHANGE", 3);
            CHANGE = loadingEvent4;
            LoadingEvent[] loadingEventArr = {loadingEvent, loadingEvent2, loadingEvent3, loadingEvent4};
            $VALUES = loadingEventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loadingEventArr);
        }

        public static LoadingEvent valueOf(String str) {
            return (LoadingEvent) Enum.valueOf(LoadingEvent.class, str);
        }

        public LoadingEvent(String str, int i) {
        }
    }

    public final void clearData() {
        this.n = 0;
        this.f13299m = 0;
        this.o = null;
        this.h.setValue(Unit.INSTANCE);
    }

    public final boolean cl1() {
        Pair<Long, Boolean> pair = this.o;
        if (pair != null) {
            return pair.getSecond().booleanValue();
        }
        return true;
    }

    public static GenericEffectPanelModel bl1(GenericEffectPanelModel genericEffectPanelModel) {
        if (genericEffectPanelModel instanceof C1826830xWw) {
            return new C1826830xWw(((C1826830xWw) genericEffectPanelModel).LJIIIIZZ);
        }
        if (genericEffectPanelModel instanceof C0G8Q) {
            return new C0G8Q(((C0G8Q) genericEffectPanelModel).LJIIIIZZ);
        }
        if (genericEffectPanelModel instanceof C1825690xV6) {
            C1825690xV6 c1825690xV6 = (C1825690xV6) genericEffectPanelModel;
            String fakeId = genericEffectPanelModel.LIZ;
            LiveDataWrapper.STATUS status = c1825690xV6.LJIIIZ;
            Integer num = c1825690xV6.LJIIJ;
            Intrinsics.checkNotNullParameter(fakeId, "fakeId");
            Intrinsics.checkNotNullParameter(status, "status");
            return new C1825690xV6(fakeId, status, num);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.internal.viewmodel.GenericEffectListViewModel
    public final void Zk1(List<? extends GenericEffectPanelModel> effectList) {
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        ((InterfaceC709010Rkm) this.k.getValue()).LIZ(this.f13299m, effectList);
        this.e.setValue(effectList);
        this.n++;
        this.f13299m += effectList.size();
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.internal.viewmodel.GenericEffectListViewModel, X.InterfaceC1825220xUL
    public final void requestSelectSticker(C709000Rkl<GenericEffectPanelModel> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Bundle bundle = new Bundle();
        bundle.putAll(request.LJI);
        bundle.putString("model_type", request.LIZ.LJII);
        super.requestSelectSticker(new C709000Rkl<>(request.LIZ, request.LIZIZ, request.LIZJ, request.LIZLLL, request.LJ, request.LJFF, bundle, request.LJII, request.LJIIIIZZ, request.LJIIIZ));
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.internal.viewmodel.GenericEffectListViewModel, X.InterfaceC1825220xUL
    public final void loadData(String categoryKey) {
        Object value;
        long jLongValue;
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        IGenericEffectRepository iGenericEffectRepositoryLJIJJ = this.b.LJIJJ();
        Keva keva = ToolsStickerLocalCache.LIZ;
        if (!C422910GbO.LIZ()) {
            value = CollectionsKt__CollectionsKt.emptyList();
        } else {
            value = ToolsStickerLocalCache.LIZJ.getValue();
        }
        iGenericEffectRepositoryLJIJJ.LJIIJ(value.toString());
        LoadingEvent loadingEvent = this.p;
        LoadingEvent loadingEvent2 = LoadingEvent.LOAD;
        if (loadingEvent != loadingEvent2 && loadingEvent != LoadingEvent.LOAD_MORE && loadingEvent != LoadingEvent.CHANGE && cl1()) {
            this.p = loadingEvent2;
            IGenericEffectRepository iGenericEffectRepositoryLJIJJ2 = this.b.LJIJJ();
            Pair<Long, Boolean> pair = this.o;
            if (pair != null) {
                jLongValue = pair.getFirst().longValue();
            } else {
                jLongValue = 0;
            }
            iGenericEffectRepositoryLJIJJ2.LJIIIIZZ(10, jLongValue, "");
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.internal.viewmodel.GenericEffectListViewModel
    public final void Yk1(String key, LiveDataWrapper<List<GenericEffectPanelModel>> wrapper) {
        List<GenericEffectPanelModel> value;
        C1825690xV6 c1825690xV6;
        List<GenericEffectPanelModel> value2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        LiveDataWrapper.STATUS status = wrapper.LIZIZ;
        if (status != null) {
            int i = C414480G6x.LIZ[status.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        List<GenericEffectPanelModel> list = wrapper.LIZ;
                        if (list != null) {
                            List<GenericEffectPanelModel> value3 = this.u.getValue();
                            if (value3 == null) {
                                value3 = CollectionsKt__CollectionsKt.emptyList();
                            }
                            ArrayList arrayList = new ArrayList();
                            arrayList.addAll(value3);
                            ArrayList arrayList2 = new ArrayList();
                            List<GenericEffectPanelModel> value4 = this.s.getValue();
                            if (value4 != null && !value4.isEmpty() && value3.isEmpty() && (!list.isEmpty())) {
                                arrayList2.add(new C1825690xV6("title_favorite_sticker", 6));
                            }
                            for (GenericEffectPanelModel genericEffectPanelModel : list) {
                                if (!(value3 instanceof Collection) || !value3.isEmpty()) {
                                    Iterator<T> it = value3.iterator();
                                    while (it.hasNext()) {
                                        if (Intrinsics.areEqual(((GenericEffectPanelModel) it.next()).getEffectId(), genericEffectPanelModel.getEffectId())) {
                                            break;
                                        }
                                    }
                                }
                                arrayList.add(genericEffectPanelModel);
                                arrayList2.add(genericEffectPanelModel);
                            }
                            if (this.p == LoadingEvent.LOAD) {
                                clearData();
                                ArrayList arrayList3 = new ArrayList();
                                List<GenericEffectPanelModel> value5 = this.e.getValue();
                                if (value5 == null) {
                                    value5 = CollectionsKt__CollectionsKt.emptyList();
                                }
                                arrayList3.addAll(value5);
                                arrayList3.addAll(arrayList2);
                                Zk1(arrayList3);
                            } else {
                                Zk1(arrayList2);
                            }
                            this.f13300t.setValue(arrayList);
                        }
                        if (cl1() && wrapper.LIZ != null) {
                            this.i.setValue(CommonUiState.NONE);
                            c1825690xV6 = new C1825690xV6(null, 7);
                            c1825690xV6.LIZIZ(LiveDataWrapper.STATUS.SUCCESS);
                        } else if (cl1() && wrapper.LIZ == null) {
                            if (this.n == 0 && ((value2 = this.s.getValue()) == null || value2.isEmpty())) {
                                this.i.setValue(CommonUiState.ERROR);
                                c1825690xV6 = new C1825690xV6(null, 7);
                                c1825690xV6.LIZIZ(LiveDataWrapper.STATUS.INIT);
                            } else {
                                this.i.setValue(CommonUiState.NONE);
                                c1825690xV6 = new C1825690xV6(null, 7);
                                c1825690xV6.LIZIZ(LiveDataWrapper.STATUS.ERROR);
                                c1825690xV6.LJIIJ = Integer.valueOf(R.string.__res_0x7f11306a);
                            }
                        } else {
                            this.i.setValue(CommonUiState.NONE);
                            c1825690xV6 = new C1825690xV6(null, 7);
                            c1825690xV6.LIZIZ(LiveDataWrapper.STATUS.SUCCESS);
                        }
                        this.g.setValue(c1825690xV6);
                        this.p = LoadingEvent.NONE;
                        return;
                    }
                    return;
                }
                if (this.n == 0 && ((value = this.s.getValue()) == null || value.isEmpty())) {
                    this.i.setValue(CommonUiState.ERROR);
                    C1825690xV6 c1825690xV62 = new C1825690xV6(null, 7);
                    c1825690xV62.LIZIZ(LiveDataWrapper.STATUS.INIT);
                    this.g.setValue(c1825690xV62);
                } else {
                    this.i.setValue(CommonUiState.NONE);
                    C1825690xV6 c1825690xV63 = new C1825690xV6(null, 7);
                    c1825690xV63.LIZIZ(LiveDataWrapper.STATUS.ERROR);
                    c1825690xV63.LJIIJ = Integer.valueOf(R.string.__res_0x7f11306a);
                    this.g.setValue(c1825690xV63);
                }
                this.p = LoadingEvent.NONE;
                return;
            }
            if (this.n == 0) {
                this.i.setValue(CommonUiState.LOADING);
                C1825690xV6 c1825690xV64 = new C1825690xV6(null, 7);
                c1825690xV64.LIZIZ(LiveDataWrapper.STATUS.INIT);
                this.g.setValue(c1825690xV64);
                return;
            }
            this.i.setValue(CommonUiState.NONE);
            C1825690xV6 c1825690xV65 = new C1825690xV6(null, 7);
            c1825690xV65.LIZIZ(LiveDataWrapper.STATUS.LOADING);
            this.g.setValue(c1825690xV65);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FavoriteGenericEffectViewModel(LifecycleOwner lifecycleOwner, IGenericEffectDataManager genericEffectDataManager, GenericEffectPanelActions uiAction, IStickerRepository iStickerRepository) {
        super(lifecycleOwner, genericEffectDataManager, uiAction);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(genericEffectDataManager, "genericEffectDataManager");
        Intrinsics.checkNotNullParameter(uiAction, "uiAction");
        this.l = iStickerRepository;
        this.p = LoadingEvent.NONE;
        this.q = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner);
        MutableLiveData<List<GenericEffectPanelModel>> mutableLiveData = new MutableLiveData<>();
        this.r = mutableLiveData;
        this.s = mutableLiveData;
        MutableLiveData<List<GenericEffectPanelModel>> mutableLiveData2 = new MutableLiveData<>();
        this.f13300t = mutableLiveData2;
        this.u = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        this.v = mutableLiveData3;
        this.w = mutableLiveData3;
        genericEffectDataManager.LIZIZ().LJFF().observe(lifecycleOwner, new C0GZY(new ALambdaS920S0100000_36(this, 548)));
        genericEffectDataManager.LIZIZ().LJII().observe(lifecycleOwner, new C0GZY(new ALambdaS893S0100000_9(this, 916)));
    }
}
