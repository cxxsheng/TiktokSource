package com.ss.android.ugc.aweme.socialnotice.count;

import X.C158L;
import X.InterfaceC769202sh;
import com.ss.android.ugc.aweme.notice.api.count.biz.IMessageTabDotBizFactory;

/* loaded from: classes12.dex */
public final class MessageTabDotInteractiveBiz implements IMessageTabDotBizFactory {
    public static volatile MessageTabDotInteractiveBiz LIZIZ;

    public static MessageTabDotInteractiveBiz LIZ() {
        if (LIZIZ == null) {
            synchronized (MessageTabDotInteractiveBiz.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MessageTabDotInteractiveBiz();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.biz.IMessageTabDotBizFactory
    public final InterfaceC769202sh provide() {
        return C158L.LIZ;
    }
}
