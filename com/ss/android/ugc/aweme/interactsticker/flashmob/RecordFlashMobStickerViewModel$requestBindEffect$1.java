package com.ss.android.ugc.aweme.interactsticker.flashmob;

import X.C743850Szs;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.sticker.flash.gather.FlashMobGatherTitleApi;
import com.ss.android.ugc.aweme.sticker.flash.gather.FlashMobGatherTitleResponse;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerViewModel$requestBindEffect$1", f = "RecordFlashMobStickerViewModel.kt", i = {}, l = {491}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class RecordFlashMobStickerViewModel$requestBindEffect$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $flashMobId;
    public final /* synthetic */ String $flashMobTitle;
    public final /* synthetic */ Function0<Unit> $onFail;
    public final /* synthetic */ Function1<Effect, Unit> $onSuccess;
    public int label;
    public final /* synthetic */ RecordFlashMobStickerViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RecordFlashMobStickerViewModel$requestBindEffect$1(RecordFlashMobStickerViewModel recordFlashMobStickerViewModel, String str, String str2, Function0<Unit> function0, Function1<? super Effect, Unit> function1, Continuation<? super RecordFlashMobStickerViewModel$requestBindEffect$1> continuation) {
        super(2, continuation);
        this.this$0 = recordFlashMobStickerViewModel;
        this.$flashMobTitle = str;
        this.$flashMobId = str2;
        this.$onFail = function0;
        this.$onSuccess = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecordFlashMobStickerViewModel$requestBindEffect$1(this.this$0, this.$flashMobTitle, this.$flashMobId, this.$onFail, this.$onSuccess, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerViewModel$requestBindEffect$1$2", f = "RecordFlashMobStickerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerViewModel$requestBindEffect$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super FlashMobGatherTitleResponse>, Throwable, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function0<Unit> $onFail;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function0<Unit> function0, Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
            this.$onFail = function0;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super FlashMobGatherTitleResponse> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$onFail, continuation);
            anonymousClass2.L$0 = th;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Throwable th = (Throwable) this.L$0;
                this.$onFail.invoke();
                C743850Szs.LIZJ.LJIILL("RecordFlashMob", "requestBindEffect", th);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerViewModel$requestBindEffect$1$1", f = "RecordFlashMobStickerViewModel.kt", i = {0}, l = {483, 484}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerViewModel$requestBindEffect$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super FlashMobGatherTitleResponse>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $flashMobId;
        public final /* synthetic */ String $flashMobTitle;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ RecordFlashMobStickerViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(RecordFlashMobStickerViewModel recordFlashMobStickerViewModel, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = recordFlashMobStickerViewModel;
            this.$flashMobTitle = str;
            this.$flashMobId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$flashMobTitle, this.$flashMobId, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super FlashMobGatherTitleResponse> flowCollector, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector;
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
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                flowCollector = (FlowCollector) this.L$0;
                Deferred<FlashMobGatherTitleResponse> sameFlashMobInfoStructAsync = ((FlashMobGatherTitleApi) this.this$0.l.getValue()).getSameFlashMobInfoStructAsync(this.$flashMobTitle, this.$flashMobId, true, IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).effectSdkService().getEffectSDKVersion());
                this.L$0 = flowCollector;
                this.label = 1;
                obj = sameFlashMobInfoStructAsync.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.L$0 = null;
            this.label = 2;
            if (flowCollector.emit(obj, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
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
            Flow flowM3542catch = FlowKt.m3542catch(FlowKt.flowOn(FlowKt.flow(new AnonymousClass1(this.this$0, this.$flashMobTitle, this.$flashMobId, null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), new AnonymousClass2(this.$onFail, null));
            final Function0<Unit> function0 = this.$onFail;
            final String str = this.$flashMobTitle;
            final String str2 = this.$flashMobId;
            final Function1<Effect, Unit> function1 = this.$onSuccess;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.08x3
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    FlashMobGatherTitleResponse flashMobGatherTitleResponse = (FlashMobGatherTitleResponse) obj2;
                    Effect effect = flashMobGatherTitleResponse.getEffect();
                    if (flashMobGatherTitleResponse.status_code == 0 && effect != null) {
                        function1.invoke(effect);
                        return Unit.INSTANCE;
                    }
                    function0.invoke();
                    C743850Szs c743850Szs = C743850Szs.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("not exist effect! title:");
                    sb.append(str);
                    sb.append(" id:");
                    sb.append(str2);
                    c743850Szs.LJIILLIIL("RecordFlashMob", "requestBindEffect", StringBuilderCache.release(sb));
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
