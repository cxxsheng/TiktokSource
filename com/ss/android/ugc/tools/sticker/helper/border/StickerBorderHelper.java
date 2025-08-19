package com.ss.android.ugc.tools.sticker.helper.border;

import X.AbstractC735730Smm;
import X.C733290Siq;
import X.InterfaceC735000Slb;
import X.InterfaceC735720Sml;
import android.view.View;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class StickerBorderHelper {
    public final View LIZ;
    public final C733290Siq LIZIZ;
    public final InterfaceC735000Slb LIZJ;
    public final InterfaceC735720Sml LIZLLL;
    public final long LJ;
    public float LJFF;
    public boolean LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;

    public final void LIZ() {
        this.LJI = false;
        TimonTransmit.android_view_View_removeCallbacks(this.LIZ, (Runnable) this.LJIIIZ.getValue());
        ((AbstractC735730Smm) this.LJII.getValue()).LIZIZ(1L);
    }

    public final void LIZIZ(boolean z, boolean z2) {
        TimonTransmit.android_view_View_removeCallbacks(this.LIZ, (Runnable) this.LJIIIIZZ.getValue());
        if (z) {
            this.LIZJ.LIZ();
            C733290Siq c733290Siq = this.LIZIZ;
            if (c733290Siq.LJJIJL && !z2 && !c733290Siq.LJJIJLIJ) {
                TimonTransmit.android_view_View_postDelayed(this.LIZ, (Runnable) this.LJIIIIZZ.getValue(), this.LJ);
                return;
            }
            return;
        }
        this.LIZJ.LJJIJLIJ();
    }

    public /* synthetic */ StickerBorderHelper(View view, C733290Siq c733290Siq, InterfaceC735000Slb interfaceC735000Slb, InterfaceC735720Sml interfaceC735720Sml) {
        this(view, c733290Siq, interfaceC735000Slb, interfaceC735720Sml, PageSessionHandleDelay.DEFAULT);
    }

    public StickerBorderHelper(View stickerView, C733290Siq uiConfig, InterfaceC735000Slb stickerBorderHandler, InterfaceC735720Sml interfaceC735720Sml, long j) {
        Intrinsics.checkNotNullParameter(stickerView, "stickerView");
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        Intrinsics.checkNotNullParameter(stickerBorderHandler, "stickerBorderHandler");
        this.LIZ = stickerView;
        this.LIZIZ = uiConfig;
        this.LIZJ = stickerBorderHandler;
        this.LIZLLL = interfaceC735720Sml;
        this.LJ = j;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1325));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1327));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1326));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(419));
    }
}
