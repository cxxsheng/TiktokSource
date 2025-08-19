package com.ss.android.ugc.aweme.im.business.chat.feature.onlinestatus;

import X.C1853280yDb;
import X.C2333108yM;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.abtest.IMActiveStatusAccurateSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ActiveStatusAccurateHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.onlinestatus.SingleUserActiveServiceLogic$startReportAccurateTask$1", f = "SingleUserActiveServiceLogic.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class SingleUserActiveServiceLogic$startReportAccurateTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $showUid;
    public int label;
    public final /* synthetic */ SingleUserActiveServiceLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleUserActiveServiceLogic$startReportAccurateTask$1(SingleUserActiveServiceLogic singleUserActiveServiceLogic, String str, Continuation<? super SingleUserActiveServiceLogic$startReportAccurateTask$1> continuation) {
        super(2, continuation);
        this.this$0 = singleUserActiveServiceLogic;
        this.$showUid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SingleUserActiveServiceLogic$startReportAccurateTask$1(this.this$0, this.$showUid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.onlinestatus.SingleUserActiveServiceLogic$startReportAccurateTask$1$1", f = "SingleUserActiveServiceLogic.kt", i = {}, l = {309}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.onlinestatus.SingleUserActiveServiceLogic$startReportAccurateTask$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Flow<Integer> $heartbeatFlow;
        public final /* synthetic */ LifecycleOwner $lifecycleOwner;
        public final /* synthetic */ String $showUid;
        public int label;
        public final /* synthetic */ SingleUserActiveServiceLogic this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LifecycleOwner lifecycleOwner, SingleUserActiveServiceLogic singleUserActiveServiceLogic, Flow<Integer> flow, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$lifecycleOwner = lifecycleOwner;
            this.this$0 = singleUserActiveServiceLogic;
            this.$heartbeatFlow = flow;
            this.$showUid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$lifecycleOwner, this.this$0, this.$heartbeatFlow, this.$showUid, continuation);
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
                LifecycleOwner lifecycleOwner = this.$lifecycleOwner;
                Lifecycle.State state = Lifecycle.State.RESUMED;
                C02721 c02721 = new C02721(this.this$0, this.$heartbeatFlow, this.$showUid, null);
                this.label = 1;
                if (C2333108yM.LIZ(lifecycleOwner, state, c02721, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.onlinestatus.SingleUserActiveServiceLogic$startReportAccurateTask$1$1$1", f = "SingleUserActiveServiceLogic.kt", i = {}, l = {315, 317}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.onlinestatus.SingleUserActiveServiceLogic$startReportAccurateTask$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02721 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Flow<Integer> $heartbeatFlow;
            public final /* synthetic */ String $showUid;
            public int label;
            public final /* synthetic */ SingleUserActiveServiceLogic this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02721(SingleUserActiveServiceLogic singleUserActiveServiceLogic, Flow<Integer> flow, String str, Continuation<? super C02721> continuation) {
                super(2, continuation);
                this.this$0 = singleUserActiveServiceLogic;
                this.$heartbeatFlow = flow;
                this.$showUid = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02721(this.this$0, this.$heartbeatFlow, this.$showUid, continuation);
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
                    if (i != 1) {
                        if (i == 2) {
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    if (!ActiveStatusAccurateHelper.LIZ(this.this$0.g.getFromUser())) {
                        SingleUserActiveServiceLogic singleUserActiveServiceLogic = this.this$0;
                        Job job = singleUserActiveServiceLogic.l;
                        if (job != null) {
                            JobKt__JobKt.cancel$default(job, "user_status changed", null, 2, null);
                        }
                        singleUserActiveServiceLogic.l = null;
                        return Unit.INSTANCE;
                    }
                    long jLIZIZ = ((C1853280yDb) IMActiveStatusAccurateSetting.LIZIZ.getValue()).LIZIZ();
                    this.label = 1;
                    if (DelayKt.delay(jLIZIZ, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                IMLog2.LJIIJ(IMModuleTag.ACTIVE_STATUS, "startReportShowUITask repeatOnLifecycle onResume 重新订阅", null);
                Flow<Integer> flow = this.$heartbeatFlow;
                final SingleUserActiveServiceLogic singleUserActiveServiceLogic2 = this.this$0;
                final String str = this.$showUid;
                FlowCollector<? super Integer> flowCollector = new FlowCollector() { // from class: X.0usU
                    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r14, kotlin.coroutines.Continuation r15) {
                        /*
                            r13 = this;
                            java.lang.Number r14 = (java.lang.Number) r14
                            int r8 = r14.intValue()
                            com.ss.android.ugc.aweme.im.business.chat.feature.onlinestatus.SingleUserActiveServiceLogic r3 = r1
                            kotlin.properties.ReadOnlyProperty r2 = r3.k
                            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.ss.android.ugc.aweme.im.business.chat.feature.onlinestatus.SingleUserActiveServiceLogic.f10469m
                            r0 = 2
                            r0 = r1[r0]
                            java.lang.Object r0 = r2.getValue(r3, r0)
                            com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleLogicApi r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleLogicApi) r0
                            if (r0 == 0) goto L32
                            java.lang.Long r0 = r0.getShowLastActiveTime()
                            if (r0 == 0) goto L32
                            long r11 = r0.longValue()
                        L21:
                            r1 = 1
                            int r0 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
                            r3 = 0
                            if (r0 >= 0) goto L35
                            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.ACTIVE_STATUS
                            java.lang.String r0 = "startReportShowUITask showLastActiveTime<1"
                            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r1, r0, r3)
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            return r0
                        L32:
                            r11 = -1
                            goto L21
                        L35:
                            java.lang.String r7 = "chat_room"
                            boolean r0 = com.ss.android.ugc.aweme.im.sdk.relations.core.active.ActiveStatusAccurateHelper.LIZLLL(r7)
                            if (r0 != 0) goto L40
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            return r0
                        L40:
                            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.ACTIVE_STATUS
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "chatroom tartReportAccurateTask,reportIndex="
                            r1.append(r0)
                            r1.append(r8)
                            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r3)
                            java.lang.String r6 = r2
                            com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager r0 = com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager.LIZ
                            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r11)
                            if (r0 == 0) goto L90
                            r0.longValue()
                            long r9 = r0.longValue()
                            X.0yF8 r0 = com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager.LJIILIIL()
                            X.0yFK r1 = r0.LIZJ
                            java.lang.String r0 = "config"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                            long r4 = X.C539460Kyz.LIZ()
                            int r0 = r1.LIZIZ()
                            long r2 = (long) r0
                            r0 = 1000(0x3e8, double:4.94E-321)
                            long r2 = r2 * r0
                            long r9 = r9 + r2
                            long r4 = r4 - r9
                            r1 = 0
                            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                            if (r0 > 0) goto L90
                            r1 = 1
                        L86:
                            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r11)
                            com.ss.android.ugc.aweme.im.sdk.relations.core.active.ActiveStatusAccurateHelper.LIZJ(r8, r0, r7, r6, r1)
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            return r0
                        L90:
                            r1 = 0
                            goto L86
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1724870usU.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                };
                this.label = 2;
                if (flow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.this$0.getInjectionAware().get(LifecycleOwner.class, null);
            Flow flow = FlowKt.flow(new SingleUserActiveServiceLogic$startReportAccurateTask$1$heartbeatFlow$1(null));
            SingleUserActiveServiceLogic singleUserActiveServiceLogic = this.this$0;
            singleUserActiveServiceLogic.l = BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ(singleUserActiveServiceLogic), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(lifecycleOwner, this.this$0, flow, this.$showUid, null), 2, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
