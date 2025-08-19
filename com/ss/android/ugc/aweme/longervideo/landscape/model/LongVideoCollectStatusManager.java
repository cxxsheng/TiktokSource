package com.ss.android.ugc.aweme.longervideo.landscape.model;

import X.C1341150kta;
import X.C414090G5k;
import X.C414100G5l;
import X.C956803hr;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public final class LongVideoCollectStatusManager extends C1341150kta<C414090G5k, C414100G5l, BaseResponse> {
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(379));

    @Override // X.C1341150kta, X.InterfaceC1341170ktc
    public final void LIZIZ(boolean z) {
        Aweme aweme;
        super.LIZIZ(z);
        C414100G5l c414100G5l = (C414100G5l) this.LIZ;
        if (c414100G5l != null && (aweme = c414100G5l.LIZ) != null) {
            IAwemeService iAwemeService = (IAwemeService) this.LIZIZ.getValue();
            boolean z2 = !z;
            iAwemeService.LJIIJ(z2 ? 1 : 0, aweme);
            EventBusWrapper.post(new C956803hr(z2, aweme));
        }
    }

    @Override // X.C1341150kta, X.InterfaceC1341170ktc
    public final void LIZLLL(boolean z) {
        Aweme aweme;
        super.LIZLLL(z);
        C414100G5l c414100G5l = (C414100G5l) this.LIZ;
        if (c414100G5l != null && (aweme = c414100G5l.LIZ) != null) {
            ((IAwemeService) this.LIZIZ.getValue()).LJIIJ(z ? 1 : 0, aweme);
            EventBusWrapper.post(new C956803hr(z, aweme));
        }
    }
}
