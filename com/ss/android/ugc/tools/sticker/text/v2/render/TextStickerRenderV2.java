package com.ss.android.ugc.tools.sticker.text.v2.render;

import X.AbstractC733370Siy;
import X.C0S4R;
import X.C734710Sl8;
import X.C735010Slc;
import X.InterfaceC733730SjY;
import X.InterfaceC733770Sjc;
import X.RunnableC734780SlF;
import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import com.ss.android.ugc.tools.sticker.helper.border.StickerBorderHelper;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import com.ss.android.ugc.tools.sticker.text.v2.ui.TextStickerDrawHandlerV2;
import com.ss.android.ugc.tools.sticker.text.v2.ui.TextStickerViewV2;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public class TextStickerRenderV2 extends AbstractC733370Siy {
    public final TextStickerV2 LIZ;
    public final InterfaceC733770Sjc LIZIZ;
    public final C734710Sl8 LIZJ;
    public InterfaceC733730SjY<TextStickerV2> LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final transient WeakReference<Context> LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;

    @Override // X.InterfaceC733390Sj0
    public final boolean LJIIJ() {
        return this.LJ;
    }

    @Override // X.InterfaceC733390Sj0
    public final View getContentView() {
        return LJJIII();
    }

    @Override // X.InterfaceC733390Sj0
    public final boolean LIZIZ() {
        return LJJII().LIZJ.LIZIZ();
    }

    @Override // X.InterfaceC733390Sj0
    public final boolean LJIIIIZZ() {
        return LJJII().LIZJ.LJFF();
    }

    @Override // X.AbstractC733370Siy
    public final float LJIJ() {
        return LJJIII().getHelpBoxRectF().centerX();
    }

    @Override // X.AbstractC733370Siy
    public final float LJIJI() {
        return LJJIII().getHelpBoxRectF().centerY();
    }

    @Override // X.AbstractC733370Siy
    public final void LJJ() {
        LJJII().LIZJ.LJI();
    }

    public final StickerBorderHelper LJJII() {
        return (StickerBorderHelper) this.LJIIIIZZ.getValue();
    }

    public TextStickerViewV2 LJJIII() {
        return (TextStickerViewV2) this.LJII.getValue();
    }

    @Override // X.InterfaceC733390Sj0
    public final float getAlpha() {
        return LJJIII().getCoreAlpha();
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
    public final RectF getRegion() {
        return LJJIII().getHelpBoxRectF();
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
    public final void LJFF() {
        TextStickerViewV2 textStickerViewV2LJJIII = LJJIII();
        textStickerViewV2LJJIII.getClass();
        C735010Slc.LIZ(textStickerViewV2LJJIII, 0.4f);
        LJJIII().invalidate();
    }

    @Override // X.AbstractC733370Siy
    public final void LJJIFFI() {
        InterfaceC733770Sjc interfaceC733770Sjc;
        Function3<TextStickerV2, String, String, Unit> function3LIZ;
        String stickerNleUuid = this.LIZ.LLIILII().LIZIZ.getStickerNleUuid();
        if (stickerNleUuid != null && (interfaceC733770Sjc = this.LIZIZ) != null && (function3LIZ = interfaceC733770Sjc.LIZ()) != null) {
            TextStickerV2 textStickerV2 = this.LIZ;
            function3LIZ.invoke(textStickerV2, stickerNleUuid, textStickerV2.j);
        }
    }

    @Override // X.InterfaceC733390Sj0
    public final void hideBubble() {
        InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY = this.LIZLLL;
        if (interfaceC733730SjY != null && interfaceC733730SjY.L9()) {
            return;
        }
        this.LJ = false;
        LJJII().LIZ();
    }

    @Override // X.InterfaceC733390Sj0
    public final void LIZLLL(float f) {
        LJJIII().LJIIIZ(f);
    }

    @Override // X.InterfaceC733390Sj0
    public final void LJ(float f) {
        LJJIII().LJIIJ(f);
    }

    @Override // X.InterfaceC733390Sj0
    public final void setAlpha(float f) {
        LJJIII().LJIIIIZZ(f);
    }

    @Override // X.InterfaceC733390Sj0
    public final void setGuideHelpBoxVisibility(boolean z) {
        LJJII().LIZJ.setGuideHelpBoxVisibility(z);
    }

    @Override // X.InterfaceC733390Sj0
    public final void LIZ(float f) {
        if (this.LIZ.LLIILII().LIZ.LJJIIJ) {
            LJJIII().LJIILIIL(f);
        }
    }

    @Override // X.InterfaceC733390Sj0
    public final void LJI(boolean z) {
        StickerBorderHelper stickerBorderHelperLJJII = LJJII();
        InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY = this.LIZLLL;
        boolean z2 = false;
        if (interfaceC733730SjY != null && interfaceC733730SjY.LIZIZ()) {
            z2 = true;
        }
        stickerBorderHelperLJJII.LIZIZ(z, z2);
    }

    @Override // X.InterfaceC733390Sj0
    public final void setScale(float f) {
        if (this.LIZ.LLIILII().LIZ.LJJIJIIJI) {
            LJJIII().LJIILJJIL(f);
        }
    }

    @Override // X.InterfaceC733390Sj0
    public final void LIZJ(RectF rectF) {
        InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY = this.LIZLLL;
        if (interfaceC733730SjY != null && interfaceC733730SjY.L9()) {
            return;
        }
        this.LJ = true;
        StickerBorderHelper stickerBorderHelperLJJII = LJJII();
        float rotation = LJJIII().getRotation();
        long j = this.LIZ.LLIILII().LIZ.LJJIJIIJIL;
        stickerBorderHelperLJJII.getClass();
        if (C0S4R.LIZ()) {
            return;
        }
        TimonTransmit.android_view_View_post(stickerBorderHelperLJJII.LIZ, new RunnableC734780SlF(stickerBorderHelperLJJII, rectF, rotation, j));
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
        if (!z) {
            if (!this.LIZ.LLIILII().LIZ.LJJIJLIJ) {
                LJJIII().LJJIJLIJ();
            }
            hideBubble();
        }
    }

    @Override // X.InterfaceC733390Sj0
    public final void LJII(float f, float f2) {
        LJJIII().LJIIIZ(f);
        LJJIII().LJIIJ(f2);
    }

    @Override // X.AbstractC733370Siy
    public final boolean LJIIL(float f, float f2) {
        TextStickerDrawHandlerV2 mDrawHandler = LJJIII().getMDrawHandler();
        mDrawHandler.getClass();
        RectF rectF = mDrawHandler.LJJIII;
        return new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom).contains(f, f2);
    }

    @Override // X.InterfaceC733390Sj0
    public final void LJIIIZ(float f, float f2) {
        if (!this.LIZ.LLIILII().LIZ.LJJIIJZLJL) {
            f = 0.0f;
        }
        if (!this.LIZ.LLIILII().LIZ.LJJIIZ) {
            f2 = 0.0f;
        }
        LJJIII().LJIIL(f, f2);
    }

    @Override // X.AbstractC733370Siy
    public final boolean LJIIJJI(float f, float f2) {
        TextStickerDrawHandlerV2 mDrawHandler = LJJIII().getMDrawHandler();
        if (!mDrawHandler.LJIJ) {
            return false;
        }
        RectF rectF = mDrawHandler.LJJIJL;
        return new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom).contains(f, f2);
    }

    @Override // X.AbstractC733370Siy
    public final boolean LJIILIIL(float f, float f2) {
        TextStickerDrawHandlerV2 mDrawHandler = LJJIII().getMDrawHandler();
        if (mDrawHandler.LJIILL) {
            return false;
        }
        RectF rectF = mDrawHandler.LJJIIZ;
        return new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom).contains(f, f2);
    }

    @Override // X.AbstractC733370Siy
    public final boolean LJIILL(float f, float f2) {
        TextStickerDrawHandlerV2 mDrawHandler = LJJIII().getMDrawHandler();
        mDrawHandler.getClass();
        RectF rectF = mDrawHandler.LJJIJIIJI;
        if (!new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom).contains(f, f2)) {
            return false;
        }
        if (!mDrawHandler.LJIILIIL && !mDrawHandler.LJIILLIIL && !mDrawHandler.LJIIZILJ) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextStickerRenderV2(Context context, TextStickerV2 sticker, InterfaceC733770Sjc interfaceC733770Sjc, C734710Sl8 coordinateTransformer) {
        super(sticker.LLIILII().LIZ);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(coordinateTransformer, "coordinateTransformer");
        this.LIZ = sticker;
        this.LIZIZ = interfaceC733770Sjc;
        this.LIZJ = coordinateTransformer;
        this.LJI = new WeakReference<>(context);
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS542S0200000_17(this, context, 133));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1334));
    }

    @Override // X.AbstractC733370Siy
    public final void LJIJJLI(float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        if (!this.LIZ.LLIILII().LIZ.LJJIIJZLJL) {
            f3 = 0.0f;
        }
        if (!this.LIZ.LLIILII().LIZ.LJJIIZ) {
            f4 = 0.0f;
        }
        LJJIII().LJIIL(f3, f4);
        if (this.LIZ.LLIILII().LIZ.LJJIJIIJI) {
            LJJIII().LJIILJJIL(f6);
        }
        if (this.LIZ.LLIILII().LIZ.LJJIIJ) {
            LJJIII().LJIILIIL(f5 + getRotation());
        }
        this.LJFF = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c A[PHI: r6
      0x001c: PHI (r6v2 float) = (r6v1 float), (r6v0 float) binds: [B:12:0x0028, B:7:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC733370Siy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJ(float r3, float r4, float r5, float r6, boolean r7, boolean r8, float r9, float r10) {
        /*
            r2 = this;
            com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2 r0 = r2.LIZ
            X.0SFP r0 = r0.LLIILII()
            X.0Siq r0 = r0.LIZ
            boolean r0 = r0.LJJIIJZLJL
            if (r0 == 0) goto L57
            if (r8 == 0) goto L57
        Le:
            com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2 r0 = r2.LIZ
            X.0SFP r0 = r0.LLIILII()
            X.0Siq r0 = r0.LIZ
            boolean r0 = r0.LJJIIZ
            if (r0 == 0) goto L27
            if (r8 == 0) goto L2b
        L1c:
            com.ss.android.ugc.tools.sticker.text.v2.ui.TextStickerViewV2 r0 = r2.LJJIII()
            r0.LJIIL(r5, r6)
        L23:
            r0 = 1
            r2.LJFF = r0
            return
        L27:
            r6 = 0
            if (r8 == 0) goto L2b
            goto L1c
        L2b:
            com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2 r0 = r2.LIZ
            X.0SFP r0 = r0.LLIILII()
            X.0Siq r0 = r0.LIZ
            boolean r0 = r0.LJJIJIIJI
            if (r0 == 0) goto L3e
            com.ss.android.ugc.tools.sticker.text.v2.ui.TextStickerViewV2 r0 = r2.LJJIII()
            r0.LJIILJJIL(r10)
        L3e:
            com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2 r0 = r2.LIZ
            X.0SFP r0 = r0.LLIILII()
            X.0Siq r0 = r0.LIZ
            boolean r0 = r0.LJJIIJ
            if (r0 == 0) goto L23
            com.ss.android.ugc.tools.sticker.text.v2.ui.TextStickerViewV2 r1 = r2.LJJIII()
            float r0 = r2.getRotation()
            float r9 = r9 + r0
            r1.LJIILIIL(r9)
            goto L23
        L57:
            r5 = 0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.tools.sticker.text.v2.render.TextStickerRenderV2.LJIJJ(float, float, float, float, boolean, boolean, float, float):void");
    }
}
