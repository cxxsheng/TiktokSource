package com.bytedance.ies.im.core.client;

import X.AbstractC1745340vPV;
import X.C1724660us9;
import X.C1745310vPS;
import X.C1745360vPX;
import X.C1747000vSB;
import X.C20433414qf;
import X.C20433614qh;
import X.C20437814rN;
import android.os.SystemClock;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.api.exp.ImAddOrUpdateMsgOptExperiment;
import com.bytedance.ies.im.core.exp.SendMsgWsRetryIntervalExperiment;
import com.bytedance.ies.im.core.send.MessageSender;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IConversationListModel;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.im.core.proto.SendUserActionResponseBody;
import com.bytedance.im.core.proto.UserActionType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.iescore.client.ClientBridgeImpl;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.NetworkDependImpl;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.WsDependImpl;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class MessageOperatorImpl extends AbstractC1745340vPV {
    public static final MessageOperatorImpl LIZIZ = new MessageOperatorImpl();

    public final Message LJI(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return C20433614qh.LJIIZILJ().A(uuid);
    }

    public final Message LJII(String str, String str2) {
        return C20433614qh.LJIIZILJ().LLIILZL(str, str2);
    }

    public final void LJIIIZ(Message msg, IRequestListener<Message> iRequestListener) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C20433614qh.LJIIZILJ().LLJJIII(msg, iRequestListener);
    }

    public final void LJIIL(Message msg, boolean z) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C20433614qh.LJIIZILJ().updateLocalExt(msg, z, null);
    }

    public final void LIZ(Message msg, IRequestListener<Message> iRequestListener) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!PlatformAbility.LIZIZ.getAccount().LJI()) {
            LIZIZ(msg, iRequestListener, null);
        }
    }

    public final void LJFF(long j, Conversation conversation, IRequestListener<Message> iRequestListener) {
        C20433614qh.LJIIZILJ().getMsgByServerId(j, conversation, iRequestListener);
    }

    public final void LJIIIIZZ(String str, String str2, IRequestListener<Message> iRequestListener) {
        C20433614qh.LJIIZILJ().Y2(str, str2, iRequestListener);
    }

    public final void LIZIZ(Message msg, IRequestListener<Message> iRequestListener, UpdateMessageParam updateMessageParam) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (ImAddOrUpdateMsgOptExperiment.LIZ()) {
            C20433614qh.LJIIZILJ().N1(msg, iRequestListener, updateMessageParam);
        } else {
            C20433614qh.LJIIZILJ().addMessage(msg, iRequestListener);
        }
    }

    public final void LIZLLL(String str, List<Long> messageIds, IRequestListener<List<Message>> listener) {
        Intrinsics.checkNotNullParameter(messageIds, "messageIds");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C20433614qh.LJIIZILJ().X(str, messageIds, listener);
    }

    @Deprecated(message = "库分表后效率变得很低，使用下面带有 conversationId 参数的方法")
    public final void LJ(List<Long> messageIds, String tag, IRequestListener<List<Message>> listener) {
        Intrinsics.checkNotNullParameter(messageIds, "messageIds");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C20433614qh.LJIIZILJ().K1(messageIds, tag, listener);
    }

    public final void LJIILIIL(Message msg, IRequestListener<Message> iRequestListener, UpdateMessageParam updateMessageParam) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(updateMessageParam, "updateMessageParam");
        if (!updateMessageParam.LIZ && ImAddOrUpdateMsgOptExperiment.LIZ()) {
            C20433614qh.LJIIZILJ().LLLLII(msg, iRequestListener, updateMessageParam);
        } else {
            C20433614qh.LJIIZILJ().updateMessage(msg, iRequestListener);
        }
    }

    public final void LJIILJJIL(Message msg, IRequestListener iRequestListener, UpdateMessageParam updateMessageParam) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(updateMessageParam, "updateMessageParam");
        if (!updateMessageParam.LIZ && ImAddOrUpdateMsgOptExperiment.LIZ()) {
            C20433614qh.LJIIZILJ().p2(msg, true, iRequestListener, updateMessageParam);
        } else {
            C20433614qh.LJIIZILJ().A1(msg, iRequestListener);
        }
    }

    public final void LIZJ(Message msg, Runnable runnable, IRequestListener<Message> iRequestListener, UpdateMessageParam updateMessageParam) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (ImAddOrUpdateMsgOptExperiment.LIZ()) {
            C20433614qh.LJIIZILJ().d1(msg, runnable, iRequestListener, updateMessageParam);
        } else {
            C20433614qh.LJIIZILJ().I2(iRequestListener, msg, runnable);
        }
    }

    public final void LJIIJ(UserActionType actionType, String conversationId, Map<String, String> map, IRequestListener<SendUserActionResponseBody> iRequestListener) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C20433614qh.LJIIZILJ().sendCommonUserAction(actionType, conversationId, map, iRequestListener);
    }

    public static void LJIIJJI(Message msg, Map map, IRequestListener iRequestListener, int i, IMError iMError) {
        int i2;
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C20437814rN.LIZIZ();
        ClientBridgeImpl.LIZ.LJJIIJ(msg);
        C1745310vPS c1745310vPS = new C1745310vPS(new ALambdaS918S0100000_34(iRequestListener, (IRequestListener<Message>) 8), new ALambdaS507S0200000_34(msg, (Message) iRequestListener, (IRequestListener<Message>) 0));
        if (!msg.getExt().containsKey("old_client_message_id")) {
            Map<String, String> ext = msg.getExt();
            Intrinsics.checkNotNullExpressionValue(ext, "getExt(...)");
            synchronized (C1745360vPX.class) {
                jCurrentTimeMillis = System.currentTimeMillis();
                long j = C1745360vPX.LIZ;
                if (jCurrentTimeMillis <= j) {
                    jCurrentTimeMillis = 1 + j;
                }
                C1745360vPX.LIZ = jCurrentTimeMillis;
            }
            ext.put("old_client_message_id", String.valueOf(jCurrentTimeMillis));
        }
        try {
            C1747000vSB.b.getClass();
            Long l = C1747000vSB.f;
            if (l != null) {
                i2 = 2;
                Map<String, String> ext2 = msg.getExt();
                Intrinsics.checkNotNullExpressionValue(ext2, "getExt(...)");
                ext2.put("im_client_send_msg_time", String.valueOf(System.currentTimeMillis() + l.longValue()));
            } else {
                i2 = 0;
            }
            Map<String, String> ext3 = msg.getExt();
            Intrinsics.checkNotNullExpressionValue(ext3, "getExt(...)");
            ext3.put("a:ntp_ready", String.valueOf(i2));
            Map<String, String> ext4 = msg.getExt();
            Intrinsics.checkNotNullExpressionValue(ext4, "getExt(...)");
            ext4.put("a:send_msg_ws_retry_config", SendMsgWsRetryIntervalExperiment.getConfig().toString());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.i.co.cli.mes35", "senme", "java/lang/Exception", ProfileManager.VERSION);
        }
        Lazy lazy = MessageSender.LIZ;
        C1724660us9 c1724660us9 = (C1724660us9) ((LruCache) MessageSender.LIZJ.getValue()).get(msg.getUuid());
        if (c1724660us9 == null) {
            c1724660us9 = new C1724660us9();
            MessageSender.LIZ(msg, c1724660us9);
        }
        C20437814rN.LJII();
        boolean zLIZLLL = WsDependImpl.a.LIZLLL();
        c1724660us9.LJII = zLIZLLL;
        if (!zLIZLLL) {
            C20437814rN.LJ();
            NetworkDependImpl networkDependImpl = NetworkDependImpl.LIZ;
        }
        c1724660us9.LJ = SystemClock.uptimeMillis();
        if (i != 0) {
            C20433614qh.LJIIZILJ().updateMessage(msg, null);
            Conversation conversationLJII = C20433414qf.LIZIZ.LJII(msg.getConversationId());
            if (conversationLJII != null) {
                IConversationListModel iConversationListModelLJ = C20433614qh.LJ();
                UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                builder.withConversation(conversationLJII);
                builder.LIZ.LIZJ = true;
                builder.withOldReason(2);
                builder.withNewReason(IMEnum.ConversationChangeReason.MSG_UPDATE);
                builder.from("sendMessage");
                iConversationListModelLJ.k1(builder.build());
            }
            C20433614qh.LJIJ().onSendMessage(i, msg, null);
            c1745310vPS.onFailure(iMError);
            return;
        }
        C20433614qh.LJIIZILJ().sendMessage(msg, map, c1745310vPS);
    }
}
