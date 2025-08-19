package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.record;

import X.C09HI;
import X.C09HY;
import X.C1689230tx0;
import X.C941340aUj;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.bytedance.dux.banner.BannerData;
import com.bytedance.dux.banner.BannerViewHolder;
import com.bytedance.dux.banner.IBannerViewHolderFactory;
import com.ss.android.ugc.aweme.exp.LVTheaterLargeFontAdaptationExp;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes20.dex */
public final class RecordViewHolderFactory implements IBannerViewHolderFactory {
    public final Fragment LIZ;

    @Override // com.bytedance.dux.banner.IBannerViewHolderFactory
    public final String getKey() {
        return "_record";
    }

    public RecordViewHolderFactory(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
    }

    @Override // com.bytedance.dux.banner.IBannerViewHolderFactory
    public final BannerViewHolder newInstance(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Fragment fragment = this.LIZ;
        C941340aUj c941340aUj = null;
        LVTPlayerViewModel lVTPlayerViewModel = (LVTPlayerViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(LVTPlayerViewModel.class), new ALambdaS857S0100000_26(new ALambdaS857S0100000_26(fragment, 391), 392), null).getValue();
        Fragment fragment2 = this.LIZ;
        C09HI c09hi = (C09HI) FragmentViewModelLazyKt.createViewModelLazy(fragment2, Reflection.getOrCreateKotlinClass(C09HI.class), new ALambdaS857S0100000_26(new ALambdaS857S0100000_26(fragment2, 393), 394), null).getValue();
        Fragment fragment3 = this.LIZ;
        C1689230tx0 c1689230tx0 = (C1689230tx0) FragmentViewModelLazyKt.createViewModelLazy(fragment3, Reflection.getOrCreateKotlinClass(C1689230tx0.class), new ALambdaS857S0100000_26(new ALambdaS857S0100000_26(fragment3, 395), 396), null).getValue();
        Fragment fragment4 = this.LIZ;
        C09HY c09hy = (C09HY) FragmentViewModelLazyKt.createViewModelLazy(fragment4, Reflection.getOrCreateKotlinClass(TheaterDataVM.class), new ALambdaS857S0100000_26(new ALambdaS857S0100000_26(fragment4, 397), 398), null).getValue();
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            iLiveOuterServiceLLLLLLIL.LJZL();
            c941340aUj = C941340aUj.LIZ;
        }
        if (this.LIZ.getActivity() != null && c941340aUj != null) {
            Fragment fragment5 = this.LIZ;
            boolean zLIZ = LVTheaterLargeFontAdaptationExp.LIZ();
            Pair[] pairArr = new Pair[4];
            String str = c09hi.g;
            if (str == null) {
                str = "";
            }
            pairArr[0] = TuplesKt.to("enter_from", str);
            String str2 = c09hi.h;
            if (str2 == null) {
                str2 = "";
            }
            pairArr[1] = TuplesKt.to("previous_page", str2);
            pairArr[2] = TuplesKt.to("module", "focusmap_banner");
            pairArr[3] = TuplesKt.to("group_id", "");
            return c941340aUj.newTheaterRecordBannerVH(parent, fragment5, lVTPlayerViewModel, c1689230tx0, c09hy, zLIZ, MapsKt__MapsKt.hashMapOf(pairArr));
        }
        final View view = new View(parent.getContext());
        return new BannerViewHolder(view) { // from class: X.0hsA
            @Override // com.bytedance.dux.banner.BannerViewHolder
            public final void onBind(BannerData data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }
        };
    }
}
