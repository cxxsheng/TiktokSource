package com.bytedance.im.core.internal.link.handler;

import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.conversation.GetConversationInfoHandlerMultiInstanceExt;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.utils.KtUtils;
import com.bytedance.im.core.internal.utils.RecentCmdConvHelper;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.SaveConvResult;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.ConversationInfoV2;
import com.bytedance.im.core.proto.GetRecentCmdConvRequestBody;
import com.bytedance.im.core.proto.GetRecentCmdConvResponseBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.im.core.utils.aggregation.AggregationTrigger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GetRecentCmdConvHandler extends IMBaseHandler<GetRecentCmdConvResponseBody> {

    public static final class Companion {
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    static {
        new Companion();
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.CONV);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetRecentCmdConvHandler(IMSdkContext context) {
        super(IMCMD.GET_RECENT_CMD_CONV.getValue(), context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        Response response;
        ResponseBody responseBody;
        if (requestItem != null && requestItem.p3() && (response = requestItem.e) != null && (responseBody = response.body) != null && responseBody.get_recent_cmd_conv != null) {
            return true;
        }
        return false;
    }

    public final void F3(int i, long j) {
        GetRecentCmdConvRequestBody.Builder builder = new GetRecentCmdConvRequestBody.Builder();
        builder.cmd_message_conv_version(Long.valueOf(j));
        GetRecentCmdConvRequestBody getRecentCmdConvRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.get_recent_cmd_conv(getRecentCmdConvRequestBodyBuild);
        RequestBody requestBodyBuild = builder2.build();
        Intrinsics.checkNotNull(requestBodyBuild);
        B3(i, requestBodyBuild, new Object[0]);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem item, Runnable runnable) {
        final List listEmptyList;
        GetRecentCmdConvResponseBody getRecentCmdConvResponseBody;
        Long l;
        GetRecentCmdConvResponseBody getRecentCmdConvResponseBody2;
        GetRecentCmdConvResponseBody getRecentCmdConvResponseBody3;
        List<ConversationInfoV2> list;
        Intrinsics.checkNotNullParameter(item, "item");
        boolean zZ3 = z3(item);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle response ");
        sb.append(zZ3);
        sb.append(' ');
        sb.append(item.a);
        sb.append(' ');
        sb.append(item.LJLLI());
        logi("GetRecentCmdConvHandler", StringBuilderCache.release(sb));
        if (zZ3) {
            ResponseBody responseBody = item.e.body;
            if (responseBody == null || (getRecentCmdConvResponseBody3 = responseBody.get_recent_cmd_conv) == null || (list = getRecentCmdConvResponseBody3.conversation_info) == null || list.isEmpty()) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            } else {
                ArrayList arrayList = new ArrayList();
                for (ConversationInfoV2 conversationInfoV2 : list) {
                    GetConversationInfoHandlerMultiInstanceExt getConversationInfoHandlerMultiInstanceExt = getGetConversationInfoHandlerMultiInstanceExt();
                    Integer inbox_type = item.e.inbox_type;
                    Intrinsics.checkNotNullExpressionValue(inbox_type, "inbox_type");
                    arrayList.add(getConversationInfoHandlerMultiInstanceExt.i3(inbox_type.intValue(), System.currentTimeMillis(), conversationInfoV2, KtUtils.LIZ(item)));
                }
                getAggregationManager().h3(AggregationTrigger.MANUAL_TRIGGER_GET_CONV_MEMBER_LIST);
                listEmptyList = arrayList;
            }
            ResponseBody responseBody2 = item.e.body;
            if (responseBody2 != null && (getRecentCmdConvResponseBody = responseBody2.get_recent_cmd_conv) != null && (l = getRecentCmdConvResponseBody.next_cmd_message_conv_version) != null) {
                long jLongValue = l.longValue();
                Integer num = item.e.inbox_type;
                RecentCmdConvHelper recentCmdConvHelper = getRecentCmdConvHelper();
                Intrinsics.checkNotNull(num);
                recentCmdConvHelper.i3(num.intValue(), jLongValue);
                ResponseBody responseBody3 = item.e.body;
                if (responseBody3 != null && (getRecentCmdConvResponseBody2 = responseBody3.get_recent_cmd_conv) != null && Intrinsics.areEqual(getRecentCmdConvResponseBody2.has_more, Boolean.TRUE)) {
                    Integer inbox_type2 = item.e.inbox_type;
                    Intrinsics.checkNotNullExpressionValue(inbox_type2, "inbox_type");
                    F3(inbox_type2.intValue(), jLongValue);
                }
            }
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.GetRecentCmdConvHandler$processResponse$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GetRecentCmdConvHandler getRecentCmdConvHandler = this.a;
                    List<SaveConvResult> list2 = listEmptyList;
                    getRecentCmdConvHandler.getClass();
                    if (list2 != null && !list2.isEmpty()) {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<SaveConvResult> it = list2.iterator();
                        while (it.hasNext()) {
                            Conversation conversation = it.next().LIZIZ;
                            if (conversation != null) {
                                arrayList2.add(conversation);
                                if (!conversation.isStranger() && !conversation.isInStrangerBox()) {
                                    getRecentCmdConvHandler.getStrangerManager().LJJJLL(conversation);
                                }
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            ConversationListModel conversationListModel = getRecentCmdConvHandler.getConversationListModel();
                            UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                            Conversation[] conversationArr = (Conversation[]) arrayList2.toArray(new Conversation[0]);
                            builder.LIZ.conversations = (Conversation[]) Arrays.copyOf(conversationArr, conversationArr.length);
                            builder.withOldReason(5);
                            builder.withNewReason(IMEnum.ConversationChangeReason.REFRESH_ALL);
                            boolean z = !getRecentCmdConvHandler.getCommonUtil().h3();
                            UpdateConversationInfo updateConversationInfo = builder.LIZ;
                            updateConversationInfo.LIZJ = z;
                            updateConversationInfo.LIZLLL = true;
                            builder.from("GetRecentCmdConvHandler_onResponseResult");
                            conversationListModel.k1(builder.build());
                        }
                    }
                }
            });
            return;
        }
        k3(item);
    }
}
