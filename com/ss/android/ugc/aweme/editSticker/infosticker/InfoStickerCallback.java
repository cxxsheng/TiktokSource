package com.ss.android.ugc.aweme.editSticker.infosticker;

import X.C0SCT;
import X.C0SZ4;
import X.C0SZ5;
import X.C0SZ8;
import X.C732820Si5;
import X.C733480Sj9;
import X.InterfaceC733730SjY;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxScene;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfoStickerCallback implements InterfaceC733730SjY<C733480Sj9> {
    public final ObjectContainer a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    @Override // X.InterfaceC733730SjY
    public final boolean LIZ(int i) {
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
    public final boolean L9() {
        C0SZ4 c0sz4LJIL = LJIL();
        if (c0sz4LJIL == null || !c0sz4LJIL.L9()) {
            return false;
        }
        return true;
    }

    public final C0SZ4 LJIL() {
        return (C0SZ4) this.b.getValue();
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJFF(C733480Sj9 c733480Sj9) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJII(C733480Sj9 c733480Sj9) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIIJJI(BaseSticker baseSticker) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIILJJIL(C733480Sj9 c733480Sj9) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIJJLI(C733480Sj9 c733480Sj9) {
    }

    @Override // X.InterfaceC733730SjY
    public final void LJI(C733480Sj9 c733480Sj9) {
        C733480Sj9 c733480Sj92 = c733480Sj9;
        if (c733480Sj92 != null) {
            LJIL().X11(c733480Sj92);
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIIJ(C733480Sj9 c733480Sj9) {
        C0SCT c0sct = (C0SCT) this.d.getValue();
        if (c0sct != null) {
            c0sct.LJJJLZIJ();
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIILL(C733480Sj9 c733480Sj9) {
        C0SZ5 c0sz5 = (C0SZ5) this.c.getValue();
        if (c0sz5 != null) {
            c0sz5.mr();
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIILLIIL(C733480Sj9 c733480Sj9) {
        C733480Sj9 c733480Sj92 = c733480Sj9;
        if (c733480Sj92 != null) {
            LJIL().LL0(c733480Sj92);
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIJ(C733480Sj9 c733480Sj9) {
        C0SZ5 c0sz5 = (C0SZ5) this.c.getValue();
        if (c0sz5 != null) {
            c0sz5.hideBubble();
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIJJ(C733480Sj9 c733480Sj9) {
        C733480Sj9 c733480Sj92 = c733480Sj9;
        if (c733480Sj92 != null) {
            LJIL().dN(c733480Sj92);
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LIZLLL(C733480Sj9 c733480Sj9) {
        C733480Sj9 c733480Sj92 = c733480Sj9;
        if (c733480Sj92 != null) {
            LJIL().ZB(c733480Sj92);
        }
        C0SCT c0sct = (C0SCT) this.d.getValue();
        if (c0sct != null) {
            c0sct.LJIJ();
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIIIZ(C733480Sj9 c733480Sj9) {
        C733480Sj9 c733480Sj92 = c733480Sj9;
        if (c733480Sj92 != null && C732820Si5.LJ(c733480Sj92)) {
            LJIL().lW0(c733480Sj92);
        }
    }

    public InfoStickerCallback(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 71));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 73));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 72));
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIIZILJ(BubbleItemType itemType, C733480Sj9 c733480Sj9) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIIIIZZ(C733480Sj9 c733480Sj9, BoundingBoxScene boundingBoxScene) {
        C733480Sj9 c733480Sj92 = c733480Sj9;
        if (c733480Sj92 != null) {
            LJIL().Zn(c733480Sj92, false);
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIJI(C733480Sj9 c733480Sj9, boolean z) {
        C733480Sj9 c733480Sj92 = c733480Sj9;
        if (c733480Sj92 != null) {
            LJIL().xJ(c733480Sj92);
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJ(C733480Sj9 c733480Sj9, BoundingBoxScene boundingBoxScene) {
        C733480Sj9 c733480Sj92 = c733480Sj9;
        if (c733480Sj92 != null && C732820Si5.LJ(c733480Sj92)) {
            LJIL().fT(c733480Sj92);
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIIL(C733480Sj9 c733480Sj9, Float f) {
        C733480Sj9 c733480Sj92 = c733480Sj9;
        if (c733480Sj92 != null && C732820Si5.LJ(c733480Sj92)) {
            LJIL().Mp(c733480Sj92);
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIILIIL(BubbleItemType itemType, C733480Sj9 c733480Sj9) {
        C733480Sj9 c733480Sj92 = c733480Sj9;
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        if (c733480Sj92 != null) {
            c733480Sj92.f2231O.LJJIIZ().LJJIJLIJ();
            int i = C0SZ8.LIZ[itemType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            LJIL().fT(c733480Sj92);
                            return;
                        }
                        return;
                    }
                    LJIL().Qr(c733480Sj92);
                    return;
                }
                LJIL().gg1(c733480Sj92);
                return;
            }
            LJIL().Zn(c733480Sj92, false);
        }
    }
}
