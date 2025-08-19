package com.bytedance.im.core.internal.link.handler.conversation;

import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ConvUnreadUnion;
import com.bytedance.im.core.proto.ThreadBadgeCountInfo;
import com.bytedance.im.core.proto.ThreadBubbleMessageDirection;
import java.util.Map;

/* loaded from: classes37.dex */
public final class GetConversationInfoParams$Builder$build$1 {
    public final int LIZ;
    public final Message LIZIZ;
    public final int LIZJ;
    public final Map<String, String> LIZLLL;
    public final ConvUnreadUnion LJ;
    public final ThreadBadgeCountInfo LJFF;
    public final ThreadBubbleMessageDirection LJI;

    public GetConversationInfoParams$Builder$build$1(GetConversationInfoParams$Builder getConversationInfoParams$Builder) {
        this.LIZ = getConversationInfoParams$Builder.LIZ;
        this.LIZIZ = getConversationInfoParams$Builder.LIZIZ;
        this.LIZJ = getConversationInfoParams$Builder.LIZJ;
        this.LIZLLL = getConversationInfoParams$Builder.LIZLLL;
        this.LJ = getConversationInfoParams$Builder.LJ;
        this.LJFF = getConversationInfoParams$Builder.LJFF;
        this.LJI = getConversationInfoParams$Builder.LJI;
    }
}
