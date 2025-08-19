package com.bytedance.im.core.internal.link.handler;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.queue.CheckMsgInfo;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.UpdateConversationAuditSwitchResponseBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes37.dex */
public class UpdateConversationAuditSwitchHandler extends IMBaseHandler<Boolean> {
    public UpdateConversationAuditSwitchHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.UPDATE_CONVERSATION_AUDIT_SWITCH.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        boolean z;
        if (requestItem.e != null && requestItem.e.body != null && requestItem.e.body.update_conversation_audit_switch_body != null) {
            z = true;
        } else {
            z = false;
        }
        try {
            if (!TextUtils.isEmpty(requestItem.getCheckMsg())) {
                if (((CheckMsgInfo) GsonUtil.getGson().fromJson(requestItem.getCheckMsg(), CheckMsgInfo.class)).LIZ().intValue() != 0) {
                    return false;
                }
            }
            if (z) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.in.lin.ha.upd16", "issu", "java/lang/Throwable", ProfileManager.VERSION);
            loge(th.getMessage());
            return z;
        }
    }

    public UpdateConversationAuditSwitchHandler(IMSdkContext iMSdkContext, IRequestListener<Boolean> iRequestListener) {
        super(IMCMD.UPDATE_CONVERSATION_AUDIT_SWITCH.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        if (requestItem.p3() && z3(requestItem)) {
            UpdateConversationAuditSwitchResponseBody updateConversationAuditSwitchResponseBody = requestItem.e.body.update_conversation_audit_switch_body;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UpdateConversationAuditSwitchHandler Success, switch_status = ");
            sb.append(updateConversationAuditSwitchResponseBody.switch_status);
            logd(StringBuilderCache.release(sb));
            n3(updateConversationAuditSwitchResponseBody.switch_status);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("UpdateConversationAuditSwitchHandler Failed, code = ");
        sb2.append(requestItem.h);
        sb2.append(" &status = ");
        sb2.append(requestItem.getStatus());
        sb2.append(" &checkCode = ");
        sb2.append(requestItem.getCheckCode());
        sb2.append(" &checkMsg = ");
        sb2.append(requestItem.getCheckMsg());
        sb2.append(" &logId = ");
        sb2.append(requestItem.LJLLI());
        loge(StringBuilderCache.release(sb2));
        IMMonitor.LJI(requestItem, false).LIZ();
        k3(requestItem);
    }
}
