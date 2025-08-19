package com.bytedance.ies.ugc.aweme.horizon.photo.repository;

import X.C03WB;
import X.C1660370tCS;
import X.InterfaceC1660390tCU;
import X.InterfaceC1660450tCa;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SlidesPhotosMultiBitrateRepository implements InterfaceC1660390tCU {
    public final C1660370tCS LIZ;
    public boolean LIZIZ;

    @Override // X.InterfaceC1660390tCU
    public final void onClear() {
        this.LIZIZ = false;
    }

    @Override // X.InterfaceC1660390tCU
    public final void bind(Aweme aweme) {
        this.LIZIZ = true;
        this.LIZ.LIZIZ = aweme;
    }

    public SlidesPhotosMultiBitrateRepository(C1660370tCS params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
    }

    @Override // X.InterfaceC1660390tCU
    public final void LIZ(InterfaceC1660450tCa interfaceC1660450tCa) {
        C1660370tCS c1660370tCS;
        Aweme aweme;
        if (this.LIZIZ && (aweme = (c1660370tCS = this.LIZ).LIZIZ) != null) {
            C03WB.LIZ(c1660370tCS.LJ, aweme, new ALambdaS917S0100000_33(interfaceC1660450tCa, 43));
        }
    }
}
