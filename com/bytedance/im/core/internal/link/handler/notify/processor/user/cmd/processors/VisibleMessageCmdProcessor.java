package com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors;

import X.InterfaceC20357814eT;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.conversation.GetConversationInfoHandler;
import com.bytedance.im.core.internal.link.handler.msg.GetMessageByIdHandler;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdResult;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.CommandMessage;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class VisibleMessageCmdProcessor extends MultiInstanceBaseObject implements InterfaceC20357814eT {

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisibleMessageCmdProcessor(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC20357814eT
    public final FutureResult LJJIJ(int i, CommandMessage commandMessage, MessageBody msgBody) {
        Intrinsics.checkNotNullParameter(msgBody, "msgBody");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisibleMessageCmdProcessorhandleMsgVisible msg = ");
        sb.append(msgBody);
        logi(StringBuilderCache.release(sb));
        try {
            JSONObject jSONObject = new JSONObject(msgBody.content);
            final long jOptLong = jSONObject.optLong("message_id");
            String string = JSONObjectProtectorUtils.getString(jSONObject, "conversation_id");
            jSONObject.optLong("conversation_index_v1");
            jSONObject.optLong("conversation_index_v2");
            jSONObject.optLong("conversation_type");
            jSONObject.optInt("inbox_type");
            if (jOptLong > 0) {
                Intrinsics.checkNotNull(string);
                if (string.length() != 0) {
                    Conversation conversation = getConversationListModel().getConversation(string);
                    if (conversation == null) {
                        logi("VisibleMessageCmdProcessorhandleMsgVisible,no local conversation");
                        new GetConversationInfoHandler(this.imSdkContext, new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.VisibleMessageCmdProcessor$handleMsgVisible$1
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError error) {
                                Intrinsics.checkNotNullParameter(error, "error");
                                VisibleMessageCmdProcessor visibleMessageCmdProcessor = this.a;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("VisibleMessageCmdProcessorhandleMsgVisible GetConversationInfoHandler 失败 = ");
                                sb2.append(error);
                                visibleMessageCmdProcessor.logi(StringBuilderCache.release(sb2));
                            }

                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onSuccess(Conversation conversation2) {
                                Conversation conversation3 = conversation2;
                                VisibleMessageCmdProcessor visibleMessageCmdProcessor = this.a;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("VisibleMessageCmdProcessorhandleMsgVisible GetConversationInfoHandler 成功 = ");
                                sb2.append(conversation3);
                                visibleMessageCmdProcessor.logi(StringBuilderCache.release(sb2));
                                if (conversation3 != null) {
                                    VisibleMessageCmdProcessor visibleMessageCmdProcessor2 = this.a;
                                    long j = jOptLong;
                                    visibleMessageCmdProcessor2.getClass();
                                    new GetMessageByIdHandler(visibleMessageCmdProcessor2.imSdkContext, new VisibleMessageCmdProcessor$getMsgAndNotify$1(visibleMessageCmdProcessor2), true).F3(j, conversation3);
                                    return;
                                }
                                this.a.logi("VisibleMessageCmdProcessorhandleMsgVisible GetConversationInfoHandler 获取会话失败");
                            }
                        }).G3(string, true);
                    } else {
                        logi("VisibleMessageCmdProcessorhandleMsgVisible GetMessageByIdHandler");
                        new GetMessageByIdHandler(this.imSdkContext, new VisibleMessageCmdProcessor$getMsgAndNotify$1(this), true).F3(jOptLong, conversation);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.not2.pro13.us.cm.processors.VisibleMessageCmdProcessor", "handleMsgVisible", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("VisibleMessageCmdProcessorhandleMsgVisible,Exception ");
            sb2.append(e);
            logi(StringBuilderCache.release(sb2));
        }
        FutureResult futureResult = new FutureResult();
        futureResult.LIZ(new CmdResult(true, false, ""));
        return futureResult;
    }
}
