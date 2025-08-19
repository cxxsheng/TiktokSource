package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.widget;

import X.AbstractC1026800ciZ;
import X.C1026570ciC;
import X.C1026620ciH;
import X.C1979507iQ;
import X.C2209551BTa;
import Y.AConsumerS111S0100000_24;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.ProductInfo;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.bubble.BubbleInfo;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.bubble.MallGuideBubbleFrequency;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.net.ECVideoMallApi;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.BizType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandNotShowReason;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS74S0201000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes18.dex */
public final class MallGuideBubbleWidget extends AbstractC1026800ciZ {
    public static boolean LJIIIZ;
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(251));
    public boolean LJIIIIZZ = true;

    @Override // X.AbstractC1026800ciZ, X.InterfaceC1026950cio
    public final void onAttach() {
        EventBusWrapper.register(this);
    }

    @Override // X.AbstractC1026800ciZ, X.InterfaceC1026950cio
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    public final void LJIIJJI() {
        C1026570ciC c1026570ciC;
        C1026570ciC c1026570ciC2 = this.LIZJ;
        if (c1026570ciC2 != null) {
            BubbleInfo bubbleInfo = c1026570ciC2.LJJIJIL;
            BubbleInfo bubbleInfoLIZJ = c1026570ciC2.LIZJ();
            if ((bubbleInfo != null || (bubbleInfo = bubbleInfoLIZJ) != null) && bubbleInfo.valid() && (c1026570ciC = this.LIZJ) != null) {
                BubbleInfo bubbleInfo2 = c1026570ciC.LJJIJIL;
                BubbleInfo bubbleInfoLIZJ2 = c1026570ciC.LIZJ();
                if (bubbleInfo2 != null || bubbleInfoLIZJ2 != null) {
                    ALog.i("GrassTest", "try to show bubble");
                }
            }
        }
    }

    public final boolean LJIIIIZZ() {
        if (LJIIIZ) {
            return false;
        }
        if (MallGuideBubbleFrequency.LIZ().getInt("not_enter_mall_count", 0) >= MallGuideBubbleFrequency.LIZ && (System.currentTimeMillis() / 1000) - MallGuideBubbleFrequency.LIZ().getLong("last_not_enter_mall_timestamp", 0L) <= MallGuideBubbleFrequency.LIZIZ) {
            return false;
        }
        if (Intrinsics.areEqual(this.LIZIZ, "homepage_hot")) {
            Lazy lazy = TabLandGuideStrategy.LIZ;
            Pair pairLIZ = TabLandGuideStrategy.LIZ();
            if (((Boolean) pairLIZ.getFirst()).booleanValue()) {
                Pair pairLIZJ = TabLandGuideStrategy.LIZJ("homepage_mall");
                if (((Boolean) pairLIZJ.getFirst()).booleanValue() || pairLIZJ.getSecond() != TabLandNotShowReason.BeyondFrequency) {
                    return false;
                }
            } else if (pairLIZ.getSecond() != TabLandNotShowReason.BeyondFrequency) {
                return false;
            }
        }
        return true;
    }

    @Subscribe
    public final void onEnterMallEvent(C1979507iQ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterMallEvent: ");
        sb.append(event);
        ALog.i("GrassTest", StringBuilderCache.release(sb));
    }

    @Subscribe
    public final void onDismissTitleTabEvent(C2209551BTa event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LJIIIIZZ = event.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDismissTitleTabEvent: ");
        sb.append(this.LJIIIIZZ);
        ALog.i("GrassTest", StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1026800ciZ
    public final void LIZ(C1026620ciH event) {
        ProductInfo productInfo;
        String productId;
        Aweme aweme;
        ProductInfo productInfo2;
        String productId2;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrassParamsEvent: ");
        sb.append(event);
        ALog.i("GrassTest", StringBuilderCache.release(sb));
        C1026570ciC c1026570ciC = event.LIZJ;
        String productId3 = null;
        if (c1026570ciC != null && c1026570ciC.LIZJ() != null && (productInfo = event.LIZJ.LJJIJ) != null && (productId = productInfo.getProductId()) != null && StringUtilsKt.isNonNullOrEmpty(productId)) {
            ProductInfo productInfo3 = event.LIZJ.LJJIJ;
            if (productInfo3 != null) {
                productId3 = productInfo3.getProductId();
            }
            if (!Intrinsics.areEqual(productId3, event.LIZJ.LIZJ().getProductId()) && (((aweme = this.LIZ) == null || aweme.getAwemeType() != 101) && LJIIIIZZ())) {
                C1026570ciC c1026570ciC2 = event.LIZJ;
                if (c1026570ciC2 == null || (productInfo2 = c1026570ciC2.LJJIJ) == null || (productId2 = productInfo2.getProductId()) == null) {
                    return;
                }
                int type = BizType.BUBBLE_INFO.getType();
                ((ECVideoMallApi) this.LJII.getValue()).requestGuideMallTabInfo(productId2, type).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS111S0100000_24(new ALambdaS74S0201000_24(type, event, this, 3), 30), new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(this, 359), 30));
                return;
            }
        }
        if (LJIIIIZZ()) {
            LJIIJJI();
        }
    }

    @Override // X.AbstractC1026800ciZ, X.InterfaceC1026950cio
    public final void LJII(Aweme aweme, C1026570ciC c1026570ciC, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        super.LJII(aweme, c1026570ciC, enterFrom);
    }
}
