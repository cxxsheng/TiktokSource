package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.video;

import X.C09HI;
import X.C1683170tnE;
import X.C1689230tx0;
import X.C2394709Ju;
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
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.BannerDescModuleV2;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.TrailerMuteButtonModuleV2;
import com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes20.dex */
public final class TrailerViewHolderFactoryV2 implements IBannerViewHolderFactory {
    public final Fragment LIZ;

    @Override // com.bytedance.dux.banner.IBannerViewHolderFactory
    public final String getKey() {
        return "_trailer";
    }

    public TrailerViewHolderFactoryV2(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
    }

    @Override // com.bytedance.dux.banner.IBannerViewHolderFactory
    public final BannerViewHolder newInstance(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.LIZ.getActivity() == null) {
            final View view = new View(parent.getContext());
            return new BannerViewHolder(view) { // from class: X.0hs7
                @Override // com.bytedance.dux.banner.BannerViewHolder
                public final void onBind(BannerData data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                }
            };
        }
        Fragment fragment = this.LIZ;
        C09HI c09hi = (C09HI) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C09HI.class), new ALambdaS857S0100000_26(new ALambdaS857S0100000_26(fragment, 399), 400), null).getValue();
        Fragment fragment2 = this.LIZ;
        C1689230tx0 c1689230tx0 = (C1689230tx0) FragmentViewModelLazyKt.createViewModelLazy(fragment2, Reflection.getOrCreateKotlinClass(C1689230tx0.class), new ALambdaS857S0100000_26(new ALambdaS857S0100000_26(fragment2, 401), 402), null).getValue();
        Fragment fragment3 = this.LIZ;
        LVTPlayerViewModel lVTPlayerViewModel = (LVTPlayerViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment3, Reflection.getOrCreateKotlinClass(LVTPlayerViewModel.class), new ALambdaS857S0100000_26(new ALambdaS857S0100000_26(fragment3, 403), 404), null).getValue();
        Fragment fragment4 = this.LIZ;
        FragmentViewModelLazyKt.createViewModelLazy(fragment4, Reflection.getOrCreateKotlinClass(TheaterDataVM.class), new ALambdaS857S0100000_26(new ALambdaS857S0100000_26(fragment4, 405), 406), null).getValue();
        Fragment fragment5 = this.LIZ;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C2394709Ju(fragment5, c09hi, c1689230tx0, lVTPlayerViewModel, new C1683170tnE(context, R.layout.__res_0x7f0d2377, null, new BannerTrailerPresenterV2(this.LIZ, c09hi, c1689230tx0, lVTPlayerViewModel), new ViewGroup.LayoutParams(-1, -1), CollectionsKt__CollectionsKt.listOf((Object[]) new QUIModule[]{new BannerDescModuleV2(), new TrailerMuteButtonModuleV2(this.LIZ, lVTPlayerViewModel)}), null, DPlayerScene.LVT_BANNER, 68));
    }
}
