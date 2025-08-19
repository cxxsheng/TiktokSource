package com.ss.android.ugc.aweme.im.business.chat.feature.continueschat;

import X.AbstractC1721230umc;
import X.C0UU3;
import X.C1710510uVK;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleController;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes29.dex */
public final class ContinuesChatLogic extends BasicRipsLogic<C0UU3> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty conversationInfoServiceLogic$delegate;
    public final ReadOnlyProperty titleController$delegate;

    public final ConversationInfoServiceLogic getConversationInfoServiceLogic() {
        return (ConversationInfoServiceLogic) this.conversationInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final TitleController getTitleController() {
        return (TitleController) this.titleController$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final void updateContinueChatIcon() {
        setState(new ALambdaS918S0100000_34(this, 183));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        updateContinueChatIcon();
        ExtensionsKt.LIZIZ(this, 0L, new AnonymousClass1(null), 7);
        ExtensionsKt.LIZIZ(this, 0L, new AnonymousClass2(null), 7);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ContinuesChatLogic.class, "titleController", "getTitleController()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/TitleController;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ContinuesChatLogic.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.ContinuesChatLogic$onCreate$1", f = "ContinuesChatLogic.kt", i = {}, l = {MotionEventCompat.AXIS_TILT}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.ContinuesChatLogic$onCreate$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ContinuesChatLogic.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableLiveData<C1710510uVK> mutableLiveData;
            Flow flowLIZ;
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
                ConversationInfoServiceLogic conversationInfoServiceLogic = ContinuesChatLogic.this.getConversationInfoServiceLogic();
                if (conversationInfoServiceLogic != null && (mutableLiveData = conversationInfoServiceLogic.h) != null && (flowLIZ = ExtensionsKt.LIZ(mutableLiveData)) != null) {
                    final ContinuesChatLogic continuesChatLogic = ContinuesChatLogic.this;
                    FlowCollector flowCollector = new FlowCollector() { // from class: X.0Knl
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            continuesChatLogic.updateContinueChatIcon();
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (flowLIZ.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.ContinuesChatLogic$onCreate$2", f = "ContinuesChatLogic.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.ContinuesChatLogic$onCreate$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ContinuesChatLogic.this.new AnonymousClass2(continuation);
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
                final StateFlow<AbstractC1721230umc> titleScene = ContinuesChatLogic.this.getTitleController().getTitleScene();
                Flow<Boolean> flow = new Flow<Boolean>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.ContinuesChatLogic$onCreate$2$invokeSuspend$$inlined$map$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                        Object objCollect = titleScene.collect(new AnonymousClass2(flowCollector), continuation);
                        if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objCollect;
                        }
                        return Unit.INSTANCE;
                    }

                    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.ContinuesChatLogic$onCreate$2$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector a;

                        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.ContinuesChatLogic$onCreate$2$invokeSuspend$$inlined$map$1$2", f = "ContinuesChatLogic.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                        /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.ContinuesChatLogic$onCreate$2$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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

                        public AnonymousClass2(FlowCollector flowCollector) {
                            this.a = flowCollector;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                            /*
                                r5 = this;
                                boolean r0 = r7 instanceof com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.ContinuesChatLogic$onCreate$2$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L3b
                                r4 = r7
                                com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.ContinuesChatLogic$onCreate$2$invokeSuspend$$inlined$map$1$2$1 r4 = (com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.ContinuesChatLogic$onCreate$2$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                                int r2 = r4.label
                                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                                r0 = r2 & r1
                                if (r0 == 0) goto L3b
                                int r2 = r2 - r1
                                r4.label = r2
                            L12:
                                java.lang.Object r1 = r4.result
                                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r0 = r4.label
                                r2 = 1
                                if (r0 == 0) goto L25
                                if (r0 != r2) goto L41
                                kotlin.ResultKt.throwOnFailure(r1)
                            L22:
                                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                return r0
                            L25:
                                kotlin.ResultKt.throwOnFailure(r1)
                                kotlinx.coroutines.flow.FlowCollector r1 = r5.a
                                r6.getClass()
                                r0 = 0
                                java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
                                r4.label = r2
                                java.lang.Object r0 = r1.emit(r0, r4)
                                if (r0 != r3) goto L22
                                return r3
                            L3b:
                                com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.ContinuesChatLogic$onCreate$2$invokeSuspend$$inlined$map$1$2$1 r4 = new com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.ContinuesChatLogic$onCreate$2$invokeSuspend$$inlined$map$1$2$1
                                r4.<init>(r7)
                                goto L12
                            L41:
                                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                r1.<init>(r0)
                                throw r1
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.ContinuesChatLogic$onCreate$2$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }
                };
                final ContinuesChatLogic continuesChatLogic = ContinuesChatLogic.this;
                FlowCollector<? super Boolean> flowCollector = new FlowCollector() { // from class: X.0Knm
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        if (!((Boolean) obj2).booleanValue()) {
                            continuesChatLogic.updateContinueChatIcon();
                        }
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
    public ContinuesChatLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.titleController$delegate = getInjectionAware().LJIIIZ(this, TitleController.class, null);
        this.conversationInfoServiceLogic$delegate = getInjectionAware().LJI(this, ConversationInfoServiceLogic.class, null);
    }
}
