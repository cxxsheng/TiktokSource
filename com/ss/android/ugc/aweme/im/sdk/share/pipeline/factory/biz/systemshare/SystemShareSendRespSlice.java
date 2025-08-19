package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.systemshare;

import X.C1847130y3g;
import X.C1847620y4T;
import X.C580370Mim;
import X.InterfaceC2397151Ily;
import android.os.Bundle;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendRespSliceFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SystemShareSendRespSlice implements SendRespSliceFactory {
    public static volatile SystemShareSendRespSlice LIZ;

    public static SystemShareSendRespSlice LJ() {
        if (LIZ == null) {
            synchronized (SystemShareSendRespSlice.class) {
                if (LIZ == null) {
                    LIZ = new SystemShareSendRespSlice();
                }
            }
        }
        return LIZ;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<C1847620y4T, C1847620y4T> LIZLLL() {
        return new C580370Mim<C1847620y4T>() { // from class: X.0y4S
            @Override // X.C580370Mim
            public final void LIZIZ(C1847620y4T c1847620y4T, C1847130y3g shareContext) {
                long jLJ;
                String str;
                C1847620y4T input = c1847620y4T;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                Bundle shareExtra = shareContext.LIZJ.getExtras();
                String conversationId = input.LIZLLL.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                boolean z = input.LIZJ;
                String str2 = C1848800y6N.LIZ;
                Intrinsics.checkNotNullParameter(shareExtra, "shareExtra");
                if (z) {
                    jLJ = -1;
                } else {
                    jLJ = C1754620veT.LJ(conversationId);
                }
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("platform", "chat");
                c1849320y7D.LJJIFFI("enter_from", "system_upload");
                c1849320y7D.LJJIFFI("conversation_id", conversationId);
                if (jLJ > 0) {
                    c1849320y7D.LJIJJLI(jLJ, "to_user_id");
                }
                if (z) {
                    str = "group";
                } else {
                    str = "private";
                }
                c1849320y7D.LJJIFFI("chat_type", str);
                c1849320y7D.LJJIFFI("enter_method", "system_upload");
                C1866710yZG.LJFF("share_video_success_system_upload", c1849320y7D.builder());
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendRespSliceFactory
    public final boolean LIZIZ(C1847620y4T input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return CommonExtKt.LJJIII(shareContext.LIZJ);
    }
}
