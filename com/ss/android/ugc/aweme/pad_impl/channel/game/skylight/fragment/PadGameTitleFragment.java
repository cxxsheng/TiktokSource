package com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.fragment;

import X.C109X;
import X.C10BR;
import X.C10DL;
import X.C810570VkC;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel;
import com.ss.android.ugc.aweme.pad_impl.channel.widget.PadBaseGridLayoutManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;

/* loaded from: classes33.dex */
public final class PadGameTitleFragment extends C10DL {
    public final Lazy I = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 499));

    @Override // X.C10DL
    public final void PV() {
    }

    @Override // X.C10DL, com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment, com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/pad_impl/channel/game/skylight/fragment/PadGameTitleFragment";
    }

    @Override // X.C10DL, com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment, com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PadGameTitleFragment";
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment
    public final String getTabName() {
        return "homepage_pad_play_game";
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final ChannelDataViewModel FV() {
        return (ChannelDataViewModel) this.I.getValue();
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final void IV() {
        final String str = this.n.LIZ;
        final Context contextLIZIZ = C810570VkC.LIZIZ(this);
        this.u = new PadBaseGridLayoutManager(str, contextLIZIZ) { // from class: com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.fragment.PadGameTitleFragment$initContainer$1
            @Override // com.ss.android.ugc.aweme.pad_impl.channel.widget.PadBaseGridLayoutManager, androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void onLayoutCompleted(RecyclerView.State state) {
                super.onLayoutCompleted(state);
                C109X.LIZLLL("PadGameTitleFragment", "onLayoutCompleted");
            }
        };
        RecyclerView recyclerView = this.w;
        if (recyclerView != null) {
            C10BR c10br = new C10BR(this.n, recyclerView, FV(), C810570VkC.LIZIZ(this));
            this.E = c10br;
            this.f11494t = c10br;
            recyclerView.setLayoutManager(this.u);
            recyclerView.setAdapter(this.f11494t);
            recyclerView.setHasFixedSize(true);
        }
    }
}
