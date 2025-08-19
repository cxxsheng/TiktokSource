package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.flash.gather.FlashMobGatherTitleApi;
import com.ss.android.ugc.aweme.sticker.flash.gather.FlashMobGatherTitleResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerCommonLogicComponent$gatherSameTitle$2$2", f = "FlashMobStickerCommonLogicApi.kt", i = {}, l = {209}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class FlashMobStickerCommonLogicComponent$gatherSameTitle$2$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $flashMobId;
    public final /* synthetic */ Function1<Throwable, Unit> $onFailed;
    public final /* synthetic */ Function1<InteractStickerStruct, Unit> $onSuccess;
    public final /* synthetic */ String $title;
    public int label;
    public final /* synthetic */ FlashMobStickerCommonLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlashMobStickerCommonLogicComponent$gatherSameTitle$2$2(FlashMobStickerCommonLogicComponent flashMobStickerCommonLogicComponent, String str, String str2, Function1<? super Throwable, Unit> function1, Function1<? super InteractStickerStruct, Unit> function12, Continuation<? super FlashMobStickerCommonLogicComponent$gatherSameTitle$2$2> continuation) {
        super(2, continuation);
        this.this$0 = flashMobStickerCommonLogicComponent;
        this.$title = str;
        this.$flashMobId = str2;
        this.$onFailed = function1;
        this.$onSuccess = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlashMobStickerCommonLogicComponent$gatherSameTitle$2$2(this.this$0, this.$title, this.$flashMobId, this.$onFailed, this.$onSuccess, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerCommonLogicComponent$gatherSameTitle$2$2$2", f = "FlashMobStickerCommonLogicApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerCommonLogicComponent$gatherSameTitle$2$2$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super FlashMobGatherTitleResponse>, Throwable, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<Throwable, Unit> $onFailed;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function1<? super Throwable, Unit> function1, Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
            this.$onFailed = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super FlashMobGatherTitleResponse> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$onFailed, continuation);
            anonymousClass2.L$0 = th;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$onFailed.invoke(this.L$0);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerCommonLogicComponent$gatherSameTitle$2$2$1", f = "FlashMobStickerCommonLogicApi.kt", i = {0}, l = {202, 203}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerCommonLogicComponent$gatherSameTitle$2$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super FlashMobGatherTitleResponse>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $flashMobId;
        public final /* synthetic */ String $title;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ FlashMobStickerCommonLogicComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FlashMobStickerCommonLogicComponent flashMobStickerCommonLogicComponent, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = flashMobStickerCommonLogicComponent;
            this.$title = str;
            this.$flashMobId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$title, this.$flashMobId, continuation);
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
                Deferred<FlashMobGatherTitleResponse> sameFlashMobInfoStructAsync = ((FlashMobGatherTitleApi) this.this$0.i.getValue()).getSameFlashMobInfoStructAsync(this.$title, this.$flashMobId, false, IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).effectSdkService().getEffectSDKVersion());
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
            Flow flowM3542catch = FlowKt.m3542catch(FlowKt.flowOn(FlowKt.flow(new AnonymousClass1(this.this$0, this.$title, this.$flashMobId, null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), new AnonymousClass2(this.$onFailed, null));
            final FlashMobStickerCommonLogicComponent flashMobStickerCommonLogicComponent = this.this$0;
            final String str = this.$title;
            final Function1<InteractStickerStruct, Unit> function1 = this.$onSuccess;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.08x5
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    FlashMobGatherTitleResponse flashMobGatherTitleResponse = (FlashMobGatherTitleResponse) obj2;
                    InteractStickerStruct interactStickerStruct = flashMobGatherTitleResponse.getInteractStickerStruct();
                    InteractStickerStruct interactStickerStruct2 = flashMobGatherTitleResponse.getInteractStickerStruct();
                    if (interactStickerStruct2 != null) {
                        flashMobGatherTitleResponse.setInteractStickerStruct((InteractStickerStruct) C2325508x8.LIZ(C2325508x8.LIZJ(interactStickerStruct2), InteractStickerStruct.class));
                    }
                    flashMobStickerCommonLogicComponent.g.put(str, flashMobGatherTitleResponse);
                    function1.invoke(interactStickerStruct);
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
