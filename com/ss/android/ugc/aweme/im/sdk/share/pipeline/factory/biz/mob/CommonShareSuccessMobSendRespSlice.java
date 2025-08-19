package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.mob;

import X.AbstractC1847570y4O;
import X.C1846690y2y;
import X.C1847130y3g;
import X.C1847620y4T;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class CommonShareSuccessMobSendRespSlice extends AbstractC1847570y4O {
    public static volatile CommonShareSuccessMobSendRespSlice LIZIZ;

    public static CommonShareSuccessMobSendRespSlice LJFF() {
        if (LIZIZ == null) {
            synchronized (CommonShareSuccessMobSendRespSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CommonShareSuccessMobSendRespSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendRespSliceFactory
    public final boolean LIZIZ(C1847620y4T input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return true;
    }

    @Override // X.AbstractC1847570y4O
    public final void LJ(C1847620y4T input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        shareContext.LIZJ.addMobParam("conversation_id", input.LIZIZ);
        C1846690y2y.LIZIZ.LJIIJ(shareContext.LIZJ);
    }
}
