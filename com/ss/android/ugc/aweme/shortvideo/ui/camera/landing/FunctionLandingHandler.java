package com.ss.android.ugc.aweme.shortvideo.ui.camera.landing;

import X.AbstractC696990RFm;
import X.AbstractC697010RFo;
import X.C697000RFn;
import X.C697020RFp;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class FunctionLandingHandler extends AbstractC697010RFo {
    public final ShortVideoContext LIZ;
    public final Lazy LIZIZ;

    @Override // X.AbstractC697010RFo
    public final AbstractC696990RFm LIZ() {
        if (((Boolean) this.LIZIZ.getValue()).booleanValue() && !this.LIZ.LJLLLL() && !this.LIZ.LJJIJ() && !this.LIZ.LJLLLL() && this.LIZ.w != null) {
            return new C697000RFn(CameraShootMode.SHOOT_MODE_MV, false);
        }
        if (this.LIZ.m4) {
            return new C697000RFn(CameraShootMode.SHOOT_MODE_LIVE, false);
        }
        return C697020RFp.LIZLLL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FunctionLandingHandler(ShortVideoContext shortVideoContext) {
        super(shortVideoContext);
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.LIZ = shortVideoContext;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(621));
    }
}
