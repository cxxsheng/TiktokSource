package com.bytedance.im.core.internal.link.handler.notify.utils;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.im.core.internal.link.handler.notify.utils.BaseSaveMessageUtils;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes37.dex */
public class BaseSaveMessageUtils extends MultiInstanceBaseObject {
    public BaseSaveMessageUtils(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    public static String j3(Map map) {
        if (map != null && map.containsKey("s:client_message_id") && !TextUtils.isEmpty((CharSequence) map.get("s:client_message_id"))) {
            return (String) map.get("s:client_message_id");
        }
        return "";
    }

    public final boolean h3(final Message message, final MessageBody messageBody) {
        if (message != null) {
            boolean z = !TextUtils.equals(message.getConversationId(), messageBody.conversation_id);
            if (z) {
                execute("checkNeedDropDuplicateUuidMsg", new ITaskRunnable() { // from class: X.14l1
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        BaseSaveMessageUtils baseSaveMessageUtils = this.a;
                        Message message2 = message;
                        MessageBody messageBody2 = messageBody;
                        baseSaveMessageUtils.getClass();
                        String uuid = message2.getUuid();
                        ArrayList arrayList = new ArrayList(2);
                        arrayList.add(Long.valueOf(message2.getMsgId()));
                        arrayList.add(messageBody2.server_message_id);
                        ArrayList arrayList2 = new ArrayList(2);
                        arrayList2.add(message2.getConversationId());
                        arrayList2.add(messageBody2.conversation_id);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("monitorDuplicateMsgUuid msgUuid: ");
                        sb.append(uuid);
                        sb.append(", msgIdList: ");
                        sb.append(arrayList);
                        sb.append(", convIdList: ");
                        sb.append(arrayList2);
                        baseSaveMessageUtils.logi(StringBuilderCache.release(sb));
                        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(baseSaveMessageUtils.imSdkContext);
                        teaEventMonitorBuilder.LIZ = "im_sdk_dup_msg_uuid";
                        teaEventMonitorBuilder.LIZ(uuid, "msg_uuid");
                        teaEventMonitorBuilder.LIZ(arrayList.toString(), "msg_id_list");
                        teaEventMonitorBuilder.LIZ(arrayList2.toString(), "conv_id_list");
                        teaEventMonitorBuilder.LJFF();
                        return null;
                    }
                });
            }
            return z;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g3(Message message, Pair<String, String> pair, int i) {
        if (pair != null) {
            message.getLocalExt().put(pair.first, pair.second);
        }
        if (!this.imSdkContext.isPigeon() && getDebugConfigUtils().isDebug()) {
            message.addLocalExt("message_source_test", String.valueOf(i));
        }
    }

    public final boolean k3(Message message, Map<String, String> map, int i) {
        if (map != null && !TextUtils.isEmpty(map.get("s:send_msg_resp"))) {
            if (this.imSdkContext.isPigeon() || message.isSelf()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("check msg, isSelf: ");
                sb.append(message.isSelf());
                sb.append(", msgSource: ");
                sb.append(i);
                logi(StringBuilderCache.release(sb));
                return getCommandMessageHandler().G3(message, map.get("s:send_msg_resp"));
            }
            return false;
        }
        return false;
    }

    public final Message i3(MessageBody messageBody, boolean z, int i) {
        boolean z2;
        String str = messageBody.conversation_id;
        Map<String, String> map = messageBody.ext;
        if (map != null && map.containsKey("s:server_message_id") && !TextUtils.isEmpty(map.get("s:server_message_id"))) {
            if (z) {
                logi("check msg, ignore update msg");
            } else {
                Message messageLJJZZI = getIMMsgDaoDelegate().LJJZZI(Long.parseLong(map.get("s:server_message_id")), str);
                if (messageLJJZZI != null && messageBody.version.longValue() > messageLJJZZI.getVersion()) {
                    return messageLJJZZI;
                }
            }
        }
        String str2 = messageBody.conversation_id;
        String strJ3 = j3(messageBody.ext);
        long jLongValue = messageBody.server_message_id.longValue();
        if (TextUtils.isEmpty(strJ3)) {
            return getIMMsgDaoDelegate().LJJZZI(jLongValue, str2);
        }
        Message messageT2 = getSendMsgCache().T2(strJ3);
        if (i == 0 && messageBody.sender.longValue() != getUid()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (messageT2 != null || !z2) {
            return messageT2;
        }
        return getIMMsgDaoDelegate().LLLII(str2, strJ3);
    }
}
