package com.bytedance.im.core.internal.task_manage.task_checker;

import android.text.TextUtils;
import com.bytedance.im.core.internal.link.handler.sendmsg.SendMsgHandler;
import com.bytedance.im.core.model.Message;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes37.dex */
public class SendMsgKvTaskExistChecker extends KvTaskExistChecker<String, WeakReference<SendMsgHandler>> {
    public final boolean LIZ(Message message) {
        SendMsgHandler sendMsgHandler;
        if (message == null || TextUtils.isEmpty(message.getUuid())) {
            return false;
        }
        Reference reference = (Reference) ((ConcurrentHashMap) this.LIZ).get(message.getUuid());
        if (reference == null || (sendMsgHandler = (SendMsgHandler) reference.get()) == null) {
            return false;
        }
        String uuid = message.getUuid();
        if (!TextUtils.isEmpty(uuid)) {
            ((ConcurrentHashMap) this.LIZ).remove(uuid);
        }
        sendMsgHandler.d.LJIIZILJ = true;
        if (!sendMsgHandler.getIMClient().getOptions().sendMsgFallbackPush) {
            sendMsgHandler.loge("handleSendMsgByPush but options disabled");
            return false;
        }
        if (sendMsgHandler.g) {
            sendMsgHandler.logi("response handled");
            return false;
        }
        sendMsgHandler.f = message;
        sendMsgHandler.logi("push ahead response, waiting");
        return true;
    }
}
