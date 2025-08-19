package com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors;

import X.InterfaceC20357814eT;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.link.handler.conversation.RestoreDeletedConvListHandler;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdResult;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.CommandMessage;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class RestoreMessageCmdProcessor extends MultiInstanceBaseObject implements InterfaceC20357814eT {

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestoreMessageCmdProcessor(IMSdkContext sdkContext) {
        super(sdkContext);
        Intrinsics.checkNotNullParameter(sdkContext, "sdkContext");
    }

    @Override // X.InterfaceC20357814eT
    public final FutureResult LJJIJ(int i, CommandMessage commandMessage, MessageBody msgBody) {
        Intrinsics.checkNotNullParameter(msgBody, "msgBody");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RestoreMessageCmdProcessor_命令消息处理_start=");
        sb.append(ImsdkModuleTag.Recover_Msg.getTag());
        sb.append("_msg=");
        sb.append(msgBody);
        logi(StringBuilderCache.release(sb));
        FutureResult futureResult = new FutureResult();
        try {
            JSONObject jSONObject = new JSONObject(msgBody.content);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("message_ids");
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    long jOptLong = jSONArrayOptJSONArray.optLong(i2);
                    if (jOptLong > 0) {
                        arrayList.add(Long.valueOf(jOptLong));
                    }
                }
            }
            String strOptString = jSONObject.optString("conversation_id");
            if (TextUtils.isEmpty(strOptString)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("RestoreMessageCmdProcessor_命令消息处理_");
                sb2.append(ImsdkModuleTag.Recover_Msg.getTag());
                sb2.append("_cid=");
                sb2.append(strOptString);
                sb2.append("_会话id异常");
                logi(StringBuilderCache.release(sb2));
                futureResult.LIZ(new CmdResult(false, false, ""));
                return futureResult;
            }
            long jOptLong2 = jSONObject.optLong("conversation_short_id", -1L);
            int iOptInt = jSONObject.optInt("conversation_type", -1);
            if (jOptLong2 != -1 && iOptInt != -1) {
                long jOptLong3 = jSONObject.optLong("min_index", -1L);
                if (jOptLong3 != -1) {
                    getSPUtils().K4(jOptLong3, strOptString);
                }
                Conversation conversation = getConversationListModel().getConversation(strOptString);
                if (conversation != null) {
                    if (conversation.isRestoring) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("RestoreMessageCmdProcessor_命令消息处理_");
                        sb3.append(ImsdkModuleTag.Recover_Msg.getTag());
                        sb3.append("_cid=");
                        sb3.append(strOptString);
                        sb3.append("_已有恢复逻辑正在执行中");
                        logi(StringBuilderCache.release(sb3));
                        futureResult.LIZ(new CmdResult(false, false, ""));
                        return futureResult;
                    }
                    if (jOptLong3 != -1) {
                        conversation.setMinIndexWithOutCheck(jOptLong3, "handleUpdateMinIndexCmd");
                    }
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("RestoreMessageCmdProcessor_命令消息处理_");
                sb4.append(ImsdkModuleTag.Recover_Msg.getTag());
                sb4.append("_cid=");
                sb4.append(strOptString);
                sb4.append("_hasConvInLocal=");
                if (conversation != null) {
                    z = true;
                }
                sb4.append(z);
                logi(StringBuilderCache.release(sb4));
                RestoreDeletedConvListHandler restoreDeletedConvListHandler = new RestoreDeletedConvListHandler(this.imSdkContext, null);
                Intrinsics.checkNotNull(strOptString);
                restoreDeletedConvListHandler.J3(strOptString, jOptLong2, iOptInt, jOptLong3, true, arrayList, new ALambdaS925S0100000_41(futureResult, (FutureResult<CmdResult>) 17));
                return futureResult;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("RestoreMessageCmdProcessor_命令消息处理_");
            sb5.append(ImsdkModuleTag.Recover_Msg.getTag());
            sb5.append("_cid=");
            sb5.append(strOptString);
            sb5.append("_会话shortId和convType异常");
            logi(StringBuilderCache.release(sb5));
            futureResult.LIZ(new CmdResult(false, false, ""));
            return futureResult;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.not2.pro13.us.cm.processors.RestoreMessageCmdProcessor", "handleRestoreDeletedConv", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("RestoreMessageCmdProcessor_命令消息处理_start=");
            sb6.append(ImsdkModuleTag.Recover_Msg.getTag());
            sb6.append("_err=");
            sb6.append(e);
            loge(StringBuilderCache.release(sb6));
            CmdResult cmdResult = new CmdResult(false, false, "");
            cmdResult.LIZ(e.toString());
            futureResult.LIZ(cmdResult);
            return futureResult;
        }
    }
}
