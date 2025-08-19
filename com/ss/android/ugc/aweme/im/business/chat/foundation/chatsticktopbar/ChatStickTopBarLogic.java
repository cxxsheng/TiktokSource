package com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar;

import X.C1319904zK;
import X.C1723450uqC;
import X.C1726050uuO;
import X.C1731290v2q;
import X.C1753030vbu;
import X.C1753230vcE;
import X.C1754270vdu;
import X.C1848800y6N;
import X.C20433414qf;
import Y.AConsumerS96S0100000_8;
import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.NewTopMsgServiceLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.FloatingBarCloseEvent;
import com.ss.android.ugc.aweme.im.service.model.FloatingBarItemEvent;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBar;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedPriorityLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS610S0200000_34;
import kotlin.jvm.internal.ALambdaS83S0201000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class ChatStickTopBarLogic extends NestedPriorityLogic<C1753230vcE> implements ChatStickTopBarApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final int MAX_SHOW;
    public final MutableLiveData<C1753230vcE> _exposureStateLiveData;
    public final Set<Integer> blackSet;
    public final Lazy conversation$delegate;
    public final LiveData<C1753230vcE> exposureStateLiveData;
    public final ReadOnlyProperty generalFloatBarServiceLogic$delegate;
    public final ReadOnlyProperty newTopMsgServiceLogic$delegate;
    public final SessionInfo sessionInfo;

    public final Set<Integer> getBlackSet() {
        return this.blackSet;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarApi
    public LiveData<C1753230vcE> getExposureStateLiveData() {
        return this.exposureStateLiveData;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    public final void sendDebugDumpInfo() {
        C1754270vdu.LJFF().LJJIIJ();
    }

    private final NewTopMsgServiceLogic getNewTopMsgServiceLogic() {
        return (NewTopMsgServiceLogic) this.newTopMsgServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarApi
    public void close() {
        NoticeSessionUtilsKt.LJ(100L, new ALambdaS865S0100000_34(this, 387));
    }

    public final void expand() {
        NoticeSessionUtilsKt.LJ(100L, new ALambdaS865S0100000_34(this, 389));
    }

    public final Conversation getConversation() {
        return (Conversation) this.conversation$delegate.getValue();
    }

    public final ChatStickTopBarServiceApi getGeneralFloatBarServiceLogic() {
        return (ChatStickTopBarServiceApi) this.generalFloatBarServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        setState(AFLambdaS392S0000000_34.get$arr$(130));
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        setState(AFLambdaS392S0000000_34.get$arr$(131));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChatStickTopBarLogic.class, "generalFloatBarServiceLogic", "getGeneralFloatBarServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/foundation/chatsticktopbar/ChatStickTopBarServiceApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ChatStickTopBarLogic.class, "newTopMsgServiceLogic", "getNewTopMsgServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/topmsg/NewTopMsgServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        LiveData<List<GeneralFloatingBar>> barList;
        super.onCreate();
        EventBusWrapper.register(this);
        ChatStickTopBarServiceApi generalFloatBarServiceLogic = getGeneralFloatBarServiceLogic();
        if (generalFloatBarServiceLogic != null && (barList = generalFloatBarServiceLogic.getBarList()) != null) {
            barList.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1319904zK(new ALambdaS918S0100000_34(this, 488)));
        }
    }

    private final PriorityChatStickTopBarModel generatePriorityFloatingBarModel(GeneralFloatingBar generalFloatingBar) {
        return new PriorityChatStickTopBarModel(generalFloatingBar);
    }

    public final void checkShouldShow(PriorityQueue<PriorityChatStickTopBarModel> priorityQueue) {
        if (priorityQueue != null && !priorityQueue.isEmpty()) {
            requestToShow();
        } else {
            requestToHide();
        }
    }

    @Subscribe
    public final void listenEventBusClose(FloatingBarCloseEvent floatingBarCloseEvent) {
        Intrinsics.checkNotNullParameter(floatingBarCloseEvent, "floatingBarCloseEvent");
        close();
    }

    public final void doGlobalRemove(GeneralFloatingBar generalFloatingBar) {
        LifecycleOwner lifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        if (generalFloatingBar == null || generalFloatingBar.getBarId() == null || (lifecycleOwner = ContextExtKt.getLifecycleOwner((Context) getInjectionAware().get(Context.class, null))) == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(generalFloatingBar, null), 2, null);
    }

    public final void doLocalCancel(GeneralFloatingBar generalFloatingBar) {
        String conversationId;
        long conversationShortId;
        if (generalFloatingBar != null && generalFloatingBar.getBarId() != null) {
            ChatStickTopBarServiceApi generalFloatBarServiceLogic = getGeneralFloatBarServiceLogic();
            if (generalFloatBarServiceLogic != null) {
                generalFloatBarServiceLogic.doLocalCancel(generalFloatingBar.getBarId());
            }
            Conversation conversation = getConversation();
            if (conversation != null) {
                conversationId = conversation.getConversationId();
            } else {
                conversationId = null;
            }
            EventBusWrapper.post(new FloatingBarItemEvent(conversationId, 1, generalFloatingBar));
            Conversation conversation2 = getConversation();
            if (conversation2 != null) {
                conversationShortId = conversation2.getConversationShortId();
            } else {
                conversationShortId = 0;
            }
            C1753030vbu.LIZ(3, conversationShortId, generalFloatingBar.getBarId());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarApi
    public void removeGlobal(String str) {
        PriorityQueue<PriorityChatStickTopBarModel> priorityQueue;
        PriorityChatStickTopBarModel next;
        if (str == null) {
            return;
        }
        C1753230vcE c1753230vcE = (C1753230vcE) getState();
        GeneralFloatingBar originModel = null;
        if (c1753230vcE != null && (priorityQueue = c1753230vcE.g) != null) {
            Iterator<PriorityChatStickTopBarModel> it = priorityQueue.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(str, next.getOriginModel().getBarId())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            PriorityChatStickTopBarModel priorityChatStickTopBarModel = next;
            if (priorityChatStickTopBarModel != null) {
                originModel = priorityChatStickTopBarModel.getOriginModel();
            }
        }
        doGlobalRemove(originModel);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatStickTopBarLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        MutableLiveData<C1753230vcE> mutableLiveData = new MutableLiveData<>();
        this._exposureStateLiveData = mutableLiveData;
        this.exposureStateLiveData = mutableLiveData;
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.conversation$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 388));
        this.generalFloatBarServiceLogic$delegate = getInjectionAware().LJI(this, ChatStickTopBarServiceApi.class, null);
        this.newTopMsgServiceLogic$delegate = getInjectionAware().LJI(this, NewTopMsgServiceLogic.class, null);
        this.blackSet = SetsKt__SetsKt.setOf((Object[]) new Integer[]{2, 3, 6});
        this.MAX_SHOW = 8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onFloatingBarUpdate(GeneralFloatingBar newModel) {
        PriorityQueue<PriorityChatStickTopBarModel> priorityQueue;
        Intrinsics.checkNotNullParameter(newModel, "newModel");
        C1753230vcE c1753230vcE = (C1753230vcE) getState();
        if (c1753230vcE == null || (priorityQueue = c1753230vcE.g) == null) {
            priorityQueue = new PriorityQueue<>();
        }
        CollectionsKt__MutableCollectionsKt.removeAll(priorityQueue, new ALambdaS918S0100000_34(newModel, 489));
        PriorityChatStickTopBarModel priorityChatStickTopBarModelGeneratePriorityFloatingBarModel = generatePriorityFloatingBarModel(newModel);
        priorityQueue.offer(priorityChatStickTopBarModelGeneratePriorityFloatingBarModel);
        PriorityQueue priorityQueue2 = new PriorityQueue((PriorityQueue) priorityQueue);
        setState(new ALambdaS507S0200000_34(priorityChatStickTopBarModelGeneratePriorityFloatingBarModel, (PriorityChatStickTopBarModel) priorityQueue2, (PriorityQueue<PriorityChatStickTopBarModel>) 56)).LIZ(new ALambdaS610S0200000_34(this, (ChatStickTopBarLogic) priorityQueue2, (PriorityQueue<PriorityChatStickTopBarModel>) 20));
        this._exposureStateLiveData.setValue(getState());
        IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFloatingBarUpdate,changeOne = (0 to ");
        sb.append(priorityChatStickTopBarModelGeneratePriorityFloatingBarModel.getType());
        sb.append(",floatingBarList.size = ");
        sb.append(priorityQueue2.size());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarLogic$doGlobalRemove$1", f = "ChatStickTopBarLogic.kt", i = {}, l = {249}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarLogic$doGlobalRemove$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ GeneralFloatingBar $barModel;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(GeneralFloatingBar generalFloatingBar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$barModel = generalFloatingBar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = ChatStickTopBarLogic.this.new AnonymousClass1(this.$barModel, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            long conversationShortId;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            String conversationId = null;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new ChatStickTopBarLogic$doGlobalRemove$1$success$1(ChatStickTopBarLogic.this, this.$barModel, null), 3, null);
                this.label = 1;
                obj = deferredAsync$default.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (Intrinsics.areEqual(obj, Boxing.boxBoolean(true))) {
                ChatStickTopBarServiceApi generalFloatBarServiceLogic = ChatStickTopBarLogic.this.getGeneralFloatBarServiceLogic();
                if (generalFloatBarServiceLogic != null) {
                    generalFloatBarServiceLogic.deleteLocalCancelRecord(this.$barModel.getBarId());
                }
                IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doGlobalRemove success, barId: ");
                sb.append(this.$barModel.getBarId());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                Conversation conversation = ChatStickTopBarLogic.this.getConversation();
                if (conversation != null) {
                    conversationId = conversation.getConversationId();
                }
                EventBusWrapper.post(new FloatingBarItemEvent(conversationId, 2, this.$barModel));
            } else if (!Intrinsics.areEqual(obj, Boxing.boxBoolean(false))) {
                Conversation conversation2 = ChatStickTopBarLogic.this.getConversation();
                if (conversation2 != null) {
                    conversationShortId = conversation2.getConversationShortId();
                } else {
                    conversationShortId = 0;
                }
                CommonNetApiUtil.LIZ.updateFloatingBar(conversationShortId, this.$barModel.getBarId(), 4).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS96S0100000_8(new ALambdaS481S0200000_8(ChatStickTopBarLogic.this, this.$barModel, 53), 5), new AConsumerS96S0100000_8(new ALambdaS892S0100000_8(this.$barModel, 184), 5));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void logShowItems(int i) {
        PriorityQueue<PriorityChatStickTopBarModel> priorityQueue;
        String conversationId;
        C1753230vcE c1753230vcE = (C1753230vcE) getState();
        if (c1753230vcE == null || (priorityQueue = c1753230vcE.g) == null) {
            priorityQueue = new PriorityQueue<>();
        }
        List listSubList = CollectionsKt___CollectionsKt.sorted(priorityQueue).subList(0, Math.min(this.MAX_SHOW, priorityQueue.size()));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSubList, 10));
        Iterator it = listSubList.iterator();
        while (it.hasNext()) {
            arrayList.add(((PriorityChatStickTopBarModel) it.next()).getOriginModel());
        }
        List<GeneralFloatingBar> list = CollectionsKt___CollectionsKt.toList(arrayList);
        if (i == 0) {
            C1848800y6N.LJLLL(getConversation(), null, i, null);
            return;
        }
        for (GeneralFloatingBar generalFloatingBar : list) {
            if (generalFloatingBar.getBarType() == 104) {
                logShowFloatingBannerNew(getConversation(), generalFloatingBar, i);
            } else {
                C1848800y6N.LJLLL(getConversation(), generalFloatingBar, i, null);
            }
            Conversation conversation = getConversation();
            if (conversation != null) {
                conversationId = conversation.getConversationId();
            } else {
                conversationId = null;
            }
            EventBusWrapper.post(new FloatingBarItemEvent(conversationId, 4, generalFloatingBar));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onFloatingBarGone(GeneralFloatingBar generalFloatingBar) {
        PriorityQueue<PriorityChatStickTopBarModel> priorityQueue;
        C1753230vcE c1753230vcE = (C1753230vcE) getState();
        if (c1753230vcE == null || (priorityQueue = c1753230vcE.g) == null) {
            priorityQueue = new PriorityQueue<>();
        }
        PriorityChatStickTopBarModel priorityChatStickTopBarModelGeneratePriorityFloatingBarModel = generatePriorityFloatingBarModel(generalFloatingBar);
        priorityQueue.remove(priorityChatStickTopBarModelGeneratePriorityFloatingBarModel);
        PriorityQueue priorityQueue2 = new PriorityQueue((PriorityQueue) priorityQueue);
        if (priorityQueue.size() == 1) {
            setState(new ALambdaS507S0200000_34(priorityChatStickTopBarModelGeneratePriorityFloatingBarModel, (PriorityChatStickTopBarModel) priorityQueue2, (PriorityQueue<PriorityChatStickTopBarModel>) 54)).LIZ(new ALambdaS610S0200000_34(this, (ChatStickTopBarLogic) priorityQueue2, (PriorityQueue<PriorityChatStickTopBarModel>) 18));
            this._exposureStateLiveData.setValue(getState());
            IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFloatingBarGone:drawerState = -1,changeOne = (-1 to ");
            sb.append(priorityChatStickTopBarModelGeneratePriorityFloatingBarModel.getType());
            sb.append(",floatingBarList.size = ");
            sb.append(priorityQueue2.size());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return;
        }
        getState();
        setState(new ALambdaS507S0200000_34(priorityChatStickTopBarModelGeneratePriorityFloatingBarModel, (PriorityChatStickTopBarModel) priorityQueue2, (PriorityQueue<PriorityChatStickTopBarModel>) 55)).LIZ(new ALambdaS610S0200000_34(this, (ChatStickTopBarLogic) priorityQueue2, (PriorityQueue<PriorityChatStickTopBarModel>) 19));
        this._exposureStateLiveData.setValue(getState());
        IMModuleTag iMModuleTag2 = IMModuleTag.NewFloatingBar;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onFloatingBarGone:changeOne = (-1 to ");
        sb2.append(priorityChatStickTopBarModelGeneratePriorityFloatingBarModel.getType());
        sb2.append(",floatingBarList.size = ");
        sb2.append(priorityQueue2.size());
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.ArrayList] */
    public final Map<Integer, List<GeneralFloatingBar>> doDiff(List<GeneralFloatingBar> list) {
        ?? EmptyList;
        Object next;
        Unit unit;
        Boolean boolValueOf;
        PriorityQueue<PriorityChatStickTopBarModel> priorityQueue;
        C1753230vcE c1753230vcE = (C1753230vcE) getState();
        if (c1753230vcE != null && (priorityQueue = c1753230vcE.g) != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(priorityQueue, 10));
            Iterator<PriorityChatStickTopBarModel> it = priorityQueue.iterator();
            while (it.hasNext()) {
                EmptyList.add(it.next().getOriginModel());
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(EmptyList, 10));
        Iterator it2 = EmptyList.iterator();
        while (it2.hasNext()) {
            arrayList.add(((GeneralFloatingBar) it2.next()).getBarId());
        }
        final Set set = CollectionsKt___CollectionsKt.toSet(arrayList);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            arrayList2.add(((GeneralFloatingBar) it3.next()).getBarId());
        }
        final Set set2 = CollectionsKt___CollectionsKt.toSet(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(set2);
        CollectionsKt__MutableCollectionsKt.removeAll(mutableSet, new Function1<String, Boolean>() { // from class: com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarLogic$doDiff$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(String str) {
                String it4 = str;
                Intrinsics.checkNotNullParameter(it4, "it");
                return Boolean.valueOf(set.contains(it4));
            }
        });
        ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableSet, 10));
        Iterator it4 = mutableSet.iterator();
        while (true) {
            Boolean boolValueOf2 = null;
            if (!it4.hasNext()) {
                break;
            }
            Object next2 = it4.next();
            Iterator it5 = list.iterator();
            while (true) {
                if (it5.hasNext()) {
                    Object next3 = it5.next();
                    if (Intrinsics.areEqual(((GeneralFloatingBar) next3).getBarId(), next2)) {
                        if (next3 != null) {
                            boolValueOf2 = Boolean.valueOf(arrayList3.add(next3));
                        }
                    }
                }
            }
            arrayList6.add(boolValueOf2);
        }
        Set mutableSet2 = CollectionsKt___CollectionsKt.toMutableSet(set);
        CollectionsKt__MutableCollectionsKt.removeAll(mutableSet2, new Function1<String, Boolean>() { // from class: com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarLogic$doDiff$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(String str) {
                String it6 = str;
                Intrinsics.checkNotNullParameter(it6, "it");
                return Boolean.valueOf(set2.contains(it6));
            }
        });
        ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableSet2, 10));
        for (Object obj : mutableSet2) {
            Iterator it6 = EmptyList.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    break;
                }
                Object next4 = it6.next();
                if (Intrinsics.areEqual(((GeneralFloatingBar) next4).getBarId(), obj)) {
                    if (next4 != null) {
                        boolValueOf = Boolean.valueOf(arrayList4.add(next4));
                    }
                }
            }
            boolValueOf = null;
            arrayList7.add(boolValueOf);
        }
        ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it7 = list.iterator();
        while (true) {
            boolean z = false;
            if (it7.hasNext()) {
                GeneralFloatingBar generalFloatingBar = (GeneralFloatingBar) it7.next();
                Iterator it8 = EmptyList.iterator();
                while (true) {
                    if (it8.hasNext()) {
                        next = it8.next();
                        if (Intrinsics.areEqual(((GeneralFloatingBar) next).getBarId(), generalFloatingBar.getBarId())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                GeneralFloatingBar generalFloatingBar2 = (GeneralFloatingBar) next;
                if (generalFloatingBar2 != null) {
                    if (generalFloatingBar.getVersion() > generalFloatingBar2.getVersion() || !Intrinsics.areEqual(generalFloatingBar.getBarText(), generalFloatingBar2.getBarText()) || !Intrinsics.areEqual(generalFloatingBar.getBarText2(), generalFloatingBar2.getBarText2())) {
                        IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("doDiff, updateList.add(one),cause :(one.version > it.version (");
                        if (generalFloatingBar.getVersion() > generalFloatingBar2.getVersion()) {
                            z = true;
                        }
                        sb.append(z);
                        sb.append(")\n || one.barText!=it.barText(");
                        sb.append(!Intrinsics.areEqual(generalFloatingBar.getBarText(), generalFloatingBar2.getBarText()));
                        sb.append(")) || one.barText2!=it.barText2(");
                        sb.append(!Intrinsics.areEqual(generalFloatingBar.getBarText2(), generalFloatingBar2.getBarText2()));
                        sb.append("))");
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        arrayList5.add(generalFloatingBar);
                    }
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                arrayList8.add(unit);
            } else {
                return MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(DrawerOpt.Add.getOpt()), arrayList3), TuplesKt.to(Integer.valueOf(DrawerOpt.Update.getOpt()), arrayList5), TuplesKt.to(Integer.valueOf(DrawerOpt.Delete.getOpt()), arrayList4));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void onBatchUpdateFloatingBar(List<Integer> list, List<GeneralFloatingBar> list2) {
        PriorityQueue<PriorityChatStickTopBarModel> priorityQueue;
        C1753230vcE c1753230vcE = (C1753230vcE) getState();
        if (c1753230vcE == null || (priorityQueue = c1753230vcE.g) == null) {
            priorityQueue = new PriorityQueue<>();
        }
        CollectionsKt__MutableCollectionsKt.removeAll(priorityQueue, new ALambdaS918S0100000_34(CollectionsKt___CollectionsKt.toSet(list), (Set<Integer>) 484));
        if (list2 != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(Boolean.valueOf(priorityQueue.offer(generatePriorityFloatingBarModel((GeneralFloatingBar) it.next()))));
            }
        }
        PriorityQueue priorityQueue2 = new PriorityQueue((PriorityQueue) priorityQueue);
        if (priorityQueue2.size() == 1) {
            setState(new ALambdaS918S0100000_34(priorityQueue2, (PriorityQueue<PriorityChatStickTopBarModel>) 485)).LIZ(new ALambdaS610S0200000_34(this, (ChatStickTopBarLogic) priorityQueue2, (PriorityQueue<PriorityChatStickTopBarModel>) 14));
            this._exposureStateLiveData.setValue(getState());
            IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onBatchUpdateFloatingBar:drawerState = -1,changeOne = null, floatingBarList.size = ");
            sb.append(priorityQueue2.size());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return;
        }
        getState();
        setState(new ALambdaS918S0100000_34(priorityQueue2, (PriorityQueue<PriorityChatStickTopBarModel>) 486)).LIZ(new ALambdaS610S0200000_34(this, (ChatStickTopBarLogic) priorityQueue2, (PriorityQueue<PriorityChatStickTopBarModel>) 15));
        this._exposureStateLiveData.setValue(getState());
        IMModuleTag iMModuleTag2 = IMModuleTag.NewFloatingBar;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onBatchUpdateFloatingBar,changeOne = null, floatingBarList.size = ");
        sb2.append(priorityQueue2.size());
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onFloatingBarCome(GeneralFloatingBar generalFloatingBar, int i) {
        PriorityQueue<PriorityChatStickTopBarModel> priorityQueue;
        Integer numValueOf;
        IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFloatingBarCome, originModel:");
        sb.append(generalFloatingBar);
        sb.append(",toAddCount:");
        sb.append(i);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1753230vcE c1753230vcE = (C1753230vcE) getState();
        if (c1753230vcE == null || (priorityQueue = c1753230vcE.g) == null) {
            priorityQueue = new PriorityQueue<>();
        }
        PriorityChatStickTopBarModel priorityChatStickTopBarModelGeneratePriorityFloatingBarModel = generatePriorityFloatingBarModel(generalFloatingBar);
        priorityQueue.offer(priorityChatStickTopBarModelGeneratePriorityFloatingBarModel);
        PriorityQueue priorityQueue2 = new PriorityQueue((PriorityQueue) priorityQueue);
        if (priorityQueue.size() == 1) {
            setState(new ALambdaS83S0201000_34(priorityChatStickTopBarModelGeneratePriorityFloatingBarModel, (PriorityChatStickTopBarModel) i, (int) priorityQueue2, (PriorityQueue<PriorityChatStickTopBarModel>) 3)).LIZ(new ALambdaS610S0200000_34(this, (ChatStickTopBarLogic) priorityQueue2, (PriorityQueue<PriorityChatStickTopBarModel>) 16));
            this._exposureStateLiveData.setValue(getState());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onFloatingBarCome:drawerState = -1,changeOne = (1 to ");
            sb2.append(priorityChatStickTopBarModelGeneratePriorityFloatingBarModel.getType());
            sb2.append(",floatingBarList.size = ");
            sb2.append(priorityQueue2.size());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            return;
        }
        getState();
        setState(new ALambdaS83S0201000_34(priorityChatStickTopBarModelGeneratePriorityFloatingBarModel, (PriorityChatStickTopBarModel) i, (int) priorityQueue2, (PriorityQueue<PriorityChatStickTopBarModel>) 4)).LIZ(new ALambdaS610S0200000_34(this, (ChatStickTopBarLogic) priorityQueue2, (PriorityQueue<PriorityChatStickTopBarModel>) 17));
        this._exposureStateLiveData.setValue(getState());
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onFloatingBarCome:changeOne = (1 to ");
        sb3.append(priorityChatStickTopBarModelGeneratePriorityFloatingBarModel.getType());
        sb3.append(",drawerStatus = ");
        C1753230vcE c1753230vcE2 = (C1753230vcE) getState();
        if (c1753230vcE2 != null) {
            numValueOf = Integer.valueOf(c1753230vcE2.c);
        } else {
            numValueOf = null;
        }
        sb3.append(numValueOf);
        sb3.append("floatingBarList.size = ");
        sb3.append(priorityQueue2.size());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
    }

    public final void logShowFloatingBannerNew(Conversation conversation, GeneralFloatingBar generalFloatingBar, int i) {
        Long longOrNull;
        Object next;
        Map<String, String> extra;
        String str;
        NewTopMsgServiceLogic newTopMsgServiceLogic = getNewTopMsgServiceLogic();
        if (newTopMsgServiceLogic != null) {
            Integer numValueOf = null;
            if (generalFloatingBar != null && (extra = generalFloatingBar.getExtra()) != null && (str = extra.get("msg_id")) != null) {
                longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
            } else {
                longOrNull = null;
            }
            Iterator it = ((ArrayList) newTopMsgServiceLogic.e).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    long msgId = ((Message) next).getMsgId();
                    if (longOrNull != null && msgId == longOrNull.longValue()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Message message = (Message) next;
            if (message != null) {
                numValueOf = Integer.valueOf(C1731290v2q.LIZJ(message));
            }
            C1848800y6N.LJLLL(conversation, generalFloatingBar, i, numValueOf);
        }
    }

    public final void logMessageTopBarClick(String clickType, GeneralFloatingBar generalFloatingBar, String str) {
        Map<String, String> mobExtra;
        String conversationId;
        Integer numValueOf;
        String str2;
        Long longOrNull;
        Object next;
        Long lValueOf;
        Integer numValueOf2;
        String str3;
        Map<String, String> extra;
        String str4;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        NewTopMsgServiceLogic newTopMsgServiceLogic = getNewTopMsgServiceLogic();
        if (newTopMsgServiceLogic != null) {
            String str5 = null;
            if (generalFloatingBar != null) {
                mobExtra = generalFloatingBar.getMobExtra();
            } else {
                mobExtra = null;
            }
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            Conversation conversation = newTopMsgServiceLogic.c;
            if (conversation != null) {
                conversationId = conversation.getConversationId();
            } else {
                conversationId = null;
            }
            Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
            if (conversationLJII != null) {
                Member member = conversationLJII.getMember();
                if (member != null) {
                    numValueOf = Integer.valueOf(member.getRole());
                } else {
                    numValueOf = null;
                }
                int value = GroupRole.OWNER.getValue();
                if (numValueOf != null && numValueOf.intValue() == value) {
                    str2 = "owner";
                } else {
                    int value2 = GroupRole.MANAGER.getValue();
                    if (numValueOf != null && numValueOf.intValue() == value2) {
                        str2 = "manager";
                    } else {
                        str2 = "member";
                    }
                }
                if (generalFloatingBar != null && (extra = generalFloatingBar.getExtra()) != null && (str4 = extra.get("msg_id")) != null) {
                    longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str4);
                } else {
                    longOrNull = null;
                }
                Iterator it = ((ArrayList) newTopMsgServiceLogic.e).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        long msgId = ((Message) next).getMsgId();
                        if (longOrNull != null && msgId == longOrNull.longValue()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Message message = (Message) next;
                ConversationCoreInfo coreInfo = conversationLJII.getCoreInfo();
                if (coreInfo != null) {
                    lValueOf = Long.valueOf(coreInfo.getOwner());
                } else {
                    lValueOf = null;
                }
                String strValueOf = String.valueOf(lValueOf);
                String conversationId2 = conversationLJII.getConversationId();
                if (conversationId2 == null) {
                    conversationId2 = "";
                }
                String strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLJII);
                String conversationId3 = conversationLJII.getConversationId();
                if (message != null) {
                    numValueOf2 = Integer.valueOf(C1731290v2q.LIZJ(message));
                } else {
                    numValueOf2 = null;
                }
                Pair pairLIZJ = C1726050uuO.LIZJ(message);
                if (pairLIZJ != null) {
                    str3 = (String) pairLIZJ.getFirst();
                } else {
                    str3 = null;
                }
                Pair pairLIZJ2 = C1726050uuO.LIZJ(message);
                if (pairLIZJ2 != null) {
                    str5 = (String) pairLIZJ2.getSecond();
                }
                C1848800y6N.LJIL(strValueOf, conversationId2, str, clickType, strLJJJLZIJ, str2, mobExtra, conversationId3, numValueOf2, str3, str5);
            }
        }
    }
}
