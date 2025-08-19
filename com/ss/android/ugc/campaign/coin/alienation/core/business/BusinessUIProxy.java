package com.ss.android.ugc.campaign.coin.alienation.core.business;

import X.InterfaceC1033303uC;
import X.InterfaceC1034303uM;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.campaign.coin.alienation.core.origin.OriginPendantUIHandler;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class BusinessUIProxy {
    public WeakReference<CoinPendantView> LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(913));

    public final OriginPendantUIHandler LJIIJ() {
        return (OriginPendantUIHandler) this.LIZIZ.getValue();
    }

    public static FrameLayout LIZLLL(CoinPendantView coinPendantView) {
        FrameLayout frameLayout;
        LinearLayout pendantBusinessContainer$coin_release = coinPendantView.getPendantBusinessContainer$coin_release();
        if (pendantBusinessContainer$coin_release != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pendantBusinessContainer$coin_release, R.id.d3__res_0x7f0a1edf);
        } else {
            frameLayout = null;
        }
        if (!(frameLayout instanceof FrameLayout)) {
            return null;
        }
        return frameLayout;
    }

    public static FrameLayout LJFF(CoinPendantView coinPendantView) {
        FrameLayout frameLayout;
        LinearLayout pendantBusinessContainer$coin_release = coinPendantView.getPendantBusinessContainer$coin_release();
        if (pendantBusinessContainer$coin_release != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pendantBusinessContainer$coin_release, R.id.d4b);
        } else {
            frameLayout = null;
        }
        if (!(frameLayout instanceof FrameLayout)) {
            return null;
        }
        return frameLayout;
    }

    public static String LJIIIIZZ(InterfaceC1033303uC interfaceC1033303uC) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dy_coin_view_tag_");
        sb.append(interfaceC1033303uC.LIZ());
        sb.append("_center");
        return StringBuilderCache.release(sb);
    }

    public static String LJIIIZ(InterfaceC1033303uC interfaceC1033303uC) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dy_coin_view_tag_");
        sb.append(interfaceC1033303uC.LIZ());
        sb.append("_extend");
        return StringBuilderCache.release(sb);
    }

    public static String LJIIJJI(InterfaceC1033303uC interfaceC1033303uC) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dy_coin_view_tag_");
        sb.append(interfaceC1033303uC.LIZ());
        sb.append("_pre_center");
        return StringBuilderCache.release(sb);
    }

    public static View LJ(CoinPendantView coinPendantView, String str) {
        FrameLayout frameLayoutLIZLLL = LIZLLL(coinPendantView);
        if (frameLayoutLIZLLL != null) {
            return frameLayoutLIZLLL.findViewWithTag(str);
        }
        return null;
    }

    public static View LJI(CoinPendantView coinPendantView, String str) {
        FrameLayout frameLayoutLJFF = LJFF(coinPendantView);
        if (frameLayoutLJFF != null) {
            return frameLayoutLJFF.findViewWithTag(str);
        }
        return null;
    }

    public static View LJII(CoinPendantView coinPendantView, String str) {
        FrameLayout pendantBusinessPreContainer$coin_release = coinPendantView.getPendantBusinessPreContainer$coin_release();
        if (pendantBusinessPreContainer$coin_release != null) {
            return pendantBusinessPreContainer$coin_release.findViewWithTag(str);
        }
        return null;
    }

    public static View LIZ(InterfaceC1033303uC interfaceC1033303uC, CoinPendantView coinPendantView) {
        if (!interfaceC1033303uC.LIZLLL().LIZLLL()) {
            return null;
        }
        InterfaceC1034303uM interfaceC1034303uMLIZLLL = interfaceC1033303uC.LIZLLL();
        Context context = coinPendantView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewLJI = interfaceC1034303uMLIZLLL.LJI(context);
        if (viewLJI != null) {
            viewLJI.setTag(LJIIIIZZ(interfaceC1033303uC));
            FrameLayout frameLayoutLIZLLL = LIZLLL(coinPendantView);
            if (frameLayoutLIZLLL != null) {
                frameLayoutLIZLLL.addView(viewLJI);
            }
        }
        return viewLJI;
    }

    public static View LIZIZ(InterfaceC1033303uC interfaceC1033303uC, CoinPendantView coinPendantView) {
        if (!interfaceC1033303uC.LIZLLL().LIZJ()) {
            return null;
        }
        InterfaceC1034303uM interfaceC1034303uMLIZLLL = interfaceC1033303uC.LIZLLL();
        Context context = coinPendantView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewLJFF = interfaceC1034303uMLIZLLL.LJFF(context);
        if (viewLJFF != null) {
            viewLJFF.setTag(LJIIIZ(interfaceC1033303uC));
            FrameLayout frameLayoutLJFF = LJFF(coinPendantView);
            if (frameLayoutLJFF != null) {
                frameLayoutLJFF.addView(viewLJFF);
            }
        }
        return viewLJFF;
    }

    public static View LIZJ(InterfaceC1033303uC interfaceC1033303uC, CoinPendantView coinPendantView) {
        if (interfaceC1033303uC.LIZLLL().LIZLLL() || !interfaceC1033303uC.LIZLLL().LIZIZ()) {
            return null;
        }
        InterfaceC1034303uM interfaceC1034303uMLIZLLL = interfaceC1033303uC.LIZLLL();
        Context context = coinPendantView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewLJ = interfaceC1034303uMLIZLLL.LJ(context);
        if (viewLJ != null) {
            viewLJ.setTag(LJIIJJI(interfaceC1033303uC));
            FrameLayout pendantBusinessPreContainer$coin_release = coinPendantView.getPendantBusinessPreContainer$coin_release();
            if (pendantBusinessPreContainer$coin_release != null) {
                pendantBusinessPreContainer$coin_release.addView(viewLJ);
            }
        }
        return viewLJ;
    }
}
