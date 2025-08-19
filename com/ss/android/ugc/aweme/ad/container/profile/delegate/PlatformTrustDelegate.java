package com.ss.android.ugc.aweme.ad.container.profile.delegate;

import X.C1569620qq5;
import X.C1569680qqB;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate;
import com.ss.android.ugc.aweme.ad.container.settings.LandPagePlatformTrustOpt;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.PlatformTrustPageInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PlatformTrustDelegate extends BaseProfilePageDelegate {
    public final PlatformTrustPageInfo LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    public final void LIZJ() {
        super.LIZJ();
        if (((Boolean) LandPagePlatformTrustOpt.LIZ.getValue()).booleanValue()) {
            LJIIZILJ((View) this.LJ.getValue(), 0);
            LJIIZILJ((View) this.LJFF.getValue(), 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02f9  */
    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 952
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.container.profile.delegate.PlatformTrustDelegate.LIZ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlatformTrustDelegate(C1569680qqB delegateModel) {
        PlatformTrustPageInfo platformTrustPageInfo;
        AwemeRawAd awemeRawAdLIZIZ;
        super(delegateModel);
        Intrinsics.checkNotNullParameter(delegateModel, "delegateModel");
        Aweme awemeLIZ = C1569620qq5.LIZ(delegateModel);
        if (awemeLIZ != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZ)) != null) {
            platformTrustPageInfo = awemeRawAdLIZIZ.getPlatformTrustPageInfo();
        } else {
            platformTrustPageInfo = null;
        }
        this.LIZJ = platformTrustPageInfo;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS545S0200000_20(delegateModel, this, 32));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS545S0200000_20(delegateModel, this, 33));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 259));
    }

    public static void LJIILLIIL(PlatformTrustDelegate platformTrustDelegate, String str) {
        platformTrustDelegate.getClass();
        AdLogService.LJI().onAdEventWithRefer("landing_ad", str, AwemeRawAdExtensions.LIZIZ(C1569620qq5.LIZ(platformTrustDelegate.LIZ)), "service_protect").LJIIIZ();
    }

    public static void LJIIZILJ(View view, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = DimensUtilKt.getDp(Integer.valueOf(i));
                marginLayoutParams2 = marginLayoutParams;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams2);
        }
    }
}
