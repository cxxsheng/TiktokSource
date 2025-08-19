package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner;

import X.C09KG;
import X.C09L0;
import X.C09LB;
import X.C0XHK;
import X.C1689230tx0;
import X.C1B93;
import X.C1B9A;
import X.C1BL0;
import X.C1BL4;
import Y.AObjectS182S0100000_46;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.bytedance.dux.banner.BannerStyle;
import com.bytedance.dux.banner.DuxBanner;
import com.bytedance.dux.indicator.DuxCarouselIndicator;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.EntTheaterBlockStruct;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.image.LVTImageBVHV2;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.live.LiveViewHolderFactory;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.record.RecordViewHolderFactory;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.video.TrailerViewHolderFactoryV2;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.video.VideoViewHolderFactoryV2;
import com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM;
import com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes42.dex */
public final class LVTBannerViewHolderV2 extends C09L0 implements C09KG, C1B93 {
    public final Fragment e;
    public final C1689230tx0 f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public EntTheaterBlockStruct f11143m;
    public final C1BL0 n;
    public final AObjectS182S0100000_46 o;
    public final AObjectS182S0100000_46 p;
    public final AObjectS182S0100000_46 q;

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

    @Override // X.C1B93
    public final String LJJIJIIJI() {
        String blockId;
        EntTheaterBlockStruct entTheaterBlockStruct = this.f11143m;
        if (entTheaterBlockStruct != null) {
            blockId = entTheaterBlockStruct.getBlockId();
        } else {
            blockId = null;
        }
        return String.valueOf(blockId);
    }

    public final DuxBanner i2() {
        return (DuxBanner) this.g.getValue();
    }

    public final DuxCarouselIndicator j2() {
        return (DuxCarouselIndicator) this.k.getValue();
    }

    @Override // X.C09L0
    public final void onViewRecycled() {
        this.e.getLifecycle().removeObserver(this.n);
    }

    @Override // X.C09L0
    public final void LLJILJIL() {
        i2().getSelectedPosition().observe(this.e, this.p);
        ThreadUtils.LIZJ(100L, new Runnable() { // from class: X.1BL1
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x0073  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r6 = this;
                    com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.LVTBannerViewHolderV2 r0 = r6.a
                    com.ss.android.ugc.aweme.lvideo.EntTheaterBlockStruct r0 = r0.f11143m
                    r2 = 1
                    r4 = 0
                    if (r0 == 0) goto L73
                    java.util.List r0 = r0.getItemList()
                    if (r0 == 0) goto L73
                    int r0 = r0.size()
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    int r0 = r1.intValue()
                    if (r0 <= 0) goto L73
                    int r5 = r1.intValue()
                L20:
                    com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.LVTBannerViewHolderV2 r3 = r6.a
                    X.0tx0 r1 = r3.f
                    if (r1 == 0) goto L70
                    boolean r0 = r1.d
                    if (r0 != r2) goto L6d
                    r2 = 0
                L2b:
                    com.bytedance.dux.banner.DuxBanner r0 = r3.i2()
                    androidx.viewpager2.widget.ViewPager2 r1 = r0.getViewPager2()
                    com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.LVTBannerViewHolderV2 r0 = r6.a
                    com.ss.android.ugc.aweme.lvideo.EntTheaterBlockStruct r0 = r0.f11143m
                    if (r0 == 0) goto L67
                    java.util.List r0 = r0.getItemList()
                    if (r0 == 0) goto L67
                    java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r2)
                    if (r0 == 0) goto L67
                    int r0 = r5 * 1000
                    int r2 = r2 + r0
                    r1.setCurrentItem(r2, r4)
                L4b:
                    com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.LVTBannerViewHolderV2 r0 = r6.a
                    X.0tx0 r0 = r0.f
                    if (r0 == 0) goto L5a
                    r0.d = r4
                    X.0XHK r0 = r0.i
                    if (r0 == 0) goto L5a
                    r1.registerOnPageChangeCallback(r0)
                L5a:
                    X.1BL2 r2 = new X.1BL2
                    com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.LVTBannerViewHolderV2 r0 = r6.a
                    r2.<init>()
                    r0 = 100
                    com.ss.android.ugc.aweme.base.utils.ThreadUtils.LIZJ(r0, r2)
                    return
                L67:
                    int r0 = r5 * 1000
                    r1.setCurrentItem(r0, r4)
                    goto L4b
                L6d:
                    int r2 = r1.e
                    goto L71
                L70:
                    r2 = 0
                L71:
                    int r2 = r2 % r5
                    goto L2b
                L73:
                    r5 = 1
                    goto L20
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1BL1.run():void");
            }
        });
    }

    @Override // X.C1B93
    public final boolean LJJIII() {
        List<EntItemStruct> itemList;
        EntTheaterBlockStruct entTheaterBlockStruct = this.f11143m;
        if (entTheaterBlockStruct != null && (itemList = entTheaterBlockStruct.getItemList()) != null && (!(itemList instanceof Collection) || !itemList.isEmpty())) {
            Iterator<T> it = itemList.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((EntItemStruct) it.next()).isAutoPlay(), Boolean.TRUE)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.C09L0
    public final void onDetached() {
        C0XHK c0xhk;
        i2().getSelectedPosition().removeObserver(this.p);
        C1689230tx0 c1689230tx0 = this.f;
        if (c1689230tx0 != null && (c0xhk = c1689230tx0.i) != null) {
            i2().getViewPager2().unregisterOnPageChangeCallback(c0xhk);
        }
        C1689230tx0 c1689230tx02 = this.f;
        if (c1689230tx02 != null) {
            c1689230tx02.e = i2().getViewPager2().getCurrentItem();
        }
        C1689230tx0 c1689230tx03 = this.f;
        if (c1689230tx03 != null) {
            c1689230tx03.b.setValue(Boolean.FALSE);
        }
    }

    @Override // X.C1B93
    public final void LJJZZI(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        if (Intrinsics.areEqual(((C09LB) this.j.getValue()).c.getValue(), Boolean.TRUE)) {
            return;
        }
        C1689230tx0 c1689230tx0 = this.f;
        if (c1689230tx0 != null) {
            c1689230tx0.c.postValue(Boolean.FALSE);
        }
        i2().v.postValue(Boolean.FALSE);
    }

    @Override // X.C1B93
    public final void LLZZLLIL(CardContextState contextState, C1B9A actionCallback) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        Boolean value = ((C09LB) this.j.getValue()).c.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            return;
        }
        C1689230tx0 c1689230tx0 = this.f;
        if (c1689230tx0 != null) {
            c1689230tx0.c.postValue(bool);
        }
        i2().v.postValue(bool);
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x018b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(X.InterfaceC2383809Fp r13, int r14) {
        /*
            Method dump skipped, instructions count: 517
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.LVTBannerViewHolderV2.h2(X.09Fp, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVTBannerViewHolderV2(Fragment fragment, C1689230tx0 c1689230tx0, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.e = fragment;
        this.f = c1689230tx0;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(itemView, 536));
        this.h = FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(TheaterDataVM.class), new ALambdaS857S0100000_26(new ALambdaS877S0100000_46(fragment, 837), 376), null);
        this.i = FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(TheaterDynamicDataVM.class), new ALambdaS857S0100000_26(new ALambdaS877S0100000_46(fragment, 838), 377), null);
        this.j = FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C09LB.class), new ALambdaS857S0100000_26(new ALambdaS877S0100000_46(fragment, 839), 378), null);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(itemView, 537));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 840));
        this.l = lazy;
        VideoViewHolderFactoryV2 videoViewHolderFactoryV2 = new VideoViewHolderFactoryV2(fragment);
        LVTImageBVHV2.Factory factory = new LVTImageBVHV2.Factory(fragment);
        RecordViewHolderFactory recordViewHolderFactory = new RecordViewHolderFactory(fragment);
        LiveViewHolderFactory liveViewHolderFactory = new LiveViewHolderFactory(fragment);
        TrailerViewHolderFactoryV2 trailerViewHolderFactoryV2 = new TrailerViewHolderFactoryV2(fragment);
        this.n = new C1BL0(this);
        DuxBanner duxBannerI2 = i2();
        if (IPadUIService.LIZ.getInstance().LIZ()) {
            duxBannerI2.setBannerStyle(BannerStyle.TRIPTYCH);
            duxBannerI2.C = true;
            duxBannerI2.setTriptychGirdHelper((C1BL4) lazy.getValue());
        }
        duxBannerI2.initViewPager2();
        duxBannerI2.registerViewHolder(factory);
        duxBannerI2.registerViewHolder(videoViewHolderFactoryV2);
        duxBannerI2.registerViewHolder(recordViewHolderFactory);
        duxBannerI2.registerViewHolder(liveViewHolderFactory);
        duxBannerI2.registerViewHolder(trailerViewHolderFactoryV2);
        this.o = new AObjectS182S0100000_46(this, 150);
        this.p = new AObjectS182S0100000_46(this, 151);
        this.q = new AObjectS182S0100000_46(this, 152);
    }
}
