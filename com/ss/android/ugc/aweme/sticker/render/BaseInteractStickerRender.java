package com.ss.android.ugc.aweme.sticker.render;

import X.AbstractC733370Siy;
import X.C0S4R;
import X.C733290Siq;
import X.C735010Slc;
import X.InterfaceC733730SjY;
import X.RunnableC734780SlF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.sticker.ui.InteractStickerContentView;
import com.ss.android.ugc.tools.sticker.helper.border.StickerBorderHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public abstract class BaseInteractStickerRender<T> extends AbstractC733370Siy {
    public final C733290Siq LIZ;
    public InterfaceC733730SjY<T> LIZIZ;
    public final Lazy LIZJ;

    public abstract InteractStickerContentView LJJIII();

    public abstract void LJJIIJ();

    @Override // X.InterfaceC733390Sj0
    public final boolean LJIIJ() {
        return LJJII().LJI;
    }

    @Override // X.InterfaceC733390Sj0
    public final View getContentView() {
        return LJJIII();
    }

    @Override // X.InterfaceC733390Sj0
    public final void hideBubble() {
        LJJII().LIZ();
    }

    @Override // X.InterfaceC733390Sj0
    public final boolean LIZIZ() {
        return LJJII().LIZJ.LIZIZ();
    }

    @Override // X.InterfaceC733390Sj0
    public final void LJFF() {
        float fLJIIZILJ = LJIIZILJ();
        InteractStickerContentView interactStickerContentViewLJJIII = LJJIII();
        interactStickerContentViewLJJIII.getClass();
        C735010Slc.LIZ(interactStickerContentViewLJJIII, fLJIIZILJ);
    }

    @Override // X.InterfaceC733390Sj0
    public final boolean LJIIIIZZ() {
        return LJJII().LIZJ.LJFF();
    }

    public final StickerBorderHelper LJJII() {
        return (StickerBorderHelper) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC733390Sj0
    public final float getAlpha() {
        return LJJIII().getAlpha();
    }

    @Override // X.InterfaceC733390Sj0
    public final float getCenterX() {
        return LJJIII().getCenterX();
    }

    @Override // X.InterfaceC733390Sj0
    public final float getCenterY() {
        return LJJIII().getCenterY();
    }

    @Override // X.InterfaceC733390Sj0
    public final float getHeight() {
        return LJJIII().getNormalizedHeight();
    }

    @Override // X.InterfaceC733390Sj0
    public final float getRotation() {
        return LJJIII().getCoreRotation();
    }

    @Override // X.InterfaceC733390Sj0
    public final float getScale() {
        return LJJIII().getCoreScale();
    }

    @Override // X.InterfaceC733390Sj0
    public final boolean getVisible() {
        if (LJJIII().getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC733390Sj0
    public final float getWidth() {
        return LJJIII().getNormalizedWidth();
    }

    @Override // X.InterfaceC733390Sj0
    public final RectF getRegion() {
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(LJJIII().getCoreView(), rect);
        return new RectF(rect);
    }

    @Override // X.InterfaceC733390Sj0
    public final void LIZ(float f) {
        LJJIII().LJIIJJI(f);
    }

    @Override // X.InterfaceC733390Sj0
    public final void LIZLLL(float f) {
        LJJIII().LJIIIIZZ(f);
    }

    @Override // X.InterfaceC733390Sj0
    public final void LJ(float f) {
        LJJIII().LJIIIZ(f);
    }

    @Override // X.InterfaceC733390Sj0
    public final void setAlpha(float f) {
        LJJIII().setAlpha(f);
    }

    @Override // X.InterfaceC733390Sj0
    public final void setGuideHelpBoxVisibility(boolean z) {
        LJJIII().setGuideHelpBoxVisibility(z);
    }

    @Override // X.InterfaceC733390Sj0
    public final void setScale(float f) {
        LJJIII().LJIIL(f);
    }

    @Override // X.InterfaceC733390Sj0
    public final void LJI(boolean z) {
        LJJII().LIZIZ(z, false);
    }

    @Override // X.InterfaceC733390Sj0
    public final void setVisible(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        LJJIII().setVisibility(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseInteractStickerRender(C733290Siq config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 254));
    }

    @Override // X.InterfaceC733390Sj0
    public final void LIZJ(RectF rectF) {
        StickerBorderHelper stickerBorderHelperLJJII = LJJII();
        float rotation = LJJIII().getRotation();
        stickerBorderHelperLJJII.getClass();
        if (!C0S4R.LIZ()) {
            TimonTransmit.android_view_View_post(stickerBorderHelperLJJII.LIZ, new RunnableC734780SlF(stickerBorderHelperLJJII, rectF, rotation, PageSessionHandleDelay.DEFAULT));
        }
    }

    @Override // X.InterfaceC733390Sj0
    public void LJIIIZ(float f, float f2) {
        LJJIII().LJIIJ(f, f2);
    }

    @Override // X.InterfaceC733390Sj0
    public final void LJII(float f, float f2) {
        LJJIII().LJIIIIZZ(f);
        LJJIII().LJIIIZ(f2);
    }

    @Override // X.AbstractC733370Siy
    public void LJIJJLI(float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        LJIIIZ(f3, f4);
        LIZ(f5 + getRotation());
        setScale(f6);
    }

    @Override // X.AbstractC733370Siy
    public final void LJIJJ(float f, float f2, float f3, float f4, boolean z, boolean z2, float f5, float f6) {
        LJIIIZ(f3, f4);
    }
}
