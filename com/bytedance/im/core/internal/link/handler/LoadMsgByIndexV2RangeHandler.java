package com.bytedance.im.core.internal.link.handler;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.utils.MessageUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.LoadMsgByIndexV2RangeResult;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.Range;
import com.bytedance.im.core.model.SaveMsgResult;
import com.bytedance.im.core.proto.GetMessageInfoByIndexV2RangeRequestBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MessageDirection;
import com.bytedance.im.core.proto.MessageInfo;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* loaded from: classes37.dex */
public class LoadMsgByIndexV2RangeHandler extends IMBaseHandler<LoadMsgByIndexV2RangeResult> {
    public Conversation d;
    public LoadMsgByIndexV2RangeResult e;
    public String f;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        return ExecutorType.RECEIVE_MESSAGE_DB;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.MSG);
    }

    public LoadMsgByIndexV2RangeHandler(IMSdkContext iMSdkContext) {
        this(iMSdkContext, null);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.get_message_info_by_index_v2_range_body != null) {
            return true;
        }
        return false;
    }

    public LoadMsgByIndexV2RangeHandler(IMSdkContext iMSdkContext, IRequestListener<LoadMsgByIndexV2RangeResult> iRequestListener) {
        super(IMCMD.GET_MESSAGE_INFO_BY_INDEX_V2_RANGE.getValue(), iMSdkContext, iRequestListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0072  */
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x3(final com.bytedance.im.core.internal.queue.RequestItem r15, java.lang.Runnable r16) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.LoadMsgByIndexV2RangeHandler.x3(com.bytedance.im.core.internal.queue.RequestItem, java.lang.Runnable):void");
    }

    public final void F3(int i, List<MessageInfo> list, List<Message> list2) {
        SaveMsgResult saveMsgResultO3;
        for (MessageInfo messageInfo : list) {
            if (messageInfo != null && messageInfo.body != null && getMessageUtils().r3(messageInfo.body, 0L) && (saveMsgResultO3 = getNewMsgNotifyHandlerMultiInstanceExt().o3(i, messageInfo.body, true, 6)) != null && saveMsgResultO3.message != null) {
                MessageUtils messageUtils = getMessageUtils();
                int svrStatus = saveMsgResultO3.message.getSvrStatus();
                messageUtils.getClass();
                if (svrStatus == 0 && !saveMsgResultO3.message.isDeleted()) {
                    list2.add(saveMsgResultO3.message);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x005e, code lost:
    
        if (r4 == null) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H3(int r11, long r12, long r14, final java.lang.String r16) {
        /*
            r10 = this;
            r2 = r16
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            r3 = r10
            if (r0 == 0) goto L1c
            java.lang.String r0 = "pull, invalid conversationId"
            r3.loge(r0)
            com.bytedance.im.core.model.IMError$Builder r0 = com.bytedance.im.core.model.IMError.LIZIZ()
            com.bytedance.im.core.model.IMError r1 = r0.LIZ
            java.lang.String r0 = "conversationId invalid"
            r1.LIZJ = r0
            r3.l3(r1)
            return
        L1c:
            com.bytedance.im.core.model.ConversationListModel r0 = r3.getConversationListModel()
            com.bytedance.im.core.model.Conversation r4 = r0.getConversation(r2)
            if (r4 != 0) goto L83
            com.bytedance.im.core.mi.IMSdkContext r0 = r3.imSdkContext
            boolean r0 = r0.isPigeon()
            if (r0 != 0) goto L60
            java.lang.String r4 = "LoadMsgByIndexV2Range.getConversation"
            com.bytedance.im.core.db.thread.DbType r5 = com.bytedance.im.core.db.thread.DbType.CONV
            com.bytedance.im.core.db.thread.DbExePriority r6 = com.bytedance.im.core.db.thread.DbExePriority.NORMAL
            r7 = 0
            X.14fa r8 = new X.14fa
            r8.<init>()
            java.lang.Object r4 = r3.executeReadBlock(r4, r5, r6, r7, r8)
            com.bytedance.im.core.model.Conversation r4 = (com.bytedance.im.core.model.Conversation) r4
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "query conversation from db, cid:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = " is conv null "
            r1.append(r0)
            if (r2 != 0) goto L81
            r0 = 1
        L54:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.logi(r0)
            if (r4 != 0) goto L83
        L60:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "pull, conversation null, cid:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.loge(r0)
            com.bytedance.im.core.model.IMError$Builder r0 = com.bytedance.im.core.model.IMError.LIZIZ()
            com.bytedance.im.core.model.IMError r1 = r0.LIZ
            java.lang.String r0 = "conversation null"
            r1.LIZJ = r0
            r3.l3(r1)
            return
        L81:
            r0 = 0
            goto L54
        L83:
            r7 = r14
            r5 = r12
            r9 = r11
            r3 = r3
            r3.G3(r4, r5, r7, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.LoadMsgByIndexV2RangeHandler.H3(int, long, long, java.lang.String):void");
    }

    public final long G3(Conversation conversation, long j, long j2, int i) {
        MessageDirection messageDirection;
        if (conversation == null) {
            loge("pull, conversation null");
            IMError iMError = IMError.LIZIZ().LIZ;
            iMError.LIZJ = "conversation null";
            l3(iMError);
            return -1L;
        }
        if (!conversation.isTemp() && !conversation.isWaitingInfo()) {
            if (j > j2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pull invalid indexV2, min:");
                sb.append(j);
                sb.append(", max:");
                sb.append(j2);
                loge(StringBuilderCache.release(sb));
                IMError iMError2 = IMError.LIZIZ().LIZ;
                iMError2.LIZJ = "indexV2 invalid";
                l3(iMError2);
                return -1L;
            }
            getMessageUtils().getClass();
            if (i != 1) {
                if (i == 2) {
                    messageDirection = MessageDirection.NEWER;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("pull, direction invalid:");
                sb2.append(i);
                loge(StringBuilderCache.release(sb2));
                IMError iMError3 = IMError.LIZIZ().LIZ;
                iMError3.LIZJ = "direction invalid";
                l3(iMError3);
                return -1L;
            }
            messageDirection = MessageDirection.OLDER;
            if (messageDirection != null) {
                if (this.e == null) {
                    this.e = new LoadMsgByIndexV2RangeResult(j, j2, i);
                }
                if (this.d == null) {
                    this.d = conversation;
                }
                this.f = conversation.getConversationId();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("start, result:");
                sb3.append(this.e);
                logi(StringBuilderCache.release(sb3));
                GetMessageInfoByIndexV2RangeRequestBody.Builder builder = new GetMessageInfoByIndexV2RangeRequestBody.Builder();
                builder.conversation_id(conversation.getConversationId());
                builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
                builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
                builder.min_index_in_conversation_v2(Long.valueOf(j));
                builder.max_index_in_conversation_v2(Long.valueOf(j2));
                builder.direction(messageDirection);
                GetMessageInfoByIndexV2RangeRequestBody getMessageInfoByIndexV2RangeRequestBodyBuild = builder.build();
                RequestBody.Builder builder2 = new RequestBody.Builder();
                builder2.get_message_info_by_index_v2_range_body(getMessageInfoByIndexV2RangeRequestBodyBuild);
                return B3(conversation.getInboxType(), builder2.build(), new Range(j, j2));
            }
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append("pull, direction invalid:");
            sb22.append(i);
            loge(StringBuilderCache.release(sb22));
            IMError iMError32 = IMError.LIZIZ().LIZ;
            iMError32.LIZJ = "direction invalid";
            l3(iMError32);
            return -1L;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("pull, conversation invalid, cid:");
        sb4.append(conversation.getConversationId());
        sb4.append(", isTemp:");
        sb4.append(conversation.isTemp());
        sb4.append("isWaitingInfo:");
        sb4.append(conversation.isWaitingInfo());
        loge(StringBuilderCache.release(sb4));
        IMError iMError4 = IMError.LIZIZ().LIZ;
        iMError4.LIZJ = "conversation invalid";
        l3(iMError4);
        return -1L;
    }
}
