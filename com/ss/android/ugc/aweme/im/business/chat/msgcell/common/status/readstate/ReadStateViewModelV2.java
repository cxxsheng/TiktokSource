package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate;

import X.AbstractC1714740uc9;
import X.C1706890uPU;
import X.C1706920uPX;
import X.C1710990uW6;
import X.C1711000uW7;
import X.C1711020uW9;
import X.C1711050uWC;
import X.C1723450uqC;
import X.C785140UkH;
import X.InterfaceC1713580uaH;
import X.InterfaceC1714660uc1;
import X.InterfaceC282500AvV;
import android.util.Pair;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.MessageReadStatusModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate.ReadStateMarkStrategy;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.WsDependImpl;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* loaded from: classes29.dex */
public final class ReadStateViewModelV2 extends ViewModel implements InterfaceC282500AvV {
    public static final /* synthetic */ int k = 0;
    public SessionInfo b;
    public AbstractC1714740uc9 c;
    public ChatListLogic d;
    public long e;
    public C1710990uW6 g;
    public Job h;
    public Job i;
    public Job j;
    public final C1706890uPU a = new C1706890uPU();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(390));

    @Override // X.InterfaceC282500AvV
    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        C1711020uW9.onCreate(this);
    }

    @Override // X.InterfaceC282500AvV
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        C1711020uW9.onDestroy(this);
    }

    @Override // X.InterfaceC282500AvV
    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        C1711020uW9.onPause(this);
    }

    @Override // X.InterfaceC282500AvV
    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart() {
        C1711020uW9.onStart(this);
    }

    public final C1706920uPX Yk1() {
        C1706920uPX value = this.a.getValue();
        if (value == null) {
            return new C1706920uPX(null, null, null, 15);
        }
        return value;
    }

    @Override // X.InterfaceC282500AvV
    public final void onResume() {
        IMLog2.LJIIJ(IMModuleTag.READ_STATE_REFACTOR, "VM onResume", null);
        dl1(Yk1().LIZ, true);
        C1711020uW9.onResume(this);
    }

    @Override // X.InterfaceC282500AvV
    public final void onStop() {
        Job job = this.h;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.i;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        Job job3 = this.j;
        if (job3 != null) {
            Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        C1711020uW9.onStop(this);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        IMLog2.LJIIJ(IMModuleTag.READ_STATE_REFACTOR, "VM onclear", null);
        super.onCleared();
        AbstractC1714740uc9 abstractC1714740uc9 = ((C1711050uWC) this.f.getValue()).LIZ;
        if (abstractC1714740uc9 != null) {
            abstractC1714740uc9.LJIL(null);
        }
        Job job = this.h;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.i;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        Job job3 = this.j;
        if (job3 != null) {
            Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
    }

    public final boolean al1(Message message) {
        String uuid;
        if (message == null) {
            return false;
        }
        String uuid2 = message.getUuid();
        Message message2 = Yk1().LIZ;
        if (message2 != null) {
            uuid = message2.getUuid();
        } else {
            uuid = null;
        }
        return Intrinsics.areEqual(uuid2, uuid);
    }

    public final void el1(Message message, boolean z) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (z) {
            Job job = this.j;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.j = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ReadStateViewModelV2$syncLocal$1(this, message, null), 3, null);
            return;
        }
        dl1(message, false);
    }

    public final void Zk1(String source, final Function1<? super List<? extends IMMember>, Unit> callback) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(callback, "callback");
        SessionInfo sessionInfo = this.b;
        if (sessionInfo != null) {
            String conversationId = sessionInfo.getConversationId();
            final ArrayList arrayList = new ArrayList();
            final AtomicInteger atomicInteger = new AtomicInteger(Yk1().LIZIZ.size());
            IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getGroupMemberNew before size ");
            sb.append(Yk1().LIZIZ.size());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            Iterator<T> it = Yk1().LIZIZ.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                GroupMemberManager.LJIILL(jLongValue, new Function1<IMMember, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate.ReadStateViewModelV2$getIMMemberList$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(IMMember iMMember) {
                        IMMember iMMember2 = iMMember;
                        IMModuleTag iMModuleTag2 = IMModuleTag.READ_STATE_REFACTOR;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("getGroupMemberNew ");
                        sb2.append(iMMember2);
                        sb2.append(' ');
                        sb2.append(ThreadMethodProxy.currentThread());
                        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                        if (iMMember2 != null) {
                            arrayList.add(iMMember2);
                        }
                        if (atomicInteger.decrementAndGet() == 0) {
                            callback.invoke(arrayList);
                        }
                        return Unit.INSTANCE;
                    }
                }, conversationId, source);
            }
        }
    }

    public final void bl1(C1706920uPX newReadState, boolean z) {
        Message message;
        IMUser singleChatFromUser;
        String uid;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(newReadState, "newReadState");
        this.a.setValue(newReadState);
        if (!z || (message = Yk1().LIZ) == null) {
            return;
        }
        SessionInfo sessionInfo = this.b;
        if (sessionInfo != null && sessionInfo.isGroupChat()) {
            EventBusWrapper.post(new C785140UkH(Yk1().LIZIZ, message));
            return;
        }
        SessionInfo sessionInfo2 = this.b;
        if (sessionInfo2 == null || !sessionInfo2.isSingleChat()) {
            return;
        }
        if (Yk1().LIZIZ() == 12) {
            SessionInfo sessionInfo3 = this.b;
            if (sessionInfo3 == null || (singleChatFromUser = sessionInfo3.getSingleChatFromUser()) == null || (uid = singleChatFromUser.getUid()) == null || (lValueOf = Long.valueOf(Long.parseLong(uid))) == null) {
                return;
            }
            EventBusWrapper.post(new C785140UkH(CollectionsKt__CollectionsJVMKt.listOf(lValueOf), message));
            return;
        }
        EventBusWrapper.post(new C785140UkH(CollectionsKt__CollectionsKt.emptyList(), message));
    }

    public final void dl1(Message message, boolean z) {
        SessionInfo sessionInfo;
        Message message2;
        AbstractC1714740uc9 abstractC1714740uc9;
        if (message == null || (sessionInfo = this.b) == null) {
            return;
        }
        if (sessionInfo.getSelectMsgType() == 1) {
            IMLog2.LIZ(IMModuleTag.READ_STATE_REFACTOR, " msg report page ", null);
            return;
        }
        if (CommonExtKt.LJJJI(message)) {
            return;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
        if (conversationLJII == null || !conversationLJII.isMember()) {
            IMLog2.LIZ(IMModuleTag.READ_STATE_REFACTOR, " has leave group chat ", null);
        }
        IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sync net real inner ");
        sb.append(z);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (al1(message) && (message2 = Yk1().LIZ) != null && (abstractC1714740uc9 = this.c) != null) {
            abstractC1714740uc9.LJ(message2, z, new C1711000uW7(this, message));
        }
    }

    public final void fl1(long j, Message message, boolean z) {
        if (message == null) {
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sync net delay ");
        sb.append(j);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (z) {
            Job job = this.h;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.h = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ReadStateViewModelV2$syncNet$1(j, this, message, null), 3, null);
            return;
        }
        Job job2 = this.i;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.i = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ReadStateViewModelV2$syncNet$2(j, this, message, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0uW5] */
    public final void cl1(SessionInfo sessionInfo, AbstractC1714740uc9 messageModel, final AdapterController<Message> adapterController, ChatListLogic listApi, LifecycleOwner lifecycleOwner, MessageReadStatusModel messageReadStatusModel) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(messageModel, "messageModel");
        Intrinsics.checkNotNullParameter(adapterController, "adapterController");
        Intrinsics.checkNotNullParameter(listApi, "listApi");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.b = sessionInfo;
        this.c = messageModel;
        this.d = listApi;
        final C1711050uWC c1711050uWC = (C1711050uWC) this.f.getValue();
        final C1710990uW6 c1710990uW6 = new C1710990uW6(this, messageReadStatusModel, messageModel);
        this.g = c1710990uW6;
        c1711050uWC.getClass();
        c1711050uWC.LIZJ.add(c1710990uW6);
        ReadStateMarkStrategy readStateMarkStrategy = new ReadStateMarkStrategy(messageModel.LIZIZ());
        QmiHandler.setName2(readStateMarkStrategy, "MsgLifeCycleAdapter_setUp");
        final ReadStateMarkStrategy readStateMarkStrategy2 = readStateMarkStrategy;
        readStateMarkStrategy2.getClass();
        adapterController.LJ(new InterfaceC1713580uaH() { // from class: X.0uWB
            @Override // X.InterfaceC1713580uaH
            public final void uD(Message message) {
            }

            @Override // X.InterfaceC1713580uaH
            public final void Vp0() {
                IMLog2.LJIIJ(IMModuleTag.READ_STATE_REFACTOR, "mark onNewestMessageVisible ", null);
                readStateMarkStrategy2.sendEmptyMessageDelayed(1001, 1000L);
            }
        });
        listApi.registerMessageListener(new InterfaceC1714660uc1() { // from class: X.0uWD
            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onDelMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onLoadOlderMessage(List list) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onLoading() {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onRecallMessage(Message message) {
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
            public final void onSendMessage(Message message) {
                ReadStateMarkStrategy readStateMarkStrategy3 = readStateMarkStrategy2;
                readStateMarkStrategy3.s = true;
                readStateMarkStrategy3.sendEmptyMessageDelayed(1001, 2000L);
            }

            @Override // X.InterfaceC1714660uc1
            public final void newMessageArrive(List<Message> list, int i) {
                ReadStateMarkStrategy readStateMarkStrategy3 = readStateMarkStrategy2;
                readStateMarkStrategy3.s = true;
                readStateMarkStrategy3.sendEmptyMessageDelayed(1001, 2000L);
            }
        }, false);
        lifecycleOwner.getLifecycle().addObserver(readStateMarkStrategy2);
        c1711050uWC.LIZIZ = readStateMarkStrategy2;
        c1711050uWC.LIZ = messageModel;
        adapterController.LJ(new InterfaceC1713580uaH() { // from class: X.0uNV
            @Override // X.InterfaceC1713580uaH
            public final void Vp0() {
            }

            @Override // X.InterfaceC1713580uaH
            public final void uD(Message message) {
                IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSelfNewestMessageVisible ");
                sb.append(Long.valueOf(message.getMsgId()));
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (message.isSelf() && !ArraysKt___ArraysKt.contains(C1706850uPQ.LIZ, Integer.valueOf(message.getMsgType())) && !C1706850uPQ.LJ(message)) {
                    c1710990uW6.LIZJ(3, message);
                }
            }
        });
        listApi.registerMessageListener(new InterfaceC1714660uc1() { // from class: X.0uW3
            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onLoading() {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
            }

            @Override // X.InterfaceC1714660uc1
            public final void onRecallMessage(Message message) {
                Message messageLIZ = LIZ(CollectionsKt__CollectionsKt.emptyList());
                if (messageLIZ == null) {
                    return;
                }
                IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRecallMessage lastMsg = ");
                sb.append(messageLIZ.getMsgId());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                Iterator<InterfaceC1710970uW4> it = c1711050uWC.LIZJ.iterator();
                while (it.hasNext()) {
                    it.next().LIZJ(1, messageLIZ);
                }
            }

            public final Message LIZ(List<Message> list) {
                if (!list.isEmpty()) {
                    return C1706850uPQ.LIZIZ(list);
                }
                int iLJIJI = adapterController.LJIJI(AdapterController.TypeEnum.IN_MEMORY);
                for (int i = 0; i < iLJIJI; i++) {
                    Message messageLJIILL = adapterController.LJIILL(i, AdapterController.TypeEnum.IN_MEMORY);
                    if (messageLJIILL.isSelf() && !messageLJIILL.isDeleted() && !ArraysKt___ArraysKt.contains(C1706850uPQ.LIZ, Integer.valueOf(messageLJIILL.getMsgType())) && !C1706850uPQ.LJ(messageLJIILL)) {
                        return messageLJIILL;
                    }
                }
                return null;
            }

            @Override // X.InterfaceC1714660uc1
            public final void onDelMessage(Message message) {
                IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
                IMLog2.LJIIJ(iMModuleTag, "onDelMessage ", null);
                Message messageLIZ = LIZ(CollectionsKt__CollectionsKt.emptyList());
                if (messageLIZ == null) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDelMessage lastMsg = ");
                sb.append(messageLIZ.getMsgId());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                Iterator<InterfaceC1710970uW4> it = c1711050uWC.LIZJ.iterator();
                while (it.hasNext()) {
                    it.next().LIZJ(0, messageLIZ);
                }
            }

            @Override // X.InterfaceC1714660uc1
            public final void onLoadOlderMessage(List<Message> list) {
                IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
                IMLog2.LJIIJ(iMModuleTag, "onLoadOlderMessage ", null);
                if (list == null) {
                    list = CollectionsKt__CollectionsKt.emptyList();
                }
                Message messageLIZ = LIZ(list);
                if (messageLIZ == null) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLoadOlderMessage end lastMsg id = ");
                sb.append(messageLIZ.getMsgId());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                Iterator<InterfaceC1710970uW4> it = c1711050uWC.LIZJ.iterator();
                while (it.hasNext()) {
                    it.next().LIZJ(5, messageLIZ);
                }
            }

            @Override // X.InterfaceC1714660uc1
            public final void onSendMessage(Message message) {
                Integer numValueOf;
                IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSend message ");
                if (message != null) {
                    numValueOf = Integer.valueOf(message.getMsgStatus());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (message != null && message.isSelf() && !ArraysKt___ArraysKt.contains(C1706850uPQ.LIZ, Integer.valueOf(message.getMsgType())) && !C1706850uPQ.LJ(message)) {
                    if (CommonExtKt.LJJJJIZL(message)) {
                        Iterator<InterfaceC1710970uW4> it = c1711050uWC.LIZJ.iterator();
                        while (it.hasNext()) {
                            it.next().LIZIZ(message, true);
                        }
                    } else {
                        Iterator<InterfaceC1710970uW4> it2 = c1711050uWC.LIZJ.iterator();
                        while (it2.hasNext()) {
                            it2.next().LIZJ(4, message);
                        }
                    }
                }
            }

            @Override // X.InterfaceC1714660uc1
            public final void onUpdateMessage(List<Message> list) {
                Object next;
                IMLog2.LJIIJ(IMModuleTag.READ_STATE_REFACTOR, "onUpMsg", null);
                Message messageLIZ = LIZ(CollectionsKt__CollectionsKt.emptyList());
                if (messageLIZ != null && list != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((Message) next).getMsgId() == messageLIZ.getMsgId()) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    Message message = (Message) next;
                    if (message != null) {
                        IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onUpMsg local ");
                        sb.append(messageLIZ.getMsgId());
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        Iterator<InterfaceC1710970uW4> it2 = c1711050uWC.LIZJ.iterator();
                        while (it2.hasNext()) {
                            it2.next().LIZLLL(message);
                        }
                    }
                }
            }

            @Override // X.InterfaceC1714660uc1
            public final void newMessageArrive(List<Message> list, int i) {
                IMLog2.LJIIJ(IMModuleTag.READ_STATE_REFACTOR, "onGetMsg ", null);
                C20437814rN.LJII();
                if (!WsDependImpl.a.LIZLLL()) {
                    onUpdateMessage(list);
                }
            }

            @Override // X.InterfaceC1714660uc1
            public final void queryMessage(List<Message> list, String str) {
                IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
                IMLog2.LJIIJ(iMModuleTag, "onQueryMessage ", null);
                if (list == null) {
                    list = CollectionsKt__CollectionsKt.emptyList();
                }
                Message messageLIZ = LIZ(list);
                if (messageLIZ == null) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onQueryMessage end lastMsg id = ");
                sb.append(messageLIZ.getMsgId());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                Iterator<InterfaceC1710970uW4> it = c1711050uWC.LIZJ.iterator();
                while (it.hasNext()) {
                    it.next().LIZJ(2, messageLIZ);
                }
            }
        }, false);
        messageModel.LJIL(new IRequestListener<Pair<String, Pair<List<? extends Long>, List<? extends Long>>>>() { // from class: X.0uW5
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Pair<String, Pair<List<? extends Long>, List<? extends Long>>> pair) {
                Pair<String, Pair<List<? extends Long>, List<? extends Long>>> pair2 = pair;
                IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ws result: ");
                sb.append(pair2);
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (pair2 != null) {
                    String str = (String) pair2.first;
                    List listEmptyList = (List) ((Pair) pair2.second).first;
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    List listEmptyList2 = (List) ((Pair) pair2.second).second;
                    if (listEmptyList2 == null) {
                        listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    for (InterfaceC1710970uW4 interfaceC1710970uW4 : c1711050uWC.LIZJ) {
                        Intrinsics.checkNotNull(str);
                        interfaceC1710970uW4.LIZ(str, "from_p2p", listEmptyList, listEmptyList2);
                    }
                }
            }
        });
        lifecycleOwner.getLifecycle().addObserver(this);
    }
}
