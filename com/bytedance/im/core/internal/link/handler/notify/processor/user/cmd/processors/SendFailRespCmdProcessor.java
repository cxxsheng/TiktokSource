package com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors;

import O.O;
import X.InterfaceC20357814eT;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.internal.utils.IMDebugUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.SendMessageCheck;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class SendFailRespCmdProcessor extends MultiInstanceBaseObject implements InterfaceC20357814eT {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendFailRespCmdProcessor(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final boolean g3(Message message, String str) {
        JSONObject jSONObjectOptJSONObject;
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            logi("check msg, message or checkJson is null");
            return false;
        }
        logi("check msg, updateCheckMessage");
        IMDebugUtils iMDebugUtils = getIMDebugUtils();
        Intrinsics.checkNotNullParameter(message, "message");
        if (!iMDebugUtils.imSdkContext.isPigeon() && !message.isSelf()) {
            iMDebugUtils.g3("current user is not the sender of this message");
        }
        try {
            SendMessageCheck sendMessageCheck = (SendMessageCheck) GsonUtil.getGson().fromJson(str, SendMessageCheck.class);
            if (sendMessageCheck == null) {
                logi("check msg, sendMessageCheck is null");
                return false;
            }
            if (sendMessageCheck.checkCode != 0 && !TextUtils.equals(message.getLocalExtValue("s:send_response_check_code"), String.valueOf(sendMessageCheck.checkCode))) {
                message.addLocalExt("s:send_response_check_code", String.valueOf(sendMessageCheck.checkCode));
                z = true;
            } else {
                z = false;
            }
            try {
                if (!TextUtils.isEmpty(sendMessageCheck.checkMsg) && !TextUtils.equals(message.getLocalExtValue("s:send_response_check_msg"), sendMessageCheck.checkMsg)) {
                    logi("check msg, is not enable fix checkMsg");
                    IMSdkContext context = this.imSdkContext;
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (ABSettingsManager.LIZ(context, "im_sdk_fix_check_msg_override_settings", true, true)) {
                        try {
                            JSONObject jSONObjectOptJSONObject2 = new JSONObject(sendMessageCheck.checkMsg).optJSONObject("status_msg");
                            if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("msg_content")) != null) {
                                String strOptString = jSONObjectOptJSONObject.optString("tips");
                                if (!TextUtils.isEmpty(message.getLocalExtValue("s:send_response_check_msg")) && jSONObjectOptJSONObject.has("tips")) {
                                    if (TextUtils.isEmpty(strOptString)) {
                                        return true;
                                    }
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.not2.pro13.us.cm.processors.SendFailRespCmdProcessor", "updateCheckMessage", "java/lang/Exception", ProfileManager.VERSION);
                            loge(O.C("Exception when updateCheckMsg ", Log.getStackTraceString(e)));
                        }
                    }
                    message.addLocalExt("s:send_response_check_msg", sendMessageCheck.checkMsg);
                    return true;
                }
                return z;
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.not2.pro13.us.cm.processors.SendFailRespCmdProcessor", "updateCheckMessage", "java/lang/Exception", ProfileManager.VERSION);
                loge("check msg, updateCheck", e);
                return z;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00cb, code lost:
    
        if (r2 != false) goto L25;
     */
    @Override // X.InterfaceC20357814eT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult LJJIJ(int r7, com.bytedance.im.core.model.CommandMessage r8, com.bytedance.im.core.proto.MessageBody r9) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.SendFailRespCmdProcessor.LJJIJ(int, com.bytedance.im.core.model.CommandMessage, com.bytedance.im.core.proto.MessageBody):com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult");
    }
}
