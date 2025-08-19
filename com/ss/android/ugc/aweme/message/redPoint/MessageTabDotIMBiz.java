package com.ss.android.ugc.aweme.message.redPoint;

import X.InterfaceC769202sh;
import com.ss.android.ugc.aweme.notice.api.count.biz.IMessageTabDotBizFactory;

/* loaded from: classes12.dex */
public final class MessageTabDotIMBiz implements IMessageTabDotBizFactory {
    public static volatile MessageTabDotIMBiz LIZIZ;

    public static MessageTabDotIMBiz LIZ() {
        if (LIZIZ == null) {
            synchronized (MessageTabDotIMBiz.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MessageTabDotIMBiz();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.biz.IMessageTabDotBizFactory
    public final InterfaceC769202sh provide() {
        return MessageTabDotIMBizManager.LIZ;
    }
}
