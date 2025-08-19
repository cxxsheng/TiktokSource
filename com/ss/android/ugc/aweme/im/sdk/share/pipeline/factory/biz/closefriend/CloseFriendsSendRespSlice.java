package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.closefriend;

import X.AbstractC1847570y4O;
import X.C1847130y3g;
import X.C1847620y4T;
import android.os.Bundle;
import com.ss.android.ugc.aweme.im.compatible.LegacyLoggerKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class CloseFriendsSendRespSlice extends AbstractC1847570y4O {
    public static volatile CloseFriendsSendRespSlice LIZIZ;

    public static CloseFriendsSendRespSlice LJFF() {
        if (LIZIZ == null) {
            synchronized (CloseFriendsSendRespSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CloseFriendsSendRespSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendRespSliceFactory
    public final boolean LIZIZ(C1847620y4T input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        if (Intrinsics.areEqual(input.LIZ, "close_friend") && input.LIZLLL.getMsgType() == 108) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1847570y4O
    public final void LJ(C1847620y4T input, C1847130y3g shareContext) {
        boolean z;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        boolean z2 = input.LIZJ;
        if (input.LIZLLL.getMsgStatus() == 2) {
            z = true;
        } else {
            z = false;
        }
        LegacyLoggerKt.LJIIIZ(shareContext.LIZJ.getExtras(), input.LIZIZ, z2, z, shareContext.LIZJ, null);
        Bundle extras = shareContext.LIZJ.getExtras();
        String conversationId = input.LIZLLL.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        LegacyLoggerKt.LJIIIIZZ(extras, conversationId, z2, z, input.LIZLLL.getLocalExt().get("s:err_code"), shareContext.LIZJ);
    }
}
