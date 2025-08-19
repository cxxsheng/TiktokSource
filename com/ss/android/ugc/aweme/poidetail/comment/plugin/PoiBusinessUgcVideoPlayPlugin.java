package com.ss.android.ugc.aweme.poidetail.comment.plugin;

import X.C1906430zbK;
import X.C510940Ju5;
import Y.AObjectS174S0100000_37;
import Y.ASListenerS25S0100000_37;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.ss.android.ugc.aweme.newdetail.component.feed.PoiFeedScrollManager;
import com.ss.android.ugc.aweme.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiBusinessUgcVideoPlayPlugin extends PoiDetailBizContainerPlugin {
    public final boolean d = true;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 360));
    public final AObjectS174S0100000_37 f = new AObjectS174S0100000_37(this, 76);
    public final AObjectS174S0100000_37 g = new AObjectS174S0100000_37(this, 75);

    public final PoiFeedScrollManager LJIIZILJ() {
        return (PoiFeedScrollManager) this.e.getValue();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906430zbK lifeData) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        PoiFeedScrollManager poiFeedScrollManagerLJIIZILJ = LJIIZILJ();
        DitoFragment ditoFragmentLIZIZ = LIZIZ();
        if (ditoFragmentLIZIZ != null) {
            recyclerView = ditoFragmentLIZIZ.l;
        } else {
            recyclerView = null;
        }
        poiFeedScrollManagerLJIIZILJ.getClass();
        PoiFeedScrollManager.LJII(recyclerView);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILJJIL(boolean z) {
        RecyclerView recyclerView;
        if (z) {
            PoiFeedScrollManager poiFeedScrollManagerLJIIZILJ = LJIIZILJ();
            DitoFragment ditoFragmentLIZIZ = LIZIZ();
            if (ditoFragmentLIZIZ != null) {
                recyclerView = ditoFragmentLIZIZ.l;
            } else {
                recyclerView = null;
            }
            poiFeedScrollManagerLJIIZILJ.getClass();
            PoiFeedScrollManager.LJII(recyclerView);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIIIZZ(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LIZ().LJJJJZ(1, "pn_select_poi_common_tag").removeObserver(this.f);
        LIZ().LJJJJZ(1, "can_play_poi_videos").removeObserver(this.g);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJJI(C1906430zbK lifeData) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        DitoFragment ditoFragmentLIZIZ = LIZIZ();
        if (ditoFragmentLIZIZ != null && !ditoFragmentLIZIZ.isHidden()) {
            PoiFeedScrollManager poiFeedScrollManagerLJIIZILJ = LJIIZILJ();
            DitoFragment ditoFragmentLIZIZ2 = LIZIZ();
            if (ditoFragmentLIZIZ2 != null) {
                recyclerView = ditoFragmentLIZIZ2.l;
            } else {
                recyclerView = null;
            }
            poiFeedScrollManagerLJIIZILJ.LJIIIIZZ(recyclerView);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILIIL(C1906430zbK lifeData) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        DitoFragment ditoFragmentLIZIZ = LIZIZ();
        if (ditoFragmentLIZIZ != null && (recyclerView = ditoFragmentLIZIZ.l) != null) {
            recyclerView.addOnScrollListener(new ASListenerS25S0100000_37(this, 18));
        }
        LIZ().LJJJJZ(1, "can_play_poi_videos").observeForever(this.g);
        LJ().g.LJJJJZ(1, "event_on_play_video").observeForever(new C510940Ju5(new ALambdaS921S0100000_37(this, 441)));
        LIZ().LJJJJZ(1, "pn_select_poi_common_tag").observeForever(this.f);
    }
}
