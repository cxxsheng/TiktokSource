package com.bytedance.im.core.internal.link.handler.conversation;

import com.bytedance.im.core.internal.link.handler.BuildConversationParams$Builder;
import com.bytedance.im.core.internal.link.handler.BuildConversationParams$Builder$build$1;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMessageFilter;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.SaveConvResult;
import com.bytedance.im.core.proto.ConversationInfoV2;
import com.bytedance.im.core.proto.MessageBody;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class GetConversationInfoHandlerMultiInstanceExt extends MultiInstanceBaseObject {
    public GetConversationInfoHandlerMultiInstanceExt(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    public final long h3(List<Message> list) {
        Message messageG3 = g3(list, new IMessageFilter() { // from class: X.14jk
            @Override // com.bytedance.im.core.model.IMessageFilter
            public final boolean filter(Message message) {
                return this.LIZ.getAspectWrapper().f2(message, "getConversationInfoHandlerMultiInstanceExt.getOrderTimestamp");
            }
        });
        if (messageG3 != null) {
            return messageG3.getCreatedAt();
        }
        return -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00f2 A[Catch: Exception -> 0x0178, all -> 0x0231, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0231, blocks: (B:18:0x00b9, B:23:0x00c5, B:25:0x00d2, B:27:0x00da, B:28:0x00e7, B:30:0x00f2, B:31:0x00f7, B:33:0x0100, B:35:0x0127, B:37:0x012c, B:39:0x016d, B:41:0x0174, B:44:0x017a, B:45:0x019e, B:47:0x01a5, B:49:0x01ab, B:50:0x01b0, B:52:0x01b5, B:53:0x01c1, B:55:0x01d2, B:58:0x01d9, B:38:0x014c), top: B:93:0x00b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0100 A[Catch: Exception -> 0x0178, all -> 0x0231, TRY_ENTER, TryCatch #1 {all -> 0x0231, blocks: (B:18:0x00b9, B:23:0x00c5, B:25:0x00d2, B:27:0x00da, B:28:0x00e7, B:30:0x00f2, B:31:0x00f7, B:33:0x0100, B:35:0x0127, B:37:0x012c, B:39:0x016d, B:41:0x0174, B:44:0x017a, B:45:0x019e, B:47:0x01a5, B:49:0x01ab, B:50:0x01b0, B:52:0x01b5, B:53:0x01c1, B:55:0x01d2, B:58:0x01d9, B:38:0x014c), top: B:93:0x00b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x012c A[Catch: Exception -> 0x0178, all -> 0x0231, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0231, blocks: (B:18:0x00b9, B:23:0x00c5, B:25:0x00d2, B:27:0x00da, B:28:0x00e7, B:30:0x00f2, B:31:0x00f7, B:33:0x0100, B:35:0x0127, B:37:0x012c, B:39:0x016d, B:41:0x0174, B:44:0x017a, B:45:0x019e, B:47:0x01a5, B:49:0x01ab, B:50:0x01b0, B:52:0x01b5, B:53:0x01c1, B:55:0x01d2, B:58:0x01d9, B:38:0x014c), top: B:93:0x00b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x014c A[Catch: Exception -> 0x01ff, all -> 0x0231, TRY_ENTER, TryCatch #0 {Exception -> 0x01ff, blocks: (B:23:0x00c5, B:28:0x00e7, B:31:0x00f7, B:35:0x0127, B:39:0x016d, B:44:0x017a, B:38:0x014c), top: B:91:0x00c5 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0174 A[Catch: Exception -> 0x0178, all -> 0x0231, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0231, blocks: (B:18:0x00b9, B:23:0x00c5, B:25:0x00d2, B:27:0x00da, B:28:0x00e7, B:30:0x00f2, B:31:0x00f7, B:33:0x0100, B:35:0x0127, B:37:0x012c, B:39:0x016d, B:41:0x0174, B:44:0x017a, B:45:0x019e, B:47:0x01a5, B:49:0x01ab, B:50:0x01b0, B:52:0x01b5, B:53:0x01c1, B:55:0x01d2, B:58:0x01d9, B:38:0x014c), top: B:93:0x00b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01b5 A[Catch: Exception -> 0x01d6, all -> 0x0231, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0231, blocks: (B:18:0x00b9, B:23:0x00c5, B:25:0x00d2, B:27:0x00da, B:28:0x00e7, B:30:0x00f2, B:31:0x00f7, B:33:0x0100, B:35:0x0127, B:37:0x012c, B:39:0x016d, B:41:0x0174, B:44:0x017a, B:45:0x019e, B:47:0x01a5, B:49:0x01ab, B:50:0x01b0, B:52:0x01b5, B:53:0x01c1, B:55:0x01d2, B:58:0x01d9, B:38:0x014c), top: B:93:0x00b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01d2 A[Catch: Exception -> 0x01d6, all -> 0x0231, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0231, blocks: (B:18:0x00b9, B:23:0x00c5, B:25:0x00d2, B:27:0x00da, B:28:0x00e7, B:30:0x00f2, B:31:0x00f7, B:33:0x0100, B:35:0x0127, B:37:0x012c, B:39:0x016d, B:41:0x0174, B:44:0x017a, B:45:0x019e, B:47:0x01a5, B:49:0x01ab, B:50:0x01b0, B:52:0x01b5, B:53:0x01c1, B:55:0x01d2, B:58:0x01d9, B:38:0x014c), top: B:93:0x00b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.im.core.model.Conversation l3(com.bytedance.im.core.internal.link.handler.BuildConversationParams$Builder$build$1 r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.conversation.GetConversationInfoHandlerMultiInstanceExt.l3(com.bytedance.im.core.internal.link.handler.BuildConversationParams$Builder$build$1):com.bytedance.im.core.model.Conversation");
    }

    public final Conversation k3(int i, MessageBody messageBody) {
        if (messageBody == null) {
            return null;
        }
        BuildConversationParams$Builder buildConversationParams$Builder = new BuildConversationParams$Builder();
        buildConversationParams$Builder.LIZ = i;
        String conversationId = messageBody.conversation_id;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        buildConversationParams$Builder.LIZIZ = conversationId;
        buildConversationParams$Builder.LIZJ = messageBody.conversation_short_id.longValue();
        buildConversationParams$Builder.LIZLLL = messageBody.conversation_type.intValue();
        buildConversationParams$Builder.LJ = messageBody.create_time.longValue();
        buildConversationParams$Builder.LJII = false;
        buildConversationParams$Builder.LJIIIIZZ = null;
        buildConversationParams$Builder.LJFF = 0;
        return l3(new BuildConversationParams$Builder$build$1(buildConversationParams$Builder));
    }

    public static Message g3(List list, IMessageFilter iMessageFilter) {
        Message message;
        if (list != null && !list.isEmpty()) {
            Message message2 = (Message) list.get(0);
            Message message3 = (Message) list.get(list.size() - 1);
            if (message2 != null && message3 != null) {
                if (message2.getOrderIndex() < message3.getOrderIndex()) {
                    int size = list.size();
                    do {
                        size--;
                        if (size >= 0) {
                            message = (Message) list.get(size);
                        } else {
                            return null;
                        }
                    } while (!iMessageFilter.filter(message));
                    return message;
                }
                for (int i = 0; i < list.size(); i++) {
                    Message message4 = (Message) list.get(i);
                    if (iMessageFilter.filter(message4)) {
                        return message4;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final SaveConvResult i3(int i, long j, ConversationInfoV2 conversationInfoV2, long j2) {
        return j3(i, j, conversationInfoV2, true, j2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0083, code lost:
    
        if (r3 != false) goto L38;
     */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x023c: MOVE (r2 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:84410940), block:B:108:0x023c */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01c2 A[PHI: r19
      0x01c2: PHI (r19v2 boolean) = (r19v1 boolean), (r19v4 boolean), (r19v4 boolean) binds: [B:81:0x01c0, B:76:0x01a9, B:79:0x01b5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01e7 A[Catch: all -> 0x020e, Exception -> 0x0212, TryCatch #5 {Exception -> 0x0212, all -> 0x020e, blocks: (B:38:0x0085, B:87:0x01e7, B:86:0x01d5), top: B:119:0x0049 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.im.core.model.SaveConvResult j3(int r24, long r25, com.bytedance.im.core.proto.ConversationInfoV2 r27, boolean r28, long r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 593
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.conversation.GetConversationInfoHandlerMultiInstanceExt.j3(int, long, com.bytedance.im.core.proto.ConversationInfoV2, boolean, long):com.bytedance.im.core.model.SaveConvResult");
    }
}
