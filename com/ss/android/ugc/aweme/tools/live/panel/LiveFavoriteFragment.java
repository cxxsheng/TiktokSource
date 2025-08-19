package com.ss.android.ugc.aweme.tools.live.panel;

import X.C1825230xUM;
import X.C414600G7j;
import X.C427150GiE;
import X.C702950Rb0;
import X.C703340Rbd;
import X.InterfaceC707860Riv;
import Y.AObjectS166S0100000_29;
import Y.AObjectS173S0100000_36;
import Y.ASListenerS19S0100000_29;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class LiveFavoriteFragment extends AbstractStickerFragment<C1825230xUM> {
    public int p;
    public String q;
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1082));

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/tools/live/panel/LiveFavoriteFragment";
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveFavoriteFragment";
    }

    public final InterfaceC707860Riv CV() {
        return (InterfaceC707860Riv) this.r.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment
    public final void xV() {
        InterfaceC707860Riv interfaceC707860RivCV = CV();
        String str = this.q;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoryKey");
            str = null;
        }
        interfaceC707860RivCV.loadData(str);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment
    public final RecyclerView AV(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        RecyclerView recyclerViewAV = super.AV(root);
        recyclerViewAV.setRecycledViewPool(null);
        return recyclerViewAV;
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment
    public final C703340Rbd BV(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        C703340Rbd c703340RbdBV = super.BV(root);
        c703340RbdBV.LIZ(CommonUiState.EMPTY, new ALambdaS913S0100000_29(this, 1125));
        return c703340RbdBV;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        EffectCategoryModel effectCategoryModel;
        super.onActivityCreated(bundle);
        if (getActivity() == null || !vV() || (effectCategoryModel = (EffectCategoryModel) CollectionsKt___CollectionsKt.getOrNull(C414600G7j.LIZIZ(getStickerDataManager().LJJIJIIJIL().LJIIIZ()), getPosition())) == null) {
            return;
        }
        effectCategoryModel.getName();
        this.q = effectCategoryModel.getKey();
        if (getRecyclerView().getAdapter() == null) {
            this.f = new C1825230xUM(getStickerDataManager(), getTagHandler(), CV(), getRequiredDependency().LJFF.LJII);
            getRecyclerView().setAdapter(this.f);
        } else {
            RecyclerView.Adapter adapter = getRecyclerView().getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.live.panel.LiveFavoriteStickerAdapter");
            this.f = (ADAPTER) adapter;
        }
        getStickerDataManager().stickerChanges().LIZ().observe(this, new AObjectS173S0100000_36(this, 113));
        CV().LJIILIIL().observe(this, new AObjectS173S0100000_36(this, 114));
        CV().getRawData().observe(this, new AObjectS173S0100000_36(this, 115));
        CV().getListData().observe(this, new AObjectS173S0100000_36(this, 116));
        LiveData<C702950Rb0<Effect>> liveDataFK = CV().fK();
        if (liveDataFK != null) {
            liveDataFK.observe(this, new AObjectS173S0100000_36(this, 117));
        }
        CV().ax().observe(this, new AObjectS166S0100000_29(this, 234));
        xV();
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        getRecyclerView().setPadding(getRecyclerView().getPaddingLeft(), getRecyclerView().getPaddingTop() + C427150GiE.LIZIZ(view.getContext(), 5.0d), getRecyclerView().getPaddingRight(), getRecyclerView().getPaddingBottom());
        getRecyclerView().addOnScrollListener(new ASListenerS19S0100000_29(this, 24));
    }
}
