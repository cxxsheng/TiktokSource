package com.bytedance.im.core.internal.link.handler.notify;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.im.core.proto.MsgTracePath;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* loaded from: classes37.dex */
public class ProcessNotifyResult {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public Message LJII;
    public Conversation LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public TraceStruct LJIIJJI;
    public MsgTracePath LJIIL;
    public Map<String, Long> LJIILIIL;
    public Map<String, String> LJIILJJIL;
    public Integer LJIILL = 0;

    public final String toString() {
        String uuid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProcessNotifyResult{isIgnored=");
        sb.append(this.LIZ);
        sb.append(", isCursorDiscontinuous=");
        sb.append(this.LIZIZ);
        sb.append(", isDelayCursorDiscontinuous=");
        sb.append(this.LIZJ);
        sb.append(", isSucceed=");
        sb.append(this.LIZLLL);
        sb.append(", isMessageNew=");
        sb.append(this.LJ);
        sb.append(", isProcessedBySendHandler=");
        sb.append(this.LJI);
        sb.append(", message=");
        Message message = this.LJII;
        String conversationId = null;
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        sb.append(uuid);
        sb.append(", conversation=");
        Conversation conversation = this.LJIIIIZZ;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        }
        sb.append(conversationId);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }
}
