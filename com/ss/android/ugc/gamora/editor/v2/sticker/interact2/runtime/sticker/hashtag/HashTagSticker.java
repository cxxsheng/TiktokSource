package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.hashtag;

import X.AbstractC733370Siy;
import X.AbstractC735080Slj;
import X.C734710Sl8;
import X.C739070SsA;
import X.C739080SsB;
import X.C739190SsM;
import X.InterfaceC733730SjY;
import android.content.Context;
import android.graphics.RectF;
import com.ss.android.ugc.aweme.property.ToolsVideoTemplateMainRatio;
import com.ss.android.ugc.aweme.setting.HashTagStickerNewStyle;
import com.ss.android.ugc.aweme.sticker.render.BaseInteractStickerRender;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.hashtag.HashTagSticker;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxScene;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class HashTagSticker extends AbstractC735080Slj<HashTagSticker> {
    public final int L;
    public final C739080SsB M;
    public final C739070SsA N;

    /* renamed from: O, reason: collision with root package name */
    public final boolean f13942O;
    public final int P;
    public final boolean Q;
    public final boolean R;
    public final Lazy S;

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJIJJ() {
        return this.Q;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJJIJL() {
        return this.f13942O;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJJ() {
        return this.P;
    }

    @Override // X.AbstractC735080Slj, com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final AbstractC733370Siy LJJJJJL() {
        return this.N;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJJJLL() {
        return this.R;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJLI() {
        return this.L;
    }

    @Override // X.AbstractC735080Slj
    /* renamed from: LLIIL */
    public final BaseInteractStickerRender<HashTagSticker> LJJJJJL() {
        return this.N;
    }

    @Override // X.AbstractC735080Slj
    public final boolean LLIILII() {
        return LLIIZ();
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJLJJLL() {
        super.LJLJJLL();
        InterfaceC733730SjY<T> interfaceC733730SjY = this.K;
        if (interfaceC733730SjY != 0) {
            interfaceC733730SjY.LJIJI(this, false);
            return true;
        }
        return true;
    }

    public final boolean LLIIZ() {
        if (HashTagStickerNewStyle.getEnable() && this.M.LIZIZ.getContent().hashtagNewStyle) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLJJL(BubbleItemType bubbleItem) {
        Intrinsics.checkNotNullParameter(bubbleItem, "bubbleItem");
        InterfaceC733730SjY<T> interfaceC733730SjY = this.K;
        if (interfaceC733730SjY != 0) {
            interfaceC733730SjY.LJIILIIL(bubbleItem, this);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJLJL(RectF rectF) {
        LLFF(true);
        InterfaceC733730SjY<T> interfaceC733730SjY = this.K;
        if (interfaceC733730SjY != 0) {
            interfaceC733730SjY.LJIJI(this, false);
        }
        return true;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLJLJ(BoundingBoxScene boundingBoxScene) {
        super.LJLJLJ(boundingBoxScene);
        InterfaceC733730SjY<T> interfaceC733730SjY = this.K;
        if (interfaceC733730SjY != 0) {
            interfaceC733730SjY.LJII(this);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLJLLL(RectF rectF) {
        super.LJLJLLL(rectF);
        InterfaceC733730SjY<T> interfaceC733730SjY = this.K;
        if (interfaceC733730SjY != 0) {
            interfaceC733730SjY.LJII(this);
        }
    }

    public final String LLIILZL(int i, int i2, int i3, String dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        TimonTransmit.android_view_View_post(((C739190SsM) this.S.getValue()).LIZIZ, new Runnable() { // from class: X.0SsE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LLFF(false);
            }
        });
        return ((C739190SsM) this.S.getValue()).LIZ(i, i2, i3, dir, ToolsVideoTemplateMainRatio.LIZ());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HashTagSticker(Context context, int i, C739080SsB model, final InterfaceC733730SjY<HashTagSticker> interfaceC733730SjY, C734710Sl8 coordinateTransformer) {
        super(model.LIZ, interfaceC733730SjY);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(coordinateTransformer, "coordinateTransformer");
        this.L = i;
        this.M = model;
        C739070SsA c739070SsA = new C739070SsA(context, model, coordinateTransformer);
        this.N = c739070SsA;
        this.f13942O = LLIIZ();
        this.P = 6;
        this.Q = !LLIIZ();
        this.R = !LLIIZ();
        this.S = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1250));
        c739070SsA.LIZIZ = new InterfaceC733730SjY<HashTagSticker>() { // from class: X.0Smd
            @Override // X.InterfaceC733730SjY
            public final boolean L9() {
                return false;
            }

            @Override // X.InterfaceC733730SjY
            public final boolean LIZ(int i2) {
                return false;
            }

            @Override // X.InterfaceC733730SjY
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.InterfaceC733730SjY
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LIZLLL(HashTagSticker hashTagSticker) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJFF(HashTagSticker hashTagSticker) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJI(HashTagSticker hashTagSticker) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJII(HashTagSticker hashTagSticker) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIIZ(HashTagSticker hashTagSticker) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIJ(HashTagSticker hashTagSticker) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIJJI(BaseSticker baseSticker) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIILJJIL(HashTagSticker hashTagSticker) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIILLIIL(HashTagSticker hashTagSticker) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIJJ(HashTagSticker hashTagSticker) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIJJLI(HashTagSticker hashTagSticker) {
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIILL(HashTagSticker hashTagSticker) {
                InterfaceC733730SjY<HashTagSticker> interfaceC733730SjY2 = interfaceC733730SjY;
                if (interfaceC733730SjY2 != null) {
                    interfaceC733730SjY2.LJIILL(this);
                }
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIJ(HashTagSticker hashTagSticker) {
                InterfaceC733730SjY<HashTagSticker> interfaceC733730SjY2 = interfaceC733730SjY;
                if (interfaceC733730SjY2 != null) {
                    interfaceC733730SjY2.LJIJ(this);
                }
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJ(HashTagSticker hashTagSticker, BoundingBoxScene boundingBoxScene) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIIIZZ(HashTagSticker hashTagSticker, BoundingBoxScene boundingBoxScene) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIL(HashTagSticker hashTagSticker, Float f) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIJI(HashTagSticker hashTagSticker, boolean z) {
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIILIIL(BubbleItemType itemType, HashTagSticker hashTagSticker) {
                Intrinsics.checkNotNullParameter(itemType, "itemType");
                InterfaceC733730SjY<HashTagSticker> interfaceC733730SjY2 = interfaceC733730SjY;
                if (interfaceC733730SjY2 != null) {
                    interfaceC733730SjY2.LJIILIIL(itemType, this);
                }
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIIZILJ(BubbleItemType itemType, HashTagSticker hashTagSticker) {
                Intrinsics.checkNotNullParameter(itemType, "itemType");
                InterfaceC733730SjY<HashTagSticker> interfaceC733730SjY2 = interfaceC733730SjY;
                if (interfaceC733730SjY2 != null) {
                    interfaceC733730SjY2.LJIIZILJ(itemType, this);
                }
            }
        };
    }
}
