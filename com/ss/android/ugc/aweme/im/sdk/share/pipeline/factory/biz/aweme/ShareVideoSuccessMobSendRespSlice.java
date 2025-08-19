package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.aweme;

import X.AbstractC1847570y4O;
import X.C1847130y3g;
import X.C1847620y4T;
import android.os.Bundle;
import com.ss.android.ugc.aweme.im.compatible.LegacyLoggerKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ShareVideoSuccessMobSendRespSlice extends AbstractC1847570y4O {
    public static volatile ShareVideoSuccessMobSendRespSlice LIZIZ;

    public static ShareVideoSuccessMobSendRespSlice LJFF() {
        if (LIZIZ == null) {
            synchronized (ShareVideoSuccessMobSendRespSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ShareVideoSuccessMobSendRespSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendRespSliceFactory
    public final boolean LIZIZ(C1847620y4T input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return shareContext.LIZJ.getExtras().getBoolean("mob_share_video_success_by_pipeline", false);
    }

    @Override // X.AbstractC1847570y4O
    public final void LJ(C1847620y4T input, C1847130y3g shareContext) {
        boolean z;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        Bundle extras = shareContext.LIZJ.getExtras();
        String str = input.LIZIZ;
        boolean z2 = input.LIZJ;
        if (input.LIZLLL.getMsgStatus() == 2) {
            z = true;
        } else {
            z = false;
        }
        LegacyLoggerKt.LJIIIZ(extras, str, z2, z, shareContext.LIZJ, shareContext);
    }
}
