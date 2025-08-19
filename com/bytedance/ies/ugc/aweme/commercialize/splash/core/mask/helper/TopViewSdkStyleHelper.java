package com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper;

import X.AbstractC21338218Vt;
import X.AbstractC21352718aY;
import X.C18Y5;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.AwemeSplashMask;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.TopViewSdkTransitAnimeRegistry;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class TopViewSdkStyleHelper extends AbstractC21338218Vt {
    public final Aweme LIZLLL;
    public final Lazy LJ;
    public AbstractC21352718aY LJFF;

    @Override // X.AbstractC21338218Vt
    public final String LIZJ() {
        return "TopViewSdkStyleHelper";
    }

    @Override // X.AbstractC21338218Vt
    public final int LIZLLL() {
        return CommonAdDataBaseUtils.LJIJI(this.LIZLLL);
    }

    public TopViewSdkStyleHelper(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZLLL = aweme;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 8));
    }

    @Override // X.AbstractC21338218Vt
    public final void LJI(C18Y5 styleContext) {
        AbstractC21352718aY abstractC21352718aYCreateTransitAnime;
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        TopViewSdkTransitAnimeRegistry[] topViewSdkTransitAnimeRegistryArrValues = TopViewSdkTransitAnimeRegistry.values();
        int length = topViewSdkTransitAnimeRegistryArrValues.length;
        int i = 0;
        while (true) {
            abstractC21352718aYCreateTransitAnime = null;
            if (i >= length) {
                break;
            }
            TopViewSdkTransitAnimeRegistry topViewSdkTransitAnimeRegistry = topViewSdkTransitAnimeRegistryArrValues[i];
            if (topViewSdkTransitAnimeRegistry.isAvailable(styleContext.LIZIZ)) {
                abstractC21352718aYCreateTransitAnime = topViewSdkTransitAnimeRegistry.createTransitAnime((TopViewSdkStyleWrapper) this.LJ.getValue());
                break;
            }
            i++;
        }
        this.LJFF = abstractC21352718aYCreateTransitAnime;
        if (abstractC21352718aYCreateTransitAnime != null) {
            abstractC21352718aYCreateTransitAnime.LJIIIZ(styleContext);
        }
    }

    @Override // X.AbstractC21338218Vt
    public final void LJ(C18Y5 styleContext) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        AwemeSplashMask awemeSplashMask = styleContext.LIZ;
        View viewLIZ = ((TopViewSdkStyleWrapper) this.LJ.getValue()).LIZ(styleContext);
        if (viewLIZ == null) {
            LIZIZ(styleContext, 21513);
            return;
        }
        if (viewLIZ.getParent() != null) {
            ViewParent parent = viewLIZ.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewLIZ);
            }
        }
        awemeSplashMask.addView(viewLIZ, 0);
        if (LIZLLL() > 0 && ((TopViewSdkStyleWrapper) this.LJ.getValue()).LIZLLL()) {
            styleContext.LJFF.LJI = 21501;
        }
    }

    @Override // X.AbstractC21338218Vt
    public final void LJII(C18Y5 styleContext, boolean z) {
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        AbstractC21352718aY abstractC21352718aY = this.LJFF;
        if (abstractC21352718aY != null) {
            abstractC21352718aY.LJII(styleContext);
        }
        ((TopViewSdkStyleWrapper) this.LJ.getValue()).LJ(z);
    }
}
