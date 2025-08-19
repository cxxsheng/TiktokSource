package com.ss.android.ugc.aweme.commercialize.search.element.component;

import X.C0YOR;
import X.C0YOX;
import X.C0YRS;
import X.C877410YNk;
import X.C877570YOa;
import X.InterfaceC877710YOo;
import android.view.View;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchAdBrandVideo3dElement extends C877570YOa {
    public InterfaceC877710YOo LJ;
    public long LJFF;

    @Override // X.C877570YOa, X.InterfaceC867580Xtx
    public final void LIZ() {
        InterfaceC877710YOo interfaceC877710YOo = this.LJ;
        if (interfaceC877710YOo != null) {
            interfaceC877710YOo.pausePlay();
        }
    }

    @Override // X.C877570YOa, X.InterfaceC867580Xtx
    public final void LIZLLL() {
        InterfaceC877710YOo interfaceC877710YOo = this.LJ;
        if (interfaceC877710YOo != null) {
            interfaceC877710YOo.LIZLLL();
        }
    }

    @Override // X.C877570YOa, X.InterfaceC867580Xtx
    public final void onPlayCompleted() {
        InterfaceC877710YOo interfaceC877710YOo = this.LJ;
        if (interfaceC877710YOo != null) {
            interfaceC877710YOo.LIZ();
        }
    }

    @Override // X.C877570YOa, X.InterfaceC867580Xtx
    public final void LIZJ() {
        InterfaceC877710YOo interfaceC877710YOo = this.LJ;
        if (interfaceC877710YOo != null) {
            interfaceC877710YOo.LIZJ(this.LJFF);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAdBrandVideo3dElement(C0YOX searchAdElementParam) {
        super(searchAdElementParam);
        Intrinsics.checkNotNullParameter(searchAdElementParam, "searchAdElementParam");
    }

    @Override // X.C877570YOa, X.InterfaceC867880XuR
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        InterfaceC877710YOo interfaceC877710YOo = this.LJ;
        if (interfaceC877710YOo != null) {
            interfaceC877710YOo.onDetachToWindow();
        }
        InterfaceC877710YOo interfaceC877710YOo2 = this.LJ;
        if (interfaceC877710YOo2 != null) {
            interfaceC877710YOo2.stopPlay();
        }
    }

    @Override // X.C877570YOa
    public final void LJIILL(Aweme aweme) {
        C0YRS c0yrsLJIIL;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZJ = aweme;
        InterfaceC877710YOo interfaceC877710YOo = this.LJ;
        if (interfaceC877710YOo != null) {
            interfaceC877710YOo.clear();
        }
        if (!C877410YNk.LJIILLIIL(AwemeRawAdExtensions.LIZIZ(aweme))) {
            return;
        }
        if (this.LJ == null && C877410YNk.LJIIZILJ(this.LIZ.LJ)) {
            ICommercialFlowFeedService iCommercialFlowFeedServiceLIZ = CommercialFlowFeedService.LIZ();
            if (iCommercialFlowFeedServiceLIZ != null) {
                c0yrsLJIIL = iCommercialFlowFeedServiceLIZ.LJIIL(LJIIZILJ(), this.LIZLLL);
            } else {
                c0yrsLJIIL = null;
            }
            this.LJ = c0yrsLJIIL;
        }
        C0YOR c0yor = this.LIZ.LJ;
        if (c0yor != null) {
            InterfaceC877710YOo interfaceC877710YOo2 = this.LJ;
            if (interfaceC877710YOo2 != null) {
                interfaceC877710YOo2.LIZIZ(c0yor);
            }
            InterfaceC877710YOo interfaceC877710YOo3 = this.LJ;
            if (interfaceC877710YOo3 != null) {
                interfaceC877710YOo3.LJ(new ALambdaS852S0100000_21(this, 150));
            }
        }
    }

    @Override // X.C877570YOa, X.InterfaceC867880XuR
    public final void LIZIZ(View v, Aweme aweme) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.LIZIZ(v, aweme);
        InterfaceC877710YOo interfaceC877710YOo = this.LJ;
        if (interfaceC877710YOo != null) {
            interfaceC877710YOo.onAttachToWindow();
        }
    }

    @Override // X.C877570YOa, X.InterfaceC867580Xtx
    public final void onPlayProgressChange(String str, long j, long j2) {
        this.LJFF = j;
    }
}
