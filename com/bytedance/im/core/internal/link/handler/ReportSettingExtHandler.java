package com.bytedance.im.core.internal.link.handler;

import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.im.core.proto.ExtVersion;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.ReportConversationSettingInfoExtRequestBody;
import com.bytedance.im.core.proto.RequestBody;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ReportSettingExtHandler extends ReportExtBaseHandler {
    @Override // com.bytedance.im.core.internal.link.handler.ReportExtBaseHandler
    public final String G3() {
        return "setting";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportSettingExtHandler(IMSdkContext context) {
        super(IMCMD.REPORT_CONVERSATION_SETTING_INFO_EXT.getValue(), context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.im.core.internal.link.handler.ReportExtBaseHandler
    public final List<String> H3(RequestItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        List<String> list = item.e.body.report_conversation_setting_info_ext_body.not_match_ext_key;
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem != null && requestItem.p3() && requestItem.e.body.report_conversation_setting_info_ext_body != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.im.core.internal.link.handler.ReportExtBaseHandler
    public final RequestBody F3(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        final String conversationId = conversation.getConversationId();
        ConversationSettingInfo conversationSettingInfo = (ConversationSettingInfo) ((Map) executeReadBlock("ReportSettingExtHandler.getSettingInfoMap", DbType.CONV, DbExePriority.LOW, MapsKt__MapsKt.emptyMap(), new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.ReportSettingExtHandler$buildRequestBody$settingInfoMap$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                return this.a.getIMConversationSettingDaoDelegate().getSettingInfoMap(CollectionsKt__CollectionsKt.arrayListOf(conversationId));
            }
        })).get(conversationId);
        if (conversationSettingInfo == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Map<String, String> ext = conversationSettingInfo.getExt();
        Intrinsics.checkNotNullExpressionValue(ext, "getExt(...)");
        Iterator<Map.Entry<String, String>> it = ext.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            arrayList.add(new ExtVersion(key, conversationSettingInfo.getExtVersionByKey(key)));
        }
        ReportConversationSettingInfoExtRequestBody.Builder builder = new ReportConversationSettingInfoExtRequestBody.Builder();
        builder.conv_short_id(Long.valueOf(conversation.getConversationShortId()));
        builder.ext_version(arrayList);
        ReportConversationSettingInfoExtRequestBody reportConversationSettingInfoExtRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.report_conversation_setting_info_ext_body(reportConversationSettingInfoExtRequestBodyBuild);
        return builder2.build();
    }
}
