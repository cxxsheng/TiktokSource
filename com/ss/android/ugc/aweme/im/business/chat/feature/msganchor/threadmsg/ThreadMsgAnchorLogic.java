package com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.threadmsg;

import X.C0LKR;
import X.C1720390ulG;
import X.C1720560ulX;
import X.C1720580ulZ;
import X.C1723450uqC;
import X.C1724660us9;
import X.C1745320vPT;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1848800y6N;
import X.C20433414qf;
import X.C20433614qh;
import X.C396240FYt;
import X.C529980Kjh;
import X.C558860LpB;
import X.InterfaceC1710080uUd;
import X.InterfaceC1714660uc1;
import X.InterfaceC534120KqN;
import Y.AObserverS264S0100000_34;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationListObserver;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.im.abtest.ImMessageListUpdateSizeOptSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.threadmsg.ThreadAnchorData;
import com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.threadmsg.ThreadMsgAnchorLogic;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.group.api.exp.ImThreadConfigsSetting;
import com.ss.android.ugc.aweme.im.group.api.exp.JumpOrder;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMClearMsgExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.ThreadInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.PriorityLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS47S0001000_34;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS610S0200000_34;
import kotlin.jvm.internal.ALambdaS84S0100100_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class ThreadMsgAnchorLogic extends PriorityLogic<C1720390ulG> implements InterfaceC534120KqN {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1720580ulZ Companion;
    public final Activity activity;
    public CopyOnWriteArrayList<ThreadAnchorData> anchorDataList;
    public CopyOnWriteArrayList<ThreadAnchorData> anchorSkipCacheData;
    public final ReadOnlyProperty businessTopBarApi$delegate;
    public boolean hasFetchUnreadThreadInfo;
    public boolean hasShowLog;
    public final Runnable highLightMsgAndUpdateDataRun;
    public boolean isClickBtn;
    public boolean isLoadingMsg;
    public final ReadOnlyProperty listLogicApi$delegate;
    public final ReadOnlyProperty listUiApi$delegate;
    public final Handler mainHandler;
    public volatile long preOrderIndex;
    public final CopyOnWriteArrayList<Long> requestRootMsgList;
    public final ThreadMsgAnchorLogic$rootMsgListener$1 rootMsgListener;
    public final SessionInfo sessionInfo;
    public Message targetMessage;
    public final C1720560ulX threadObserver;
    public int unreadCount;
    public List<Message> unreadRootMessageList;

    @Override // X.InterfaceC534120KqN
    public /* bridge */ /* synthetic */ void addObserver(InterfaceC534120KqN interfaceC534120KqN) {
        C529980Kjh.LIZ(this, interfaceC534120KqN);
    }

    @Override // X.InterfaceC534120KqN
    public /* bridge */ /* synthetic */ void initMsgCallbackOnPush(String str, String str2, boolean z) {
        C529980Kjh.LIZIZ(this, str, str2, z);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public /* bridge */ /* synthetic */ void onAddMessage(int i, Message message) {
        C529980Kjh.LIZJ(this, i, message);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public /* bridge */ /* synthetic */ void onClearMessage(String str, boolean z) {
        C529980Kjh.LIZLLL(this, str, z);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public /* bridge */ /* synthetic */ void onDelMessage(Message message) {
        C529980Kjh.LJ(this, message);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
        IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i, receiveMsgExtra);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public /* bridge */ /* synthetic */ void onGetMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
        C529980Kjh.LJFF(this, list, i, receiveMsgExtra);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public /* bridge */ /* synthetic */ void onGetModifyPropertyMsg(Message message, Map map, Map map2) {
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
    public /* bridge */ /* synthetic */ void onLoadNewer(List list, boolean z) {
        C529980Kjh.LJII(this, list, z);
    }

    @Override // X.InterfaceC534120KqN
    public /* bridge */ /* synthetic */ void onLoadOlder(List list) {
        C529980Kjh.LJIIIIZZ(this, list);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public /* bridge */ /* synthetic */ void onLoadOlder(List list, boolean z) {
        C529980Kjh.LJIIIZ(this, list, z);
    }

    @Override // X.InterfaceC534120KqN
    public /* bridge */ /* synthetic */ void onLoading() {
        C529980Kjh.LJIIJ(this);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onMinIndexUpdated() {
        IMessageObserver.CC.$default$onMinIndexUpdated(this);
    }

    @Override // X.InterfaceC534120KqN
    public /* bridge */ /* synthetic */ void onPreSendMessage(String str, List list, boolean z, C1724660us9 c1724660us9) {
        C529980Kjh.LJIIJJI(this, str, list, z, c1724660us9);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public /* bridge */ /* synthetic */ void onQueryMessage(List list, int i, String str) {
        C529980Kjh.LJIIL(this, list, i, str);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public /* bridge */ /* synthetic */ void onRecallMessage(Message message) {
        C529980Kjh.LJIILIIL(this, message);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public /* bridge */ /* synthetic */ void onRegisterStickObserver(List list) {
        C529980Kjh.LJIILJJIL(this, list);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public /* bridge */ /* synthetic */ void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics) {
        C529980Kjh.LJIILL(this, i, message, sendMsgMetrics);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public /* bridge */ /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
        C529980Kjh.LJIILLIIL(this, message, z);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public /* bridge */ /* synthetic */ void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
        C529980Kjh.LJIIZILJ(this, i, modifyMsgPropertyMsg);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public /* bridge */ /* synthetic */ void onUpdateMessage(List list, int i) {
        C529980Kjh.LJIJ(this, list, i);
    }

    @Override // X.InterfaceC534120KqN
    public /* bridge */ /* synthetic */ void registerCallbackOnPush(String str, boolean z) {
        C529980Kjh.LJIJI(this, str, z);
    }

    @Override // X.InterfaceC534120KqN
    public /* bridge */ /* synthetic */ void removeObserver(InterfaceC534120KqN interfaceC534120KqN) {
        C529980Kjh.LJIJJ(this, interfaceC534120KqN);
    }

    @Override // X.InterfaceC534120KqN
    public /* bridge */ /* synthetic */ void unRegisterOnPush(String str, boolean z) {
        C529980Kjh.LJIJJLI(this, str, z);
    }

    private final ChatStickTopBarApi getBusinessTopBarApi() {
        return (ChatStickTopBarApi) this.businessTopBarApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final ListApi getListUiApi() {
        return (ListApi) this.listUiApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final ListLogicApi getListLogicApi() {
        return (ListLogicApi) this.listLogicApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final void onGetRootMsgUnavailable() {
        this.isLoadingMsg = false;
        this.anchorSkipCacheData.clear();
        tryUpdateDisplay(this.preOrderIndex);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        IMLog2.LJIIJ(IMModuleTag.MESSAGE_ANCHOR, "performHide", null);
        setState(AFLambdaS392S0000000_34.get$arr$(82));
        this.hasShowLog = false;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0ulZ] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ThreadMsgAnchorLogic.class, "businessTopBarApi", "getBusinessTopBarApi()Lcom/ss/android/ugc/aweme/im/business/chat/foundation/chatsticktopbar/ChatStickTopBarApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ThreadMsgAnchorLogic.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ThreadMsgAnchorLogic.class, "listUiApi", "getListUiApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        Companion = new Object() { // from class: X.0ulZ
        };
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        int iIntValue;
        super.onCreate();
        Integer num = (Integer) getInjectionAware().LIZ(Integer.class, "totalThreadImportantUnreadBadgeCount");
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        this.unreadCount = iIntValue;
        getListLogicApi().getRefreshLiveData().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObserverS264S0100000_34(this, 2));
        if (Intrinsics.areEqual(ImThreadConfigsSetting.LIZJ().getAutoShow(), Boolean.TRUE)) {
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            C1720560ulX observer = this.threadObserver;
            c20433414qfLIZ.getClass();
            Intrinsics.checkNotNullParameter(observer, "observer");
            C20433614qh.LJIL().addObserver(observer);
        }
        if (IMClearMsgExp.LIZ()) {
            EventBusWrapper.register(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        if (Intrinsics.areEqual(ImThreadConfigsSetting.LIZJ().getAutoShow(), Boolean.TRUE)) {
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            C1720560ulX observer = this.threadObserver;
            c20433414qfLIZ.getClass();
            Intrinsics.checkNotNullParameter(observer, "observer");
            C20433614qh.LJIL().removeObserver(observer);
        }
        Integer jumpOrder = ImThreadConfigsSetting.LIZJ().getJumpOrder();
        int value = JumpOrder.THREAD_LAST_REMIND_TIME.getValue();
        if (jumpOrder != null && jumpOrder.intValue() == value) {
            getListLogicApi().unregisterMessageListener(this.rootMsgListener);
        }
        QmiHandler.removeCallbacks2(this.mainHandler, this.highLightMsgAndUpdateDataRun);
        if (IMClearMsgExp.LIZ()) {
            EventBusWrapper.unregister(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0ulU] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.0ulV] */
    public final void fetchUnreadThreadInfo() {
        if (getListLogicApi().getSizeInAdapter() <= 0) {
            IMLog2.LJIIJ(IMModuleTag.MESSAGE_ANCHOR, "fetchUnreadThreadInfo getSizeInAdapter size = 0", null);
            return;
        }
        if (this.hasFetchUnreadThreadInfo) {
            IMLog2.LJIIJ(IMModuleTag.MESSAGE_ANCHOR, "fetchUnreadThreadInfo hasFetchUnreadThreadInfo", null);
            return;
        }
        this.hasFetchUnreadThreadInfo = true;
        IMModuleTag iMModuleTag = IMModuleTag.MESSAGE_ANCHOR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getUnreadThreadRootMsgListV2 unreadCount:");
        sb.append(this.unreadCount);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Integer jumpOrder = ImThreadConfigsSetting.LIZJ().getJumpOrder();
        int value = JumpOrder.THREAD_LAST_REMIND_TIME.getValue();
        if (jumpOrder != null && jumpOrder.intValue() == value) {
            ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(this.sessionInfo.getConversationId());
            conversationModelImplLIZ.LJIJJ().Y(new IRequestListener<List<? extends Pair<? extends Conversation, ? extends Message>>>() { // from class: X.0ulV
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    IMModuleTag iMModuleTag2 = IMModuleTag.THREAD_INFO;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onFailure ");
                    sb2.append(iMError);
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                    ThreadMsgAnchorLogic threadMsgAnchorLogic = this.a;
                    if (threadMsgAnchorLogic.unreadCount > 0) {
                        C1720590ula c1720590ula = C1720590ula.LIZIZ;
                        String conversationId = threadMsgAnchorLogic.sessionInfo.getConversationId();
                        c1720590ula.getClass();
                        C1720590ula.LIZIZ("im_thread_msg_anchor_error_fetch_db_error", conversationId, "unread thread root msg list is empty2");
                    }
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(List<? extends Pair<? extends Conversation, ? extends Message>> list) {
                    Integer numValueOf;
                    ArrayList arrayList;
                    String threadId;
                    List<? extends Pair<? extends Conversation, ? extends Message>> list2 = list;
                    IMModuleTag iMModuleTag2 = IMModuleTag.MESSAGE_ANCHOR;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getUnreadThreadRootMsgListV2 result: ");
                    if (list2 != null) {
                        numValueOf = Integer.valueOf(list2.size());
                    } else {
                        numValueOf = null;
                    }
                    sb2.append(numValueOf);
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                    if (list2 != null) {
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            Pair pair = (Pair) it.next();
                            IMModuleTag iMModuleTag3 = IMModuleTag.MESSAGE_ANCHOR;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("getUnreadThreadRootMsgListV2 msgId:");
                            Object first = pair.getFirst();
                            if (first == null) {
                                Message message = (Message) pair.getSecond();
                                if (message != null) {
                                    first = Long.valueOf(message.getMsgId());
                                } else {
                                    first = null;
                                }
                            }
                            sb3.append(first);
                            sb3.append(", threadId:");
                            Message message2 = (Message) pair.getSecond();
                            if (message2 != null) {
                                threadId = message2.getThreadId();
                            } else {
                                threadId = null;
                            }
                            sb3.append(threadId);
                            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                        }
                    }
                    if (this.a.unreadCount > 0 && (list2 == null || list2.isEmpty())) {
                        C1720590ula c1720590ula = C1720590ula.LIZIZ;
                        String conversationId = this.a.sessionInfo.getConversationId();
                        c1720590ula.getClass();
                        C1720590ula.LIZIZ("im_thread_msg_anchor_error_fetch_db_error", conversationId, "unread thread root msg list is empty");
                    }
                    this.a.anchorDataList.clear();
                    CopyOnWriteArrayList<ThreadAnchorData> copyOnWriteArrayList = this.a.anchorDataList;
                    if (list2 != null) {
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                        Iterator<T> it2 = list2.iterator();
                        while (it2.hasNext()) {
                            Pair pair2 = (Pair) it2.next();
                            arrayList.add(new ThreadAnchorData(((Conversation) pair2.getFirst()).getRootMessageId(), (Message) pair2.getSecond(), (Conversation) pair2.getFirst(), Long.valueOf(((Conversation) pair2.getFirst()).getUnreadDemoteTime()), Integer.valueOf(((Conversation) pair2.getFirst()).getThreadImportantUnreadBadgeCount())));
                        }
                    } else {
                        arrayList = new ArrayList();
                    }
                    copyOnWriteArrayList.addAll(arrayList);
                    CopyOnWriteArrayList<ThreadAnchorData> copyOnWriteArrayList2 = this.a.anchorDataList;
                    if (copyOnWriteArrayList2 != null && !copyOnWriteArrayList2.isEmpty()) {
                        this.a.requestToShow();
                    } else {
                        this.a.requestToHide();
                    }
                }
            });
            getListLogicApi().registerMessageListener(this.rootMsgListener, false);
            return;
        }
        ConversationModelImpl conversationModelImplLIZ2 = C1754620veT.LIZ(this.sessionInfo.getConversationId());
        conversationModelImplLIZ2.LJIJJ().f1(new IRequestListener<List<? extends Message>>() { // from class: X.0ulU
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                IMModuleTag iMModuleTag2 = IMModuleTag.THREAD_INFO;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onFailure ");
                sb2.append(iMError);
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                ThreadMsgAnchorLogic threadMsgAnchorLogic = this.a;
                if (threadMsgAnchorLogic.unreadCount > 0) {
                    C1720590ula c1720590ula = C1720590ula.LIZIZ;
                    String conversationId = threadMsgAnchorLogic.sessionInfo.getConversationId();
                    c1720590ula.getClass();
                    C1720590ula.LIZIZ("im_thread_msg_anchor_error_fetch_db_error", conversationId, "unread thread root msg list is empty2");
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:26:0x00a2  */
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccess(java.util.List<? extends com.bytedance.im.core.model.Message> r8) {
                /*
                    r7 = this;
                    java.util.List r8 = (java.util.List) r8
                    com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.MESSAGE_ANCHOR
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "getUnreadThreadRootMsgList result: "
                    r1.append(r0)
                    r6 = 0
                    if (r8 == 0) goto L5a
                    int r0 = r8.size()
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                L18:
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r6)
                    if (r8 == 0) goto L5c
                    java.util.Iterator r5 = r8.iterator()
                L28:
                    boolean r0 = r5.hasNext()
                    if (r0 == 0) goto L5c
                    java.lang.Object r4 = r5.next()
                    com.bytedance.im.core.model.Message r4 = (com.bytedance.im.core.model.Message) r4
                    com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r3 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.MESSAGE_ANCHOR
                    java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "getUnreadThreadRootMsgList msgId:"
                    r2.append(r0)
                    long r0 = r4.getMsgId()
                    r2.append(r0)
                    java.lang.String r0 = ", threadId:"
                    r2.append(r0)
                    java.lang.String r0 = r4.getThreadId()
                    r2.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                    com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r3, r0, r6)
                    goto L28
                L5a:
                    r0 = r6
                    goto L18
                L5c:
                    com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.threadmsg.ThreadMsgAnchorLogic r0 = r7.a
                    int r0 = r0.unreadCount
                    if (r0 <= 0) goto L7e
                    if (r8 == 0) goto L6a
                    boolean r0 = r8.isEmpty()
                    if (r0 == 0) goto L7e
                L6a:
                    X.0ula r1 = X.C1720590ula.LIZIZ
                    com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.threadmsg.ThreadMsgAnchorLogic r0 = r7.a
                    com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.sessionInfo
                    java.lang.String r2 = r0.getConversationId()
                    r1.getClass()
                    java.lang.String r1 = "im_thread_msg_anchor_error_fetch_db_error"
                    java.lang.String r0 = "unread thread root msg list is empty"
                    X.C1720590ula.LIZIZ(r1, r2, r0)
                L7e:
                    com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.threadmsg.ThreadMsgAnchorLogic r4 = r7.a
                    if (r8 == 0) goto La2
                    java.util.ArrayList r3 = new java.util.ArrayList
                    r3.<init>()
                    java.util.Iterator r2 = r8.iterator()
                L8b:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto La8
                    java.lang.Object r1 = r2.next()
                    r0 = r1
                    com.bytedance.im.core.model.Message r0 = (com.bytedance.im.core.model.Message) r0
                    boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt.LIZJ(r0)
                    if (r0 == 0) goto L8b
                    r3.add(r1)
                    goto L8b
                La2:
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    goto Lba
                La8:
                    Y.AComparatorS62S0000000_8 r1 = new Y.AComparatorS62S0000000_8
                    r0 = 6
                    r1.<init>(r0)
                    java.util.List r0 = kotlin.collections.CollectionsKt.sortedWith(r3, r1)
                    if (r0 == 0) goto La2
                    java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r0)
                    if (r0 == 0) goto La2
                Lba:
                    r4.unreadRootMessageList = r0
                    com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.threadmsg.ThreadMsgAnchorLogic r0 = r7.a
                    java.util.List<com.bytedance.im.core.model.Message> r0 = r0.unreadRootMessageList
                    if (r0 == 0) goto Lce
                    boolean r0 = r0.isEmpty()
                    if (r0 != 0) goto Lce
                    com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.threadmsg.ThreadMsgAnchorLogic r0 = r7.a
                    r0.requestToShow()
                    return
                Lce:
                    com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.threadmsg.ThreadMsgAnchorLogic r0 = r7.a
                    r0.requestToHide()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1720530ulU.onSuccess(java.lang.Object):void");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        int size;
        IMModuleTag iMModuleTag = IMModuleTag.MESSAGE_ANCHOR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("performShow，unreadRootMessageList：");
        sb.append(this.unreadRootMessageList.size());
        sb.append(", anchorDataList = ");
        sb.append(this.anchorDataList.size());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        highLightMsgAndUpdateData(false);
        List<Message> list = this.unreadRootMessageList;
        if ((list == null || list.isEmpty()) && getTargetThreadData(this.anchorDataList) == null) {
            requestToHide();
            return;
        }
        Integer jumpOrder = ImThreadConfigsSetting.LIZJ().getJumpOrder();
        int value = JumpOrder.THREAD_LAST_REMIND_TIME.getValue();
        if (jumpOrder != null && jumpOrder.intValue() == value) {
            CopyOnWriteArrayList<ThreadAnchorData> copyOnWriteArrayList = this.anchorDataList;
            ArrayList arrayList = new ArrayList();
            Iterator<ThreadAnchorData> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ThreadAnchorData next = it.next();
                if (!next.LIZ()) {
                    arrayList.add(next);
                }
            }
            size = arrayList.size();
        } else {
            size = this.unreadRootMessageList.size();
        }
        setState(new ALambdaS47S0001000_34(size, 3));
        if (this.hasShowLog) {
            return;
        }
        this.hasShowLog = true;
        logTipsEvent("chat_anchor_show");
    }

    public final void handleClick() {
        boolean z;
        Long lValueOf;
        IMModuleTag iMModuleTag = IMModuleTag.MESSAGE_ANCHOR;
        IMLog2.LJIIJ(iMModuleTag, "handleClick", null);
        ChatStickTopBarApi businessTopBarApi = getBusinessTopBarApi();
        if (businessTopBarApi != null) {
            businessTopBarApi.close();
        }
        logTipsEvent("chat_anchor_click");
        if (this.isLoadingMsg) {
            IMLog2.LIZJ(iMModuleTag, "isLoading");
            return;
        }
        Integer jumpOrder = ImThreadConfigsSetting.LIZJ().getJumpOrder();
        int value = JumpOrder.THREAD_LAST_REMIND_TIME.getValue();
        if (jumpOrder != null && jumpOrder.intValue() == value) {
            this.isClickBtn = true;
            final ThreadAnchorData targetThreadData = getTargetThreadData(this.anchorDataList);
            if (targetThreadData == null) {
                IMLog2.LIZJ(iMModuleTag, "handleClick msgList is empty");
                requestToHide();
                return;
            }
            Message message = targetThreadData.LIZIZ;
            long j = targetThreadData.LIZ;
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
            if (message == null) {
                if (!NetworkUtils.isNetworkAvailable(this.activity)) {
                    IMLog2.LJIIJ(iMModuleTag, "!isNetworkAvailable", null);
                    DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                    Activity activity = this.activity;
                    DuxToastV2.makeShowSystemToast$default(duxToastV2, activity, activity.getString(R.string.network_unavailable), null, null, 0, false, null, false, 252, null);
                    return;
                }
                this.isLoadingMsg = true;
                setState(new ALambdaS918S0100000_34(this, 356));
                MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
                IRequestListener<Message> iRequestListener = new IRequestListener<Message>() { // from class: X.0ulW
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        ThreadAnchorData threadAnchorData = targetThreadData;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("pullMsgByServerId onFailure ");
                        sb.append(iMError);
                        threadAnchorData.LIZIZ(StringBuilderCache.release(sb));
                        this.onGetRootMsgUnavailable();
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Message message2) {
                        Message message3 = message2;
                        if (message3 == null) {
                            targetThreadData.LIZIZ("pullMsgByServerId result = null");
                            this.onGetRootMsgUnavailable();
                            return;
                        }
                        targetThreadData.LIZIZ = message3;
                        IMModuleTag iMModuleTag2 = IMModuleTag.MESSAGE_ANCHOR;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("pullMsgByServerId targetThreadData = ");
                        sb.append(targetThreadData);
                        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb), null);
                        if (targetThreadData.LIZ()) {
                            this.onGetRootMsgUnavailable();
                        } else {
                            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS559S0200000_34(this, message3, 27));
                        }
                    }
                };
                messageOperatorImplLIZ.getClass();
                C20433614qh.LJIIZILJ().pullMsgByServerId(j, conversationLJII, iRequestListener);
                return;
            }
            if (targetThreadData.LIZ()) {
                IMLog2.LJIIJ(iMModuleTag, "handleClick currentTargetMessage is consumed", null);
                onGetRootMsgUnavailable();
                return;
            } else {
                this.isLoadingMsg = true;
                setState(new ALambdaS918S0100000_34(this, 357));
                getListLogicApi().jumpToSpecifiedMsg(message.getOrderIndex(), 0, true, new ALambdaS610S0200000_34(this, message, 12));
                return;
            }
        }
        List<Message> list = this.unreadRootMessageList;
        if (list != null && !list.isEmpty()) {
            this.isClickBtn = true;
            long orderIndex = this.unreadRootMessageList.get(0).getOrderIndex();
            int sizeInAdapter = getListLogicApi().getSizeInAdapter() - 1;
            int i = 0;
            while (true) {
                if (-1 < sizeInAdapter) {
                    if (getListLogicApi().getDataPositioned(sizeInAdapter, AdapterController.TypeEnum.IN_ADAPTER).getOrderIndex() == orderIndex) {
                        z = true;
                        break;
                    } else {
                        i++;
                        sizeInAdapter--;
                    }
                } else {
                    z = false;
                    break;
                }
            }
            IMModuleTag iMModuleTag2 = IMModuleTag.MESSAGE_ANCHOR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleClick targetMsgId:");
            Message message2 = this.unreadRootMessageList.get(0);
            if (message2 != null) {
                lValueOf = Long.valueOf(message2.getMsgId());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            sb.append(", targetMsgOrderIndex: ");
            sb.append(orderIndex);
            sb.append(", find:");
            sb.append(z);
            sb.append(", adapterPos:");
            sb.append(i);
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb), null);
            if (z && (((Boolean) ImMessageListUpdateSizeOptSetting.LIZ.getValue()).booleanValue() || i > 2)) {
                int iDip2Px = (int) UIUtils.dip2Px((Context) getInjectionAware().get(Context.class, null), 100.0f);
                IMLog2.LJIIJ(iMModuleTag2, "scrollToPositionWithOffset", null);
                getListUiApi().scrollToPositionWithOffset(i, iDip2Px, "ThreadMsgAnchorLogic");
                this.mainHandler.postDelayed(this.highLightMsgAndUpdateDataRun, 500L);
                return;
            }
            this.sessionInfo.setTargetMsgOrderIndex(orderIndex);
            this.sessionInfo.setTargetMsgHighlight(false);
            this.targetMessage = this.unreadRootMessageList.get(0);
            this.isLoadingMsg = true;
            setState(new ALambdaS918S0100000_34(this, 358));
            IMLog2.LJIIJ(iMModuleTag2, "handleClick-initMessageListByIndex", null);
            getListLogicApi().getMessageModel().LJIIJ(orderIndex, new IRequestListener<List<? extends Message>>() { // from class: X.0Jhv
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(List<? extends Message> list2) {
                    IMLog2.LJIIJ(IMModuleTag.MESSAGE_ANCHOR, "handleClick-initMessageListByIndex complete", null);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    IMModuleTag iMModuleTag3 = IMModuleTag.MESSAGE_ANCHOR;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("handleClick-initMessageListByIndex error: ");
                    sb2.append(iMError);
                    IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb2), null);
                    this.a.targetMessage = null;
                }
            }, "ThreadMsgAnchorLogic");
            return;
        }
        IMLog2.LIZJ(iMModuleTag, "handleClick msgList is empty");
        requestToHide();
    }

    public final int getArrowRes(boolean z) {
        if (this.isLoadingMsg) {
            return R.drawable.im_ic_refresh_small;
        }
        if (z) {
            return R.drawable.im_ic_message_tips_arrow_up;
        }
        return R.drawable.im_ic_message_tips_arrow_down;
    }

    @Subscribe
    public final void onClearMsgEvent(C396240FYt event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(this.sessionInfo.getConversationId(), event.LIZ)) {
            IMLog.i("thread requestToHide");
            requestToHide();
        }
    }

    private final ThreadAnchorData getTargetThreadData(List<ThreadAnchorData> list) {
        Object next;
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                ThreadAnchorData threadAnchorData = (ThreadAnchorData) next;
                if (!threadAnchorData.LIZ() && !this.anchorSkipCacheData.contains(threadAnchorData)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (ThreadAnchorData) next;
    }

    private final void logTipsEvent(String str) {
        int size;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        String conversationId = this.sessionInfo.getConversationId();
        String strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLJII);
        Integer jumpOrder = ImThreadConfigsSetting.LIZJ().getJumpOrder();
        int value = JumpOrder.THREAD_LAST_REMIND_TIME.getValue();
        if (jumpOrder != null && jumpOrder.intValue() == value) {
            size = this.anchorDataList.size();
        } else {
            size = this.unreadRootMessageList.size();
        }
        C1848800y6N.LJIILL(size, str, conversationId, strLJJJLZIJ, "new_thread");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0ulX] */
    /* JADX WARN: Type inference failed for: r0v21, types: [com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.threadmsg.ThreadMsgAnchorLogic$rootMsgListener$1] */
    public ThreadMsgAnchorLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.activity = (Activity) getInjectionAware().get(Activity.class, null);
        this.anchorDataList = new CopyOnWriteArrayList<>();
        this.anchorSkipCacheData = new CopyOnWriteArrayList<>();
        this.unreadRootMessageList = new ArrayList();
        this.businessTopBarApi$delegate = getInjectionAware().LJI(this, ChatStickTopBarApi.class, null);
        this.listLogicApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.listUiApi$delegate = getInjectionAware().LJIIIZ(this, ListApi.class, null);
        this.preOrderIndex = Long.MAX_VALUE;
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "ThreadMsgAnchorLogic_<init>_mainHandler");
        this.mainHandler = transmitHandler;
        this.highLightMsgAndUpdateDataRun = new Runnable() { // from class: X.0ulY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ThreadMsgAnchorLogic threadMsgAnchorLogic = this.a;
                threadMsgAnchorLogic.isLoadingMsg = false;
                threadMsgAnchorLogic.highLightMsgAndUpdateData(false);
            }
        };
        this.threadObserver = new InterfaceC1710080uUd() { // from class: X.0ulX
            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ int getSortSeq() {
                return 0;
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onAddMembers(List list) {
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
                IConversationObserver.CC.$default$onLoadMember2(this, str, list);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onPreloadMember(Map map) {
                IConversationObserver.CC.$default$onPreloadMember(this, map);
            }

            @Override // com.bytedance.im.core.model.IConversationListObserver
            public final /* synthetic */ void onQueryConversationPage(List list, boolean z, long j, String str, TraceLog traceLog) {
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

            @Override // com.bytedance.im.core.model.IConversationListObserver
            public final /* synthetic */ void onUpdateConversation2(UpdateConversationInfo updateConversationInfo) {
                IConversationListObserver.CC.$default$onUpdateConversation2(this, updateConversationInfo);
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

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onCreateConversation(Conversation conversation) {
                this.a.dealWithThreadUpdate(conversation);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onUpdateConversation(Conversation conversation, int i) {
                this.a.dealWithThreadUpdate(conversation);
            }
        };
        this.rootMsgListener = new InterfaceC1714660uc1() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.threadmsg.ThreadMsgAnchorLogic$rootMsgListener$1
            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void newMessageArrive(List list, int i) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onLoadOlderMessage(List list) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onLoading() {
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
            public final /* synthetic */ void queryMessage(List list, String str) {
            }

            @Override // X.InterfaceC1714660uc1
            public final void onDelMessage(Message message) {
                ThreadAnchorData next;
                if (message == null) {
                    return;
                }
                Iterator<ThreadAnchorData> it = this.a.anchorDataList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(String.valueOf(next.LIZ), String.valueOf(message.getMsgId()))) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ThreadAnchorData threadAnchorData = next;
                IMModuleTag iMModuleTag = IMModuleTag.MESSAGE_ANCHOR;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dealWithRootMsgUpdate, rootMsg = ");
                sb.append(message.getMsgId());
                sb.append(", isDelete = ");
                sb.append(message.isDeleted());
                sb.append(", isRecall = ");
                sb.append(message.isRecalled());
                sb.append(", toUpdateData=");
                sb.append(threadAnchorData);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (threadAnchorData != null) {
                    threadAnchorData.LIZIZ = message;
                    threadAnchorData.LJII = ThreadAnchorData.ThreadAnchorRootMsgStatus.DELETE.getValue();
                }
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS865S0100000_34(this.a, 316));
            }

            @Override // X.InterfaceC1714660uc1
            public final void onRecallMessage(Message message) {
                ThreadAnchorData next;
                if (message == null) {
                    return;
                }
                Iterator<ThreadAnchorData> it = this.a.anchorDataList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(String.valueOf(next.LIZ), String.valueOf(message.getMsgId()))) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ThreadAnchorData threadAnchorData = next;
                IMModuleTag iMModuleTag = IMModuleTag.MESSAGE_ANCHOR;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dealWithRootMsgUpdate, rootMsg = ");
                sb.append(message.getMsgId());
                sb.append(", isDelete = ");
                sb.append(message.isDeleted());
                sb.append(", isRecall = ");
                sb.append(message.isRecalled());
                sb.append(", toUpdateData=");
                sb.append(threadAnchorData);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (threadAnchorData != null) {
                    threadAnchorData.LIZIZ = message;
                    threadAnchorData.LJII = ThreadAnchorData.ThreadAnchorRootMsgStatus.RECALLED.getValue();
                }
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS865S0100000_34(this.a, 317));
            }
        };
        this.requestRootMsgList = new CopyOnWriteArrayList<>();
    }

    public final void dealWithThreadUpdate(Conversation conversation) {
        ThreadAnchorData next;
        if (conversation != null && conversation.isThreadChat()) {
            IMModuleTag iMModuleTag = IMModuleTag.MESSAGE_ANCHOR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUpdateConversation, rootMsg = ");
            sb.append(conversation.getRootMessageId());
            sb.append("conversation = ");
            sb.append(conversation.getConversationId());
            sb.append(", unreadCount = ");
            sb.append(conversation.getUnreadCount());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            Iterator<ThreadAnchorData> it = this.anchorDataList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next.LIZ == conversation.getRootMessageId()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ThreadAnchorData threadAnchorData = next;
            if (threadAnchorData != null) {
                dealWithExistAuthorMsg(conversation, threadAnchorData);
                return;
            }
            IMModuleTag iMModuleTag2 = IMModuleTag.MESSAGE_ANCHOR;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onUpdateConversation, create rootMsg = ");
            sb2.append(conversation.getRootMessageId());
            sb2.append("conversation = ");
            sb2.append(conversation.getConversationId());
            sb2.append(", unreadCount = ");
            sb2.append(conversation.getUnreadCount());
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            Conversation conversationLJI = C1723450uqC.LIZ().LJI(Long.valueOf(conversation.getRootConversationShortId()));
            if (conversationLJI == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onUpdateConversation, rootConversation null id = ");
                sb3.append(conversation.getRootConversationShortId());
                IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb3));
                return;
            }
            long rootMessageId = conversation.getRootMessageId();
            if (this.requestRootMsgList.contains(Long.valueOf(rootMessageId))) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("onUpdateConversation, rootMessageId already msg id = ");
                sb4.append(rootMessageId);
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb4), null);
                return;
            }
            this.requestRootMsgList.add(Long.valueOf(rootMessageId));
            fetchRootMsg(conversationLJI, rootMessageId, new ALambdaS610S0200000_34(conversation, this, 10));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.bytedance.im.core.model.Message] */
    public final void tryUpdateDisplay(final long j) {
        final ThreadAnchorData targetThreadData = getTargetThreadData(this.anchorDataList);
        if (targetThreadData == null) {
            IMLog2.LJIIJ(IMModuleTag.THREAD_INFO, "tryUpdateDisplay, requestToHide", null);
            Iterator<ThreadAnchorData> it = this.anchorDataList.iterator();
            while (it.hasNext()) {
                ThreadAnchorData next = it.next();
                IMModuleTag iMModuleTag = IMModuleTag.THREAD_INFO;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryUpdateDisplay, printList, it=");
                sb.append(next);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            }
            requestToHide();
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r0 = targetThreadData.LIZIZ;
        objectRef.element = r0;
        if (r0 == 0) {
            IMModuleTag iMModuleTag2 = IMModuleTag.THREAD_INFO;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tryUpdateDisplay, nextTargetMessage = null, updateCount, messageId = ");
            sb2.append(targetThreadData.LIZ);
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            setState(new ALambdaS918S0100000_34(this, 361));
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
            MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
            long j2 = targetThreadData.LIZ;
            IRequestListener<Message> iRequestListener = new IRequestListener<Message>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.threadmsg.ThreadMsgAnchorLogic.tryUpdateDisplay.3
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    IMModuleTag iMModuleTag3 = IMModuleTag.THREAD_INFO;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("tryUpdateDisplay, nextTargetMessage = null, pullMsgByServerId onFailure ");
                    sb3.append(iMError);
                    sb3.append(", messageId = ");
                    sb3.append(targetThreadData.LIZ);
                    IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                    targetThreadData.LIZIZ(String.valueOf(iMError));
                    this.anchorSkipCacheData.add(targetThreadData);
                    MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS84S0100100_34(this, j, 1));
                }

                /* JADX WARN: Type inference failed for: r7v1, types: [T, com.bytedance.im.core.model.Message, java.lang.Object] */
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Message message) {
                    Long lValueOf;
                    Message message2 = message;
                    IMModuleTag iMModuleTag3 = IMModuleTag.THREAD_INFO;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("tryUpdateDisplay, nextTargetMessage = null, pullMsgByServerId onSuccess, orderIndex: ");
                    if (message2 != 0) {
                        lValueOf = Long.valueOf(message2.getOrderIndex());
                    } else {
                        lValueOf = null;
                    }
                    sb3.append(lValueOf);
                    sb3.append(", messageId = ");
                    sb3.append(targetThreadData.LIZ);
                    IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                    objectRef.element = message2;
                    if (message2 != 0) {
                        long j3 = j;
                        ThreadMsgAnchorLogic threadMsgAnchorLogic = this;
                        Intrinsics.checkNotNull(message2);
                        if (message2.getOrderIndex() > j3) {
                            threadMsgAnchorLogic.setState(new ALambdaS918S0100000_34(threadMsgAnchorLogic, 362));
                        } else {
                            threadMsgAnchorLogic.setState(new ALambdaS918S0100000_34(threadMsgAnchorLogic, 363));
                        }
                    }
                    if (this.checkPriorityState() != 1) {
                        this.requestToShow();
                    }
                }
            };
            messageOperatorImplLIZ.getClass();
            C20433614qh.LJIIZILJ().pullMsgByServerId(j2, conversationLJII, iRequestListener);
            return;
        }
        IMModuleTag iMModuleTag3 = IMModuleTag.THREAD_INFO;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("tryUpdateDisplay, updateCount&visible&arrowRes, messageId = ");
        sb3.append(targetThreadData.LIZ);
        IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
        T t2 = objectRef.element;
        Intrinsics.checkNotNull(t2);
        if (((Message) t2).getOrderIndex() > j) {
            setState(new ALambdaS918S0100000_34(this, 364));
        } else {
            setState(new ALambdaS918S0100000_34(this, 365));
        }
        if (checkPriorityState() == 1) {
            return;
        }
        requestToShow();
    }

    public final void highLightMsgAndUpdateData(boolean z) {
        long orderIndex;
        Long lValueOf;
        String threadId;
        Message lastMessage;
        IMModuleTag iMModuleTag = IMModuleTag.MESSAGE_ANCHOR;
        IMLog2.LJIIJ(iMModuleTag, "highLightMsgAndUpdateData, start", null);
        Integer jumpOrder = ImThreadConfigsSetting.LIZJ().getJumpOrder();
        int value = JumpOrder.THREAD_LAST_REMIND_TIME.getValue();
        if (jumpOrder != null && jumpOrder.intValue() == value) {
            IMLog2.LJIIJ(iMModuleTag, "highLightMsgAndUpdateData return, jumpOrder = THREAD_LAST_REMIND_TIME", null);
            return;
        }
        int iFindFirstVisibleItemPositionInScreen = getListUiApi().findFirstVisibleItemPositionInScreen();
        int iFindLastVisibleItemPositionInScreen = getListUiApi().findLastVisibleItemPositionInScreen();
        if (iFindFirstVisibleItemPositionInScreen != -1 && iFindLastVisibleItemPositionInScreen != -1 && iFindLastVisibleItemPositionInScreen >= iFindFirstVisibleItemPositionInScreen) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("highLightMsgAndUpdateData ");
            sb.append(iFindFirstVisibleItemPositionInScreen);
            sb.append(", last: ");
            sb.append(iFindLastVisibleItemPositionInScreen);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
            if (conversationLJII != null && (lastMessage = conversationLJII.getLastMessage()) != null) {
                orderIndex = lastMessage.getOrderIndex();
            } else {
                orderIndex = Long.MAX_VALUE;
            }
            if (iFindFirstVisibleItemPositionInScreen <= iFindLastVisibleItemPositionInScreen) {
                while (true) {
                    Message messageByItemPositionInAdapter = getListLogicApi().getMessageByItemPositionInAdapter(iFindFirstVisibleItemPositionInScreen);
                    if (messageByItemPositionInAdapter != null) {
                        orderIndex = messageByItemPositionInAdapter.getOrderIndex();
                    }
                    if (CollectionsKt___CollectionsKt.contains(this.unreadRootMessageList, messageByItemPositionInAdapter)) {
                        IMModuleTag iMModuleTag2 = IMModuleTag.MESSAGE_ANCHOR;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("highLightMsgAndUpdateData msgId:");
                        if (messageByItemPositionInAdapter != null) {
                            lValueOf = Long.valueOf(messageByItemPositionInAdapter.getMsgId());
                        } else {
                            lValueOf = null;
                        }
                        sb2.append(lValueOf);
                        sb2.append(", threadId:");
                        if (messageByItemPositionInAdapter != null) {
                            threadId = messageByItemPositionInAdapter.getThreadId();
                        } else {
                            threadId = null;
                        }
                        sb2.append(threadId);
                        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                        getListUiApi().highLightViewHolderByPosition(iFindFirstVisibleItemPositionInScreen);
                        CollectionsKt__MutableCollectionsKt.removeAll((List) this.unreadRootMessageList, (Function1) new ALambdaS888S0100000_4(messageByItemPositionInAdapter, 263));
                    }
                    if (iFindFirstVisibleItemPositionInScreen == iFindLastVisibleItemPositionInScreen) {
                        break;
                    } else {
                        iFindFirstVisibleItemPositionInScreen++;
                    }
                }
            }
            if (z && this.targetMessage != null) {
                boolean zRemoveAll = CollectionsKt__MutableCollectionsKt.removeAll((List) this.unreadRootMessageList, (Function1) new ALambdaS896S0100000_12(this, 374));
                IMModuleTag iMModuleTag3 = IMModuleTag.THREAD_INFO;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("highLightMsgAndUpdateData remove result: ");
                sb3.append(zRemoveAll);
                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
            }
            IMModuleTag iMModuleTag4 = IMModuleTag.MESSAGE_ANCHOR;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("highLightMsgAndUpdateData unreadRootMessageList:");
            sb4.append(this.unreadRootMessageList.size());
            IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb4), null);
            if (this.unreadRootMessageList.size() <= 0) {
                requestToHide();
                return;
            } else if (this.unreadRootMessageList.get(0).getOrderIndex() > orderIndex) {
                setState(new ALambdaS918S0100000_34(this, 359));
                return;
            } else {
                setState(new ALambdaS918S0100000_34(this, 360));
                return;
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("highLightMsgAndUpdateData error first: ");
        sb5.append(iFindFirstVisibleItemPositionInScreen);
        sb5.append(", last: ");
        sb5.append(iFindLastVisibleItemPositionInScreen);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb5));
    }

    public final void onJumpSpecifiedMsgFinished(Message message, boolean z) {
        ThreadAnchorData next;
        Conversation conversation;
        this.isLoadingMsg = false;
        Iterator<ThreadAnchorData> it = this.anchorDataList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.LIZ == message.getMsgId()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ThreadAnchorData threadAnchorData = next;
        if (threadAnchorData != null) {
            IMModuleTag iMModuleTag = IMModuleTag.MESSAGE_ANCHOR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("markConsumed msgId: ");
            sb.append(threadAnchorData.LIZ);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            threadAnchorData.LJFF = Long.valueOf(threadAnchorData.LIZJ.getLastMessageCreateTime());
        }
        this.anchorSkipCacheData.clear();
        this.preOrderIndex = message.getOrderIndex();
        if (z && threadAnchorData != null && (conversation = threadAnchorData.LIZJ) != null) {
            turnToThreadDetailPage(message, conversation);
        }
        tryUpdateDisplay(this.preOrderIndex);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void dealWithExistAuthorMsg(com.bytedance.im.core.model.Conversation r7, com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.threadmsg.ThreadAnchorData r8) {
        /*
            r6 = this;
            java.lang.Long r0 = r8.LIZLLL
            long r4 = r7.getUnreadDemoteTime()
            r3 = 1
            if (r0 == 0) goto L9d
            long r1 = r0.longValue()
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 != 0) goto L9d
            java.lang.Integer r0 = r8.LJ
            int r1 = r7.getThreadImportantUnreadBadgeCount()
            if (r0 == 0) goto L9d
            int r0 = r0.intValue()
            if (r0 != r1) goto L9d
            r4 = 0
        L20:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.MESSAGE_ANCHOR
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onUpdateConversation, update, needUpdateUI = "
            r5.append(r0)
            r5.append(r4)
            java.lang.String r0 = ", updataTime = "
            r5.append(r0)
            long r0 = r7.getUnreadDemoteTime()
            r5.append(r0)
            java.lang.String r0 = ",rootMsg = "
            r5.append(r0)
            long r0 = r7.getRootMessageId()
            r5.append(r0)
            java.lang.String r0 = "conversation = "
            r5.append(r0)
            java.lang.String r0 = r7.getConversationId()
            r5.append(r0)
            java.lang.String r0 = ", unreadCount = "
            r5.append(r0)
            long r0 = r7.getUnreadCount()
            r5.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r5)
            r0 = 0
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r1, r0)
            if (r4 == 0) goto L9c
            r8.LIZJ = r7
            int r0 = r7.getThreadImportantUnreadBadgeCount()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r8.LJ = r0
            long r0 = r7.getUnreadDemoteTime()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r8.LIZLLL = r0
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.threadmsg.ThreadAnchorData> r2 = r6.anchorDataList
            int r0 = r2.size()
            if (r0 <= r3) goto L90
            Y.AComparatorS72S0000000_19 r1 = new Y.AComparatorS72S0000000_19
            r0 = 38
            r1.<init>(r0)
            kotlin.collections.CollectionsKt.sortWith(r2, r1)
        L90:
            r2 = 0
            kotlin.jvm.internal.ALambdaS865S0100000_34 r1 = new kotlin.jvm.internal.ALambdaS865S0100000_34
            r0 = 315(0x13b, float:4.41E-43)
            r1.<init>(r6, r0)
            com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt.runOnUiThread(r6, r2, r1)
        L9c:
            return
        L9d:
            r4 = 1
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.threadmsg.ThreadMsgAnchorLogic.dealWithExistAuthorMsg(com.bytedance.im.core.model.Conversation, com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.threadmsg.ThreadAnchorData):void");
    }

    private final void turnToThreadDetailPage(Message message, Conversation conversation) {
        String conversationId;
        IMModuleTag iMModuleTag = IMModuleTag.THREAD_INFO;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Anchor Auto jump threadId:");
        sb.append(conversation.getConversationId());
        sb.append(", threadShortId:");
        sb.append(conversation.getConversationShortId());
        sb.append(", UnreadBadgeCount:");
        sb.append(conversation.getThreadImportantUnreadBadgeCount());
        sb.append(' ');
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        Context context = (Context) getInjectionAware().get(Context.class, null);
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeThread.getIntValue());
        c0lkr.LIZLLL = conversation.getConversationId();
        c0lkr.LJII = "thread_anchor";
        c0lkr.LJI = "chat";
        SessionInfo sessionInfo = this.sessionInfo;
        if (sessionInfo == null || (conversationId = sessionInfo.getConversationId()) == null) {
            conversationId = "";
        }
        String uuid = message.getUuid();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
        c0lkr.LJ = new ThreadInfo(String.valueOf(message.getMsgId()), uuid, Long.valueOf(message.getConversationShortId()), conversationId, Integer.valueOf(message.getMsgType()));
        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        businessExtra.setEnterFromEnum(42);
        businessExtra.setRightSlideIn(true);
        c0lkr.LJIIIIZZ = businessExtra;
        iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
    }

    private final void fetchRootMsg(final Conversation conversation, final long j, final Function2<? super Boolean, ? super Message, Unit> function2) {
        C1745320vPT.LIZ().LJFF(j, conversation, new IRequestListener<Message>() { // from class: X.0JiN
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                this.a.requestRootMsgList.remove(Long.valueOf(j));
                IMModuleTag iMModuleTag = IMModuleTag.MESSAGE_ANCHOR;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUpdateConversation, create onFailure, error = ");
                sb.append(iMError);
                sb.append(", rootMsg = ");
                sb.append(j);
                sb.append("conversation = ");
                sb.append(conversation.getConversationId());
                sb.append(", unreadCount = ");
                sb.append(conversation.getUnreadCount());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                Function2<Boolean, Message, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(Boolean.FALSE, null);
                }
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Message message) {
                this.a.requestRootMsgList.remove(Long.valueOf(j));
                IMModuleTag iMModuleTag = IMModuleTag.MESSAGE_ANCHOR;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUpdateConversation, fetchRootMsg succeed, rootMsg = ");
                sb.append(j);
                sb.append("conversation = ");
                sb.append(conversation.getConversationId());
                sb.append(", unreadCount = ");
                sb.append(conversation.getUnreadCount());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                Function2<Boolean, Message, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(Boolean.TRUE, message);
                }
            }
        });
    }
}
