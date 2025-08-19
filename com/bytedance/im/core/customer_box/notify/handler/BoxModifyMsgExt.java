package com.bytedance.im.core.customer_box.notify.handler;

import com.bytedance.im.core.customer_box.db.dao.CSBMsgDao;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.bytedance.im.core.model.csbbox.CSBConversationModel;
import com.bytedance.im.core.model.csbbox.CSBMessageModel;
import com.bytedance.im.core.proto.NewCSBMessageNotify;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class BoxModifyMsgExt extends BaseNotifyHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BoxModifyMsgExt(IMSdkContext context) {
        super(context, "modify_msg_ext");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.im.core.customer_box.notify.handler.BaseNotifyHandler
    public final HandleResult j3(final BusinessBoxType boxType, CSBConversationModel cSBConversationModel, final NewCSBMessageNotify notify) {
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        Intrinsics.checkNotNullParameter(notify, "notify");
        Map<String, String> map = notify.modify_msg_ext_event.ext;
        if (map == null) {
            return new HandleResult(ResultCase.DISCARD, null);
        }
        String str = map.get("s:modify_content");
        if (str == null) {
            return new HandleResult(ResultCase.DISCARD, null);
        }
        CSBMessageModel cSBMessageModel = (CSBMessageModel) getDbTaskManager().LJ("getLastCSBMsg", DbType.Customer_Box, DbExePriority.HIGH, null, new ITaskRunnable() { // from class: com.bytedance.im.core.customer_box.notify.handler.BoxModifyMsgExt$handleNotify$msg$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                CSBMsgDao cSBMsgDaoI3 = this.a.i3();
                BusinessBoxType businessBoxType = boxType;
                String conversation_id = notify.conversation_id;
                Intrinsics.checkNotNullExpressionValue(conversation_id, "conversation_id");
                return cSBMsgDaoI3.l3(businessBoxType, conversation_id);
            }
        });
        if (cSBMessageModel != null) {
            long j = cSBMessageModel.LIZIZ;
            Long l = notify.modify_msg_ext_event.server_message_id;
            if (l != null && j == l.longValue()) {
                CSBMessageModel cSBMessageModel2 = new CSBMessageModel(cSBMessageModel);
                cSBMessageModel2.LJ = str;
                if (i3().m3(boxType, CollectionsKt__CollectionsJVMKt.listOf(cSBMessageModel2))) {
                    if (cSBConversationModel == null) {
                        return new HandleResult(ResultCase.MISS, null);
                    }
                    ResultCase resultCase = ResultCase.UPDATE;
                    CSBConversationModel cSBConversationModel2 = new CSBConversationModel(cSBConversationModel);
                    cSBConversationModel2.LJIIJJI = cSBMessageModel2;
                    return new HandleResult(resultCase, cSBConversationModel2);
                }
                return new HandleResult(ResultCase.DISCARD, null);
            }
        }
        return new HandleResult(ResultCase.DISCARD, null);
    }
}
