package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group;

import X.C0K18;
import X.C1723280upv;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C568800MCl;
import X.InterfaceC1714660uc1;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.IMEnterChatServiceLogicOptExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.utils.ChatLocalMessageSender;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class GroupAutoCreateNoticeServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ReadOnlyProperty c;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;
    public final SessionInfo f;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final boolean needFirstFrameOpt() {
        return IMEnterChatServiceLogicOptExp.LIZ();
    }

    public final ListLogicApi LJIIZILJ() {
        return (ListLogicApi) this.e.getValue(this, g[2]);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onCreateOpt() {
        super.onCreateOpt();
        LJIIZILJ().registerMessageListener(new InterfaceC1714660uc1() { // from class: X.0uNT
            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onDelMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onLoading() {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onRecallMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onSendMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onUpdateMessage(List list) {
            }

            @Override // X.InterfaceC1714660uc1
            public final void onLoadOlderMessage(List<Message> list) {
                C0FTI.LIZ(list);
            }

            @Override // X.InterfaceC1714660uc1
            public final void queryMessage(List<Message> list, String str) {
                C0FTI.LIZ(list);
            }

            @Override // X.InterfaceC1714660uc1
            public final void newMessageArrive(List<Message> list, int i) {
                if (list != null) {
                    if ((list instanceof Collection) && list.isEmpty()) {
                        return;
                    }
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (!((Message) it.next()).isSelf()) {
                            C0FTI.LIZIZ(this.a.LJIIZILJ().getMessageList());
                            return;
                        }
                    }
                }
            }
        }, false);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupAutoCreateNoticeServiceLogic.class, "conversationInfo", "getConversationInfo()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GroupAutoCreateNoticeServiceLogic.class, "chatBusinessServiceLogic", "getChatBusinessServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatBusinessServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GroupAutoCreateNoticeServiceLogic.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void observerDataAfterBootFinish() {
        ReadOnlyProperty readOnlyProperty = this.c;
        KProperty<?>[] kPropertyArr = g;
        ((ConversationInfoServiceLogic) readOnlyProperty.getValue(this, kPropertyArr[0])).h.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K18(new ALambdaS918S0100000_34(this, 676)));
        ((ChatBusinessServiceLogic) this.d.getValue(this, kPropertyArr[1])).c.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K18(new ALambdaS918S0100000_34(this, 677)));
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        ReadOnlyProperty readOnlyProperty = this.c;
        KProperty<?>[] kPropertyArr = g;
        ((ConversationInfoServiceLogic) readOnlyProperty.getValue(this, kPropertyArr[0])).h.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K18(new ALambdaS918S0100000_34(this, 678)));
        ((ChatBusinessServiceLogic) this.d.getValue(this, kPropertyArr[1])).c.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K18(new ALambdaS918S0100000_34(this, 679)));
        LJIIZILJ().registerMessageListener(new InterfaceC1714660uc1() { // from class: X.0uNS
            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onDelMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onLoading() {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onRecallMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onSendMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onUpdateMessage(List list) {
            }

            @Override // X.InterfaceC1714660uc1
            public final void onLoadOlderMessage(List<Message> list) {
                C0FTI.LIZ(list);
            }

            @Override // X.InterfaceC1714660uc1
            public final void queryMessage(List<Message> list, String str) {
                C0FTI.LIZ(list);
            }

            @Override // X.InterfaceC1714660uc1
            public final void newMessageArrive(List<Message> list, int i) {
                if (list != null) {
                    if ((list instanceof Collection) && list.isEmpty()) {
                        return;
                    }
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (!((Message) it.next()).isSelf()) {
                            C0FTI.LIZIZ(this.a.LJIIZILJ().getMessageList());
                            return;
                        }
                    }
                }
            }
        }, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupAutoCreateNoticeServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJIIIZ(this, ConversationInfoServiceLogic.class, null);
        this.d = getInjectionAware().LJIIIZ(this, ChatBusinessServiceLogic.class, null);
        this.e = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.f = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }

    public static void LJIILLIIL(Conversation conversation) {
        String str;
        Map<String, String> ext;
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        if (coreInfo != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:s_create_source");
        } else {
            str = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(str, "7");
        ConversationCoreInfo coreInfo2 = conversation.getCoreInfo();
        if (coreInfo2 != null && coreInfo2.getOwner() == C568800MCl.LIZLLL() && zAreEqual && C1754050vdY.LJ().LIZIZ(conversation.getConversationId())) {
            C1754050vdY.LJ().LJJLIIIJJIZ(conversation.getConversationId());
            C1754270vdu.LIZLLL().LJIJJLI(conversation);
        }
    }

    public final void LJIJ(List<C1723280upv> list, Conversation conversation) {
        if (list.isEmpty()) {
            return;
        }
        for (C1723280upv c1723280upv : list) {
            if (c1723280upv != null) {
                ChatLocalMessageSender.LIZJ(c1723280upv, conversation);
            }
        }
    }
}
