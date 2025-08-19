package com.ss.android.ugc.aweme.im.business.chat.feature.topmsg;

import X.C1710500uVJ;
import X.C1710510uVK;
import X.C1723450uqC;
import X.C1732790v5G;
import X.C1733130v5o;
import X.C1733140v5p;
import X.C1745320vPT;
import X.C1753140vc5;
import X.C1754270vdu;
import X.C504970JkS;
import X.C514750K0o;
import X.C575160MaN;
import X.C963090b3o;
import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.TopMessageModel;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.group.GroupChatListApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupConversationQueryServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@Deprecated(message = "仅官方群在用，依赖server全推，这个才能删。")
/* loaded from: classes29.dex */
public final class TopMessageLogic extends BasicRipsLogic<C1753140vc5> implements TopMessageLogicApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1733140v5p Companion;
    public final ReadOnlyProperty conversationInfoServiceLogic$delegate;
    public final ReadOnlyProperty conversationQueryServiceLogic$delegate;
    public final ReadOnlyProperty groupListApi$delegate;
    public boolean hasInit;
    public final SessionInfo sessionInfo;
    public long shortCid;
    public final List<Long> updatingAwemeMsgIds;

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    private final ConversationInfoServiceLogic getConversationInfoServiceLogic() {
        return (ConversationInfoServiceLogic) this.conversationInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final GroupConversationQueryServiceLogic getConversationQueryServiceLogic() {
        return (GroupConversationQueryServiceLogic) this.conversationQueryServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final GroupChatListApi getGroupListApi() {
        return (GroupChatListApi) this.groupListApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0v5p] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TopMessageLogic.class, "conversationQueryServiceLogic", "getConversationQueryServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupConversationQueryServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TopMessageLogic.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(TopMessageLogic.class, "groupListApi", "getGroupListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/group/GroupChatListApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        Companion = new Object() { // from class: X.0v5p
        };
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        if (this.sessionInfo.isGroupChat()) {
            onRefreshTopMessageEvent(new C504970JkS(C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId())));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.TopMessageLogicApi
    public void refresh() {
        List<TopMessageModel> topMessageModels;
        MutableLiveData<C1710510uVK> mutableLiveData;
        C1710510uVK value;
        Conversation conversation;
        MutableLiveData<C963090b3o> mutableLiveData2;
        C963090b3o value2;
        ConversationInfoServiceLogic conversationInfoServiceLogic = getConversationInfoServiceLogic();
        if (conversationInfoServiceLogic == null || (mutableLiveData2 = conversationInfoServiceLogic.k) == null || (value2 = mutableLiveData2.getValue()) == null || (topMessageModels = value2.LIZ) == null) {
            ConversationInfoServiceLogic conversationInfoServiceLogic2 = getConversationInfoServiceLogic();
            if (conversationInfoServiceLogic2 != null && (mutableLiveData = conversationInfoServiceLogic2.h) != null && (value = mutableLiveData.getValue()) != null && (conversation = value.LIZ) != null) {
                topMessageModels = conversation.getTopMessageModels();
            } else {
                topMessageModels = null;
            }
        }
        onTopMessageUpdate(topMessageModels);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        MutableLiveData<C963090b3o> mutableLiveData;
        MutableLiveData<C1710500uVJ> mutableLiveData2;
        super.onCreate();
        EventBusWrapper.register(this);
        GroupConversationQueryServiceLogic conversationQueryServiceLogic = getConversationQueryServiceLogic();
        if (conversationQueryServiceLogic != null && (mutableLiveData2 = conversationQueryServiceLogic.d) != null) {
            mutableLiveData2.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514750K0o(new ALambdaS918S0100000_34(this, 475)));
        }
        ConversationInfoServiceLogic conversationInfoServiceLogic = getConversationInfoServiceLogic();
        if (conversationInfoServiceLogic != null && (mutableLiveData = conversationInfoServiceLogic.k) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514750K0o(new ALambdaS918S0100000_34(this, 476)));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRefreshTopMessageEvent(C504970JkS event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Conversation conversation = event.LIZ;
        if (conversation != null && this.sessionInfo.isSameConversation(conversation.getConversationId()) && C575160MaN.LIZ(conversation.getConversationId()) && this.hasInit) {
            onTopMessageUpdate(conversation.getTopMessageModels());
        }
    }

    public final void removeFromUpdatingAwemeList(List<C1733130v5o> list) {
        Message message;
        Long lValueOf;
        for (C1733130v5o c1733130v5o : list) {
            if (c1733130v5o != null && (message = c1733130v5o.LIZ) != null && (lValueOf = Long.valueOf(message.getMsgId())) != null) {
                this.updatingAwemeMsgIds.remove(lValueOf);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopMessageLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.conversationQueryServiceLogic$delegate = getInjectionAware().LJI(this, GroupConversationQueryServiceLogic.class, null);
        this.conversationInfoServiceLogic$delegate = getInjectionAware().LJI(this, ConversationInfoServiceLogic.class, null);
        this.groupListApi$delegate = getInjectionAware().LJIIIZ(this, GroupChatListApi.class, null);
        this.updatingAwemeMsgIds = new ArrayList();
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }

    private final boolean filterNeedFetchAweme(C1733130v5o c1733130v5o) {
        String str;
        Long longOrNull;
        Message message = null;
        if (c1733130v5o != null) {
            message = c1733130v5o.LIZ;
        }
        if (message == null || ((message.getMsgType() != 8 && message.getMsgType() != 168 && message.getMsgType() != 77 && message.getMsgType() != 12) || this.updatingAwemeMsgIds.contains(Long.valueOf(message.getMsgId())))) {
            return false;
        }
        if (message.getLocalExt().containsKey("top_msg_aweme_title_update_tms") && (str = message.getLocalExt().get("top_msg_aweme_title_update_tms")) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null && System.currentTimeMillis() - longOrNull.longValue() >= SettingsManager.getInstance().getLongValue("im_top_msg_fetch_update_title_interval", 600000L)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C1733130v5o> filterInvalidAwemeTitle(java.util.List<X.C1733130v5o> r9) {
        /*
            r8 = this;
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r7 = r9.iterator()
        L9:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L6e
            java.lang.Object r3 = r7.next()
            X.0v5o r3 = (X.C1733130v5o) r3
            r6 = 0
            if (r3 == 0) goto L9
            com.bytedance.im.core.model.Message r5 = r3.LIZ
            if (r5 == 0) goto L9
            int r1 = r5.getMsgType()
            r0 = 8
            if (r1 == r0) goto L50
            int r1 = r5.getMsgType()
            r0 = 110(0x6e, float:1.54E-43)
            if (r1 != r0) goto L5a
            java.lang.Object r2 = r5.getContentObj()
            r1 = 1
            if (r2 != 0) goto L3d
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r0 = X.C1754270vdu.LIZIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r2 = r0.LJLIL(r5, r1)
            if (r2 == 0) goto L42
        L3d:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent
            if (r0 != 0) goto L42
            r2 = r6
        L42:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent
            if (r0 == 0) goto L5a
            com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent r2 = (com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent) r2
            if (r2 == 0) goto L5a
            boolean r0 = r2.isBulletAwemeMedia()
            if (r0 != r1) goto L5a
        L50:
            boolean r0 = X.C1732790v5G.LJIIIIZZ(r5)
            if (r0 == 0) goto L9
            r4.add(r3)
            goto L9
        L5a:
            int r1 = r5.getMsgType()
            r0 = 77
            if (r1 == r0) goto L50
            int r1 = r5.getMsgType()
            r0 = 12
            if (r1 == r0) goto L50
            r4.add(r3)
            goto L9
        L6e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.TopMessageLogic.filterInvalidAwemeTitle(java.util.List):java.util.List");
    }

    public final void onTopMessageUpdate(List<TopMessageModel> list) {
        LifecycleCoroutineScope lifecycleScope;
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (!((TopMessageModel) obj).getHasClicked()) {
                    arrayList2.add(obj);
                }
            }
            if (arrayList2.isEmpty()) {
                setState(AFLambdaS392S0000000_34.get$arr$(128));
                return;
            }
            LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner((Context) getInjectionAware().get(Context.class, null));
            if (lifecycleOwner == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass3(arrayList2, this, arrayList, null), 2, null);
            return;
        }
        setState(AFLambdaS392S0000000_34.get$arr$(NitaOptAB.OPEN_ALL));
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.TopMessageLogic$onTopMessageUpdate$3", f = "TopMessageLogic.kt", i = {0, 1}, l = {122, 123}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.TopMessageLogic$onTopMessageUpdate$3, reason: invalid class name */
    /* loaded from: classes17.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<C1733130v5o> $topMessageModelWrappers;
        public final /* synthetic */ List<TopMessageModel> $topMessageModelsFiltered;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ TopMessageLogic this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(List<TopMessageModel> list, TopMessageLogic topMessageLogic, List<C1733130v5o> list2, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$topMessageModelsFiltered = list;
            this.this$0 = topMessageLogic;
            this.$topMessageModelWrappers = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$topMessageModelsFiltered, this.this$0, this.$topMessageModelWrappers, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object obj3;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        Object obj4 = this.L$0;
                        ResultKt.throwOnFailure(obj);
                        obj3 = obj4;
                        NoticeSessionUtilsKt.runOnMain(obj3, new ALambdaS559S0200000_34(this.this$0, (TopMessageLogic) this.this$0.resortTopMessageModelWrapper(this.$topMessageModelsFiltered, this.this$0.filterInvalidAwemeTitle(this.$topMessageModelWrappers)), (List<C1733130v5o>) 32));
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj5 = this.L$0;
                ResultKt.throwOnFailure(obj);
                obj2 = obj5;
            } else {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                List<TopMessageModel> list = this.$topMessageModelsFiltered;
                TopMessageLogic topMessageLogic = this.this$0;
                List<C1733130v5o> list2 = this.$topMessageModelWrappers;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new TopMessageLogic$onTopMessageUpdate$3$1$1(topMessageLogic, (TopMessageModel) it.next(), list2, null), 3, null));
                }
                this.L$0 = coroutineScope;
                this.label = 1;
                obj2 = coroutineScope;
                if (AwaitKt.awaitAll(arrayList, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            TopMessageLogic topMessageLogic2 = this.this$0;
            List<C1733130v5o> list3 = this.$topMessageModelWrappers;
            this.L$0 = obj2;
            this.label = 2;
            obj3 = obj2;
            if (topMessageLogic2.tryUpdateAwemeTitleAndState(list3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            NoticeSessionUtilsKt.runOnMain(obj3, new ALambdaS559S0200000_34(this.this$0, (TopMessageLogic) this.this$0.resortTopMessageModelWrapper(this.$topMessageModelsFiltered, this.this$0.filterInvalidAwemeTitle(this.$topMessageModelWrappers)), (List<C1733130v5o>) 32));
            return Unit.INSTANCE;
        }
    }

    public final Object convertTopMessageModel(final TopMessageModel topMessageModel, Continuation<? super C1733130v5o> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        getGroupListApi().getMessageById(topMessageModel.getTopMessageId(), new IRequestListener<Message>() { // from class: X.0v5n
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                IMLog.LIZJ(String.valueOf(iMError));
                Continuation<C1733130v5o> continuation2 = safeContinuation;
                Result.m1866constructorimpl(null);
                continuation2.resumeWith(null);
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Message message) {
                Message message2 = message;
                if (message2 != null) {
                    this.a.shortCid = message2.getConversationShortId();
                    Continuation<C1733130v5o> continuation2 = safeContinuation;
                    C1733130v5o c1733130v5o = new C1733130v5o(message2, topMessageModel.getTopTime(), topMessageModel.getHasClicked());
                    Result.m1866constructorimpl(c1733130v5o);
                    continuation2.resumeWith(c1733130v5o);
                    return;
                }
                IMLog.i("result is null");
                Continuation<C1733130v5o> continuation3 = safeContinuation;
                Result.m1866constructorimpl(null);
                continuation3.resumeWith(null);
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final List<C1733130v5o> resortTopMessageModelWrapper(List<TopMessageModel> list, List<C1733130v5o> list2) {
        ArrayList arrayList = new ArrayList();
        for (TopMessageModel topMessageModel : list) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list2) {
                Message message = ((C1733130v5o) obj).LIZ;
                if (message != null && message.getMsgId() == topMessageModel.getTopMessageId()) {
                    arrayList2.add(obj);
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(arrayList2.get(0));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object tryUpdateAwemeTitleAndState(java.util.List<X.C1733130v5o> r9, kotlin.coroutines.Continuation<? super java.util.List<X.C1733130v5o>> r10) {
        /*
            r8 = this;
            kotlin.coroutines.SafeContinuation r5 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r10)
            r5.<init>(r0)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r9.iterator()
        L12:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L29
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.0v5o r0 = (X.C1733130v5o) r0
            boolean r0 = r8.filterNeedFetchAweme(r0)
            if (r0 == 0) goto L12
            r3.add(r1)
            goto L12
        L29:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r7 = r3.iterator()
        L32:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L84
            java.lang.Object r2 = r7.next()
            X.0v5o r2 = (X.C1733130v5o) r2
            r6 = 0
            if (r2 == 0) goto L82
            com.bytedance.im.core.model.Message r0 = r2.LIZ
            if (r0 == 0) goto L56
            long r0 = r0.getMsgId()
            java.lang.Long r1 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)
            if (r1 == 0) goto L54
            java.util.List<java.lang.Long> r0 = r8.updatingAwemeMsgIds
            r0.add(r1)
        L54:
            if (r2 == 0) goto L82
        L56:
            com.bytedance.im.core.model.Message r3 = r2.LIZ
            if (r3 == 0) goto L82
            java.lang.Object r2 = r3.getContentObj()
            r1 = 1
            if (r2 != 0) goto L6b
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r0 = X.C1754270vdu.LIZIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r2 = r0.LJLIL(r3, r1)
            if (r2 == 0) goto L70
        L6b:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent
            if (r0 != 0) goto L70
            r2 = r6
        L70:
            com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent r2 = (com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent) r2
        L72:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent
            if (r0 == 0) goto L32
            if (r2 == 0) goto L32
            java.lang.String r0 = r2.getItemId()
            if (r0 == 0) goto L32
            r4.add(r0)
            goto L32
        L82:
            r2 = r6
            goto L72
        L84:
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L9e
            kotlin.Result.m1866constructorimpl(r9)
            r5.resumeWith(r9)
        L90:
            java.lang.Object r1 = r5.getOrThrow()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto L9d
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r10)
        L9d:
            return r1
        L9e:
            java.util.Set r2 = kotlin.collections.CollectionsKt.toMutableSet(r4)
            long r0 = r8.shortCid
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = ""
            io.reactivex.Observable r1 = com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil.LJFF(r0, r1, r2)
            io.reactivex.Scheduler r0 = com.ss.android.ugc.aweme.im.thread.ImThreadManager.LIZLLL()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r4 = r1.observeOn(r0)
            kotlin.jvm.internal.ALambdaS257S0300000_34 r1 = new kotlin.jvm.internal.ALambdaS257S0300000_34
            r0 = 7
            r1.<init>(r8, r9, r5, r0)
            Y.AConsumerS121S0100000_34 r3 = new Y.AConsumerS121S0100000_34
            r0 = 41
            r3.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS257S0300000_34 r2 = new kotlin.jvm.internal.ALambdaS257S0300000_34
            r0 = 8
            r2.<init>(r5, r8, r9, r0)
            Y.AConsumerS121S0100000_34 r1 = new Y.AConsumerS121S0100000_34
            r0 = 41
            r1.<init>(r2, r0)
            r4.subscribe(r3, r1)
            goto L90
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.TopMessageLogic.tryUpdateAwemeTitleAndState(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void updateLocalAweme(List<C1733130v5o> list, List<? extends Aweme> list2) {
        Message message;
        Message message2;
        ShareAwemeContent shareAwemeContent;
        String itemId;
        if (!list.isEmpty() && list2 != null && !list2.isEmpty()) {
            for (Aweme aweme : list2) {
                String aid = aweme.getAid();
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    C1733130v5o c1733130v5o = (C1733130v5o) obj;
                    if (c1733130v5o != null && (message2 = c1733130v5o.LIZ) != null && (message2.getMsgType() == 8 || message2.getMsgType() == 168 || message2.getMsgType() == 77 || message2.getMsgType() == 12)) {
                        Object contentObj = message2.getContentObj();
                        if (contentObj == null) {
                            contentObj = C1754270vdu.LIZIZ().LJLIL(message2, true);
                        }
                        if (!(contentObj instanceof BaseContent)) {
                            contentObj = null;
                        }
                        if ((contentObj instanceof ShareAwemeContent) && (shareAwemeContent = (ShareAwemeContent) contentObj) != null && (itemId = shareAwemeContent.getItemId()) != null && Intrinsics.areEqual(itemId, aid)) {
                            arrayList.add(obj);
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C1733130v5o c1733130v5o2 = (C1733130v5o) it.next();
                    if (c1733130v5o2 != null && (message = c1733130v5o2.LIZ) != null) {
                        arrayList2.add(message);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    Message message3 = (Message) arrayList2.get(0);
                    Map<String, String> localExt = message3.getLocalExt();
                    Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                    localExt.put("l:aweme_legal_title", aweme.getDesc());
                    Map<String, String> localExt2 = message3.getLocalExt();
                    Intrinsics.checkNotNullExpressionValue(localExt2, "getLocalExt(...)");
                    localExt2.put("top_msg_aweme_title_update_tms", String.valueOf(System.currentTimeMillis()));
                    Map<String, String> localExt3 = message3.getLocalExt();
                    Intrinsics.checkNotNullExpressionValue(localExt3, "getLocalExt(...)");
                    C1732790v5G.LIZ.getClass();
                    localExt3.put("l:aweme_state", String.valueOf(C1732790v5G.LIZ(aweme)));
                    MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
                    IRequestListener<Message> iRequestListener = new IRequestListener<Message>() { // from class: X.0Ehx
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            String string;
                            if (iMError == null || (string = iMError.toString()) == null) {
                                string = "";
                            }
                            IMLog.LIZJ(string);
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Message message4) {
                            Long lValueOf;
                            Message message5 = message4;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("update success: ");
                            if (message5 != null) {
                                lValueOf = Long.valueOf(message5.getMsgId());
                            } else {
                                lValueOf = null;
                            }
                            sb.append(lValueOf);
                            IMLog.i(StringBuilderCache.release(sb));
                        }
                    };
                    UpdateMessageParam.LJIIIIZZ.getClass();
                    messageOperatorImplLIZ.LJIILJJIL(message3, iRequestListener, UpdateMessageParam.LJIIJJI);
                }
            }
        }
    }
}
