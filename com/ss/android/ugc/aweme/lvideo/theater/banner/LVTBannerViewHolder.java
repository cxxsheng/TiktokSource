package com.ss.android.ugc.aweme.lvideo.theater.banner;

import X.C09K2;
import X.C09KG;
import X.C09L0;
import X.C1B93;
import X.C1B9A;
import X.C2394009Jn;
import Y.AObjectS144S0100000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.banner.DuxBanner;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.lvideo.theater.banner.LVTBannerViewHolder;
import com.ss.android.ugc.aweme.lvideo.theater.banner.image.LVTImageBVH;
import com.ss.android.ugc.aweme.lvideo.theater.banner.video.VideoViewHolderFactory;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockBeanInfo;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockItem;
import com.ss.android.ugc.aweme.lvideo.theater.model.SimpleVideoInfo;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.BuildConfig;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LVTBannerViewHolder extends C09L0 implements C09KG, C1B93 {
    public final Fragment e;
    public final C2394009Jn f;
    public final Lazy g;
    public final Lazy h;
    public BlockBeanInfo i;
    public final C09K2 j;
    public final AObjectS144S0100000_4 k;

    @Override // X.C1B93
    public final float LJLLLL() {
        return 1.0f;
    }

    @Override // X.C1B93
    public final float LJZ() {
        return 0.0f;
    }

    @Override // X.C1B93
    public final float LJZI() {
        return 0.0f;
    }

    @Override // X.C1B93
    public final float LJZL() {
        return 1.0f;
    }

    @Override // X.C1B93
    public final void LLLIZZ(int i) {
    }

    @Override // X.C1B93
    public final boolean LLLLLZ() {
        return false;
    }

    @Override // X.C1B93
    public final View LJIJJLI() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // X.C09L0
    public final void LLJILJIL() {
        ThreadUtils.LIZJ(100L, new Runnable() { // from class: X.09K3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<BlockItem> items;
                List<BlockItem> items2;
                BlockBeanInfo blockBeanInfo = this.a.i;
                BlockItem blockItem = null;
                int iIntValue = 1;
                if (blockBeanInfo != null && (items2 = blockBeanInfo.getItems()) != null) {
                    Integer numValueOf = Integer.valueOf(items2.size());
                    if (numValueOf.intValue() > 0) {
                        iIntValue = numValueOf.intValue();
                    }
                }
                LVTBannerViewHolder lVTBannerViewHolder = this.a;
                int i = lVTBannerViewHolder.f.d % iIntValue;
                BlockBeanInfo blockBeanInfo2 = lVTBannerViewHolder.i;
                if (blockBeanInfo2 != null && (items = blockBeanInfo2.getItems()) != null) {
                    blockItem = items.get(i);
                }
                if (Intrinsics.areEqual(blockItem, this.a.f.e)) {
                    this.a.h2().getViewPager2().setCurrentItem(i + (iIntValue * 1000), false);
                } else {
                    this.a.h2().getViewPager2().setCurrentItem(iIntValue * 1000, false);
                }
                final LVTBannerViewHolder lVTBannerViewHolder2 = this.a;
                ThreadUtils.LIZJ(100L, new Runnable() { // from class: X.09K4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        lVTBannerViewHolder2.f.b.setValue(Boolean.TRUE);
                    }
                });
            }
        });
    }

    public final DuxBanner h2() {
        return (DuxBanner) this.g.getValue();
    }

    @Override // X.C09L0
    public final void onViewRecycled() {
        this.e.getLifecycle().removeObserver(this.j);
    }

    @Override // X.C1B93
    public final String LJJIJIIJI() {
        String blockId;
        BlockBeanInfo blockBeanInfo = this.i;
        if (blockBeanInfo == null || (blockId = blockBeanInfo.getBlockId()) == null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return blockId;
    }

    @Override // X.C1B93
    public final boolean LJJIII() {
        List<BlockItem> items;
        String videoModelJson;
        SimpleVideoInfo videoInfo;
        BlockBeanInfo blockBeanInfo = this.i;
        if (blockBeanInfo != null && (items = blockBeanInfo.getItems()) != null && (!(items instanceof Collection) || !items.isEmpty())) {
            for (BlockItem blockItem : items) {
                if (blockItem != null && (videoInfo = blockItem.getVideoInfo()) != null) {
                    videoModelJson = videoInfo.getVideoModelJson();
                } else {
                    videoModelJson = null;
                }
                if (StringUtilsKt.isNonNullOrEmpty(videoModelJson)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.C09L0
    public final void onDetached() {
        this.f.d = h2().getViewPager2().getCurrentItem();
        C2394009Jn c2394009Jn = this.f;
        c2394009Jn.e = c2394009Jn.a.getValue();
        this.f.b.setValue(Boolean.FALSE);
    }

    @Override // X.C1B93
    public final void LJJZZI(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        this.f.c.postValue(Boolean.FALSE);
    }

    @Override // X.C1B93
    public final void LLZZLLIL(CardContextState contextState, C1B9A actionCallback) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        this.f.c.postValue(Boolean.TRUE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVTBannerViewHolder(Fragment fragment, C2394009Jn bannerViewModel, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(bannerViewModel, "bannerViewModel");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.e = fragment;
        this.f = bannerViewModel;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(itemView, BuildConfig.VERSION_CODE));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(itemView, 505));
        VideoViewHolderFactory videoViewHolderFactory = new VideoViewHolderFactory(fragment);
        LVTImageBVH.Factory factory = new LVTImageBVH.Factory(fragment);
        this.j = new C09K2(this);
        h2().initViewPager2();
        h2().registerViewHolder(factory);
        h2().registerViewHolder(videoViewHolderFactory);
        this.k = new AObjectS144S0100000_4(this, 196);
    }
}
