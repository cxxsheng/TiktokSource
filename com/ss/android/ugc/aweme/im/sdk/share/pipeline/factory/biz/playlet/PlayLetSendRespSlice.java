package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.playlet;

import X.AbstractC1847570y4O;
import X.C1847130y3g;
import X.C1847620y4T;
import android.os.Bundle;
import com.ss.android.ugc.aweme.im.compatible.LegacyLoggerKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class PlayLetSendRespSlice extends AbstractC1847570y4O {
    public static volatile PlayLetSendRespSlice LIZIZ;

    public static PlayLetSendRespSlice LJFF() {
        if (LIZIZ == null) {
            synchronized (PlayLetSendRespSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PlayLetSendRespSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendRespSliceFactory
    public final boolean LIZIZ(C1847620y4T input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        if (Intrinsics.areEqual(input.LIZ, "playlet") && input.LIZLLL.getMsgType() == 86) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1847570y4O
    public final void LJ(C1847620y4T input, C1847130y3g shareContext) {
        boolean z;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        Bundle extras = shareContext.LIZJ.getExtras();
        String conversationId = input.LIZLLL.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        boolean z2 = input.LIZJ;
        if (input.LIZLLL.getMsgStatus() == 2) {
            z = true;
        } else {
            z = false;
        }
        LegacyLoggerKt.LJIIIZ(extras, conversationId, z2, z, null, null);
    }
}
