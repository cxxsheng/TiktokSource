package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.aweme;

import X.C1731290v2q;
import X.C1847130y3g;
import X.C1847620y4T;
import X.C580370Mim;
import X.InterfaceC2397151Ily;
import android.os.Bundle;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.compatible.LegacyLoggerKt;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendRespSliceFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ShareAwemeSendRespSlice implements SendRespSliceFactory {
    public static volatile ShareAwemeSendRespSlice LIZ;

    public static ShareAwemeSendRespSlice LJ() {
        if (LIZ == null) {
            synchronized (ShareAwemeSendRespSlice.class) {
                if (LIZ == null) {
                    LIZ = new ShareAwemeSendRespSlice();
                }
            }
        }
        return LIZ;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<C1847620y4T, C1847620y4T> LIZLLL() {
        return new C580370Mim<C1847620y4T>() { // from class: X.0y4R
            @Override // X.C580370Mim
            public final void LIZIZ(C1847620y4T c1847620y4T, C1847130y3g shareContext) {
                boolean z;
                C1847620y4T input = c1847620y4T;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                boolean z2 = input.LIZJ;
                if (input.LIZLLL.getMsgStatus() == 2) {
                    z = true;
                } else {
                    z = false;
                }
                LegacyLoggerKt.LJIIIZ(shareContext.LIZJ.getExtras(), input.LIZIZ, z2, z, shareContext.LIZJ, shareContext);
                Bundle extras = shareContext.LIZJ.getExtras();
                String conversationId = input.LIZLLL.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                LegacyLoggerKt.LJIIIIZZ(extras, conversationId, z2, z, input.LIZLLL.getLocalExt().get("s:err_code"), shareContext.LIZJ);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendRespSliceFactory
    public final boolean LIZIZ(C1847620y4T input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        Message message = input.LIZLLL;
        if (shareContext.LIZJ.getExtras().getBoolean("ignore_pipe_line_video_success_report", false) || !Intrinsics.areEqual(input.LIZ, "aweme")) {
            return false;
        }
        if (message.getMsgType() != 8 && message.getMsgType() != 77 && message.getMsgType() != 168 && !C1731290v2q.LJIIJ(message) && message.getMsgType() != 110) {
            return false;
        }
        return true;
    }
}
