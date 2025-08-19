package com.ss.android.ugc.aweme.im.sdk.chat.rips.service.thread;

import X.C1710510uVK;
import X.C1711260uWX;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C20433414qf;
import X.C514900K1d;
import X.C530000Kjj;
import X.InterfaceC1710110uUg;
import X.InterfaceC1728110uxi;
import X.InterfaceC534120KqN;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.RootConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.group.api.exp.ImThreadConfigsSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class ThreadSupportInputServiceLogic extends RipsServiceLogic implements InterfaceC1710110uUg {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ThreadSessionInfo c;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;
    public final MutableLiveData<C1711260uWX> f;
    public final C530000Kjj g;

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ int getSortSeq() {
        return 0;
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onAddMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onCreateConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onDissolveConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onLeaveConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onLoadMember2(String str, List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onPreloadMember(Map map) {
        IConversationObserver.CC.$default$onPreloadMember(this, map);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onRemoveMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
        IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        return IConversationObserver.CC.$default$onUpdateConversation(this, conversation, updateConversationInfo);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i) {
        IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
    }

    public final ThreadRootMsgServiceLogic LJIIZILJ() {
        return (ThreadRootMsgServiceLogic) this.e.getValue(this, h[1]);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        ThreadRootMsgServiceLogic threadRootMsgServiceLogicLJIIZILJ = LJIIZILJ();
        if (threadRootMsgServiceLogicLJIIZILJ != null) {
            threadRootMsgServiceLogicLJIIZILJ.LJIJ(this.g);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ThreadSupportInputServiceLogic.class, "rootConversationInfoServiceLogic", "getRootConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/RootConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ThreadSupportInputServiceLogic.class, "threadRootMsgServiceLogic", "getThreadRootMsgServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/thread/ThreadRootMsgServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        MutableLiveData<Message> mutableLiveData;
        MutableLiveData<C1710510uVK> mutableLiveData2;
        super.onCreate();
        if (this.c == null) {
            return;
        }
        RootConversationInfoServiceLogic rootConversationInfoServiceLogic = (RootConversationInfoServiceLogic) this.d.getValue(this, h[0]);
        if (rootConversationInfoServiceLogic != null && (mutableLiveData2 = rootConversationInfoServiceLogic.e) != null) {
            mutableLiveData2.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514900K1d(new ALambdaS918S0100000_34(this, 820)));
        }
        ThreadRootMsgServiceLogic threadRootMsgServiceLogicLJIIZILJ = LJIIZILJ();
        if (threadRootMsgServiceLogicLJIIZILJ != null) {
            threadRootMsgServiceLogicLJIIZILJ.LJIILLIIL(this.g);
        }
        ThreadRootMsgServiceLogic threadRootMsgServiceLogicLJIIZILJ2 = LJIIZILJ();
        if (threadRootMsgServiceLogicLJIIZILJ2 != null && (mutableLiveData = threadRootMsgServiceLogicLJIIZILJ2.e) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514900K1d(new ALambdaS896S0100000_12(this, 426)));
        }
        LJIJ();
    }

    public final void LJIJ() {
        String conversationId;
        MutableLiveData<Message> mutableLiveData;
        Message value;
        IMModuleTag iMModuleTag = IMModuleTag.THREAD_INFO;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshInputValue, sessionId=");
        ThreadSessionInfo threadSessionInfo = this.c;
        String attachedConversationId = null;
        if (threadSessionInfo != null) {
            conversationId = threadSessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        sb.append(conversationId);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        ThreadSessionInfo threadSessionInfo2 = this.c;
        if (threadSessionInfo2 != null) {
            attachedConversationId = threadSessionInfo2.getAttachedConversationId();
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(attachedConversationId);
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114b12, ImThreadConfigsSetting.LIZLLL());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (!ConversationExtKt.LLJZIJLIL(conversationLJII)) {
            LJIILLIIL(new C1711260uWX(true, string));
            return;
        }
        ThreadRootMsgServiceLogic threadRootMsgServiceLogicLJIIZILJ = LJIIZILJ();
        if (threadRootMsgServiceLogicLJIIZILJ != null && (mutableLiveData = threadRootMsgServiceLogicLJIIZILJ.e) != null && (value = mutableLiveData.getValue()) != null && MessageExtKt.LIZIZ(value)) {
            LJIILLIIL(new C1711260uWX(false, ""));
        } else {
            LJIILLIIL(new C1711260uWX(true, string));
        }
    }

    public final void LJIILLIIL(C1711260uWX c1711260uWX) {
        C1711260uWX value = this.f.getValue();
        if (value != null && value.equals(c1711260uWX)) {
            return;
        }
        this.f.setValue(c1711260uWX);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0Kjj] */
    public ThreadSupportInputServiceLogic(InterfaceC1728110uxi ripsContext) {
        ThreadSessionInfo threadSessionInfo;
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        if (sessionInfo instanceof ThreadSessionInfo) {
            threadSessionInfo = (ThreadSessionInfo) sessionInfo;
        } else {
            threadSessionInfo = null;
        }
        this.c = threadSessionInfo;
        this.d = getInjectionAware().LJI(this, RootConversationInfoServiceLogic.class, null);
        this.e = getInjectionAware().LJI(this, ThreadRootMsgServiceLogic.class, null);
        this.f = new MutableLiveData<>();
        this.g = new InterfaceC534120KqN() { // from class: X.0Kjj
            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void addObserver(InterfaceC534120KqN interfaceC534120KqN) {
                C529980Kjh.LIZ(this, interfaceC534120KqN);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void initMsgCallbackOnPush(String str, String str2, boolean z) {
                C529980Kjh.LIZIZ(this, str, str2, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onAddMessage(int i, Message message) {
                C529980Kjh.LIZJ(this, i, message);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onClearMessage(String str, boolean z) {
                C529980Kjh.LIZLLL(this, str, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onDelMessage(Message message) {
                C529980Kjh.LJ(this, message);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
                IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i, receiveMsgExtra);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onGetMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
                C529980Kjh.LJFF(this, list, i, receiveMsgExtra);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onGetModifyPropertyMsg(Message message, Map map, Map map2) {
                C529980Kjh.LJI(this, message, map, map2);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadFrom(String str) {
                IMessageObserver.CC.$default$onLoadFrom(this, str);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadMsgByIndexV2(List list) {
                IMessageObserver.CC.$default$onLoadMsgByIndexV2(this, list);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadNewer(List list, boolean z) {
                C529980Kjh.LJII(this, list, z);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void onLoadOlder(List list) {
                C529980Kjh.LJIIIIZZ(this, list);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadOlder(List list, boolean z) {
                C529980Kjh.LJIIIZ(this, list, z);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void onLoading() {
                C529980Kjh.LJIIJ(this);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onMinIndexUpdated() {
                IMessageObserver.CC.$default$onMinIndexUpdated(this);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void onPreSendMessage(String str, List list, boolean z, C1724660us9 c1724660us9) {
                C529980Kjh.LJIIJJI(this, str, list, z, c1724660us9);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onQueryMessage(List list, int i, String str) {
                C529980Kjh.LJIIL(this, list, i, str);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onRecallMessage(Message message) {
                C529980Kjh.LJIILIIL(this, message);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onRegisterStickObserver(List list) {
                C529980Kjh.LJIILJJIL(this, list);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics) {
                C529980Kjh.LJIILL(this, i, message, sendMsgMetrics);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
                C529980Kjh.LJIILLIIL(this, message, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
                C529980Kjh.LJIIZILJ(this, i, modifyMsgPropertyMsg);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void registerCallbackOnPush(String str, boolean z) {
                C529980Kjh.LJIJI(this, str, z);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void removeObserver(InterfaceC534120KqN interfaceC534120KqN) {
                C529980Kjh.LJIJJ(this, interfaceC534120KqN);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void unRegisterOnPush(String str, boolean z) {
                C529980Kjh.LJIJJLI(this, str, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final void onUpdateMessage(List<Message> list, int i) {
                C529980Kjh.LJIJ(this, list, i);
                this.a.LJIJ();
            }
        };
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onUpdateConversation(Conversation conversation, int i) {
        LJIJ();
    }
}
