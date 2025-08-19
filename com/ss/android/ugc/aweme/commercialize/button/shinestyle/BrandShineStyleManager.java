package com.ss.android.ugc.aweme.commercialize.button.shinestyle;

import X.C19818112Zc;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Animatable;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.interfaces.DraweeController;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.AuroraPortalResource;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class BrandShineStyleManager {
    public final ShineGradientDraweeView LIZ;
    public final ShineGradientDraweeView LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public Aweme LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;

    public final boolean LIZIZ() {
        if (this.LIZ.getWidth() != 0 && this.LIZ.getHeight() != 0 && this.LIZIZ.getWidth() != 0 && this.LIZIZ.getHeight() != 0) {
            return false;
        }
        return true;
    }

    public final void LIZJ() {
        Animatable animatable;
        Animatable animatable2;
        this.LIZ.setVisibility(4);
        this.LIZIZ.setVisibility(4);
        DraweeController controller = this.LIZ.getController();
        if (controller != null && (animatable2 = controller.getAnimatable()) != null) {
            animatable2.stop();
        }
        DraweeController controller2 = this.LIZIZ.getController();
        if (controller2 != null && (animatable = controller2.getAnimatable()) != null) {
            animatable.stop();
        }
        ShineGradientDraweeView shineGradientDraweeView = this.LIZ;
        ValueAnimator valueAnimator = shineGradientDraweeView.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        shineGradientDraweeView.a = false;
        shineGradientDraweeView.b = false;
        this.LIZ.setController(null);
        this.LIZIZ.setController(null);
        if (this.LIZJ != 0) {
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(this.LJII), "othershow_fail", null);
            c19818112ZcLJ.LJII("button_new_brand");
            c19818112ZcLJ.LIZJ(Integer.valueOf(this.LIZJ), "fail_reason");
            c19818112ZcLJ.LJIIIZ();
        }
        this.LIZJ = 0;
    }

    public final void LIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AuroraPortalResource auroraPortalResources;
        String str;
        String str2;
        List<String> urlList;
        List<String> urlList2;
        List<String> urlList3;
        this.LJII = aweme;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (auroraPortalResources = awemeRawAdLIZIZ.getAuroraPortalResources()) != null) {
            UrlModel auroraPortalIgnition = auroraPortalResources.getAuroraPortalIgnition();
            String str3 = null;
            if (auroraPortalIgnition != null && (urlList3 = auroraPortalIgnition.getUrlList()) != null) {
                str = urlList3.get(0);
            } else {
                str = null;
            }
            this.LJ = str;
            UrlModel auroraPortalIgnitionGlowing = auroraPortalResources.getAuroraPortalIgnitionGlowing();
            if (auroraPortalIgnitionGlowing != null && (urlList2 = auroraPortalIgnitionGlowing.getUrlList()) != null) {
                str2 = urlList2.get(0);
            } else {
                str2 = null;
            }
            this.LJFF = str2;
            UrlModel auroraPortalShine = auroraPortalResources.getAuroraPortalShine();
            if (auroraPortalShine != null && (urlList = auroraPortalShine.getUrlList()) != null) {
                str3 = urlList.get(0);
            }
            this.LJI = str3;
        }
        this.LIZ.setRadius(8.0f);
        this.LIZIZ.setRadius(8.0f);
        this.LIZ.setVisibility(0);
        this.LIZIZ.setVisibility(0);
        this.LIZ.setController((AbstractDraweeController) this.LJIIIIZZ.getValue());
        this.LIZIZ.setController((AbstractDraweeController) this.LJIIIZ.getValue());
        this.LIZ.setVisibility(4);
        this.LIZIZ.setVisibility(4);
    }

    public final void LIZLLL(int i) {
        boolean z;
        DraweeController controller;
        Animatable animatable;
        Animatable animatable2;
        boolean z2 = false;
        this.LIZ.setVisibility(0);
        this.LIZIZ.setVisibility(0);
        this.LIZ.setMainColor(i);
        ShineGradientDraweeView shineGradientDraweeView = this.LIZIZ;
        float[] fArr = new float[3];
        Color.colorToHSV(i, fArr);
        fArr[0] = (fArr[0] + 340.0f) % 360.0f;
        float f = fArr[1] - 0.2f;
        if (f < 0.0f) {
            f = 0.1f;
        }
        fArr[1] = f;
        float f2 = fArr[2] + 0.2f;
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        fArr[2] = f2;
        shineGradientDraweeView.setMainColor(Color.HSVToColor(fArr));
        this.LIZIZ.setOnlyDrawImage(true);
        int i2 = this.LIZJ;
        if ((i2 & 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = !z;
        if ((i2 & 2) == 2) {
            z2 = true;
        }
        boolean z4 = !z2;
        if (z3) {
            DraweeController controller2 = this.LIZ.getController();
            if (controller2 != null && (animatable2 = controller2.getAnimatable()) != null) {
                animatable2.start();
            }
        } else {
            ShineGradientDraweeView shineGradientDraweeView2 = this.LIZ;
            shineGradientDraweeView2.a = true;
            shineGradientDraweeView2.invalidate();
        }
        if (z4 && (controller = this.LIZIZ.getController()) != null && (animatable = controller.getAnimatable()) != null) {
            animatable.start();
        }
        if (!z3 && !z4) {
            ShineGradientDraweeView shineGradientDraweeView3 = this.LIZ;
            shineGradientDraweeView3.a = true;
            shineGradientDraweeView3.invalidate();
            this.LIZIZ.setController((AbstractDraweeController) this.LJIIJ.getValue());
        }
    }

    public BrandShineStyleManager(ShineGradientDraweeView shineBgView, ShineGradientDraweeView shineFrontView, Context context) {
        Intrinsics.checkNotNullParameter(shineBgView, "shineBgView");
        Intrinsics.checkNotNullParameter(shineFrontView, "shineFrontView");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = shineBgView;
        this.LIZIZ = shineFrontView;
        this.LIZLLL = 60;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 207));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 208));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 209));
    }
}
