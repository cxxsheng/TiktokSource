package com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent;

import X.C1729700v0H;
import X.C1853250yDY;
import X.C1AK1;
import X.C1AK4;
import X.C1AK7;
import Y.AObjectS171S0100000_34;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatTitleLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS85S1000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class SingleTitleLogical extends ChatTitleLogical {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final SingleSessionInfo singleSessionInfo;
    public final ReadOnlyProperty singleUserInfoServiceLogic$delegate;

    public final AbsUserInfoServiceLogic getSingleUserInfoServiceLogic() {
        return (AbsUserInfoServiceLogic) this.singleUserInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatTitleLogical, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        startSingleTitle(this.singleSessionInfo);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleTitleLogical.class, "singleUserInfoServiceLogic", "getSingleUserInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void observerDataAfterBootFinish() {
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        if (sessionInfo instanceof SingleSessionInfo) {
            startSingleTitle((SingleSessionInfo) sessionInfo);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onCreateOpt() {
        String tempTitle;
        super.onCreateOpt();
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        if (sessionInfo instanceof SingleSessionInfo) {
            IMUser fromUser = ((SingleSessionInfo) sessionInfo).getFromUser();
            if ((fromUser == null || (tempTitle = C1729700v0H.LJJ(fromUser)) == null) && (tempTitle = sessionInfo.getTempTitle()) == null) {
                tempTitle = "";
            }
            setState(new ALambdaS85S1000000_34(tempTitle, 5));
        }
    }

    private final void startSingleTitle(SingleSessionInfo singleSessionInfo) {
        AObjectS171S0100000_34 aObjectS171S0100000_34 = new AObjectS171S0100000_34(this, 61);
        setTitleJob(BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ(this), null, null, new AnonymousClass1(aObjectS171S0100000_34, singleSessionInfo, null), 3, null));
        Job titleJob = getTitleJob();
        if (titleJob != null) {
            titleJob.invokeOnCompletion(new ALambdaS507S0200000_34(this, (SingleTitleLogical) aObjectS171S0100000_34, (Observer<IMUser>) 48));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUserUpdate(C1853250yDY event) {
        SingleSessionInfo singleSessionInfo;
        IMUser fromUser;
        Intrinsics.checkNotNullParameter(event, "event");
        String uid = null;
        Object obj = getInjectionAware().get(SessionInfo.class, null);
        if ((obj instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) obj) != null && (fromUser = singleSessionInfo.getFromUser()) != null) {
            uid = fromUser.getUid();
        }
        if (Intrinsics.areEqual(uid, event.LIZ)) {
            getRefreshSignal().tryEmit(new Object());
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleTitleLogical$startSingleTitle$1", f = "SingleChatTitleUI.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleTitleLogical$startSingleTitle$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Observer<IMUser> $observer;
        public final /* synthetic */ SingleSessionInfo $singleSessionInfo;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Observer<IMUser> observer, SingleSessionInfo singleSessionInfo, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$observer = observer;
            this.$singleSessionInfo = singleSessionInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SingleTitleLogical.this.new AnonymousClass1(this.$observer, this.$singleSessionInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final C1AK7<IMUser> c1ak7LJIJ;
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
                AbsUserInfoServiceLogic singleUserInfoServiceLogic = SingleTitleLogical.this.getSingleUserInfoServiceLogic();
                if (singleUserInfoServiceLogic != null && (c1ak7LJIJ = singleUserInfoServiceLogic.LJIJ()) != null) {
                    final Observer<IMUser> observer = this.$observer;
                    C1AK1.LIZ("observeForever");
                    C1AK1<T>.d dVar = new C1AK1<T>.d(c1ak7LJIJ, observer) { // from class: X.0un7
                        @Override // X.C1AK1.d
                        public final boolean LIZLLL() {
                            return true;
                        }
                    };
                    C1AK1<IMUser>.d dVarLIZ = c1ak7LJIJ.LIZIZ.LIZ(observer, dVar);
                    if (!(dVarLIZ instanceof C1AK4)) {
                        if (dVarLIZ == null) {
                            dVar.LIZ(true);
                        }
                    } else {
                        throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
                    }
                }
                EventBusWrapper.register(SingleTitleLogical.this);
                final MutableSharedFlow<Object> refreshSignal = SingleTitleLogical.this.getRefreshSignal();
                final SingleSessionInfo singleSessionInfo = this.$singleSessionInfo;
                Flow<String> flow = new Flow<String>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleTitleLogical$startSingleTitle$1$invokeSuspend$$inlined$map$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object collect(FlowCollector<? super String> flowCollector, Continuation continuation) {
                        Object objCollect = refreshSignal.collect(new AnonymousClass2(flowCollector, singleSessionInfo), continuation);
                        if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objCollect;
                        }
                        return Unit.INSTANCE;
                    }

                    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleTitleLogical$startSingleTitle$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector a;
                        public final /* synthetic */ SingleSessionInfo b;

                        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleTitleLogical$startSingleTitle$1$invokeSuspend$$inlined$map$1$2", f = "SingleChatTitleUI.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                        /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleTitleLogical$startSingleTitle$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            public Object L$0;
                            public int label;
                            public /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector, SingleSessionInfo singleSessionInfo) {
                            this.a = flowCollector;
                            this.b = singleSessionInfo;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                            /*
                                r5 = this;
                                boolean r0 = r7 instanceof com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleTitleLogical$startSingleTitle$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L4b
                                r4 = r7
                                com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleTitleLogical$startSingleTitle$1$invokeSuspend$$inlined$map$1$2$1 r4 = (com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleTitleLogical$startSingleTitle$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                                int r2 = r4.label
                                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                                r0 = r2 & r1
                                if (r0 == 0) goto L4b
                                int r2 = r2 - r1
                                r4.label = r2
                            L12:
                                java.lang.Object r1 = r4.result
                                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r0 = r4.label
                                r2 = 1
                                if (r0 == 0) goto L25
                                if (r0 != r2) goto L51
                                kotlin.ResultKt.throwOnFailure(r1)
                            L22:
                                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                return r0
                            L25:
                                kotlin.ResultKt.throwOnFailure(r1)
                                kotlinx.coroutines.flow.FlowCollector r1 = r5.a
                                com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo r0 = r5.b
                                com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r0.getFromUser()
                                if (r0 == 0) goto L38
                                java.lang.String r0 = X.C1729700v0H.LJJ(r0)
                                if (r0 != 0) goto L42
                            L38:
                                com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo r0 = r5.b
                                java.lang.String r0 = r0.getTempTitle()
                                if (r0 != 0) goto L42
                                java.lang.String r0 = ""
                            L42:
                                r4.label = r2
                                java.lang.Object r0 = r1.emit(r0, r4)
                                if (r0 != r3) goto L22
                                return r3
                            L4b:
                                com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleTitleLogical$startSingleTitle$1$invokeSuspend$$inlined$map$1$2$1 r4 = new com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleTitleLogical$startSingleTitle$1$invokeSuspend$$inlined$map$1$2$1
                                r4.<init>(r7)
                                goto L12
                            L51:
                                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                r1.<init>(r0)
                                throw r1
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleTitleLogical$startSingleTitle$1$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }
                };
                final SingleTitleLogical singleTitleLogical = SingleTitleLogical.this;
                FlowCollector<? super String> flowCollector = new FlowCollector() { // from class: X.0umP
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        singleTitleLogical.setState(new ALambdaS85S1000000_34((String) obj2, 6));
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleTitleLogical(InjectionAware injectionAware, SingleSessionInfo singleSessionInfo) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(singleSessionInfo, "singleSessionInfo");
        this.singleSessionInfo = singleSessionInfo;
        this.singleUserInfoServiceLogic$delegate = getInjectionAware().LJI(this, AbsUserInfoServiceLogic.class, null);
    }
}
