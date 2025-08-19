package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.msgbubble;

import X.AbstractC1845090y0O;
import X.C1754270vdu;
import X.C1847130y3g;
import X.C579520MhP;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class IMMsgBubbleSendSlice extends AbstractC1845090y0O<BaseContent> {
    public static volatile IMMsgBubbleSendSlice LIZIZ;

    public static IMMsgBubbleSendSlice LJFF() {
        if (LIZIZ == null) {
            synchronized (IMMsgBubbleSendSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new IMMsgBubbleSendSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> content, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        if (C1754270vdu.LIZIZ().LJJJJLI() != null) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1845090y0O
    public final void LJ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        Map<String, String> mapLJJJJLI = C1754270vdu.LIZIZ().LJJJJLI();
        if (mapLJJJJLI != null) {
            input.LIZIZ.putAll(mapLJJJJLI);
        }
    }
}
