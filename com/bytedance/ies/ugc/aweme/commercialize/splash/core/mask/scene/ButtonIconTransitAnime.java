package com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene;

import X.AbstractC21352718aY;
import X.AbstractC21365618cd;
import X.C1356440lIF;
import X.C1358360lLL;
import X.C1358410lLQ;
import X.C1365060lW9;
import X.C18Y5;
import X.C18ZZ;
import X.InterfaceC21376618eP;
import android.animation.Animator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.AwemeSplashMask;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewSdkStyleWrapper;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.ss.android.ugc.aweme.ad.base.animatorkit.animator.RangeFloatAnimator;
import com.ss.android.ugc.aweme.commercialize.uikit.animator.CubicBezierInterpolator;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ButtonIconTransitAnime extends AbstractC21352718aY {
    public final TopViewSdkStyleWrapper LIZLLL;

    @Override // X.AbstractC21352718aY
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.AbstractC21352718aY
    public final String LJ() {
        return "ButtonIconTransitAnime";
    }

    public ButtonIconTransitAnime(TopViewSdkStyleWrapper wrapper) {
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        this.LIZLLL = wrapper;
    }

    @Override // X.AbstractC21352718aY
    public final boolean LJFF(C18Y5 styleContext) {
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        if (!this.LIZLLL.LIZLLL()) {
            C18ZZ c18zzLIZJ = this.LIZLLL.LIZJ();
            ViewGroup viewGroupLIZIZ = null;
            if (c18zzLIZJ != null) {
                viewGroupLIZIZ = c18zzLIZJ.LIZIZ();
            }
            if ((viewGroupLIZIZ instanceof AbstractC21365618cd) && viewGroupLIZIZ != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractC21352718aY
    public final boolean LJIIIIZZ(C18Y5 styleContext) {
        ViewGroup viewGroupLIZIZ;
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        C18ZZ c18zzLIZJ = this.LIZLLL.LIZJ();
        if (c18zzLIZJ != null) {
            viewGroupLIZIZ = c18zzLIZJ.LIZIZ();
        } else {
            viewGroupLIZIZ = null;
        }
        Intrinsics.checkNotNull(viewGroupLIZIZ, "null cannot be cast to non-null type com.ss.android.ad.splash.goods.button.BaseSplashShopButtonContainerView");
        AbstractC21365618cd abstractC21365618cd = (AbstractC21365618cd) viewGroupLIZIZ;
        Map<String, View> shopStyleViewMap = abstractC21365618cd.getShopStyleViewMap();
        View view = shopStyleViewMap.get("slide_view");
        View view2 = shopStyleViewMap.get("image_view");
        View view3 = shopStyleViewMap.get("button_view");
        if (view != null && view2 != null && view3 != null && view2.getWidth() > 0 && view2.getHeight() > 0 && view3.getWidth() > 0 && view3.getHeight() > 0) {
            InterfaceC21376618eP interfaceC21376618ePLJIILL = SplashAdServices.getSplashServiceV2().LJIILL();
            if (interfaceC21376618ePLJIILL == null) {
                LIZ(styleContext, 21505, "animComponent null", true);
                return false;
            }
            Map mapLJIL = interfaceC21376618ePLJIILL.LJIL();
            for (Map.Entry entry : mapLJIL.entrySet()) {
                entry.getKey();
                Rect rect = (Rect) entry.getValue();
                SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
                String string = rect.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                splashAdLogger.d("ButtonIconTransitAnime", string);
            }
            Rect rect2 = (Rect) mapLJIL.get("button");
            Rect rect3 = (Rect) mapLJIL.get("icon");
            if (rect2 != null && rect3 != null) {
                abstractC21365618cd.LJIIJJI();
                C1356440lIF c1356440lIFLIZIZ = C1365060lW9.LIZIZ(view);
                AwemeSplashMask awemeSplashMask = styleContext.LIZ;
                RangeFloatAnimator rangeFloatAnimatorLIZJ = C1365060lW9.LIZJ(rect2, view3, awemeSplashMask);
                C1356440lIF c1356440lIFLIZIZ2 = C1365060lW9.LIZIZ(view3);
                C1358360lLL c1358360lLLLIZ = C1358410lLQ.LIZ().LIZ(rangeFloatAnimatorLIZJ, C1365060lW9.LIZJ(rect3, view2, awemeSplashMask), c1356440lIFLIZIZ);
                c1358360lLLLIZ.LJ = new CubicBezierInterpolator();
                c1358360lLLLIZ.LIZ(this.LIZ);
                c1358360lLLLIZ.LJII = new ALambdaS517S0200000_44(this, styleContext, 1);
                Animator animatorLIZJ = c1358360lLLLIZ.LIZJ();
                if (animatorLIZJ != null) {
                    animatorLIZJ.start();
                }
                C1358360lLL c1358360lLLLIZ2 = C1358410lLQ.LIZ().LIZ(c1356440lIFLIZIZ2);
                c1358360lLLLIZ2.LJ = new CubicBezierInterpolator();
                c1358360lLLLIZ2.LIZ(this.LIZ + this.LIZIZ);
                c1358360lLLLIZ2.LJII = new ALambdaS928S0100000_44(awemeSplashMask, 6);
                Animator animatorLIZJ2 = c1358360lLLLIZ2.LIZJ();
                if (animatorLIZJ2 != null) {
                    animatorLIZJ2.start();
                }
                return true;
            }
            LIZ(styleContext, 21507, "target view null", true);
            return false;
        }
        LIZ(styleContext, 21502, "source view null", true);
        return false;
    }

    @Override // X.AbstractC21352718aY
    public final void LIZ(C18Y5 styleContext, int i, String str, boolean z) {
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        super.LIZ(styleContext, i, str, false);
        AbstractC21352718aY.LJI(styleContext, false);
    }
}
