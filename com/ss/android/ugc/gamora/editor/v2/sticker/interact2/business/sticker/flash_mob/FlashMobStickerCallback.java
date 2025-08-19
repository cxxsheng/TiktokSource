package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob;

import X.C738790Sri;
import X.C738820Srl;
import X.C739020Ss5;
import X.InterfaceC733730SjY;
import X.InterfaceC739180SsL;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobMobHelper;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobStickerMobHelper;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxScene;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.jvm.internal.ALambdaS7S0000001_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class FlashMobStickerCallback implements InterfaceC733730SjY<C739020Ss5> {
    public final IEditDataDelegate a;
    public final InterfaceC739180SsL b;

    @Override // X.InterfaceC733730SjY
    public final boolean L9() {
        return false;
    }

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
    public final /* bridge */ /* synthetic */ void LJFF(C739020Ss5 c739020Ss5) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJI(C739020Ss5 c739020Ss5) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIIIZ(C739020Ss5 c739020Ss5) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIIJ(C739020Ss5 c739020Ss5) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIIJJI(BaseSticker baseSticker) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIILJJIL(C739020Ss5 c739020Ss5) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIILL(C739020Ss5 c739020Ss5) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIILLIIL(C739020Ss5 c739020Ss5) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIJ(C739020Ss5 c739020Ss5) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIJJ(C739020Ss5 c739020Ss5) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIJJLI(C739020Ss5 c739020Ss5) {
    }

    @Override // X.InterfaceC733730SjY
    public final void LIZLLL(C739020Ss5 c739020Ss5) {
        InterfaceC739180SsL interfaceC739180SsL = this.b;
        if (interfaceC739180SsL != null) {
            interfaceC739180SsL.b8();
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJII(C739020Ss5 c739020Ss5) {
        C739020Ss5 c739020Ss52 = c739020Ss5;
        if (c739020Ss52 != null) {
            InterfaceC739180SsL interfaceC739180SsL = this.b;
            if (interfaceC739180SsL != null) {
                interfaceC739180SsL.yr0(c739020Ss52, new C738790Sri("sticker_double_click", SystemClock.elapsedRealtime()));
            }
            FlashMobMobHelper.LJFF(this.a, "click_sticker");
            InterfaceC739180SsL interfaceC739180SsL2 = this.b;
            if (interfaceC739180SsL2 != null) {
                interfaceC739180SsL2.b8();
            }
        }
    }

    public final void LJIL(float f) {
        FlashMobStickerMobHelper.LIZ("prop_adjust", "video_edit_page", this.a.getShortVideoContext().getEditReportModel().getContentType(), this.a.getShortVideoContext().getEditReportModel().getContentSource(), this.a.getShortVideoContext().getEditContextModel().getCreationId(), this.a.getShortVideoContext().getEditReportModel().getShootWay(), new ALambdaS7S0000001_17(f, 6));
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJ(C739020Ss5 c739020Ss5, BoundingBoxScene boundingBoxScene) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIIIIZZ(C739020Ss5 c739020Ss5, BoundingBoxScene boundingBoxScene) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIIL(C739020Ss5 c739020Ss5, Float f) {
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIIZILJ(BubbleItemType itemType, C739020Ss5 c739020Ss5) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
    }

    public FlashMobStickerCallback(IEditDataDelegate editModel, InterfaceC739180SsL interfaceC739180SsL) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        this.a = editModel;
        this.b = interfaceC739180SsL;
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIILIIL(BubbleItemType itemType, C739020Ss5 c739020Ss5) {
        C739020Ss5 c739020Ss52 = c739020Ss5;
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        if (C738820Srl.LIZ[itemType.ordinal()] == 1) {
            InterfaceC739180SsL interfaceC739180SsL = this.b;
            if (interfaceC739180SsL != null) {
                interfaceC739180SsL.yr0(c739020Ss52, new C738790Sri("bubble_item_click", SystemClock.elapsedRealtime()));
            }
            InterfaceC739180SsL interfaceC739180SsL2 = this.b;
            if (interfaceC739180SsL2 != null) {
                interfaceC739180SsL2.b8();
            }
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIJI(C739020Ss5 c739020Ss5, boolean z) {
        C739020Ss5 c739020Ss52 = c739020Ss5;
        if (c739020Ss52 != null) {
            InterfaceC739180SsL interfaceC739180SsL = this.b;
            if (interfaceC739180SsL != null) {
                interfaceC739180SsL.yr0(c739020Ss52, new C738790Sri("sticker_click", SystemClock.elapsedRealtime()));
            }
            InterfaceC739180SsL interfaceC739180SsL2 = this.b;
            if (interfaceC739180SsL2 != null) {
                interfaceC739180SsL2.b8();
            }
            FlashMobMobHelper.LJFF(this.a, "click_sticker");
        }
    }
}
