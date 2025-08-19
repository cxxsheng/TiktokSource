package com.ss.android.ugc.aweme.im.utils.report;

import X.C1723450uqC;
import X.C1724620us5;
import X.C1724660us9;
import X.C1854550yFe;
import android.app.Activity;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.MsgReportEvent;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.ReportEventModel;
import com.ss.android.ugc.aweme.im.consult.chat.IMConsultSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* loaded from: classes6.dex */
public final class ReportMsgUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(C1724660us9 c1724660us9) {
        C1724620us5 c1724620us5;
        Map<String, String> map;
        String str;
        if ((c1724660us9 instanceof C1724620us5) && (c1724620us5 = (C1724620us5) c1724660us9) != null && (map = c1724620us5.LJJII) != null && (str = map.get("con_session_id")) != null) {
            return str;
        }
        return "";
    }

    public static void LIZJ(Message message) {
        SessionInfo sessionInfoLJJIJ;
        SessionInfo.MessageRelatedRecorder messageRelatedRecorder;
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getMsgStatus() == 2 && (sessionInfoLJJIJ = C1854550yFe.LJJIJ(message.getConversationId())) != null && (messageRelatedRecorder = sessionInfoLJJIJ.getMessageRelatedRecorder()) != null) {
            messageRelatedRecorder.setMessageSendCount(messageRelatedRecorder.getMessageSendCount() + 1);
            messageRelatedRecorder.setFirst(new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.utils.report.ReportMsgUtil$recordSendMessage$1$1
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Long.valueOf(((SessionInfo.MessageRelatedRecorder) obj).getFirstMessageSendTime());
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj, Object obj2) {
                    ((SessionInfo.MessageRelatedRecorder) obj).setFirstMessageSendTime(((Number) obj2).longValue());
                }
            }, message.getCreatedAt());
            messageRelatedRecorder.setLastMessageSendTime(message.getCreatedAt());
        }
    }

    public static void LIZIZ(List messages) {
        SessionInfo.MessageRelatedRecorder messageRelatedRecorder;
        Intrinsics.checkNotNullParameter(messages, "messages");
        ArrayList arrayList = new ArrayList();
        for (Object obj : messages) {
            Message message = (Message) obj;
            if (!message.isSelf() && !Intrinsics.areEqual(message.getExt().get("a:is_server"), "true")) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            SessionInfo sessionInfoLJJIJ = C1854550yFe.LJJIJ(((Message) it.next()).getConversationId());
            if (sessionInfoLJJIJ != null && (messageRelatedRecorder = sessionInfoLJJIJ.getMessageRelatedRecorder()) != null) {
                messageRelatedRecorder.setMessageReceiveCount(messageRelatedRecorder.getMessageReceiveCount() + 1);
            }
        }
    }

    public static void LIZLLL(MsgReportEvent event, SessionInfo sessionInfo, Activity activity) {
        SingleSessionInfo singleSessionInfo;
        IMUser fromUser;
        Intrinsics.checkNotNullParameter(event, "event");
        if (sessionInfo == null) {
            return;
        }
        if (sessionInfo.isGroupChat()) {
            ConversationExtKt.LLJL(C1723450uqC.LIZ().LJII(event.getConversationId()), activity, event.getMsgId(), GsonUtil.LJIIJJI(new ReportEventModel(event.getEnterType())), null);
            return;
        }
        if (sessionInfo.isThreadChat()) {
            ConversationExtKt.LLJLILLLLZIIL(C1723450uqC.LIZ().LJII(event.getConversationId()), activity, event.getMsgId(), GsonUtil.LJIIJJI(new ReportEventModel(event.getEnterType())));
            return;
        }
        List<Long> msgId = event.getMsgId();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(event.getConversationId());
        String enterFrom = event.getEnterFrom();
        ReportEventModel reportEventModel = new ReportEventModel(event.getEnterType());
        if (sessionInfo instanceof IMConsultSessionInfo) {
            ConversationExtKt.LLJJLIIIJLLLLLLLZ(conversationLJII, activity, msgId, GsonUtil.LJIIJJI(reportEventModel));
        } else {
            if (!(sessionInfo instanceof SingleSessionInfo) || (singleSessionInfo = (SingleSessionInfo) sessionInfo) == null || (fromUser = singleSessionInfo.getFromUser()) == null) {
                return;
            }
            ConversationExtKt.LLJJJJLIIL(conversationLJII, activity, fromUser, fromUser.getReportUniqueId(), Integer.valueOf(sessionInfo.getChatType()), msgId, enterFrom, GsonUtil.LJIIJJI(reportEventModel));
        }
    }
}
