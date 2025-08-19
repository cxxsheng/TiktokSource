package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.step.callback;

import X.AbstractC1714170ubE;
import X.C1713620uaL;
import X.C1713660uaP;
import X.C1714680uc3;
import X.C1714770ucC;
import X.C1719270ujS;
import X.C1729600v07;
import X.C1733230v5y;
import X.C1754740vef;
import X.C20553215Nv;
import X.C576640Mcl;
import X.C582130Mlc;
import X.C582190Mli;
import X.InterfaceC1714660uc1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.handler.ChatListHandlerContext;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.handler.StepTaskUtil;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.aweme.AwemePreloadHandler;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.AbsSingleServiceCombineLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABCombineLogicExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatPushLoadingExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CheckMsg;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.BaseChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.vivo.push.BuildConfig;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes29.dex */
public class PresenterCallbackStep extends AbstractC1714170ubE<C1713660uaP> {
    public final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 201));

    @Override // X.AbstractC1714550ubq
    public C1713620uaL<C1713660uaP> LJIIJ() {
        boolean z;
        CheckMsg checkMsg;
        int i;
        C582190Mli c582190Mli;
        Long lValueOf;
        ListLogicApi listLogicApiLIZIZ;
        C1714770ucC c1714770ucC;
        Long lValueOf2;
        int i2 = LJII().LIZIZ;
        if (i2 != 0) {
            switch (i2) {
                case 2:
                    List<Message> list = LJII().LIZ;
                    if ((!list.isEmpty()) && (c582190Mli = (C582190Mli) this.LJIIL.getValue()) != null) {
                        Message message = (Message) CollectionsKt___CollectionsKt.first((List) list);
                        if (message != null) {
                            lValueOf = Long.valueOf(message.getMsgId());
                        } else {
                            lValueOf = null;
                        }
                        c582190Mli.c = String.valueOf(lValueOf);
                    }
                    ReceiveMsgExtra receiveMsgExtra = LJII().LIZLLL;
                    if (receiveMsgExtra != null && receiveMsgExtra.LIZJ == 0) {
                        C1754740vef c1754740vef = C1754740vef.LIZ;
                        String conversationId = LJIILL().getConversationId();
                        c1754740vef.getClass();
                        C1754740vef.LIZ(conversationId);
                    }
                    Collection<InterfaceC1714660uc1> collectionLJIIL = LJI().LJIIL();
                    if (true ^ collectionLJIIL.isEmpty()) {
                        for (InterfaceC1714660uc1 interfaceC1714660uc1 : collectionLJIIL) {
                            Intrinsics.checkNotNullExpressionValue(interfaceC1714660uc1, "next(...)");
                            InterfaceC1714660uc1 interfaceC1714660uc12 = interfaceC1714660uc1;
                            List<Message> list2 = LJII().LIZ;
                            ReceiveMsgExtra receiveMsgExtra2 = LJII().LIZLLL;
                            if (receiveMsgExtra2 != null) {
                                i = receiveMsgExtra2.LIZJ;
                            } else {
                                i = -1;
                            }
                            interfaceC1714660uc12.newMessageArrive(list2, i);
                        }
                    }
                    ChatListHandlerContext chatListHandlerContextLJI = LJI();
                    chatListHandlerContextLJI.getClass();
                    android.os.Message message2 = StepTaskUtil.LIZ;
                    StepTaskUtil.LJ(chatListHandlerContextLJI.j, chatListHandlerContextLJI.k, chatListHandlerContextLJI.G);
                    break;
                case 3:
                    Message message3 = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) LJII().LIZ);
                    Collection<InterfaceC1714660uc1> collectionLJIIL2 = LJI().LJIIL();
                    if (true ^ collectionLJIIL2.isEmpty()) {
                        for (InterfaceC1714660uc1 interfaceC1714660uc13 : collectionLJIIL2) {
                            Intrinsics.checkNotNullExpressionValue(interfaceC1714660uc13, "next(...)");
                            interfaceC1714660uc13.onDelMessage(message3);
                        }
                    }
                    ChatListHandlerContext chatListHandlerContextLJI2 = LJI();
                    chatListHandlerContextLJI2.getClass();
                    android.os.Message message4 = StepTaskUtil.LIZ;
                    StepTaskUtil.LJ(chatListHandlerContextLJI2.j, chatListHandlerContextLJI2.k, chatListHandlerContextLJI2.G);
                    break;
                case 4:
                    List<Message> list3 = LJII().LIZ;
                    Collection<InterfaceC1714660uc1> collectionLJIIL3 = LJI().LJIIL();
                    if (!collectionLJIIL3.isEmpty()) {
                        for (InterfaceC1714660uc1 interfaceC1714660uc14 : collectionLJIIL3) {
                            Intrinsics.checkNotNullExpressionValue(interfaceC1714660uc14, "next(...)");
                            interfaceC1714660uc14.queryMessage(list3, LJII().LIZJ);
                        }
                    }
                    LJI().E.setValue(list3);
                    AwemePreloadHandler awemePreloadHandler = LJI().U;
                    if (awemePreloadHandler != null && (c1714770ucC = awemePreloadHandler.LIZ) != null) {
                        c1714770ucC.onQueryMessage(CollectionsKt___CollectionsKt.toMutableList((Collection) list3), 1, LJII().LIZJ);
                    }
                    C20553215Nv.LIZIZ.LJJIL("onQueryMessage", list3);
                    if (LJIILL().getPreloadMsgSerialId() > 0 && ImEnterChatPushLoadingExp.LIZ() && (listLogicApiLIZIZ = LJI().LIZIZ()) != null) {
                        listLogicApiLIZIZ.hideLoadingMsgUIFromOnQuery();
                        break;
                    }
                    break;
                case 5:
                    List<Message> list4 = LJII().LIZ;
                    Collection<InterfaceC1714660uc1> collectionLJIIL4 = LJI().LJIIL();
                    if (true ^ collectionLJIIL4.isEmpty()) {
                        for (InterfaceC1714660uc1 interfaceC1714660uc15 : collectionLJIIL4) {
                            Intrinsics.checkNotNullExpressionValue(interfaceC1714660uc15, "next(...)");
                            interfaceC1714660uc15.onLoadOlderMessage(list4);
                        }
                    }
                    C20553215Nv.LIZIZ.LJJIL("onLoadOlder", list4);
                    break;
                case 6:
                    Collection<InterfaceC1714660uc1> collectionLJIIL5 = LJI().LJIIL();
                    if (true ^ collectionLJIIL5.isEmpty()) {
                        for (InterfaceC1714660uc1 interfaceC1714660uc16 : collectionLJIIL5) {
                            Intrinsics.checkNotNullExpressionValue(interfaceC1714660uc16, "next(...)");
                            interfaceC1714660uc16.onUpdateMessage(LJII().LIZ);
                        }
                    }
                    GroupPFPHelper.a.LJIILIIL(LJII().LIZ);
                    break;
                case 7:
                    Message message5 = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) LJII().LIZ);
                    Collection<InterfaceC1714660uc1> collectionLJIIL6 = LJI().LJIIL();
                    if (true ^ collectionLJIIL6.isEmpty()) {
                        for (InterfaceC1714660uc1 interfaceC1714660uc17 : collectionLJIIL6) {
                            Intrinsics.checkNotNullExpressionValue(interfaceC1714660uc17, "next(...)");
                            interfaceC1714660uc17.onRecallMessage(message5);
                        }
                    }
                    C582130Mlc c582130Mlc = LJI().V;
                    if (c582130Mlc != null) {
                        if (message5 != null) {
                            lValueOf2 = Long.valueOf(message5.getMsgId());
                        } else {
                            lValueOf2 = null;
                        }
                        c582130Mlc.LIZJ(lValueOf2);
                    }
                    ChatListHandlerContext chatListHandlerContextLJI3 = LJI();
                    chatListHandlerContextLJI3.getClass();
                    android.os.Message message6 = StepTaskUtil.LIZ;
                    StepTaskUtil.LJ(chatListHandlerContextLJI3.j, chatListHandlerContextLJI3.k, chatListHandlerContextLJI3.G);
                    break;
            }
        } else {
            Message message7 = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) LJII().LIZ);
            if (message7 != null && Intrinsics.areEqual(LJII().LIZJ, "MessageHandle.onSendMessage")) {
                android.os.Message message8 = StepTaskUtil.LIZ;
                SessionInfo sessionInfo = LJIILL();
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                if (sessionInfo.getChatType() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && message7.getMsgStatus() == 2) {
                    EventBus.getDefault().post(new C1719270ujS(LJIILL().toString()));
                }
                if (PlatformAbility.LIZIZ.getAwemePush().LIZ() && message7.getMsgStatus() == 2) {
                    EventBus eventBus = EventBus.getDefault();
                    C1714680uc3 c1714680uc3 = new C1714680uc3();
                    c1714680uc3.LIZ = "event_send_success";
                    String enterFromForMob = LJIILL().getEnterFromForMob();
                    if (enterFromForMob == null) {
                        enterFromForMob = "";
                    }
                    c1714680uc3.LIZIZ = enterFromForMob;
                    eventBus.post(c1714680uc3);
                }
                int msgStatus = message7.getMsgStatus();
                if (msgStatus != 2) {
                    if (msgStatus == 3) {
                        LJI().T1++;
                        if (message7.getMsgStatus() == 3) {
                            try {
                                checkMsg = (CheckMsg) GsonUtil.LJ(CheckMsg.class, message7.getLocalExt().get("s:send_response_check_msg"));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.chatlist.ref.bu.ste.cal1.pre167", "chunexp17fa", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            if (checkMsg == null) {
                                LJI().V1++;
                            } else {
                                int statusCode = checkMsg.getStatusCode();
                                if (statusCode < 0 || statusCode == 1 || statusCode == 4) {
                                    LJI().V1++;
                                }
                            }
                        }
                        if (message7.getMsgType() == 5) {
                            LJIIZILJ(message7, false);
                        } else if (message7.getMsgType() == 2 || message7.getMsgType() == 27) {
                            LJI().C2++;
                        } else if (message7.getMsgType() == 7) {
                            LJI().H2++;
                        } else if (C1729600v07.LJJIJIIJI(message7)) {
                            LJI().T2++;
                        } else if (message7.getMsgType() == 30) {
                            LJI().o3++;
                        }
                    }
                } else {
                    LJI().P1++;
                    if (message7.getMsgType() == 5) {
                        LJIIZILJ(message7, true);
                    } else if (message7.getMsgType() == 2 || message7.getMsgType() == 27) {
                        LJI().y2++;
                    } else if (message7.getMsgType() == 7) {
                        LJI().G2++;
                    } else if (C1729600v07.LJJIJIIJI(message7)) {
                        LJI().P2++;
                    } else if (message7.getMsgType() == 30) {
                        LJI().V2++;
                    }
                }
                if (message7.getMsgStatus() == 3 && LJIILL().isSingleChat()) {
                    if (((Boolean) ABCombineLogicExp.LIZ.getValue()).booleanValue()) {
                        ChatListHandlerContext chatListHandlerContextLJI4 = LJI();
                        BaseChatBusinessServiceLogic baseChatBusinessServiceLogic = (BaseChatBusinessServiceLogic) chatListHandlerContextLJI4.z.getValue(chatListHandlerContextLJI4, ChatListHandlerContext.C3[11]);
                        if (baseChatBusinessServiceLogic != null) {
                            baseChatBusinessServiceLogic.LJIILLIIL(0);
                        }
                    } else {
                        ChatListHandlerContext chatListHandlerContextLJI5 = LJI();
                        AbsSingleServiceCombineLogic absSingleServiceCombineLogic = (AbsSingleServiceCombineLogic) chatListHandlerContextLJI5.y.getValue(chatListHandlerContextLJI5, ChatListHandlerContext.C3[10]);
                        if (absSingleServiceCombineLogic != null) {
                            absSingleServiceCombineLogic.checkConversation();
                        }
                    }
                }
                Collection<InterfaceC1714660uc1> collectionLJIIL7 = LJI().LJIIL();
                if (true ^ collectionLJIIL7.isEmpty()) {
                    Iterator<InterfaceC1714660uc1> it = collectionLJIIL7.iterator();
                    while (it.hasNext()) {
                        it.next().onSendMessage(message7);
                    }
                }
                LJI().G.postValue(message7);
                if (LJIILL().getHalfFastReplyInfo() != null) {
                    C1733230v5y.LIZLLL(message7, LJIILL());
                }
            }
        }
        return new C1713620uaL<>(null, false, 3);
    }

    public final void LJIIZILJ(Message message, boolean z) {
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if (baseContentLIZ == null) {
            return;
        }
        switch (baseContentLIZ.getType()) {
            case 501:
                if (z) {
                    LJI().p2++;
                    break;
                } else {
                    LJI().u2++;
                    break;
                }
            case 502:
                if (z) {
                    LJI().v2++;
                    break;
                } else {
                    LJI().x2++;
                    break;
                }
            case 503:
            default:
                if (z) {
                    LJI().b2++;
                    break;
                } else {
                    LJI().g2++;
                    break;
                }
            case BuildConfig.VERSION_CODE /* 504 */:
            case 505:
            case 506:
                break;
        }
    }
}
