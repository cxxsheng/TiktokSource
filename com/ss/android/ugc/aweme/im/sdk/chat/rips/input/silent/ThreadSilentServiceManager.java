package com.ss.android.ugc.aweme.im.sdk.chat.rips.input.silent;

import X.C1710510uVK;
import X.C1711230uWU;
import X.C1711260uWX;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C514880K1b;
import X.C530030Kjm;
import X.InterfaceC1710110uUg;
import X.InterfaceC534120KqN;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.silent.SilentServiceManager;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.RootConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.group.api.exp.ImThreadConfigsSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.input.silent.ThreadSilentServiceManager;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.thread.ThreadRootMsgServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ThreadSilentServiceManager extends SilentServiceManager implements InterfaceC1710110uUg {
    public final ThreadSessionInfo i;
    public final MutableLiveData<ThreadRootMsgServiceLogic> j;
    public final MutableLiveData<C1711260uWX> k;
    public final C530030Kjm l;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.silent.SilentServiceManager
    public final void LJFF() {
    }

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

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.silent.SilentServiceManager, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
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

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.silent.SilentServiceManager
    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.silent.SilentServiceManager
    public final String LIZJ() {
        ThreadSessionInfo threadSessionInfo = this.i;
        if (threadSessionInfo != null) {
            return threadSessionInfo.getAttachedConversationId();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.silent.SilentServiceManager
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        super.onDestroy();
        ThreadRootMsgServiceLogic value = this.j.getValue();
        if (value != null) {
            value.LJIJ(this.l);
        }
        this.j.setValue(null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.silent.SilentServiceManager
    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        if (this.i == null) {
            return;
        }
        this.d.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514880K1b(new ALambdaS918S0100000_34(this, 811)));
        this.j.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514880K1b(new ALambdaS918S0100000_34(this, 812)));
        super.onCreate();
        LJIIIZ();
    }

    public final void LJIIIZ() {
        Member member;
        MutableLiveData<Message> mutableLiveData;
        Message value;
        IMModuleTag iMModuleTag = IMModuleTag.THREAD_INFO;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshInputValue, sessionId=");
        sb.append(LIZJ());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(LIZJ());
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114b12, ImThreadConfigsSetting.LIZLLL());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (!ConversationExtKt.LLJZIJLIL(conversationLJII)) {
            LJIIJ(new C1711260uWX(true, string));
            return;
        }
        ThreadRootMsgServiceLogic value2 = this.j.getValue();
        if (value2 == null || ((mutableLiveData = value2.e) != null && (value = mutableLiveData.getValue()) != null && MessageExtKt.LIZIZ(value))) {
            if (conversationLJII != null && (member = conversationLJII.getMember()) != null && C1711230uWU.LIZ(member)) {
                LJIIJ(new C1711260uWX(true, LIZLLL()));
                return;
            } else {
                LJIIJ(new C1711260uWX(false, ""));
                return;
            }
        }
        LJIIJ(new C1711260uWX(true, string));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.silent.SilentServiceManager
    public final void LIZIZ(Conversation conversation) {
        LJIIIZ();
    }

    public final void LJII(RootConversationInfoServiceLogic rootConversationInfoServiceLogic) {
        Intrinsics.checkNotNullParameter(rootConversationInfoServiceLogic, "rootConversationInfoServiceLogic");
        MutableLiveData<C1710510uVK> mutableLiveData = rootConversationInfoServiceLogic.e;
        if (mutableLiveData != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514880K1b(new ALambdaS918S0100000_34(this, 810)));
        }
    }

    public final void LJIIIIZZ(ThreadRootMsgServiceLogic threadRootMsgServiceLogic) {
        Intrinsics.checkNotNullParameter(threadRootMsgServiceLogic, "threadRootMsgServiceLogic");
        this.j.setValue(threadRootMsgServiceLogic);
        threadRootMsgServiceLogic.LJIILLIIL(this.l);
        MutableLiveData<Message> mutableLiveData = threadRootMsgServiceLogic.e;
        if (mutableLiveData != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514880K1b(new ALambdaS896S0100000_12(this, 425)));
        }
    }

    public final void LJIIJ(C1711260uWX c1711260uWX) {
        C1711260uWX value = this.k.getValue();
        if (value != null && value.equals(c1711260uWX)) {
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.SILENT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThreadSilentServiceManager:");
        sb.append(c1711260uWX);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        this.k.setValue(c1711260uWX);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onUpdateConversation(Conversation conversation, int i) {
        C1723450uqC.LIZ().LJII(LIZJ());
        LJIIIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Kjm] */
    public ThreadSilentServiceManager(InjectionAware injectionAware, LifecycleOwner lifecycle) {
        ThreadSessionInfo threadSessionInfo;
        super(injectionAware, lifecycle);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        SessionInfo sessionInfo = this.c;
        if (sessionInfo instanceof ThreadSessionInfo) {
            threadSessionInfo = (ThreadSessionInfo) sessionInfo;
        } else {
            threadSessionInfo = null;
        }
        this.i = threadSessionInfo;
        this.j = new MutableLiveData<>();
        this.k = new MutableLiveData<>();
        this.l = new InterfaceC534120KqN() { // from class: X.0Kjm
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
                ThreadSilentServiceManager threadSilentServiceManager = this.a;
                C1723450uqC.LIZ().LJII(this.a.LIZJ());
                threadSilentServiceManager.LJIIIZ();
            }
        };
    }
}
