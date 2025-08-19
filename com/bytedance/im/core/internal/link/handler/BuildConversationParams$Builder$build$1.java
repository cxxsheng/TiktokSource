package com.bytedance.im.core.internal.link.handler;

import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ConvUnreadUnion;
import com.bytedance.im.core.proto.MuteBadgeCountInfo;
import com.bytedance.im.core.proto.ThreadBadgeCountInfo;
import com.bytedance.im.core.proto.ThreadBubbleMessageDirection;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public final class BuildConversationParams$Builder$build$1 {
    public final int LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final ConvUnreadUnion LIZLLL;
    public final long LJ;
    public final int LJFF;
    public final long LJI;
    public final Map<String, String> LJII;
    public final boolean LJIIIIZZ;
    public final Message LJIIIZ;
    public final List<MuteBadgeCountInfo> LJIIJ;
    public final ThreadBadgeCountInfo LJIIJJI;
    public final ThreadBubbleMessageDirection LJIIL;

    public BuildConversationParams$Builder$build$1(BuildConversationParams$Builder buildConversationParams$Builder) {
        this.LIZ = buildConversationParams$Builder.LIZ;
        this.LIZIZ = buildConversationParams$Builder.LIZIZ;
        this.LIZJ = buildConversationParams$Builder.LJFF;
        this.LIZLLL = buildConversationParams$Builder.LJIIJ;
        this.LJ = buildConversationParams$Builder.LIZJ;
        this.LJFF = buildConversationParams$Builder.LIZLLL;
        this.LJI = buildConversationParams$Builder.LJ;
        this.LJII = buildConversationParams$Builder.LJIIIZ;
        this.LJIIIIZZ = buildConversationParams$Builder.LJII;
        this.LJIIIZ = buildConversationParams$Builder.LJI;
        this.LJIIJ = buildConversationParams$Builder.LJIIIIZZ;
        this.LJIIJJI = buildConversationParams$Builder.LJIIJJI;
        this.LJIIL = buildConversationParams$Builder.LJIIL;
    }
}
