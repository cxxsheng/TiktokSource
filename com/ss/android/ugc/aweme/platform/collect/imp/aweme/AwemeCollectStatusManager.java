package com.ss.android.ugc.aweme.platform.collect.imp.aweme;

import X.C1341050ktQ;
import X.C1341130ktY;
import X.C1341150kta;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.favorites.model.CollectsResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class AwemeCollectStatusManager extends C1341150kta<C1341050ktQ, C1341130ktY, CollectsResponse> {
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(454));

    @Override // X.C1341150kta, X.InterfaceC1341170ktc
    public final void LIZIZ(boolean z) {
        Aweme aweme;
        super.LIZIZ(z);
        C1341130ktY c1341130ktY = (C1341130ktY) this.LIZ;
        if (c1341130ktY != null && (aweme = c1341130ktY.LIZ) != null) {
            ((IAwemeService) this.LIZIZ.getValue()).LJIIJ(!z ? 1 : 0, aweme);
        }
    }

    @Override // X.C1341150kta, X.InterfaceC1341170ktc
    public final void LIZLLL(boolean z) {
        Aweme aweme;
        C1341130ktY c1341130ktY = (C1341130ktY) this.LIZ;
        if (c1341130ktY != null && (aweme = c1341130ktY.LIZ) != null) {
            ((IAwemeService) this.LIZIZ.getValue()).LJIIJ(z ? 1 : 0, aweme);
        }
    }

    @Override // X.C1341150kta, X.InterfaceC1341170ktc
    public final void LJ(Object response, boolean z) {
        Intrinsics.checkNotNullParameter(response, "response");
    }
}
