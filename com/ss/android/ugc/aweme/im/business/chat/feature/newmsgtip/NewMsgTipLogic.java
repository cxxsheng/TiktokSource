package com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip;

import X.C1709040uSx;
import X.C1715470udK;
import X.C1716060ueH;
import X.C1716330uei;
import X.C1716380uen;
import X.C1716390ueo;
import X.C1716400uep;
import X.C1723450uqC;
import X.C174200ev;
import X.C1748690vUu;
import X.C1866710yZG;
import X.C2286608qr;
import X.C558860LpB;
import X.InterfaceC1713580uaH;
import X.InterfaceC1715160ucp;
import Y.AObserverS264S0100000_34;
import android.os.Handler;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.abtest.ImCalHFrqForConBackSetting;
import com.ss.android.ugc.aweme.im.abtest.ImConBackToBottomSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MessageEditManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MsgEditServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS19S0202000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.ALambdaS971S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes29.dex */
public final class NewMsgTipLogic extends BasicRipsLogic<C1716390ueo> implements InterfaceC1715160ucp {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1716400uep Companion;
    public final C1716330uei config;
    public boolean hasBottomed;
    public final Runnable hideBtmNavRunnable;
    public Runnable mClearRunnable;
    public Handler mHandler;
    public final ReadOnlyProperty mListApi$delegate;
    public final ReadOnlyProperty mListLogicApi$delegate;
    public final SessionInfo mSessionInfo;
    public final ReadOnlyProperty msgEditServiceLogic$delegate;
    public int newMessageCount;
    public boolean pendingHideBottomNavAction;
    public boolean scrollBottoming;
    public long startCalTime;
    public int totalDy;

    private final void scrollToBottom() {
        scrollToBottomIntern();
    }

    public final C1716330uei getConfig() {
        return this.config;
    }

    public final int getTotalDy() {
        return this.totalDy;
    }

    public final void resetTotalDy() {
        this.totalDy = 0;
        hideMessageTips();
    }

    @Override // X.InterfaceC1715160ucp
    public void scrollToBottomComplete() {
        resetTotalDy();
        this.scrollBottoming = false;
    }

    private final Message getLastMsg() {
        Conversation conv = getConv();
        if (conv != null) {
            return conv.getLastMessage();
        }
        return null;
    }

    private final long getLastMsgId() {
        Message lastMsg = getLastMsg();
        if (lastMsg != null) {
            return lastMsg.getMsgId();
        }
        return -1L;
    }

    private final MsgEditServiceLogic getMsgEditServiceLogic() {
        return (MsgEditServiceLogic) this.msgEditServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final Conversation getConv() {
        return C1723450uqC.LIZ().LJII(this.mSessionInfo.getConversationId());
    }

    public final ListApi getMListApi() {
        return (ListApi) this.mListApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final ListLogicApi getMListLogicApi() {
        return (ListLogicApi) this.mListLogicApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final void handleTipsClicked() {
        scrollToBottom();
        mobReportClicked();
        hideMessageTips();
    }

    public final void hideMessageTips() {
        setState(AFLambdaS392S0000000_34.get$arr$(90));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        Handler handler = this.mHandler;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHandler");
            handler = null;
        }
        QmiHandler.removeCallbacks2(handler, this.hideBtmNavRunnable);
        super.onDestroy();
    }

    public final void showNewMsgTips() {
        setState(new ALambdaS918S0100000_34(this, 375)).LIZ(new ALambdaS971S0100000_34(this, 21));
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0uep] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(NewMsgTipLogic.class, "mListApi", "getMListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(NewMsgTipLogic.class, "mListLogicApi", "getMListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(NewMsgTipLogic.class, "msgEditServiceLogic", "getMsgEditServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/editmsg/MsgEditServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        Companion = new Object() { // from class: X.0uep
        };
    }

    private final void mobReportClicked() {
        String str;
        C1716390ueo state = getState();
        if (state != null) {
            if (this.mSessionInfo.isGroupChat()) {
                str = "group";
            } else {
                str = "private";
            }
            String conversationId = this.mSessionInfo.getConversationId();
            String strValueOf = String.valueOf(state.a);
            HashMap map = new HashMap();
            map.put("conversation_id", conversationId);
            map.put("chat_type", str);
            map.put("message_cnt", strValueOf);
            C1866710yZG.LJFF("im_new_message_hint_click", map);
        }
    }

    public final void mobReportVisible() {
        String str;
        C1716390ueo state = getState();
        if (state != null) {
            if (this.mSessionInfo.isGroupChat()) {
                str = "group";
            } else {
                str = "private";
            }
            String conversationId = this.mSessionInfo.getConversationId();
            String.valueOf(state.a);
            HashMap map = new HashMap();
            map.put("conversation_id", conversationId);
            map.put("chat_type", str);
            C1866710yZG.LJFF("im_new_message_hint_show", map);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void scrollToBottomIntern() {
        boolean z;
        int iFindLastVisibleItemPositionInScreen = getMListApi().findLastVisibleItemPositionInScreen();
        int sizeInAdapter = getMListLogicApi().getSizeInAdapter();
        C1716390ueo state = getState();
        if (state != null && state.LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.scrollBottoming = true;
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            if (getMListLogicApi().supportThread()) {
                booleanRef.element = getMListLogicApi().scrollToBottom("mNewReadMessageTips2", true, null, -1);
            } else {
                booleanRef.element = getMListLogicApi().scrollToBottom("mNewReadMessageTips", true, new IRequestListener<List<? extends Message>>() { // from class: X.0uej
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(List<? extends Message> list) {
                        Integer numValueOf;
                        List<? extends Message> list2 = list;
                        IMModuleTag iMModuleTag = IMModuleTag.NewMsgTip;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(ThreadMethodProxy.currentThread());
                        sb.append(' ');
                        Handler handler = null;
                        if (list2 != null) {
                            numValueOf = Integer.valueOf(list2.size());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        if (C470940ISb.LIZ()) {
                            booleanRef.element = this.getMListLogicApi().scrollToBottom("mNewReadMessageTimps", true, null, -1);
                            NewMsgTipLogic.scrollToBottomIntern$tryResetInBtm(booleanRef, this);
                            return;
                        }
                        Handler handler2 = this.mHandler;
                        if (handler2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mHandler");
                        } else {
                            handler = handler2;
                        }
                        final Ref.BooleanRef booleanRef2 = booleanRef;
                        final NewMsgTipLogic newMsgTipLogic = this;
                        handler.post(new Runnable() { // from class: X.0uel
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                booleanRef2.element = newMsgTipLogic.getMListLogicApi().scrollToBottom("mNewReadMessageTimps", true, null, -1);
                                NewMsgTipLogic.scrollToBottomIntern$tryResetInBtm(booleanRef2, newMsgTipLogic);
                            }
                        });
                    }
                }, -1);
            }
            scrollToBottomIntern$tryResetInBtm(booleanRef, this);
            return;
        }
        if (sizeInAdapter - iFindLastVisibleItemPositionInScreen > 50) {
            resetTotalDy();
            getMListLogicApi().scrollToBottom("mNewReadMessageTips", true, null, -1);
        } else {
            getMListLogicApi().startSmoothScrollToBottom("mNewReadMessageTips");
        }
        EventBusWrapper.post(new C1716380uen(this.mSessionInfo));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "NewMsgTipLogic_onCreate_mHandler");
        this.mHandler = transmitHandler;
        getMListApi().addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipLogic.onCreate.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                Long lValueOf;
                boolean z;
                Message lastMessage;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                IMModuleTag iMModuleTag = IMModuleTag.NewMsgTip;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("recyclerView ");
                sb.append(i);
                sb.append(' ');
                sb.append(NewMsgTipLogic.this.hasBottomed);
                sb.append(' ');
                Conversation conv = NewMsgTipLogic.this.getConv();
                Handler handler = null;
                if (conv != null && (lastMessage = conv.getLastMessage()) != null) {
                    lValueOf = Long.valueOf(lastMessage.getMsgId());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                NewMsgTipLogic newMsgTipLogic = NewMsgTipLogic.this;
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                newMsgTipLogic.pendingHideBottomNavAction = z;
                if (!newMsgTipLogic.hasBottomed && z) {
                    newMsgTipLogic.hasBottomed = newMsgTipLogic.getMListLogicApi().getInBottom();
                    NewMsgTipLogic.this.setTotalDy(0);
                }
                C1716390ueo state = NewMsgTipLogic.this.getState();
                if (state != null && state.LIZIZ()) {
                    Handler handler2 = NewMsgTipLogic.this.mHandler;
                    if (handler2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mHandler");
                        handler2 = null;
                    }
                    QmiHandler.removeCallbacks2(handler2, NewMsgTipLogic.this.hideBtmNavRunnable);
                    NewMsgTipLogic newMsgTipLogic2 = NewMsgTipLogic.this;
                    if (newMsgTipLogic2.pendingHideBottomNavAction) {
                        Handler handler3 = newMsgTipLogic2.mHandler;
                        if (handler3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mHandler");
                        } else {
                            handler = handler3;
                        }
                        handler.postDelayed(NewMsgTipLogic.this.hideBtmNavRunnable, ((Number) ImConBackToBottomSetting.LIZIZ.getValue()).longValue());
                    }
                }
                super.onScrollStateChanged(recyclerView, i);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, i, i2);
                List<Long> list = ImDropMonitor.LIZ;
                ImDropMonitor.LJFF(ActionType.CHAT_LIST_SCROLL_OBSERVE, new ALambdaS19S0202000_34(NewMsgTipLogic.this, i2, recyclerView, i, 1), null);
            }
        });
        getMListLogicApi().getRefreshLiveData().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObserverS264S0100000_34(this, 4));
        getMListLogicApi().getQueryMessageLiveData().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2286608qr(new ALambdaS918S0100000_34(this, 374)));
        this.mClearRunnable = new Runnable() { // from class: X.0udF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1733910v74.a.getClass();
                C1733910v74.b.evictAll();
            }
        };
        ((AdapterController) getInjectionAware().get(AdapterController.class, null)).LJ(new InterfaceC1713580uaH() { // from class: X.0uek
            @Override // X.InterfaceC1713580uaH
            public final void uD(Message message) {
            }

            @Override // X.InterfaceC1713580uaH
            public final void Vp0() {
                NewMsgTipLogic newMsgTipLogic = this.a;
                if (newMsgTipLogic.newMessageCount > 0) {
                    Handler handler = newMsgTipLogic.mHandler;
                    Runnable runnable = null;
                    if (handler == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mHandler");
                        handler = null;
                    }
                    Runnable runnable2 = this.a.mClearRunnable;
                    if (runnable2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mClearRunnable");
                    } else {
                        runnable = runnable2;
                    }
                    QmiHandler.removeCallbacks2(handler, runnable);
                    NewMsgTipLogic newMsgTipLogic2 = this.a;
                    newMsgTipLogic2.newMessageCount = 0;
                    newMsgTipLogic2.getMListLogicApi().updateLastInBottomOrderIndex("NewMessageTipsDelegate");
                }
                this.a.hideMessageTips();
            }
        });
        BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ(this), null, null, new AnonymousClass6(null), 3, null);
        getMListLogicApi().registerScrollToBottomListener(this);
    }

    public final void setTotalDy(int i) {
        this.totalDy = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NewMsgTipLogic(InjectionAware injectionAware) {
        this(injectionAware, null);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }

    public final C1716060ueH filterUpdateEvent(C1716060ueH c1716060ueH) {
        Function1<C1716060ueH, C1716060ueH> function1;
        C1716330uei c1716330uei = this.config;
        if (c1716330uei != null && (function1 = c1716330uei.b) != null) {
            return function1.invoke(c1716060ueH);
        }
        return c1716060ueH;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipLogic$onCreate$6", f = "NewMsgTipLogic.kt", i = {}, l = {243}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipLogic$onCreate$6, reason: invalid class name */
    /* loaded from: classes17.dex */
    public static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass6(Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NewMsgTipLogic.this.new AnonymousClass6(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Flow flowLIZ = ExtensionsKt.LIZ(NewMsgTipLogic.this.getMListLogicApi().getListUpdateLiveEvent());
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(NewMsgTipLogic.this);
                this.label = 1;
                if (flowLIZ.collect(anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipLogic$onCreate$6$1, reason: invalid class name */
        public static final class AnonymousClass1<T> implements FlowCollector {
            public final /* synthetic */ NewMsgTipLogic a;

            public AnonymousClass1(NewMsgTipLogic newMsgTipLogic) {
                this.a = newMsgTipLogic;
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(X.C1716060ueH r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipLogic$onCreate$6$1$emit$1
                    if (r0 == 0) goto L4c
                    r6 = r9
                    com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipLogic$onCreate$6$1$emit$1 r6 = (com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipLogic$onCreate$6$1$emit$1) r6
                    int r2 = r6.label
                    r1 = -2147483648(0xffffffff80000000, float:-0.0)
                    r0 = r2 & r1
                    if (r0 == 0) goto L4c
                    int r2 = r2 - r1
                    r6.label = r2
                L12:
                    java.lang.Object r1 = r6.result
                    java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r0 = r6.label
                    r4 = 1
                    if (r0 == 0) goto L30
                    if (r0 != r4) goto L52
                    java.lang.Object r0 = r6.L$0
                    com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipLogic$onCreate$6$1 r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipLogic.AnonymousClass6.AnonymousClass1) r0
                    kotlin.ResultKt.throwOnFailure(r1)
                L26:
                    X.0ueH r1 = (X.C1716060ueH) r1
                    com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipLogic r0 = r0.a
                    r0.handleEvent(r1)
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L30:
                    kotlin.ResultKt.throwOnFailure(r1)
                    kotlinx.coroutines.CoroutineDispatcher r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
                    com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipLogic$onCreate$6$1$event$1 r2 = new com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipLogic$onCreate$6$1$event$1
                    com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipLogic r1 = r7.a
                    r0 = 0
                    r2.<init>(r1, r8, r0)
                    r6.L$0 = r7
                    r6.label = r4
                    java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r3, r2, r6)
                    if (r1 != r5) goto L4a
                    return r5
                L4a:
                    r0 = r7
                    goto L26
                L4c:
                    com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipLogic$onCreate$6$1$emit$1 r6 = new com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipLogic$onCreate$6$1$emit$1
                    r6.<init>(r7, r9)
                    goto L12
                L52:
                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r1.<init>(r0)
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipLogic.AnonymousClass6.AnonymousClass1.emit(X.0ueH, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }
    }

    private final boolean shouldUpdateTips(C1716060ueH c1716060ueH) {
        Message message;
        List<Message> list = c1716060ueH.LIZJ;
        if (!C1748690vUu.LIZIZ(list) || c1716060ueH.LIZIZ != 3 || Intrinsics.areEqual(list.get(0).getContent(), "FakeVoiceMessage") || c1716060ueH.LIZJ.size() == c1716060ueH.LIZ.size() || ((message = list.get(0)) != null && C1709040uSx.LJIILL(message))) {
            return false;
        }
        return true;
    }

    public final void handleEvent(C1716060ueH c1716060ueH) {
        MsgEditServiceLogic msgEditServiceLogic;
        MessageEditManager messageEditManagerLJIILLIIL;
        int size = this.newMessageCount;
        if (shouldUpdateTips(c1716060ueH)) {
            size += c1716060ueH.LIZJ.size();
            Handler handler = this.mHandler;
            if (handler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHandler");
                handler = null;
            }
            Runnable runnable = this.mClearRunnable;
            if (runnable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mClearRunnable");
                runnable = null;
            }
            handler.postDelayed(runnable, 30L);
        }
        if (getMListLogicApi().getLastInBottomOrderIndex() > 0 && c1716060ueH.LIZIZ == 3) {
            if (!getMListLogicApi().getInBottom() || getMListApi().hasFocusedViewInRecyclerView() || ((msgEditServiceLogic = getMsgEditServiceLogic()) != null && (messageEditManagerLJIILLIIL = msgEditServiceLogic.LJIILLIIL()) != null && messageEditManagerLJIILLIIL.LJ() != null)) {
                this.newMessageCount = Math.min(getMListLogicApi().findMessagePositionByOrderIndex(getMListLogicApi().getLastInBottomOrderIndex(), AdapterController.TypeEnum.IN_MEMORY), size);
                showNewMsgTips();
            }
        }
    }

    public final void calNotInScreenUISizeAndAction(boolean z) {
        Integer numValueOf;
        int i;
        Long lValueOf;
        int iIntValue;
        Message lastMsg;
        if (z) {
            if (System.currentTimeMillis() - this.startCalTime < ((Number) ImCalHFrqForConBackSetting.LIZIZ.getValue()).longValue()) {
                return;
            }
            IMLog2.LIZ(IMModuleTag.NewMsgTip, "cal", null);
            this.startCalTime = System.currentTimeMillis();
        }
        int iFindLastCompletelyItemPositionInScreen = getMListApi().findLastCompletelyItemPositionInScreen();
        List<Message> adapterList = getMListLogicApi().getAdapterList();
        IMModuleTag iMModuleTag = IMModuleTag.NewMsgTip;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("size ");
        sb.append(adapterList.size());
        sb.append(' ');
        sb.append(iFindLastCompletelyItemPositionInScreen);
        sb.append(' ');
        sb.append(getLastMsgId());
        sb.append(' ');
        Message lastMsg2 = getLastMsg();
        if (lastMsg2 != null) {
            numValueOf = Integer.valueOf(lastMsg2.getDeleted());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (iFindLastCompletelyItemPositionInScreen >= 0 && iFindLastCompletelyItemPositionInScreen < adapterList.size()) {
            int size = adapterList.size();
            int i2 = iFindLastCompletelyItemPositionInScreen;
            boolean z2 = false;
            i = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                Message message = adapterList.get((adapterList.size() - i2) - 1);
                if (!z2 && (lastMsg = getLastMsg()) != null && lastMsg.getDeleted() == 0) {
                    if (message.getMsgId() == getLastMsgId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                if (message.isRecalled()) {
                    Integer num = (Integer) ((LinkedHashMap) C1715470udK.LIZ).get(1);
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    IMModuleTag iMModuleTag2 = IMModuleTag.NewMsgTip;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("recall delta ");
                    sb2.append(iIntValue);
                    IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                } else {
                    LinkedHashMap linkedHashMap = (LinkedHashMap) C1715470udK.LIZ;
                    Integer num2 = (Integer) linkedHashMap.get(Integer.valueOf(message.getMsgType()));
                    if (num2 == null && (num2 = (Integer) linkedHashMap.get(7)) == null) {
                        iIntValue = 0;
                    } else {
                        iIntValue = num2.intValue();
                    }
                    IMModuleTag iMModuleTag3 = IMModuleTag.NewMsgTip;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("no recall delta ");
                    sb3.append(iIntValue);
                    IMLog2.LIZ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                }
                i += iIntValue;
                if (i > getMListApi().getRecyclerViewHeight()) {
                    showNewMsgTips();
                    break;
                }
                i2++;
            }
            if (!z2) {
                if (adapterList.size() - iFindLastCompletelyItemPositionInScreen > 1) {
                    showNewMsgTips();
                }
            } else if (i < getMListApi().getRecyclerViewHeight()) {
                if (C174200ev.LIZ) {
                    C1716390ueo state = getState();
                    if (state != null && state.LIZIZ()) {
                        hideMessageTips();
                    }
                } else {
                    hideMessageTips();
                }
            }
        } else {
            i = 0;
        }
        IMModuleTag iMModuleTag4 = IMModuleTag.NewMsgTip;
        StringBuilder sb4 = StringBuilderCache.get();
        SessionInfo sessionInfo = this.mSessionInfo;
        if (sessionInfo != null) {
            lValueOf = Long.valueOf(sessionInfo.getTargetMsgOrderIndex());
        } else {
            lValueOf = null;
        }
        sb4.append(lValueOf);
        sb4.append(' ');
        sb4.append(iFindLastCompletelyItemPositionInScreen);
        sb4.append(' ');
        sb4.append(i);
        IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb4), null);
    }

    public static final void scrollToBottomIntern$tryResetInBtm(Ref.BooleanRef booleanRef, NewMsgTipLogic newMsgTipLogic) {
        if (booleanRef.element) {
            newMsgTipLogic.resetTotalDy();
            newMsgTipLogic.scrollBottoming = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewMsgTipLogic(InjectionAware injectionAware, C1716330uei c1716330uei) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.config = c1716330uei;
        this.mListApi$delegate = getInjectionAware().LJIIIZ(this, ListApi.class, null);
        this.mListLogicApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.msgEditServiceLogic$delegate = getInjectionAware().LJI(this, MsgEditServiceLogic.class, null);
        this.mSessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.pendingHideBottomNavAction = true;
        this.hideBtmNavRunnable = new Runnable() { // from class: X.0uem
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1716390ueo state = this.a.getState();
                if (state != null && state.LIZIZ()) {
                    this.a.hideMessageTips();
                }
            }
        };
    }
}
