package com.bytedance.im.core.internal.link.handler.conversation;

import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.link.handler.conversation.PullConversationInfoListHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.KtUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationBaseInfo;
import com.bytedance.im.core.model.SaveConvResult;
import com.bytedance.im.core.proto.ConversationInfoV2;
import com.bytedance.im.core.proto.GetConversationInfoListV2RequestBody;
import com.bytedance.im.core.proto.GetConversationInfoV2RequestBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.RequestBody;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes37.dex */
public final class PullConversationInfoListHandler extends IMBaseHandler<List<Conversation>> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.CONV);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        if (getCommonUtil().useHandlerExecutor(262144)) {
            return ExecutorType.DEFAULT;
        }
        return null;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e != null && requestItem.e.body != null && requestItem.e.body.get_conversation_info_list_v2_body != null && requestItem.e.body.get_conversation_info_list_v2_body.conversation_info_list != null) {
            return true;
        }
        return false;
    }

    public PullConversationInfoListHandler(IMSdkContext iMSdkContext, IRequestListener<List<Conversation>> iRequestListener) {
        super(IMCMD.GET_CONVERSATION_INFO_LIST_V2.getValue(), iMSdkContext, iRequestListener);
    }

    public final void F3(final int i, final List<ConversationBaseInfo> list) {
        if (list != null && !list.isEmpty()) {
            execute("PullConversationInfoListHandler_sendRequest", new ITaskRunnable<Object>() { // from class: com.bytedance.im.core.internal.link.handler.conversation.PullConversationInfoListHandler.1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    ArrayList arrayList;
                    loop0: while (true) {
                        arrayList = null;
                        for (ConversationBaseInfo conversationBaseInfo : list) {
                            GetConversationInfoV2RequestBody.Builder builder = new GetConversationInfoV2RequestBody.Builder();
                            builder.conversation_id(conversationBaseInfo.LIZ);
                            builder.conversation_short_id(Long.valueOf(conversationBaseInfo.LIZIZ));
                            builder.conversation_type(Integer.valueOf(conversationBaseInfo.LIZJ));
                            builder.member_param(PullConversationInfoListHandler.this.getGroupMemberHelper().k3(conversationBaseInfo.LIZJ, conversationBaseInfo.LIZ, "PullConversationInfoListHandler"));
                            GetConversationInfoV2RequestBody getConversationInfoV2RequestBodyBuild = builder.build();
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(getConversationInfoV2RequestBodyBuild);
                            if (arrayList.size() == 30) {
                                break;
                            }
                        }
                        PullConversationInfoListHandler pullConversationInfoListHandler = PullConversationInfoListHandler.this;
                        int i2 = i;
                        pullConversationInfoListHandler.getClass();
                        RequestBody.Builder builder2 = new RequestBody.Builder();
                        builder2.get_conversation_info_list_v2_body(new GetConversationInfoListV2RequestBody(arrayList));
                        pullConversationInfoListHandler.B3(i2, builder2.build(), new Object[0]);
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        PullConversationInfoListHandler pullConversationInfoListHandler2 = PullConversationInfoListHandler.this;
                        int i3 = i;
                        pullConversationInfoListHandler2.getClass();
                        RequestBody.Builder builder3 = new RequestBody.Builder();
                        builder3.get_conversation_info_list_v2_body(new GetConversationInfoListV2RequestBody(arrayList));
                        pullConversationInfoListHandler2.B3(i3, builder3.build(), new Object[0]);
                    }
                    return null;
                }
            }, null);
        }
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, Runnable runnable) throws Throwable {
        int iIntValue;
        long updatedTime;
        Conversation conversation;
        if (requestItem.p3() && z3(requestItem)) {
            List<ConversationInfoV2> list = requestItem.e.body.get_conversation_info_list_v2_body.conversation_info_list;
            final ArrayList arrayList = null;
            if (list != null && !list.isEmpty()) {
                for (ConversationInfoV2 conversationInfoV2 : list) {
                    Conversation conversation2 = getConversationListModel().getConversation(conversationInfoV2.conversation_id);
                    Integer num = conversationInfoV2.inbox_type;
                    if (num == null) {
                        if (conversation2 == null) {
                            iIntValue = 0;
                        } else {
                            iIntValue = conversation2.getInboxType();
                        }
                    } else {
                        iIntValue = num.intValue();
                    }
                    GetConversationInfoHandlerMultiInstanceExt getConversationInfoHandlerMultiInstanceExt = getGetConversationInfoHandlerMultiInstanceExt();
                    if (conversation2 == null) {
                        updatedTime = 0;
                    } else {
                        updatedTime = conversation2.getUpdatedTime();
                    }
                    SaveConvResult saveConvResultJ3 = getConversationInfoHandlerMultiInstanceExt.j3(iIntValue, updatedTime, conversationInfoV2, true, KtUtils.LIZ(requestItem));
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    if (saveConvResultJ3 != null && (conversation = saveConvResultJ3.LIZIZ) != null) {
                        arrayList.add(conversation);
                    }
                }
            }
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14g1
                /* JADX WARN: Removed duplicated region for block: B:9:0x004a  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r6 = this;
                        com.bytedance.im.core.internal.link.handler.conversation.PullConversationInfoListHandler r2 = r6.a
                        com.bytedance.im.core.internal.queue.RequestItem r5 = r2
                        java.util.List r1 = r3
                        r4 = 1
                        if (r1 == 0) goto L4a
                        r2.getClass()
                        boolean r0 = r1.isEmpty()
                        if (r0 != 0) goto L4a
                        r2.n3(r1)
                        com.bytedance.im.core.model.ConversationListModel r3 = r2.getConversationListModel()
                        com.bytedance.im.core.model.UpdateConversationInfo$Builder r2 = new com.bytedance.im.core.model.UpdateConversationInfo$Builder
                        r2.<init>()
                        r0 = 0
                        com.bytedance.im.core.model.Conversation[] r0 = new com.bytedance.im.core.model.Conversation[r0]
                        java.lang.Object[] r1 = r1.toArray(r0)
                        com.bytedance.im.core.model.Conversation[] r1 = (com.bytedance.im.core.model.Conversation[]) r1
                        com.bytedance.im.core.model.UpdateConversationInfo r0 = r2.LIZ
                        r0.conversations = r1
                        r0 = 5
                        r2.withOldReason(r0)
                        com.bytedance.im.core.client.IMEnum$ConversationChangeReason r0 = com.bytedance.im.core.client.IMEnum.ConversationChangeReason.REFRESH_ALL
                        r2.withNewReason(r0)
                        java.lang.String r0 = "PullConversationInfoListHandler"
                        r2.from(r0)
                        com.bytedance.im.core.model.UpdateConversationInfo r0 = r2.LIZ
                        r0.LIZJ = r4
                        r0.LIZLLL = r4
                        com.bytedance.im.core.model.UpdateConversationInfo r0 = r2.build()
                        r3.k1(r0)
                    L46:
                        com.bytedance.im.core.metric.IMMonitor.LJI(r5, r4)
                        return
                    L4a:
                        com.bytedance.im.core.mi.IMSdkContext r1 = r2.imSdkContext
                        r0 = -3001(0xfffffffffffff447, float:NaN)
                        com.bytedance.im.core.internal.queue.RequestItem r0 = com.bytedance.im.core.internal.queue.RequestItem.g3(r1, r0)
                        r2.k3(r0)
                        goto L46
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC20367414g1.run():void");
                }
            });
            return;
        }
        getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14dw
            @Override // java.lang.Runnable
            public final void run() {
                PullConversationInfoListHandler pullConversationInfoListHandler = this.a;
                RequestItem requestItem2 = requestItem;
                pullConversationInfoListHandler.k3(RequestItem.g3(pullConversationInfoListHandler.imSdkContext, IMEnum.StatusCode.SERVER_ERR));
                IMMonitor.LJI(requestItem2, false).LIZ();
            }
        });
    }
}
