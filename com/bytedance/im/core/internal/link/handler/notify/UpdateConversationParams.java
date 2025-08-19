package com.bytedance.im.core.internal.link.handler.notify;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.SaveMsgResult;
import com.bytedance.im.core.proto.ConvUnreadUnion;
import com.bytedance.im.core.proto.MuteBadgeCountInfo;
import com.bytedance.im.core.proto.NewMessageNotify;
import com.bytedance.im.core.proto.ThreadBadgeCountInfo;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public class UpdateConversationParams {
    public NewMessageNotify LIZ;
    public ProcessNotifyResult LIZIZ;
    public int LIZJ;
    public SaveMsgResult LIZLLL;
    public Conversation LJ;
    public Message LJFF;
    public Integer LJI;
    public ThreadBadgeCountInfo LJII;
    public boolean LJIIIIZZ;
    public int LJIIIZ;
    public Map<String, Long> LJIIJ;
    public List<MuteBadgeCountInfo> LJIIJJI;
    public Map<String, String> LJIIL;
    public ConvUnreadUnion LJIILIIL;

    public static class Builder {
        public Conversation LIZ;
        public Message LIZIZ;
        public Integer LIZJ;
        public ThreadBadgeCountInfo LIZLLL;
        public boolean LJ;
        public int LJFF;
        public Map<String, Long> LJI;
        public List<MuteBadgeCountInfo> LJII;
        public Map<String, String> LJIIIIZZ;
        public ConvUnreadUnion LJIIIZ;
        public NewMessageNotify LJIIJ;
        public ProcessNotifyResult LJIIJJI;
        public SaveMsgResult LJIIL;
        public int LJIILIIL;

        public final UpdateConversationParams LIZ() {
            UpdateConversationParams updateConversationParams = new UpdateConversationParams();
            updateConversationParams.LJ = this.LIZ;
            updateConversationParams.LJFF = this.LIZIZ;
            updateConversationParams.LJI = this.LIZJ;
            updateConversationParams.LJII = this.LIZLLL;
            updateConversationParams.LJIIIIZZ = this.LJ;
            updateConversationParams.LJIIIZ = this.LJFF;
            updateConversationParams.LJIIJ = this.LJI;
            updateConversationParams.LJIIJJI = this.LJII;
            updateConversationParams.LJIIL = this.LJIIIIZZ;
            updateConversationParams.LJIILIIL = this.LJIIIZ;
            updateConversationParams.LIZ = this.LJIIJ;
            updateConversationParams.LIZIZ = this.LJIIJJI;
            updateConversationParams.LIZLLL = this.LJIIL;
            updateConversationParams.LIZJ = this.LJIILIIL;
            return updateConversationParams;
        }
    }
}
