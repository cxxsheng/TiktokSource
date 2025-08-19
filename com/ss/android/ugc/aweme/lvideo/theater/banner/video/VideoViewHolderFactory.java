package com.ss.android.ugc.aweme.lvideo.theater.banner.video;

import X.C09HI;
import X.C1683170tnE;
import X.C2394009Jn;
import X.C2394809Jv;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.bytedance.dux.banner.BannerData;
import com.bytedance.dux.banner.BannerViewHolder;
import com.bytedance.dux.banner.IBannerViewHolderFactory;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lvideo.theater.banner.common.BannerDescModule;
import com.ss.android.ugc.aweme.lvideo.theater.banner.common.MuteButtonModule;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes45.dex */
public final class VideoViewHolderFactory implements IBannerViewHolderFactory {
    public final Fragment LIZ;

    @Override // com.bytedance.dux.banner.IBannerViewHolderFactory
    public final String getKey() {
        return "_video";
    }

    public VideoViewHolderFactory(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
    }

    @Override // com.bytedance.dux.banner.IBannerViewHolderFactory
    public final BannerViewHolder newInstance(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.LIZ.getActivity() == null) {
            final View view = new View(parent.getContext());
            return new BannerViewHolder(view) { // from class: X.09KC
                @Override // com.bytedance.dux.banner.BannerViewHolder
                public final void onBind(BannerData data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                }
            };
        }
        Fragment fragment = this.LIZ;
        C09HI c09hi = (C09HI) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C09HI.class), new ALambdaS845S0100000_14(new ALambdaS835S0100000_4(fragment, 509), (Function0<Unit>) 932), null).getValue();
        Fragment fragment2 = this.LIZ;
        C2394009Jn c2394009Jn = (C2394009Jn) FragmentViewModelLazyKt.createViewModelLazy(fragment2, Reflection.getOrCreateKotlinClass(C2394009Jn.class), new ALambdaS845S0100000_14(new ALambdaS835S0100000_4(fragment2, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR), (Function0<Unit>) 933), null).getValue();
        Fragment fragment3 = this.LIZ;
        LVTPlayerViewModel lVTPlayerViewModel = (LVTPlayerViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment3, Reflection.getOrCreateKotlinClass(LVTPlayerViewModel.class), new ALambdaS845S0100000_14(new ALambdaS835S0100000_4(fragment3, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME), (Function0<Unit>) 934), null).getValue();
        Fragment fragment4 = this.LIZ;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C2394809Jv(fragment4, c09hi, c2394009Jn, new C1683170tnE(context, R.layout.__res_0x7f0d2377, null, new BannerVideoPresenter(this.LIZ, c09hi, c2394009Jn, lVTPlayerViewModel), new ViewGroup.LayoutParams(-1, -1), CollectionsKt__CollectionsKt.listOf((Object[]) new QUIModule[]{new BannerDescModule(), new MuteButtonModule(this.LIZ, lVTPlayerViewModel)}), null, DPlayerScene.LVT_BANNER, 68));
    }
}
