package com.bytedance.im.core.internal.link.handler.conversation;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.utils.KtUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.SaveConvResult;
import com.bytedance.im.core.proto.ConversationInfoV2;
import com.bytedance.im.core.proto.GetConversationInfoListV2ResponseBody;
import com.bytedance.im.core.proto.GetConversationInfoV2RequestBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.Request;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GetConversationInfoListForRestoreHandler extends BatchHandler<Map<String, Conversation>> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.CONV);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        if (useHandlerExecutor(512)) {
            return ExecutorType.DEFAULT;
        }
        Intrinsics.checkNotNull(null);
        return null;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem item) {
        ResponseBody responseBody;
        GetConversationInfoListV2ResponseBody getConversationInfoListV2ResponseBody;
        Intrinsics.checkNotNullParameter(item, "item");
        Response response = item.e;
        if (response != null && (responseBody = response.body) != null && (getConversationInfoListV2ResponseBody = responseBody.get_conversation_info_list_v2_body) != null && getConversationInfoListV2ResponseBody.conversation_info_list != null) {
            return true;
        }
        return false;
    }

    public final void G3(List<GetConversationInfoV2RequestBody> list) {
        List listChunked = CollectionsKt___CollectionsKt.chunked(list, 50);
        if (listChunked != null) {
            Iterator it = listChunked.iterator();
            while (it.hasNext()) {
                F3(new ALambdaS566S0200000_41((List) it.next(), (List<GetConversationInfoV2RequestBody>) this, (GetConversationInfoListForRestoreHandler) 35));
            }
        }
    }

    public GetConversationInfoListForRestoreHandler(IMSdkContext iMSdkContext, IRequestListener<Map<String, Conversation>> iRequestListener) {
        super(IMCMD.GET_CONVERSATION_INFO_LIST_V2.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem item, Runnable doneCall) {
        int iIntValue;
        LinkedHashMap linkedHashMap;
        ResponseBody responseBody;
        GetConversationInfoListV2ResponseBody getConversationInfoListV2ResponseBody;
        List<ConversationInfoV2> list;
        Conversation conversation;
        String conversationId;
        Integer num;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(doneCall, "doneCall");
        Request request = item.d;
        if (request != null && (num = request.inbox_type) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 1;
        }
        Response response = item.e;
        if (response != null && (responseBody = response.body) != null && (getConversationInfoListV2ResponseBody = responseBody.get_conversation_info_list_v2_body) != null && (list = getConversationInfoListV2ResponseBody.conversation_info_list) != null && !list.isEmpty()) {
            linkedHashMap = new LinkedHashMap();
            Iterator<ConversationInfoV2> it = list.iterator();
            while (it.hasNext()) {
                SaveConvResult saveConvResultI3 = getGetConversationInfoHandlerMultiInstanceExt().i3(iIntValue, 0L, it.next(), KtUtils.LIZ(item));
                if (saveConvResultI3 != null && (conversation = saveConvResultI3.LIZIZ) != null && (conversationId = conversation.getConversationId()) != null && conversationId.length() != 0) {
                    linkedHashMap.put(conversationId, conversation);
                }
            }
        } else {
            linkedHashMap = new LinkedHashMap();
        }
        n3(linkedHashMap);
    }
}
