package com.ss.android.ugc.aweme.sticker.generic.search.view;

import X.C0G6P;
import X.C1825330xUW;
import X.C1825580xUv;
import X.C1826370xWC;
import X.InterfaceC1825430xUg;
import Y.AObjectS173S0100000_36;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Required;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.sticker.utils.StickerIconLoadListener;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter;
import com.ss.android.ugc.aweme.sticker.view.internal.search.AbstractSearchViewContainer;
import com.ss.android.ugc.aweme.sticker.view.internal.search.AbstractSearchViewContainer$initRecyclerView$stickerLayoutManager$1;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class SearchGenericEffectViewContainer extends AbstractSearchViewContainer<GenericEffectPanelModel> {
    public final IGenericEffectDataManager H0;
    public final FragmentActivity V;
    public final LifecycleOwner W;

    /* renamed from: X, reason: collision with root package name */
    public final GenericEffectDependency$Required f12767X;

    /* renamed from: Y, reason: collision with root package name */
    public final InterfaceC1825430xUg<GenericEffectPanelModel> f12768Y;
    public final Function0<Unit> Z;

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.search.AbstractSearchViewContainer
    public final boolean LJJIIZI() {
        return LJJIJ(null);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.search.AbstractSearchViewContainer
    public final List<Pair<String, Long>> LIZIZ() {
        return this.f12767X.LIZIZ.LJIJ.invoke();
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.search.AbstractSearchViewContainer
    public final void LJIL() {
        this.H0.stickerChanges().LIZ().observe(this.W, new AObjectS173S0100000_36(this, 83));
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.search.AbstractSearchViewContainer
    public final StickerAdapter LJIIIIZZ(AbstractSearchViewContainer$initRecyclerView$stickerLayoutManager$1 layoutManager) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        FragmentActivity fragmentActivity = this.V;
        LifecycleOwner lifecycleOwner = this.W;
        IGenericEffectDataManager iGenericEffectDataManager = this.H0;
        GenericEffectDependency$Required genericEffectDependency$Required = this.f12767X;
        C1825580xUv c1825580xUv = new C1825580xUv(fragmentActivity, lifecycleOwner, iGenericEffectDataManager, genericEffectDependency$Required.LIZIZ, this.f12768Y, genericEffectDependency$Required.LIZLLL, this.C, new ALambdaS867S0100000_36(this, 853));
        StickerIconLoadListener stickerIconLoadListener = StickerIconLoadListener.LIZ;
        IStickerMob iStickerMob = this.f12767X.LIZJ;
        IGenericEffectDataManager iGenericEffectDataManager2 = this.H0;
        stickerIconLoadListener.getClass();
        c1825580xUv.r = StickerIconLoadListener.LIZ(layoutManager, "", "", iStickerMob, iGenericEffectDataManager2);
        return c1825580xUv;
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.search.AbstractSearchViewContainer
    public final void LJJIFFI(C1825330xUW<GenericEffectPanelModel> data) {
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        StickerAdapter<GenericEffectPanelModel> stickerAdapterLJIIJJI = LJIIJJI();
        Intrinsics.checkNotNull(stickerAdapterLJIIJJI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.generic.search.adapter.SearchGenericEffectAdapter");
        C1825580xUv c1825580xUv = (C1825580xUv) stickerAdapterLJIIJJI;
        c1825580xUv.getClass();
        if (data.LIZ) {
            str = "recommend";
        } else {
            str = "search";
        }
        c1825580xUv.n = str;
        c1825580xUv.o = data.LIZJ;
        c1825580xUv.p = data.LIZLLL;
        Iterator<T> it = data.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
        c1825580xUv.setData(data.LIZIZ);
    }

    public final boolean LJJIJ(GenericEffectPanelModel genericEffectPanelModel) {
        if (genericEffectPanelModel != null || (genericEffectPanelModel = this.H0.getCurrentEffect()) != null) {
            Iterator<T> it = LJIIJJI().d.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((GenericEffectPanelModel) it.next()).LIZ, genericEffectPanelModel.LIZ)) {
                    if (LJII().getVisibility() == 0) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.search.AbstractSearchViewContainer
    public final void LJJIIJZLJL(String keyword, boolean z, boolean z2, boolean z3, boolean z4) {
        String effectId;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        InterfaceC1825430xUg<GenericEffectPanelModel> interfaceC1825430xUg = this.f12768Y;
        String str = this.H0.getConfigure().LIZ;
        Pair[] pairArr = new Pair[1];
        GenericEffectPanelModel currentEffect = this.H0.getCurrentEffect();
        if (currentEffect == null || (effectId = currentEffect.getEffectId()) == null) {
            effectId = "";
        }
        pairArr[0] = TuplesKt.to("effect_id", effectId);
        interfaceC1825430xUg.Jw0(new C0G6P(str, keyword, MapsKt__MapsKt.mutableMapOf(pairArr), z, z2, z3, z4));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchGenericEffectViewContainer(FragmentActivity activity, LifecycleOwner lifecycleOwner, View contentView, GenericEffectDependency$Required requiredDependency, InterfaceC1825430xUg<GenericEffectPanelModel> searchListViewModel, int i, int i2, C1826370xWC stickerViewConfigure, Function0<Unit> function0) {
        super(activity, lifecycleOwner, contentView, searchListViewModel, i, i2, stickerViewConfigure, function0);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(searchListViewModel, "searchListViewModel");
        Intrinsics.checkNotNullParameter(stickerViewConfigure, "stickerViewConfigure");
        this.V = activity;
        this.W = lifecycleOwner;
        this.f12767X = requiredDependency;
        this.f12768Y = searchListViewModel;
        this.Z = function0;
        this.H0 = requiredDependency.LIZ;
        LJIJ();
        LJIILL();
        LJIILIIL();
        LJIILJJIL();
        LJIIZILJ();
        LJIILLIIL();
    }
}
