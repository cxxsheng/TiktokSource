package com.ss.android.ugc.tools.sticker.text.v2;

import X.AbstractC733370Siy;
import X.C0S4R;
import X.C0SFP;
import X.C0SIO;
import X.C1FGX;
import X.C208500kS;
import X.C733230Sik;
import X.C733290Siq;
import X.C733760Sjb;
import X.C734710Sl8;
import X.C736350Snm;
import X.C739190SsM;
import X.InterfaceC733730SjY;
import X.InterfaceC733770Sjc;
import X.InterfaceC738050SqW;
import X.InterfaceC739170SsK;
import android.content.Context;
import android.graphics.Point;
import android.graphics.RectF;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxAction;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxScene;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.TextStickerClickAction;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.render.TextStickerRenderV2;
import com.ss.android.ugc.tools.sticker.text.v2.ui.TextStickerDrawHandlerV2;
import com.ss.android.ugc.tools.sticker.text.v2.ui.TextStickerViewV2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class TextStickerV2 extends BaseSticker implements InterfaceC738050SqW {
    public final int K;
    public final C0SFP L;
    public final InterfaceC733730SjY<TextStickerV2> M;
    public final InterfaceC739170SsK N;

    /* renamed from: O, reason: collision with root package name */
    public final InterfaceC733770Sjc f14096O;
    public final C734710Sl8 P;
    public final Lazy Q;
    public final TextStickerModel R;
    public final boolean S;
    public final int T;
    public boolean U;
    public int V;
    public int W;

    /* renamed from: X, reason: collision with root package name */
    public int f14097X;

    /* renamed from: Y, reason: collision with root package name */
    public TextStickerRenderV2 f14098Y;
    public final String Z;

    @Override // X.InterfaceC738050SqW
    public final void LIZIZ() {
        this.G = false;
    }

    @Override // X.InterfaceC738050SqW
    public final void LJFF() {
        this.G = true;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJJZZI() {
    }

    @Override // X.InterfaceC734580Skv
    public final C1FGX LIZJ() {
        return this.R;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJJIIZ() {
        return this.S;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJJ() {
        return this.T;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final AbstractC733370Siy LJJJJJL() {
        return this.f14098Y;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJJLZIJ() {
        return this.V;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJLI() {
        return this.K;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJLIIIIJ() {
        return this.f14097X;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJLIIIJ() {
        return this.W;
    }

    public final C0SFP LLIILII() {
        return this.L;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJIIZI() {
        return super.LJJIIZI();
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJJLIIIJLJLI() {
        this.f14098Y.hideBubble();
        if (!this.a.LJJIJLIJ) {
            LJLIIL();
        }
        InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY = this.M;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJIJJ(this);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLIIL() {
        if (this.a.LJJIJLIJ && this.G) {
            return;
        }
        TextStickerViewV2 textStickerViewV2LJJIII = this.f14098Y.LJJIII();
        TextStickerDrawHandlerV2 mDrawHandler = textStickerViewV2LJJIII.getMDrawHandler();
        mDrawHandler.LJIILIIL = false;
        mDrawHandler.LJIILLIIL = false;
        mDrawHandler.LJIIZILJ = false;
        mDrawHandler.LJIILJJIL = false;
        mDrawHandler.LJIILL = false;
        mDrawHandler.LJIJ = false;
        textStickerViewV2LJJIII.invalidate();
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJLJJLL() {
        if (C0S4R.LIZ() && C208500kS.LIZ()) {
            return true;
        }
        if (LLIILZL(null, true)) {
            InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY = this.M;
            if (interfaceC733730SjY != null) {
                interfaceC733730SjY.LJIJI(this, false);
            }
            return true;
        }
        super.LJLJJLL();
        InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY2 = this.M;
        if (interfaceC733730SjY2 != null) {
            interfaceC733730SjY2.LJIJI(this, false);
        }
        return true;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLJJL(BubbleItemType bubbleItem) {
        Intrinsics.checkNotNullParameter(bubbleItem, "bubbleItem");
        InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY = this.M;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJIILIIL(bubbleItem, this);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LLI(int i) {
        this.C = i;
        this.L.LIZIZ.setEndTime(i);
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LLIIIILZ(int i) {
        this.V = i;
        this.L.LIZIZ.setStartTime(i);
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LLIIIJ(int i) {
        this.f14097X = i;
        this.L.LIZIZ.setUiEndTime(i);
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LLIIIL(int i) {
        this.W = i;
        this.L.LIZIZ.setUiStartTime(i);
    }

    public final void LLIIZ(int i) {
        this.f14098Y.LJJIII().setTextPaintAlpha(i);
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJJLIIIJLLLLLLLZ(BoundingBoxScene boundingBoxScene) {
        this.U = true;
        this.f14098Y.hideBubble();
        LJLIIL();
        InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY = this.M;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJIIIIZZ(this, null);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJJLIIJ(BoundingBoxScene boundingBoxScene) {
        this.f14098Y.hideBubble();
        if (!this.a.LJJIJLIJ) {
            LJLIIL();
        }
        InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY = this.M;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJ(this, null);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJLJL(RectF rectF) {
        if (LLIILZL(rectF, false)) {
            InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY = this.M;
            if (interfaceC733730SjY != null) {
                interfaceC733730SjY.LJIJI(this, false);
            }
            return true;
        }
        LLFF(true);
        InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY2 = this.M;
        if (interfaceC733730SjY2 != null) {
            interfaceC733730SjY2.LJIJI(this, false);
        }
        return true;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLJLJ(BoundingBoxScene boundingBoxScene) {
        if (C0S4R.LIZ() && C208500kS.LIZ()) {
            InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY = this.M;
            if (interfaceC733730SjY != null) {
                interfaceC733730SjY.LJ(this, boundingBoxScene);
                return;
            }
            return;
        }
        if (LLIILZL(null, true)) {
            return;
        }
        super.LJLJLJ(boundingBoxScene);
        InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY2 = this.M;
        if (interfaceC733730SjY2 != null) {
            interfaceC733730SjY2.LJII(this);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLJLLL(RectF rectF) {
        if (C0S4R.LIZ() && C208500kS.LIZ()) {
            InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY = this.M;
            if (interfaceC733730SjY != null) {
                interfaceC733730SjY.LJ(this, null);
                return;
            }
            return;
        }
        if (LLIILZL(rectF, true)) {
            return;
        }
        super.LJLJLLL(rectF);
        InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY2 = this.M;
        if (interfaceC733730SjY2 != null) {
            interfaceC733730SjY2.LJII(this);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LLIIJI(boolean z) {
        TextStickerViewV2 textStickerViewV2LJJIII = this.f14098Y.LJJIII();
        boolean z2 = this.G;
        TextStickerDrawHandlerV2 mDrawHandler = textStickerViewV2LJJIII.getMDrawHandler();
        mDrawHandler.LJIILJJIL = false;
        mDrawHandler.LJIILLIIL = true;
        mDrawHandler.LJIJ = false;
        if (!z) {
            C733290Siq c733290Siq = textStickerViewV2LJJIII.a.LIZ;
            if (c733290Siq.LJJII || c733290Siq.LJJIJLIJ) {
                TextStickerDrawHandlerV2 mDrawHandler2 = textStickerViewV2LJJIII.getMDrawHandler();
                mDrawHandler2.LJIILJJIL = false;
                mDrawHandler2.LJJI = false;
                mDrawHandler2.LJIIZILJ = true;
                mDrawHandler2.LJIJ = false;
            }
        }
        if (textStickerViewV2LJJIII.a.LIZ.LJJIJLIJ) {
            if (z2) {
                textStickerViewV2LJJIII.getMDrawHandler().LJIILL = true;
            } else {
                textStickerViewV2LJJIII.getMDrawHandler().LJIILL = false;
                textStickerViewV2LJJIII.getMDrawHandler().LJIJ = true;
            }
        }
        textStickerViewV2LJJIII.invalidate();
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJIIIIZZ(float f, float f2) {
        if (this.f14098Y.LJIIIIZZ() && this.f14098Y.LJIIJJI(f, f2)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJIIIZ(float f, float f2) {
        if (this.f14098Y.LJIIIIZZ() && this.f14098Y.LJIIL(f, f2)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJIIJJI(float f, float f2) {
        if (this.f14098Y.LJIIIIZZ() && this.f14098Y.LJIILIIL(f, f2)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJIILL(float f, float f2) {
        if (this.f14098Y.LJIIIIZZ() && this.f14098Y.LJIILL(f, f2)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJJLIIIJL(BoundingBoxAction action, BoundingBoxScene boundingBoxScene) {
        InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY;
        Intrinsics.checkNotNullParameter(action, "action");
        int i = C733230Sik.LIZ[action.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4 && (interfaceC733730SjY = this.M) != null) {
                        interfaceC733730SjY.LJIJJ(this);
                        return;
                    }
                    return;
                }
                InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY2 = this.M;
                if (interfaceC733730SjY2 == null) {
                    return;
                }
                interfaceC733730SjY2.LJIILLIIL(this);
                return;
            }
            InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY3 = this.M;
            if (interfaceC733730SjY3 == null) {
                return;
            }
            interfaceC733730SjY3.LJ(this, boundingBoxScene);
            return;
        }
        InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY4 = this.M;
        if (interfaceC733730SjY4 == null) {
            return;
        }
        interfaceC733730SjY4.LJIIIIZZ(this, boundingBoxScene);
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLL(float f, float f2) {
        TextStickerRenderV2 textStickerRenderV2 = this.f14098Y;
        textStickerRenderV2.LJFF = false;
        C733290Siq c733290Siq = textStickerRenderV2.LIZ.L.LIZ;
        if (!c733290Siq.LJJII && !c733290Siq.LJJIJLIJ) {
            textStickerRenderV2.LJI(false);
        }
        super.LJLL(f, f2);
        InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY = this.M;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LIZLLL(this);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJZI(float f, float f2) {
        InterfaceC733770Sjc interfaceC733770Sjc;
        Function1<TextStickerV2, Unit> function1LIZIZ;
        TextStickerRenderV2 textStickerRenderV2 = this.f14098Y;
        ((Point) textStickerRenderV2.LJJII().LJIIJ.getValue()).set(((int) f) - C736350Snm.LJIIIZ(C736350Snm.LIZ), (int) f2);
        if (textStickerRenderV2.LJFF && textStickerRenderV2.LIZ.L.LIZIZ.getStickerNleUuid() != null && (interfaceC733770Sjc = textStickerRenderV2.LIZIZ) != null && (function1LIZIZ = interfaceC733770Sjc.LIZIZ()) != null) {
            function1LIZIZ.invoke(textStickerRenderV2.LIZ);
        }
        textStickerRenderV2.LJFF = false;
        super.LJZI(f, f2);
        InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY = this.M;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJIIJ(this);
        }
    }

    public final boolean LLIILZL(RectF rectF, boolean z) {
        InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY;
        if (this.U) {
            this.U = false;
            return true;
        }
        if (this.G && !C0SIO.LIZ()) {
            return true;
        }
        if (this.L.LIZIZ.getClickAction() == TextStickerClickAction.EnterEditMode.getValue()) {
            InterfaceC733770Sjc interfaceC733770Sjc = this.f14098Y.LIZIZ;
            if (interfaceC733770Sjc != null) {
                interfaceC733770Sjc.LIZJ(this);
            }
            return true;
        }
        C733290Siq c733290Siq = this.a;
        if (!c733290Siq.LJJIJLIJ && !c733290Siq.LJJII) {
            if (!this.G || !C0SIO.LIZ()) {
                return false;
            }
            return true;
        }
        if (C0S4R.LIZ()) {
            InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY2 = this.M;
            if (interfaceC733730SjY2 != null && interfaceC733730SjY2.LIZJ()) {
                this.M.LJ(this, null);
            }
        } else {
            if (this.f14098Y.LJIIIIZZ()) {
                LJJLIIJ(null);
                return true;
            }
            LLFF(true);
            if (!this.a.LJJIJLIJ) {
                if (z) {
                    this.f14098Y.LIZJ(rectF);
                }
            } else {
                InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY3 = this.M;
                if (interfaceC733730SjY3 != null) {
                    interfaceC733730SjY3.LJIILL(this);
                }
            }
            LLIIJI(false);
            InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY4 = this.M;
            if (interfaceC733730SjY4 != null && interfaceC733730SjY4.LIZJ() && (interfaceC733730SjY = this.M) != null) {
                interfaceC733730SjY.LJ(this, null);
                return true;
            }
        }
        return true;
    }

    public final String LLIIL(int i, int i2, int i3, String dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        TimonTransmit.android_view_View_post(((C739190SsM) this.Q.getValue()).LIZIZ, new Runnable() { // from class: X.0Sjd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LLFF(false);
            }
        });
        return ((C739190SsM) this.Q.getValue()).LIZ(i, i2, i3, dir, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextStickerV2(Context context, int i, C0SFP model, InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY, InterfaceC739170SsK interfaceC739170SsK, InterfaceC733770Sjc interfaceC733770Sjc, C734710Sl8 _coordinateTransformer) {
        super(model.LIZ);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(_coordinateTransformer, "_coordinateTransformer");
        this.K = i;
        this.L = model;
        this.M = interfaceC733730SjY;
        this.N = interfaceC739170SsK;
        this.f14096O = interfaceC733770Sjc;
        this.P = _coordinateTransformer;
        this.Q = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1333));
        this.R = model.LIZIZ;
        this.S = true;
        this.T = 6;
        this.g = _coordinateTransformer;
        C733290Siq c733290Siq = this.a;
        this.V = c733290Siq.LJIILIIL;
        this.W = c733290Siq.LJIILL;
        this.f14097X = c733290Siq.LJIILLIIL;
        TextStickerRenderV2 textStickerRenderV2 = new TextStickerRenderV2(context, this, this.f14096O, this.P);
        this.f14098Y = textStickerRenderV2;
        textStickerRenderV2.LIZLLL = new C733760Sjb(this);
        LLIIIZ(model.LIZ.LJJ);
        this.Z = "";
    }
}
