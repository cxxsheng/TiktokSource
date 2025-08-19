package com.bytedance.android.xr.business.effect.panel.view;

import X.C1814920xDj;
import X.C1818740xJt;
import X.C1818770xJw;
import X.C1822360xPj;
import X.C1823050xQq;
import X.C709000Rkl;
import X.InterfaceC691960QyN;
import X.InterfaceC700130RRo;
import X.InterfaceC708930Rke;
import Y.AObjectS111S1100000_36;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.xr.interaction.model.XRStickerState;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.FavoriteStickerListViewModel;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XRFavoriteStickerViewModel extends FavoriteStickerListViewModel {
    public C1818770xJw p;
    public Function0<Boolean> q;
    public long r;
    public C1818740xJt s;

    /* renamed from: t, reason: collision with root package name */
    public String f7360t;
    public final MutableLiveData<Map<String, XRStickerState>> u;
    public final MutableLiveData<Pair<Effect, XRStickerState>> v;

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.FavoriteStickerListViewModel, X.C707800Rip, com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C707800Rip, X.InterfaceC1825220xUL
    public final void loadData(String categoryKey) {
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        getListDataInternal().observe(getLifecycleOwner(), new AObjectS111S1100000_36(this, categoryKey, 0));
        super.loadData(categoryKey);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel, X.InterfaceC1825220xUL
    public final void requestSelectSticker(C709000Rkl<Effect> request) {
        Function1<? super Function0<Unit>, Unit> function1;
        Intrinsics.checkNotNullParameter(request, "request");
        ALambdaS561S0200000_36 aLambdaS561S0200000_36 = new ALambdaS561S0200000_36((C709000Rkl) request, (C709000Rkl<Effect>) this, (XRFavoriteStickerViewModel) 11);
        C1814920xDj.LIZ.getClass();
        if (C1814920xDj.LIZ()) {
            C1818740xJt c1818740xJt = this.s;
            if (c1818740xJt != null && (function1 = c1818740xJt.LJ) != null) {
                function1.invoke(new ALambdaS867S0100000_36(aLambdaS561S0200000_36, (Function0<Unit>) 45));
            }
        } else {
            aLambdaS561S0200000_36.invoke();
        }
        el1(request.LIZ, XRStickerState.LOADING);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel
    public final Pair<CommonDataState, Integer> getStateOrUnknown(Effect data) {
        int i;
        XRStickerState xRStickerState;
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.q.invoke().booleanValue()) {
            Map<String, XRStickerState> value = this.u.getValue();
            if (value != null && (xRStickerState = value.get(data.getEffectId())) != null) {
                i = C1823050xQq.LIZ[xRStickerState.ordinal()];
            } else {
                i = -1;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return TuplesKt.to(CommonDataState.UNKNOWN, 0);
                    }
                    return TuplesKt.to(CommonDataState.DOWNLOAD_SUCCESS, 0);
                }
                return TuplesKt.to(CommonDataState.DOWNLOADING, 0);
            }
            return TuplesKt.to(CommonDataState.NOT_DOWNLOAD, 0);
        }
        return super.getStateOrUnknown(data);
    }

    public final void el1(Effect effect, XRStickerState state) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(state, "state");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(effect.getEffectId(), state);
        C1822360xPj.LJ(this.u, linkedHashMap);
        C1822360xPj.LJ(this.v, new Pair(effect, state));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XRFavoriteStickerViewModel(StickerCategoryFragment lifecycleOwner, InterfaceC700130RRo stickerDataManager, InterfaceC691960QyN clickController, InterfaceC708930Rke tagHandler) {
        super(lifecycleOwner, stickerDataManager, clickController, tagHandler);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(clickController, "clickController");
        Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
        this.q = AFLambdaS334S0000000_36.get$arr$(72);
        this.r = -1L;
        this.u = new MutableLiveData<>();
        this.v = new MutableLiveData<>();
    }
}
