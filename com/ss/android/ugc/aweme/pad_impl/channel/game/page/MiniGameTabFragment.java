package com.ss.android.ugc.aweme.pad_impl.channel.game.page;

import X.C109X;
import X.C10BA;
import X.C10BR;
import X.C810570VkC;
import android.content.Context;
import android.content.res.Configuration;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment;
import com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel;
import com.ss.android.ugc.aweme.pad_impl.channel.widget.PadBaseGridLayoutManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MiniGameTabFragment extends BasePadGridTabFragment {
    public final Lazy H = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 498));

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final void OV(BreakPointClass currentWindowClass) {
        Intrinsics.checkNotNullParameter(currentWindowClass, "currentWindowClass");
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment
    public final int getLayoutResId() {
        return R.layout.__res_0x7f0d206d;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment, com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/pad_impl/channel/game/page/MiniGameTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment, com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MiniGameTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment
    public final String getTabName() {
        return "homepage_pad_play_game";
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final ChannelDataViewModel FV() {
        return (ChannelDataViewModel) this.H.getValue();
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final void BV() {
        super.BV();
        RecyclerView recyclerView = this.w;
        if (recyclerView != null) {
            recyclerView.setPadding(recyclerView.getPaddingLeft(), (int) this.A, recyclerView.getPaddingRight(), this.B);
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final void IV() {
        final String str = this.n.LIZ;
        final Context contextLIZIZ = C810570VkC.LIZIZ(this);
        this.u = new PadBaseGridLayoutManager(str, contextLIZIZ) { // from class: com.ss.android.ugc.aweme.pad_impl.channel.game.page.MiniGameTabFragment$initContainer$1
            @Override // com.ss.android.ugc.aweme.pad_impl.channel.widget.PadBaseGridLayoutManager, androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void onLayoutCompleted(RecyclerView.State state) {
                super.onLayoutCompleted(state);
                C109X.LIZLLL("MiniGameTabFragment", "onLayoutCompleted");
            }
        };
        RecyclerView recyclerView = this.w;
        if (recyclerView != null) {
            this.f11494t = new C10BR(this.n, recyclerView, FV(), C810570VkC.LIZIZ(this));
            recyclerView.setLayoutManager(this.u);
            recyclerView.setAdapter(this.f11494t);
            recyclerView.setHasFixedSize(true);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        C10BA c10ba = this.f11494t;
        if (c10ba != null) {
            c10ba.notifyDataSetChanged();
        }
    }
}
