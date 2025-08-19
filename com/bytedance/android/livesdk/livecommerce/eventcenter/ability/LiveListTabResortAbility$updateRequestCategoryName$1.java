package com.bytedance.android.livesdk.livecommerce.eventcenter.ability;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.eventcenter.ability.LiveListTabResortAbility;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.bytedance.android.livesdk.livecommerce.eventcenter.ability.LiveListTabResortAbility$updateRequestCategoryName$1", f = "LiveListTabResortAbility.kt", i = {}, l = {209}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LiveListTabResortAbility$updateRequestCategoryName$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LiveListTabResortAbility this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveListTabResortAbility$updateRequestCategoryName$1(LiveListTabResortAbility liveListTabResortAbility, Continuation<? super LiveListTabResortAbility$updateRequestCategoryName$1> continuation) {
        super(2, continuation);
        this.this$0 = liveListTabResortAbility;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LiveListTabResortAbility$updateRequestCategoryName$1 liveListTabResortAbility$updateRequestCategoryName$1 = new LiveListTabResortAbility$updateRequestCategoryName$1(this.this$0, continuation);
        liveListTabResortAbility$updateRequestCategoryName$1.L$0 = obj;
        return liveListTabResortAbility$updateRequestCategoryName$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.android.livesdk.livecommerce.eventcenter.ability.LiveListTabResortAbility$updateRequestCategoryName$1$2", f = "LiveListTabResortAbility.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.livesdk.livecommerce.eventcenter.ability.LiveListTabResortAbility$updateRequestCategoryName$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super Pair<? extends Long, ? extends String>>, Throwable, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Pair<? extends Long, ? extends String>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super Pair<Long, String>>) flowCollector, th, continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super Pair<Long, String>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = th;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ECExceptionMonitor.ensureNotReachHere((Throwable) this.L$0);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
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
            final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Flow flowM3542catch = FlowKt.m3542catch(FlowKt.flow(new LiveListTabResortAbility$updateRequestCategoryName$1$invokeSuspend$$inlined$transform$1(FlowKt.flowOn(FlowKt.flowOf(TuplesKt.to(Boxing.boxLong(System.currentTimeMillis()), this.this$0.LIZJ())), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, this.this$0)), new AnonymousClass2(null));
            final LiveListTabResortAbility liveListTabResortAbility = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0yw2
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    String str;
                    Pair pair = (Pair) obj2;
                    if (pair.getSecond() != null && ((Number) pair.getFirst()).longValue() > liveListTabResortAbility.LIZLLL) {
                        CoroutineScope coroutineScope2 = coroutineScope;
                        LiveListTabResortAbility liveListTabResortAbility2 = liveListTabResortAbility;
                        synchronized (coroutineScope2) {
                            if (((Number) pair.getFirst()).longValue() > liveListTabResortAbility2.LIZLLL) {
                                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LiveListTabResortAbility");
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("updateRequestCategoryName from: ");
                                if (liveListTabResortAbility2.LIZLLL().LJFF() == 2) {
                                    str = liveListTabResortAbility2.LIZJ;
                                } else {
                                    str = null;
                                }
                                sb.append(str);
                                sb.append(" to ");
                                sb.append((String) pair.getSecond());
                                sb.append(" oldTime: ");
                                sb.append(liveListTabResortAbility2.LIZLLL);
                                sb.append(" updateTime: ");
                                sb.append(((Number) pair.getFirst()).longValue());
                                eCLoggerTag.i(StringBuilderCache.release(sb));
                                liveListTabResortAbility2.LIZLLL = ((Number) pair.getFirst()).longValue();
                                liveListTabResortAbility2.LIZJ = (String) pair.getSecond();
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowM3542catch.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
