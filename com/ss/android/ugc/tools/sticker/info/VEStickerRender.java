package com.ss.android.ugc.tools.sticker.info;

import X.AbstractC733370Siy;
import X.C0S4R;
import X.C733290Siq;
import X.C734990Sla;
import X.C735010Slc;
import X.C737430SpW;
import X.InterfaceC733730SjY;
import X.InterfaceC734980SlZ;
import X.RunnableC734780SlF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.tools.sticker.helper.border.StickerBorderHelper;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public abstract class VEStickerRender<T> extends AbstractC733370Siy {
    public final C733290Siq LIZ;
    public final InterfaceC734980SlZ LIZIZ;
    public InterfaceC733730SjY<T> LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public abstract BaseSticker LJJIII();

    public abstract int LJJIIJ();

    public abstract String LJJIIJZLJL();

    public abstract InfoStickerView LJJIIZ();

    @Override // X.InterfaceC733390Sj0
    public final boolean LJIIJ() {
        return LJJII().LJI;
    }

    @Override // X.InterfaceC733390Sj0
    public final View getContentView() {
        return LJJIIZ();
    }

    @Override // X.InterfaceC733390Sj0
    public final boolean LIZIZ() {
        return LJJII().LIZJ.LIZIZ();
    }

    @Override // X.AbstractC733370Siy
    public final float LJIILLIIL() {
        float f = this.LIZ.LJIIIZ;
        if (f > 0.0f) {
            return f;
        }
        return 11.0f;
    }

    @Override // X.AbstractC733370Siy
    public final float LJIIZILJ() {
        float f = this.LIZ.LJIIJ;
        if (f > 0.0f) {
            return f;
        }
        return 0.4f;
    }

    @Override // X.AbstractC733370Siy
    @Deprecated(message = "已废弃")
    public final float LJIJ() {
        return LJJIIZ().getHelpBoxRectF().centerX();
    }

    @Override // X.AbstractC733370Siy
    @Deprecated(message = "已废弃")
    public final float LJIJI() {
        return LJJIIZ().getHelpBoxRectF().centerY();
    }

    @Override // X.AbstractC733370Siy
    public final void LJJ() {
        LJJII().LIZJ.LJI();
    }

    public StickerBorderHelper LJJII() {
        return (StickerBorderHelper) this.LJ.getValue();
    }

    @Override // X.InterfaceC733390Sj0
    public final float getAlpha() {
        return LJJIIZ().getAlpha();
    }

    @Override // X.InterfaceC733390Sj0
    public float getCenterX() {
        return LJJIIZ().getCenterX();
    }

    @Override // X.InterfaceC733390Sj0
    public float getCenterY() {
        return LJJIIZ().getCenterY();
    }

    @Override // X.InterfaceC733390Sj0
    public final float getHeight() {
        return LJJIIZ().getNormalizedHeight();
    }

    @Override // X.InterfaceC733390Sj0
    public final float getRotation() {
        return LJJIIZ().getCoreRotation();
    }

    @Override // X.InterfaceC733390Sj0
    public float getScale() {
        return LJJIIZ().getCoreScale();
    }

    @Override // X.InterfaceC733390Sj0
    public final boolean getVisible() {
        if (LJJIIZ().getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC733390Sj0
    public final float getWidth() {
        return LJJIIZ().getNormalizedWidth();
    }

    @Override // X.InterfaceC733390Sj0
    public final void LJFF() {
        float fLJIIZILJ = LJIIZILJ();
        InfoStickerView infoStickerViewLJJIIZ = LJJIIZ();
        infoStickerViewLJJIIZ.getClass();
        C735010Slc.LIZ(infoStickerViewLJJIIZ, fLJIIZILJ);
        LJJIIZ().LJII();
    }

    @Override // X.InterfaceC733390Sj0
    public final boolean LJIIIIZZ() {
        if (C0S4R.LIZ()) {
            return false;
        }
        return LJJII().LIZJ.LJFF();
    }

    @Override // X.AbstractC733370Siy
    public final void LJJIFFI() {
        this.LIZIZ.LIZ().invoke(LJJIII(), Integer.valueOf(LJJIIJ()), LJJIIJZLJL(), LJJIII().j);
    }

    public void LJJIIZI() {
        LJJII().LIZ();
        if (!this.LIZ.LJJIJLIJ) {
            LJI(false);
        }
    }

    @Override // X.InterfaceC733390Sj0
    public final void hideBubble() {
        InterfaceC733730SjY<T> interfaceC733730SjY = this.LIZJ;
        if (interfaceC733730SjY != null && interfaceC733730SjY.L9()) {
            return;
        }
        LJJII().LIZ();
    }

    public final void LJJIJ() {
        RectF rectFInvoke = this.LIZIZ.LJI().invoke(LJJIII(), Integer.valueOf(LJJIIJ()), LJJIIJZLJL(), LJJIII().j);
        LJJIIZ().LJIIIIZZ(rectFInvoke.width(), rectFInvoke.height());
    }

    @Override // X.InterfaceC733390Sj0
    public final RectF getRegion() {
        if (C0S4R.LIZ()) {
            if (ABManager.getInstance().getBooleanValue(true, "responsible_sticker_container_not_cal_region", 31744, true)) {
                return new RectF(0.0f, 0.0f, 0.0f, 0.0f);
            }
            return LJJIIZ().getHelpBoxRectF();
        }
        return LJJIIZ().getHelpBoxRectF();
    }

    @Override // X.InterfaceC733390Sj0
    public final void LJI(boolean z) {
        if (!C0S4R.LIZ()) {
            LJJII().LIZIZ(z, false);
        }
    }

    @Override // X.InterfaceC733390Sj0
    public final void setGuideHelpBoxVisibility(boolean z) {
        if (z && !LJJII().LIZJ.LJ()) {
            LJJIJ();
        }
        LJJII().LIZJ.setGuideHelpBoxVisibility(z);
    }

    @Override // X.InterfaceC733390Sj0
    public final void LIZJ(RectF rectF) {
        InterfaceC733730SjY<T> interfaceC733730SjY = this.LIZJ;
        if (interfaceC733730SjY != null && interfaceC733730SjY.L9()) {
            return;
        }
        StickerBorderHelper stickerBorderHelperLJJII = LJJII();
        float rotation = LJJIIZ().getRotation();
        stickerBorderHelperLJJII.getClass();
        if (C0S4R.LIZ()) {
            return;
        }
        TimonTransmit.android_view_View_post(stickerBorderHelperLJJII.LIZ, new RunnableC734780SlF(stickerBorderHelperLJJII, rectF, rotation, PageSessionHandleDelay.DEFAULT));
    }

    @Override // X.InterfaceC733390Sj0
    public void LIZLLL(float f) {
        this.LIZIZ.LJIILLIIL().invoke(LJJIII(), Integer.valueOf(LJJIIJ()), LJJIIJZLJL(), Float.valueOf(f), Float.valueOf(getCenterY()), LJJIII().j);
        LJJIIZ().LJIIIZ(f);
    }

    @Override // X.InterfaceC733390Sj0
    public void LJ(float f) {
        this.LIZIZ.LJIILLIIL().invoke(LJJIII(), Integer.valueOf(LJJIIJ()), LJJIIJZLJL(), Float.valueOf(getCenterX()), Float.valueOf(f), LJJIII().j);
        LJJIIZ().LJIIJ(f);
    }

    @Override // X.InterfaceC733390Sj0
    public final void setAlpha(float f) {
        this.LIZIZ.getAlpha().invoke(Integer.valueOf(LJJIIJ()), LJJIIJZLJL(), Float.valueOf(f), LJJIII().j);
        LJJIIZ().setAlpha(f);
    }

    @Override // X.InterfaceC733390Sj0
    public void setScale(float f) {
        this.LIZIZ.LJIIIZ().invoke(LJJIII(), Integer.valueOf(LJJIIJ()), LJJIIJZLJL(), Float.valueOf(f), LJJIII().j);
        LJJIIZ().LJIIL(f);
    }

    @Override // X.InterfaceC733390Sj0
    public final void setVisible(boolean z) {
        float f;
        int i;
        Function4<Integer, String, Float, String, Unit> alpha = this.LIZIZ.getAlpha();
        Integer numValueOf = Integer.valueOf(LJJIIJ());
        String strLJJIIJZLJL = LJJIIJZLJL();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        alpha.invoke(numValueOf, strLJJIIJZLJL, Float.valueOf(f), LJJIII().j);
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        LJJIIZ().setVisibility(i);
        if (!z) {
            LJJIIZ().LJJIJLIJ();
            hideBubble();
        }
    }

    @Override // X.InterfaceC733390Sj0
    public final void LIZ(float f) {
        this.LIZIZ.LJIILJJIL().invoke(LJJIII(), Integer.valueOf(LJJIIJ()), LJJIIJZLJL(), Float.valueOf(-f), LJJIII().j);
        InfoStickerView infoStickerViewLJJIIZ = LJJIIZ();
        infoStickerViewLJJIIZ.j = f;
        if (!C0S4R.LIZ()) {
            infoStickerViewLJJIIZ.getHelpBoxView().setRotate(infoStickerViewLJJIIZ.getCoreRotation());
            infoStickerViewLJJIIZ.getHelpBoxView().F = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfoStickerView:updateRotation] ");
        sb.append(f);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC733390Sj0
    public void LJII(float f, float f2) {
        LJJIIZ().LJIIIZ(f);
        LJJIIZ().LJIIJ(f2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VEStickerRender(C733290Siq config, InterfaceC734980SlZ editor) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.LIZ = config;
        this.LIZIZ = editor;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, MediaPlayer.MEDIA_PLAYER_OPTION_CODECPOOL_RESPONSE));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1330));
    }

    @Override // X.InterfaceC733390Sj0
    public void LJIIIZ(float f, float f2) {
        ViewGroup viewGroup;
        ViewParent parent = LJJIIZ().getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        float fLIZ = C734990Sla.LIZ(LJJIII(), f, viewGroup);
        float fLIZIZ = C734990Sla.LIZIZ(LJJIII(), f2, viewGroup);
        C733290Siq c733290Siq = this.LIZ;
        if (!c733290Siq.LJJIIJZLJL) {
            fLIZ = 0.0f;
        }
        if (!c733290Siq.LJJIIZ) {
            fLIZIZ = 0.0f;
        }
        this.LIZIZ.LJIILLIIL().invoke(LJJIII(), Integer.valueOf(LJJIIJ()), LJJIIJZLJL(), Float.valueOf(LJJIIZ().getInnerCenterX() + fLIZ), Float.valueOf(LJJIIZ().getInnerCenterY() + fLIZIZ), LJJIII().j);
        LJJIIZ().LJIIJJI(fLIZ, fLIZIZ);
    }

    @Override // X.AbstractC733370Siy
    public void LJIJJLI(float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        float f7 = f;
        C733290Siq c733290Siq = this.LIZ;
        float f8 = 0.0f;
        if (!c733290Siq.LJJIIJZLJL) {
            f7 = 0.0f;
        }
        if (c733290Siq.LJJIIZ) {
            f8 = f2;
        }
        this.LIZIZ.LIZLLL().invoke(LJJIII(), Integer.valueOf(LJJIIJ()), LJJIIJZLJL(), Float.valueOf(LJJIIZ().getInnerCenterX() + f7), Float.valueOf(LJJIIZ().getInnerCenterY() + f8), Float.valueOf(f7), Float.valueOf(f8), Float.valueOf(-(getRotation() + f5)), Float.valueOf(LJJIII().LJJJJZI() * f6), Boolean.valueOf(z), LJJIII().j);
        LJJIIZ().LIZLLL(f7, f8, f5, f6);
    }

    @Override // X.AbstractC733370Siy
    public void LJIJJ(float f, float f2, float f3, float f4, boolean z, boolean z2, float f5, float f6) {
        float f7 = f;
        float f8 = f2;
        C733290Siq c733290Siq = this.LIZ;
        if (!c733290Siq.LJJIIJZLJL || !z2) {
            f7 = 0.0f;
        }
        if (!c733290Siq.LJJIIZ || !z2) {
            f8 = 0.0f;
            if (!z2) {
                this.LIZIZ.LIZLLL().invoke(LJJIII(), Integer.valueOf(LJJIIJ()), LJJIIJZLJL(), Float.valueOf(LJJIIZ().getInnerCenterX() + f7), Float.valueOf(LJJIIZ().getInnerCenterY() + 0.0f), Float.valueOf(f7), Float.valueOf(0.0f), Float.valueOf(-(getRotation() + f5)), Float.valueOf(LJJIII().LJJJJZI() * f6), Boolean.valueOf(z), LJJIII().j);
                LJJIIZ().LIZLLL(f7, 0.0f, f5, f6);
                if (!z) {
                    return;
                }
                LJJIII().LLIIJI(false);
                return;
            }
        }
        this.LIZIZ.LJIJ().invoke(LJJIII(), Integer.valueOf(LJJIIJ()), LJJIIJZLJL(), Float.valueOf(LJJIIZ().getInnerCenterX() + f7), Float.valueOf(LJJIIZ().getInnerCenterY() + f8), Float.valueOf(f7), Float.valueOf(f8), Float.valueOf(0.0f), Float.valueOf(1.0f), Boolean.valueOf(z), LJJIII().j);
        LJJIIZ().LJIIJJI(f7, f8);
    }
}
