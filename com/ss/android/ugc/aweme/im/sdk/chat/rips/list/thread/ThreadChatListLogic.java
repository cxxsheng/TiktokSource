package com.ss.android.ugc.aweme.im.sdk.chat.rips.list.thread;

import X.C0MPA;
import X.C1723450uqC;
import X.C1736770vBg;
import X.C20437114rG;
import X.C530170Kk0;
import X.C582190Mli;
import X.InterfaceC534120KqN;
import X.InterfaceC557060LmH;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.thread.ThreadRootMessageDividerContent;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.thread.ThreadRootMsgServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class ThreadChatListLogic extends ChatListLogic {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public volatile Message dividerMsg;
    public final C530170Kk0 observer;
    public final ReadOnlyProperty threadRootMsgServiceLogic$delegate;
    public final Lazy threadSessionInfo$delegate;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic
    public boolean ignoreInsertBeforeQueue() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic
    public boolean refreshWhenMessagelistEmpty() {
        return true;
    }

    private final ThreadRootMsgServiceLogic getThreadRootMsgServiceLogic() {
        return (ThreadRootMsgServiceLogic) this.threadRootMsgServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final ThreadSessionInfo getThreadSessionInfo() {
        return (ThreadSessionInfo) this.threadSessionInfo$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        ThreadRootMsgServiceLogic threadRootMsgServiceLogic = getThreadRootMsgServiceLogic();
        if (threadRootMsgServiceLogic != null) {
            threadRootMsgServiceLogic.LJIILLIIL(this.observer);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        ThreadRootMsgServiceLogic threadRootMsgServiceLogic = getThreadRootMsgServiceLogic();
        if (threadRootMsgServiceLogic != null) {
            threadRootMsgServiceLogic.LJIJ(this.observer);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ThreadChatListLogic.class, "threadRootMsgServiceLogic", "getThreadRootMsgServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/thread/ThreadRootMsgServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic, com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public List<Message> getMessageList() {
        MutableLiveData<Message> mutableLiveData;
        Message value;
        List<Message> listLIZLLL = getMMessageModel().LIZLLL();
        ThreadRootMsgServiceLogic threadRootMsgServiceLogic = getThreadRootMsgServiceLogic();
        if (threadRootMsgServiceLogic != null && (mutableLiveData = threadRootMsgServiceLogic.e) != null && (value = mutableLiveData.getValue()) != null) {
            doInsetDividerMsg(listLIZLLL);
            listLIZLLL.add(value);
        }
        return listLIZLLL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Kk0] */
    public ThreadChatListLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.threadSessionInfo$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 857));
        this.threadRootMsgServiceLogic$delegate = getInjectionAware().LJI(this, ThreadRootMsgServiceLogic.class, null);
        this.observer = new InterfaceC534120KqN() { // from class: X.0Kk0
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

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
                IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i, receiveMsgExtra);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onGetMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
                C529980Kjh.LJFF(this, list, i, receiveMsgExtra);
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
            public final void onDelMessage(Message message) {
                C529980Kjh.LJ(this, message);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final void onUpdateMessage(List<Message> list, int i) {
                C529980Kjh.LJIJ(this, list, i);
                this.a.getMessageLoadPresenter().onUpdateMessage(list, i);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final void onGetModifyPropertyMsg(Message message, Map<String, List<LocalPropertyItem>> map, Map<String, List<LocalPropertyItem>> map2) {
                C529980Kjh.LJI(this, message, map, map2);
                this.a.getMessageLoadPresenter().onGetModifyPropertyMsg(message, map, map2);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final void onQueryMessage(List<Message> list, int i, String str) {
                C529980Kjh.LJIIL(this, list, i, str);
                this.a.updateData(5);
            }
        };
        getChatListMessagePipelineHandler().LIZIZ.u1 = false;
    }

    private final void doInsetDividerMsg(List<Message> list) {
        if (this.dividerMsg == null) {
            ThreadRootMessageDividerContent threadRootMessageDividerContent = new ThreadRootMessageDividerContent();
            Conversation conversationLJIILL = C1723450uqC.LIZ().LJIILL(getThreadSessionInfo().getConversationId(), false);
            if (conversationLJIILL == null) {
                return;
            }
            InterfaceC557060LmH.LIZ.getClass();
            C0MPA.LIZ();
            Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
            builderLIZ.conversation(conversationLJIILL);
            builderLIZ.msgType(9980);
            builderLIZ.content(GsonUtil.LJIIJJI(threadRootMessageDividerContent));
            Message messageBuild = builderLIZ.build();
            messageBuild.setMsgStatus(2);
            this.dividerMsg = messageBuild;
        }
        Message message = this.dividerMsg;
        if (message != null) {
            list.add(message);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic
    public void updateDataBeforeNotify(int i, TraceLog traceLog) {
        boolean z;
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        getMAdapterController().clear();
        List<Message> messageList = getMessageList();
        Intrinsics.checkNotNull(messageList, "null cannot be cast to non-null type kotlin.collections.MutableList<com.bytedance.im.core.model.Message>");
        List listAsMutableList = TypeIntrinsics.asMutableList(messageList);
        if (getFoldMsgViewModel() != null) {
            z = true;
        } else {
            z = false;
        }
        C582190Mli foldMsgViewModel = getFoldMsgViewModel();
        if (foldMsgViewModel != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listAsMutableList) {
                if (!C1736770vBg.LJIIZILJ((Message) obj, getSessionInfo())) {
                    arrayList.add(obj);
                }
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            setFilterMessageSize(getMessageList().size() - mutableList.size());
            listAsMutableList = foldMsgViewModel.al1(getConversationId(), mutableList);
        }
        TraceLog.Companion companion = TraceLog.LJI;
        traceLog.LIZIZ("updateDataG_2-6", false);
        HashSet hashSet = new HashSet(listAsMutableList.size());
        int size = listAsMutableList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Message message = (Message) listAsMutableList.get(i2);
            if (z || !C1736770vBg.LJIIZILJ(message, getSessionInfo())) {
                if (!hashSet.contains(message)) {
                    hashSet.add(message);
                    getMAdapterController().LJIJ(message);
                } else {
                    logSameMessageInList(i2, listAsMutableList.size(), message);
                }
            }
        }
        getMessageLoadPresenter().LIZ(getMAdapterController().LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic, X.InterfaceC1716020ueD
    public void refresh(List<Message> list, int i, String from, ReceiveMsgExtra receiveMsgExtra) {
        Intrinsics.checkNotNullParameter(from, "from");
        realRefresh(list, i, from, receiveMsgExtra);
    }
}
