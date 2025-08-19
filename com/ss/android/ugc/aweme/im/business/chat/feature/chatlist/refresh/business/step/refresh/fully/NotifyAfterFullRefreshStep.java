package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.step.refresh.fully;

import X.AbstractC1714170ubE;
import X.C1709040uSx;
import X.C1713620uaL;
import X.C1713660uaP;
import X.C1714610ubw;
import X.InterfaceC1714450ubg;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ImAILoadingRefreshSettings;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.handler.ChatListHandlerContext;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MessageEditManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MsgEditServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatPushLoadingExp;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS145S0110000_34;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes29.dex */
public final class NotifyAfterFullRefreshStep extends AbstractC1714170ubE<C1713660uaP> {
    @Override // X.AbstractC1714550ubq
    public final C1713620uaL<C1713660uaP> LJIIJ() {
        Message message;
        ReceiveMsgExtra receiveMsgExtra;
        Message messageLJ;
        Message message2;
        boolean zLJIIIIZZ;
        MessageEditManager messageEditManagerLJIILLIIL;
        MessageEditManager messageEditManagerLJIILLIIL2;
        ReceiveMsgExtra receiveMsgExtra2;
        ListLogicApi listLogicApiLIZIZ;
        ChatListHandlerContext chatListHandlerContextLJI = LJI();
        List<Message> listLJIILLIIL = LJIIL().LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY);
        List<Message> listLJIILLIIL2 = LJIIL().LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY);
        KProperty<Object>[] kPropertyArr = ChatListHandlerContext.C3;
        chatListHandlerContextLJI.LJII(listLJIILLIIL, listLJIILLIIL2, -1);
        LJI().D.postValue(new Object());
        Iterator<InterfaceC1714450ubg> it = LJI().f10450J.iterator();
        while (it.hasNext()) {
            it.next().p1(LJIIL().LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY));
        }
        EventBus.getDefault().post(new C1714610ubw(LJIILL()));
        if (LJII().LIZIZ == 4 && LJIILL().getTargetMsgOrderIndex() > 0) {
            ListLogicApi listLogicApiLIZIZ2 = LJI().LIZIZ();
            if (listLogicApiLIZIZ2 != null) {
                listLogicApiLIZIZ2.jumpToSpecifiedMsg(LJIILL().getTargetMsgOrderIndex(), 0, true, null);
            }
            LJIILL().setTargetMsgOrderIndex(0L);
        } else if (!LJI().y1 && (LJI().LJ() || (LJI().p1 && LJI().P0 && !LJI().v1 && !LJI().x1 && LJII().LIZIZ != 8))) {
            if (ImEnterChatPushLoadingExp.LIZ() && LJIILL().getPreloadMsgSerialId() > 0 && LJII().LIZIZ == 2 && (receiveMsgExtra2 = LJII().LIZLLL) != null && receiveMsgExtra2.LIZJ == 12 && (listLogicApiLIZIZ = LJI().LIZIZ()) != null) {
                listLogicApiLIZIZ.hideLoadingMsgUI();
            }
            boolean z = LJI().y1;
            MsgEditServiceLogic msgEditServiceLogicLIZLLL = LJI().LIZLLL();
            if (msgEditServiceLogicLIZLLL != null && (messageEditManagerLJIILLIIL2 = msgEditServiceLogicLIZLLL.LJIILLIIL()) != null) {
                messageLJ = messageEditManagerLJIILLIIL2.LJ();
            } else {
                messageLJ = null;
            }
            if (messageLJ == null && LJII().LIZIZ != 6) {
                ChatListHandlerContext chatListHandlerContextLJI2 = LJI();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateData ");
                sb.append(LJII().LIZIZ);
                zLJIIIIZZ = chatListHandlerContextLJI2.LJIIIIZZ(StringBuilderCache.release(sb), true, null, -1);
            } else {
                MsgEditServiceLogic msgEditServiceLogicLIZLLL2 = LJI().LIZLLL();
                if ((msgEditServiceLogicLIZLLL2 == null || (messageEditManagerLJIILLIIL = msgEditServiceLogicLIZLLL2.LJIILLIIL()) == null || messageEditManagerLJIILLIIL.LJ() == null) && ImAILoadingRefreshSettings.LIZ() && (message2 = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) LJII().LIZ)) != null && C1709040uSx.LIZJ(message2) && LJI().p1) {
                    ChatListHandlerContext chatListHandlerContextLJI3 = LJI();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("updateData ");
                    sb2.append(LJII().LIZIZ);
                    zLJIIIIZZ = chatListHandlerContextLJI3.LJIIIIZZ(StringBuilderCache.release(sb2), true, null, -1);
                }
            }
            if (zLJIIIIZZ) {
                NoticeSessionUtilsKt.LJ(100L, new ALambdaS145S0110000_34(this, z, 2));
            }
        } else if (ImEnterChatPushLoadingExp.LIZ() && LJIILL().getPreloadMsgSerialId() > 0 && LJII().LIZIZ == 2 && (receiveMsgExtra = LJII().LIZLLL) != null && receiveMsgExtra.LIZJ == 12) {
            ListLogicApi listLogicApiLIZIZ3 = LJI().LIZIZ();
            if (listLogicApiLIZIZ3 != null) {
                listLogicApiLIZIZ3.hideLoadingMsgUI();
            }
        } else if (LJII().LIZIZ == 0 && ImAILoadingRefreshSettings.LIZ() && (ConversationExtKt.LLJJJ(LJIILL()) || ((message = (Message) CollectionsKt___CollectionsKt.getOrNull(LJII().LJ, 0)) != null && C1709040uSx.LJ(message)))) {
            ChatListHandlerContext chatListHandlerContextLJI4 = LJI();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ai_format_send ");
            sb3.append(LJII().LIZIZ);
            chatListHandlerContextLJI4.LJIIIIZZ(StringBuilderCache.release(sb3), true, null, -1);
        }
        Iterator<InterfaceC1714450ubg> it2 = LJI().f10450J.iterator();
        while (it2.hasNext()) {
            it2.next().QZ0();
        }
        return new C1713620uaL<>(null, false, 3);
    }
}
