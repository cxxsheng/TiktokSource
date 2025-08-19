package com.ss.android.ugc.aweme.closefriends.moment3.feed.component;

import X.C1690660tzJ;
import X.InterfaceC1400690mRc;
import X.InterfaceC1400710mRe;
import X.InterfaceC1403310mVq;
import X.InterfaceC1659530tB6;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentFeedShareAnimComponent extends MomentBaseFeedComponent implements InterfaceC1403310mVq {
    public final Lazy o;
    public final Lazy p;

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent
    public final void LJL(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MomentFeedShareAnimComponent";
    }

    @Override // X.InterfaceC1403310mVq
    public final void LL() {
        BaseFeedVideoViewHolder baseFeedVideoViewHolder;
        View viewLJJ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FeedPlayerContext feedPlayerContext = this.a.feedPlayerContext();
        InterfaceC1400690mRc interfaceC1400690mRcLJJZ = LJJZ();
        Aweme awemeLJII = null;
        if (interfaceC1400690mRcLJJZ != null) {
            awemeLJII = interfaceC1400690mRcLJJZ.LJII();
        }
        feedPlayerContext.LJJIJIL(awemeLJII, true);
        if (LJJZ() instanceof InterfaceC1400710mRe) {
            IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
            if ((currentViewHolderP instanceof BaseFeedVideoViewHolder) && (baseFeedVideoViewHolder = (BaseFeedVideoViewHolder) currentViewHolderP) != null && (viewLJJ = baseFeedVideoViewHolder.LJJ()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJ, R.id.dx__res_0x7f0a1da6)) != null) {
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
        }
    }

    @Override // X.InterfaceC1403310mVq
    public final Pair<View, View> LJJZZIII() {
        BaseFeedVideoViewHolder baseFeedVideoViewHolder;
        View viewLJJ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        if ((currentViewHolderP instanceof BaseFeedVideoViewHolder) && (baseFeedVideoViewHolder = (BaseFeedVideoViewHolder) currentViewHolderP) != null && (viewLJJ = baseFeedVideoViewHolder.LJJ()) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJ, R.id.dyb);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJ, R.id.pl9);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJ, R.id.ns__res_0x7f0a5c81);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 == null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJ, R.id.wq__res_0x7f0a94d1);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.b1y);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.azy)) != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                }
            }
            return TuplesKt.to(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        }
        return TuplesKt.to(null, null);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentFeedShareAnimComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 170));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 169));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r10, android.os.Bundle r11) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.moment3.feed.component.MomentFeedShareAnimComponent.onViewCreated(android.view.View, android.os.Bundle):void");
    }
}
