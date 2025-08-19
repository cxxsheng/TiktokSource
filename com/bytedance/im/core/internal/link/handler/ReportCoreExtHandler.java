package com.bytedance.im.core.internal.link.handler;

import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.proto.ExtVersion;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.ReportConversationCoreInfoExtRequestBody;
import com.bytedance.im.core.proto.RequestBody;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ReportCoreExtHandler extends ReportExtBaseHandler {
    @Override // com.bytedance.im.core.internal.link.handler.ReportExtBaseHandler
    public final String G3() {
        return "core";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportCoreExtHandler(IMSdkContext context) {
        super(IMCMD.REPORT_CONVERSATION_CORE_INFO_EXT.getValue(), context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.im.core.internal.link.handler.ReportExtBaseHandler
    public final List<String> H3(RequestItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        List<String> list = item.e.body.report_conversation_core_info_ext_body.not_match_ext_key;
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem != null && requestItem.p3() && requestItem.e.body.report_conversation_core_info_ext_body != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.im.core.internal.link.handler.ReportExtBaseHandler
    public final RequestBody F3(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        final String conversationId = conversation.getConversationId();
        ConversationCoreInfo conversationCoreInfo = (ConversationCoreInfo) ((Map) executeReadBlock("ReportCoreExtHandler.getCoreInfoMap", DbType.CONV, DbExePriority.LOW, MapsKt__MapsKt.emptyMap(), new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.ReportCoreExtHandler$buildRequestBody$coreInfoMap$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                return this.a.getIMConversationCoreDaoDelegate().getCoreInfoMap(CollectionsKt__CollectionsKt.arrayListOf(conversationId));
            }
        })).get(conversationId);
        if (conversationCoreInfo == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Map<String, String> ext = conversationCoreInfo.getExt();
        Intrinsics.checkNotNullExpressionValue(ext, "getExt(...)");
        Iterator<Map.Entry<String, String>> it = ext.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            arrayList.add(new ExtVersion(key, conversationCoreInfo.getExtVersionByKey(key)));
        }
        ReportConversationCoreInfoExtRequestBody.Builder builder = new ReportConversationCoreInfoExtRequestBody.Builder();
        builder.conv_short_id(Long.valueOf(conversation.getConversationShortId()));
        builder.ext_version(arrayList);
        ReportConversationCoreInfoExtRequestBody reportConversationCoreInfoExtRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.report_conversation_core_info_ext_body(reportConversationCoreInfoExtRequestBodyBuild);
        return builder2.build();
    }
}
