package com.bytedance.im.core.internal.link.handler.conversation;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSupportThreadSettings;
import com.bytedance.im.core.internal.db.IMConversationDaoReadDelegate;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.link.handler.conversation.MarkConversationReadHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.ConversationExtUtilKt;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.ConversationUnreadCountInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MarkConversationReadRequestBody;
import com.bytedance.im.core.proto.MuteReadBadgeCountInfo;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.ThreadReadBadgeCountInfo;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes37.dex */
public final class MarkConversationReadHandler extends IMBaseHandler {
    public String d;
    public long e;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.READ, DbExePriority.NORMAL, DbType.MSG);
    }

    public MarkConversationReadHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.MARK_CONVERSATION_READ_V3.getValue(), iMSdkContext);
    }

    /* renamed from: com.bytedance.im.core.internal.link.handler.conversation.MarkConversationReadHandler$2, reason: invalid class name */
    public class AnonymousClass2 implements IRequestListener<Conversation> {
        public final /* synthetic */ Conversation a;

        @Override // com.bytedance.im.core.client.callback.IRequestListener
        public final void onFailure(IMError iMError) {
        }

        @Override // com.bytedance.im.core.client.callback.IRequestListener
        public final void onSuccess(Conversation conversation) {
            Conversation conversation2 = conversation;
            if (conversation2 != null) {
                MarkConversationReadHandler markConversationReadHandler = MarkConversationReadHandler.this;
                Conversation conversation3 = this.a;
                markConversationReadHandler.getClass();
                conversation2.setTotalThreadImportantReadBadgeCount(conversation3.getTotalThreadImportantReadBadgeCount());
                conversation2.setTotalThreadImportantUnreadBadgeCount(conversation3.getTotalThreadImportantUnreadBadgeCount());
                ConversationListModel conversationListModel = markConversationReadHandler.getConversationListModel();
                UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                builder.withConversation(conversation2);
                builder.withOldReason(3);
                builder.withNewReason(IMEnum.ConversationChangeReason.MARK_READ);
                builder.from("MarkConversationReadHandler markConversationTotalThreadImportantRead");
                builder.LIZ.LIZJ = true;
                conversationListModel.k1(builder.build());
            }
        }

        public AnonymousClass2(Conversation conversation) {
            this.a = conversation;
        }
    }

    public final void K3(final Conversation conversation) {
        if (ImSupportThreadSettings.LIZ(this.imSdkContext) && conversation.isThreadChat()) {
            executeDB(new DbTaskParams("markParentConversationRead", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14iu
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    Conversation conversation2;
                    MarkConversationReadHandler markConversationReadHandler = this.a;
                    Conversation conversation3 = conversation;
                    markConversationReadHandler.getClass();
                    final long rootConversationShortId = conversation3.getRootConversationShortId();
                    final IMConversationDaoReadDelegate iMConversationDaoReadDelegate = markConversationReadHandler.getIMConversationDaoReadDelegate();
                    if ((iMConversationDaoReadDelegate.a && (conversation2 = iMConversationDaoReadDelegate.getConversationListModel().getConversation(rootConversationShortId)) != null) || (conversation2 = (Conversation) iMConversationDaoReadDelegate.executeReadBlock("getConversation(long)", DbType.CONV, DbExePriority.NORMAL, null, new ITaskRunnable() { // from class: X.14iw
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            IMConversationDaoReadDelegate iMConversationDaoReadDelegate2 = iMConversationDaoReadDelegate;
                            return iMConversationDaoReadDelegate2.getIMConversationDaoDelegate().getConversation(rootConversationShortId);
                        }
                    })) != null) {
                        markConversationReadHandler.getIMHandlerCenter().markConversationTotalThreadImportantRead(conversation2.getConversationId());
                    }
                    return null;
                }
            }));
        }
    }

    public final Conversation J3(final String str) {
        Conversation conversation = (Conversation) executeReadBlock("markConversationTotalThreadImportantReadInner", DbType.CONV, DbExePriority.NORMAL, null, new ITaskRunnable() { // from class: X.14ir
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                MarkConversationReadHandler markConversationReadHandler = this.a;
                return markConversationReadHandler.getIMConversationDaoReadDelegate().j3(str, "markConversationTotalThreadImportantRead");
            }
        });
        if (conversation != null && conversation.getTotalThreadImportantReadBadgeCount() < conversation.getTotalThreadImportantBadgeCount()) {
            ConversationExtUtilKt.LJJII(conversation, new ThreadReadBadgeCountInfo(Integer.valueOf(conversation.getTotalThreadImportantBadgeCount()), null));
            ConversationExtUtilKt.LJJIII(conversation);
            ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.UNREAD;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("conversationId=");
            sb.append(str);
            sb.append(", totalThreadImportantUnreadBadgeCount=");
            sb.append(conversation.getTotalThreadImportantUnreadBadgeCount());
            sb.append(", threadImportantUnreadBadgeCount=");
            sb.append(conversation.getThreadImportantUnreadBadgeCount());
            logI(imsdkModuleTag, StringBuilderCache.release(sb), null);
            if (getIMConversationDaoDelegate().updateConversationRead(conversation)) {
                G3(H3(conversation), conversation);
                return conversation;
            }
        }
        return null;
    }

    public final long H3(Conversation conversation) {
        List<Conversation> listK3;
        if (!this.imSdkContext.isPigeon()) {
            if (getIMClient().getOptions().enableMergePiegonIMCloudSdk && getIMClient().getOptions().reportUnreadCountByInbox) {
                int[] iArr = {conversation.getInboxType()};
                ArrayList arrayList = new ArrayList();
                ConversationListModel conversationListModel = getConversationListModel();
                synchronized (conversationListModel) {
                    listK3 = conversationListModel.k3(iArr);
                    if (((ArrayList) listK3).size() > 0) {
                        conversationListModel.y3(listK3);
                    }
                }
                ArrayList arrayList2 = (ArrayList) listK3;
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Conversation) it.next()).getConversationId());
                }
                if (!arrayList2.isEmpty()) {
                    return getUnReadCountHelper().i3(arrayList) - conversation.getUnreadCount();
                }
                return -1L;
            }
            return getUnReadCountHelper().getTotalUnreadCount(conversation);
        }
        return -1L;
    }

    public final void I3(final String str, final boolean z) {
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14ij
            /* JADX WARN: Removed duplicated region for block: B:47:0x0132  */
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LJLJLLL() {
                /*
                    Method dump skipped, instructions count: 328
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20384214ij.LJLJLLL():java.lang.Object");
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14in
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                final MarkConversationReadHandler markConversationReadHandler = this.a;
                String str2 = str;
                final Conversation conversation = (Conversation) obj;
                if (conversation != null) {
                    markConversationReadHandler.getIMConversationDaoReadDelegate().l3(str2, new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.conversation.MarkConversationReadHandler.1
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Conversation conversation2) {
                            Conversation conversation3 = conversation2;
                            MarkConversationReadHandler markConversationReadHandler2 = MarkConversationReadHandler.this;
                            Conversation conversation4 = conversation;
                            markConversationReadHandler2.getClass();
                            if (conversation3 != null) {
                                conversation3.setUnreadCount(conversation4.getUnreadCount());
                                conversation3.setBizUnreadCount(conversation4.getBizUnreadCount());
                                conversation3.setReadIndex(conversation4.getReadIndex());
                                conversation3.setReadIndexV2(conversation4.getReadIndexV2());
                                conversation3.setReadBadgeCount(conversation4.getReadBadgeCount());
                                if (conversation3.getReadBadgeCount() > 0) {
                                    conversation3.getLocalExt().put("s:read_badge_count_update", ProfileManager.VERSION);
                                }
                                conversation3.setUnreadSelfMentionedMessages(conversation4.getUnreadSelfMentionedMessages());
                                conversation3.setUnreadGroupOwnerMessages(conversation4.getUnreadGroupOwnerMessages());
                                conversation3.setB2cInfoMessage(conversation4.getB2cInfoMessage());
                                ConversationListModel conversationListModel = markConversationReadHandler2.getConversationListModel();
                                UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                                builder.withConversation(conversation3);
                                builder.withOldReason(3);
                                builder.withNewReason(IMEnum.ConversationChangeReason.MARK_READ);
                                builder.from("MarkConversationReadHandler mark");
                                builder.LIZ.LIZJ = true;
                                conversationListModel.k1(builder.build());
                            }
                        }
                    });
                } else {
                    markConversationReadHandler.getClass();
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("MarkConversationReadHandler_mark", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        if (getIMClient().getOptions().enableOptMarkRead && requestItem.p3() && !TextUtils.isEmpty(this.d)) {
            ((ConcurrentHashMap) getConversationListModel().j).put(this.d, Long.valueOf(this.e));
        }
    }

    public final void G3(long j, Conversation conversation) {
        long msgId;
        ThreadReadBadgeCountInfo threadReadBadgeCountInfoBuild;
        Message msgByIndex = getIMMsgDaoDelegate().getMsgByIndex(conversation.getConversationId(), conversation.getReadIndex());
        if (msgByIndex != null) {
            msgId = msgByIndex.getMsgId();
        } else {
            msgId = 0;
        }
        if (conversation.isLocal()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MarkConversationReadHandler doRequest local:");
            sb.append(conversation.getConversationId());
            loge(StringBuilderCache.release(sb));
            return;
        }
        MarkConversationReadRequestBody.Builder builder = new MarkConversationReadRequestBody.Builder();
        builder.conversation_id(conversation.getConversationId());
        builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
        builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
        builder.read_message_index(Long.valueOf(conversation.getReadIndex()));
        builder.ticket(conversation.getTicket());
        builder.read_message_index_v2(Long.valueOf(conversation.getReadIndexV2()));
        builder.read_badge_count(Integer.valueOf(conversation.getReadBadgeCount()));
        builder.mute_read_badge_count_infos(ConversationExtUtilKt.LJIIIZ(conversation, this.imSdkContext));
        builder.conv_unread_count(Long.valueOf(conversation.getUnreadCount()));
        ConversationUnreadCountInfo.Factory factory = ConversationUnreadCountInfo.LIZIZ;
        ConversationUnreadCountInfo convUnreadCountInfo = conversation.getConvUnreadCountInfo();
        factory.getClass();
        builder.conv_unread_union(ConversationUnreadCountInfo.Factory.LIZIZ(convUnreadCountInfo));
        if (conversation.getTotalThreadImportantBadgeCount() <= 0 && conversation.getThreadImportantBadgeCount() <= 0) {
            threadReadBadgeCountInfoBuild = null;
        } else {
            ThreadReadBadgeCountInfo.Builder builder2 = new ThreadReadBadgeCountInfo.Builder();
            if (conversation.getTotalThreadImportantReadBadgeCount() > 0) {
                builder2.total_thread_important_read_badge_count(Integer.valueOf(conversation.getTotalThreadImportantReadBadgeCount()));
            }
            if (conversation.getThreadImportantReadBadgeCount() > 0) {
                builder2.thread_important_read_badge_count(Integer.valueOf(conversation.getThreadImportantReadBadgeCount()));
            }
            threadReadBadgeCountInfoBuild = builder2.build();
        }
        builder.thread_read_badge_count_info(threadReadBadgeCountInfoBuild);
        if (j >= 0) {
            builder.total_unread_count(Long.valueOf(j));
        }
        if (conversation.getSubInfo() != null && conversation.getSubInfo().getShortId() > 0) {
            builder.sub_conversation_short_id(Long.valueOf(conversation.getSubInfo().getShortId()));
        }
        if (msgId > 0) {
            builder.server_message_id(Long.valueOf(msgId));
        }
        RequestBody.Builder builder3 = new RequestBody.Builder();
        builder3.mark_conversation_read_body(builder.build());
        B3(conversation.getInboxType(), builder3.build(), new Object[0]);
    }

    public final void F3(Conversation conversation, long j, long j2, int i, long j3, long j4, List<MuteReadBadgeCountInfo> list, ThreadReadBadgeCountInfo threadReadBadgeCountInfo) {
        if (conversation.isLocal()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MarkConversationReadHandler doMark local:");
            sb.append(conversation.getConversationId());
            loge(StringBuilderCache.release(sb));
            return;
        }
        K3(conversation);
        String conversationId = conversation.getConversationId();
        if (getIMClient().getOptions().enableOptMarkRead && !TextUtils.isEmpty(conversationId)) {
            Long l = (Long) ((ConcurrentHashMap) getConversationListModel().j).get(conversation.getConversationId());
            if (l != null && j2 <= l.longValue()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MarkConversationReadHandler doMark lastReadIndex = ");
                sb2.append(l);
                sb2.append(" readIndexV2 = ");
                sb2.append(j2);
                loge(StringBuilderCache.release(sb2));
                return;
            }
            this.e = j2;
            this.d = conversationId;
        }
        MarkConversationReadRequestBody.Builder builder = new MarkConversationReadRequestBody.Builder();
        builder.conversation_id(conversation.getConversationId());
        builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
        builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
        builder.ticket(conversation.getTicket());
        builder.read_message_index(Long.valueOf(j));
        builder.read_message_index_v2(Long.valueOf(j2));
        builder.read_badge_count(Integer.valueOf(i));
        builder.mute_read_badge_count_infos(list);
        builder.conv_unread_count(0L);
        builder.total_unread_count(Long.valueOf(j3));
        builder.server_message_id(Long.valueOf(j4));
        builder.thread_read_badge_count_info(threadReadBadgeCountInfo);
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.mark_conversation_read_body(builder.build());
        B3(conversation.getInboxType(), builder2.build(), new Object[0]);
    }
}
