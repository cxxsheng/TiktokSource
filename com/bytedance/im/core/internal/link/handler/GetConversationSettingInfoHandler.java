package com.bytedance.im.core.internal.link.handler;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.proto.ConversationInfoV2;
import com.bytedance.im.core.proto.ConversationSettingInfo;
import com.bytedance.im.core.proto.GetConversationInfoListV2ResponseBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GetConversationSettingInfoHandler extends IMBaseHandler<ConversationSettingInfo> {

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
    public final boolean z3(RequestItem requestItem) {
        Response response;
        if (requestItem != null && (response = requestItem.e) != null && response.body != null && requestItem.e.body.get_conversation_info_list_v2_body != null && requestItem.e.body.get_conversation_info_list_v2_body.conversation_info_list != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetConversationSettingInfoHandler(IMSdkContext context, IRequestListener<ConversationSettingInfo> listener) {
        super(IMCMD.GET_CONVERSATION_INFO_LIST_V2.getValue(), context, listener);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem item, Runnable runnable) {
        ResponseBody responseBody;
        GetConversationInfoListV2ResponseBody getConversationInfoListV2ResponseBody;
        List<Long> list;
        ResponseBody responseBody2;
        GetConversationInfoListV2ResponseBody getConversationInfoListV2ResponseBody2;
        List<Long> list2;
        Intrinsics.checkNotNullParameter(item, "item");
        if (!z3(item)) {
            Response response = item.e;
            if (response != null && (responseBody2 = response.body) != null && (getConversationInfoListV2ResponseBody2 = responseBody2.get_conversation_info_list_v2_body) != null && (list2 = getConversationInfoListV2ResponseBody2.failed_conversation_short_ids) != null && !list2.isEmpty()) {
                IMError iMError = IMError.LIZIZ().LIZ;
                iMError.LIZ = 10086;
                iMError.LIZJ = "conversation dissolved";
                l3(iMError);
                return;
            }
            k3(item);
            return;
        }
        List<ConversationInfoV2> list3 = item.e.body.get_conversation_info_list_v2_body.conversation_info_list;
        if (list3.size() == 0) {
            Response response2 = item.e;
            if (response2 != null && (responseBody = response2.body) != null && (getConversationInfoListV2ResponseBody = responseBody.get_conversation_info_list_v2_body) != null && (list = getConversationInfoListV2ResponseBody.failed_conversation_short_ids) != null && !list.isEmpty()) {
                IMError iMError2 = IMError.LIZIZ().LIZ;
                iMError2.LIZ = 10086;
                iMError2.LIZJ = "conversation dissolved";
                l3(iMError2);
                return;
            }
            k3(item);
            return;
        }
        Intrinsics.checkNotNull(list3);
        n3(((ConversationInfoV2) CollectionsKt___CollectionsKt.first((List) list3)).conversation_setting_info);
    }
}
