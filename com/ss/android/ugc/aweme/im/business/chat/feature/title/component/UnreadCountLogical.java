package com.ss.android.ugc.aweme.im.business.chat.feature.title.component;

import X.C0UU4;
import X.C1738730vEq;
import X.C1833660xhx;
import X.C1833700xi1;
import X.InterfaceC1738710vEo;
import com.ss.android.ugc.aweme.im.abtest.ImFixLeakSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleController;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.UnreadCountLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS134S0101000_34;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes29.dex */
public final class UnreadCountLogical extends BasicRipsLogic<C0UU4> implements UnreadCountApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public boolean isDestroy;
    public final SessionInfo sessionInfo;
    public final ReadOnlyProperty titleController$delegate;
    public final MutableStateFlow<Integer> unreadCount;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.component.UnreadCountApi
    public MutableStateFlow<Integer> getUnreadCount() {
        return this.unreadCount;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        this.isDestroy = true;
    }

    private final void startUnreadCount() {
        ExtensionsKt.LIZIZ(this, 1000L, new C2431721(null), 6);
    }

    public final TitleController getTitleController() {
        return (TitleController) this.titleController$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final Flow<Integer> getUnreadCountFlow() {
        return FlowKt.callbackFlow(new AnonymousClass1(null));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        this.isDestroy = false;
        startUnreadCount();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(UnreadCountLogical.class, "titleController", "getTitleController()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/TitleController;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnreadCountLogical(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.titleController$delegate = getInjectionAware().LJIIIZ(this, TitleController.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.unreadCount = StateFlowKt.MutableStateFlow(0);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.component.UnreadCountLogical$getUnreadCountFlow$1", f = "UnreadCountUI.kt", i = {}, l = {158}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.component.UnreadCountLogical$getUnreadCountFlow$1, reason: invalid class name */
    /* loaded from: classes31.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super Integer>, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = UnreadCountLogical.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super Integer> producerScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [X.0vEo, X.0xi1] */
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
                final ProducerScope producerScope = (ProducerScope) this.L$0;
                ?? r2 = new InterfaceC1738710vEo() { // from class: X.0xi1
                    @Override // X.InterfaceC1738710vEo
                    public final void refreshUnReadCount(int i2) {
                        ChannelResult.m3534isSuccessimpl(C1833660xhx.LIZ(producerScope, Integer.valueOf(i2)).LIZ);
                    }
                };
                if (!ImFixLeakSetting.LIZ() || !UnreadCountLogical.this.isDestroy) {
                    C1738730vEq.LIZIZ(r2);
                }
                ChannelResult.m3534isSuccessimpl(C1833660xhx.LIZ(producerScope, Boxing.boxInt(C1738730vEq.LIZ())).LIZ);
                ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36((C1833700xi1) r2, 276);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, aLambdaS867S0100000_36, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.component.UnreadCountLogical$startUnreadCount$1", f = "UnreadCountUI.kt", i = {}, l = {133}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.component.UnreadCountLogical$startUnreadCount$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes45.dex */
    public static final class C2431721 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2431721(Continuation<? super C2431721> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UnreadCountLogical.this.new C2431721(continuation);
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
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.transformLatest(UnreadCountLogical.this.getTitleController().getTitleScene(), new UnreadCountLogical$startUnreadCount$1$invokeSuspend$$inlined$flatMapLatest$1(null, UnreadCountLogical.this)));
                final UnreadCountLogical unreadCountLogical = UnreadCountLogical.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0952
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        int iIntValue = ((Number) obj2).intValue();
                        UnreadCountLogical unreadCountLogical2 = unreadCountLogical;
                        unreadCountLogical2.postState(new ALambdaS134S0101000_34(unreadCountLogical2, iIntValue, 7));
                        unreadCountLogical.getUnreadCount().setValue(Boxing.boxInt(iIntValue));
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flowDistinctUntilChanged.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }
}
