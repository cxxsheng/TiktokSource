package com.ss.android.ugc.aweme.interactsticker.flashmob;

import X.C743570SzQ;
import X.C743850Szs;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonArray;
import com.ss.android.ttve.nativePort.TEEffectUtils;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobEffectBindApi;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobEffectBindResponse;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerViewModel$bindEffectFlashMobSticker$4", f = "RecordFlashMobStickerViewModel.kt", i = {}, l = {441}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class RecordFlashMobStickerViewModel$bindEffectFlashMobSticker$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C743570SzQ $request;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ RecordFlashMobStickerViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordFlashMobStickerViewModel$bindEffectFlashMobSticker$4(RecordFlashMobStickerViewModel recordFlashMobStickerViewModel, C743570SzQ c743570SzQ, Continuation<? super RecordFlashMobStickerViewModel$bindEffectFlashMobSticker$4> continuation) {
        super(2, continuation);
        this.this$0 = recordFlashMobStickerViewModel;
        this.$request = c743570SzQ;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecordFlashMobStickerViewModel$bindEffectFlashMobSticker$4 recordFlashMobStickerViewModel$bindEffectFlashMobSticker$4 = new RecordFlashMobStickerViewModel$bindEffectFlashMobSticker$4(this.this$0, this.$request, continuation);
        recordFlashMobStickerViewModel$bindEffectFlashMobSticker$4.L$0 = obj;
        return recordFlashMobStickerViewModel$bindEffectFlashMobSticker$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerViewModel$bindEffectFlashMobSticker$4$1", f = "RecordFlashMobStickerViewModel.kt", i = {0}, l = {427, 428}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerViewModel$bindEffectFlashMobSticker$4$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super FlashMobEffectBindResponse>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C743570SzQ $request;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ RecordFlashMobStickerViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(RecordFlashMobStickerViewModel recordFlashMobStickerViewModel, C743570SzQ c743570SzQ, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = recordFlashMobStickerViewModel;
            this.$request = c743570SzQ;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$request, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super FlashMobEffectBindResponse> flowCollector, Continuation<? super Unit> continuation) {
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
                FlashMobEffectBindApi flashMobEffectBindApi = (FlashMobEffectBindApi) this.this$0.s.getValue();
                JsonArray jsonArray = new JsonArray();
                jsonArray.add(Boxing.boxInt(1));
                Deferred<FlashMobEffectBindResponse> flashMobEffectBindInfoAsync = flashMobEffectBindApi.getFlashMobEffectBindInfoAsync(2, jsonArray.toString(), this.$request.LIZ, false, true, TEEffectUtils.getEffectVersion());
                this.L$0 = flowCollector;
                this.label = 1;
                obj = flashMobEffectBindInfoAsync.await(this);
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

    @DebugMetadata(c = "com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerViewModel$bindEffectFlashMobSticker$4$2", f = "RecordFlashMobStickerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerViewModel$bindEffectFlashMobSticker$4$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super FlashMobEffectBindResponse>, Throwable, Continuation<? super Unit>, Object> {
        public final /* synthetic */ CoroutineScope $$this$launch;
        public final /* synthetic */ C743570SzQ $request;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ RecordFlashMobStickerViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(RecordFlashMobStickerViewModel recordFlashMobStickerViewModel, C743570SzQ c743570SzQ, CoroutineScope coroutineScope, Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
            this.this$0 = recordFlashMobStickerViewModel;
            this.$request = c743570SzQ;
            this.$$this$launch = coroutineScope;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super FlashMobEffectBindResponse> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$request, this.$$this$launch, continuation);
            anonymousClass2.L$0 = th;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Throwable th = (Throwable) this.L$0;
                this.this$0.r.remove(this.$request.LIZ);
                C743850Szs.LIZJ.LJIILL("RecordFlashMob", "bindEffectFlashMobSticker", th);
                if (!CoroutineScopeKt.isActive(this.$$this$launch)) {
                    return Unit.INSTANCE;
                }
                C743570SzQ c743570SzQ = this.$request;
                c743570SzQ.LIZJ.invoke(c743570SzQ.LIZ);
                this.this$0.al1();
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
            Flow flowM3542catch = FlowKt.m3542catch(FlowKt.flowOn(FlowKt.flow(new AnonymousClass1(this.this$0, this.$request, null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), new AnonymousClass2(this.this$0, this.$request, coroutineScope, null));
            final RecordFlashMobStickerViewModel recordFlashMobStickerViewModel = this.this$0;
            final C743570SzQ c743570SzQ = this.$request;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0SzM
                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    FlashMobInfoStruct flashMobInfoStruct;
                    String str;
                    FlashMobInfoStruct flashMobInfoStruct2;
                    String str2;
                    C1882970yzU c1882970yzU;
                    FlashMobInfoStruct flashMobInfoStruct3;
                    FlashMobEffectBindResponse flashMobEffectBindResponse = (FlashMobEffectBindResponse) obj2;
                    recordFlashMobStickerViewModel.r.remove(c743570SzQ.LIZ);
                    List<C1882970yzU> listLJJLIIIJLJLI = flashMobEffectBindResponse.LJJLIIIJLJLI();
                    InteractStickerStruct interactStickerStructLIZ = null;
                    if (listLJJLIIIJLJLI != null && (c1882970yzU = (C1882970yzU) CollectionsKt___CollectionsKt.getOrNull(listLJJLIIIJLJLI, 0)) != null && (interactStickerStructLIZ = c1882970yzU.LIZ()) != null && (flashMobInfoStruct3 = interactStickerStructLIZ.flashMobInfo) != null) {
                        flashMobInfoStruct3.isJoinMode = true;
                    }
                    if (!CoroutineScopeKt.isActive(coroutineScope)) {
                        if (interactStickerStructLIZ != null && (flashMobInfoStruct2 = interactStickerStructLIZ.flashMobInfo) != null && (str2 = flashMobInfoStruct2.text) != null && str2.length() != 0) {
                            recordFlashMobStickerViewModel.f10964t.put(c743570SzQ.LIZ, flashMobEffectBindResponse);
                        }
                        return Unit.INSTANCE;
                    }
                    if (interactStickerStructLIZ != null && flashMobEffectBindResponse.status_code == 0 && (flashMobInfoStruct = interactStickerStructLIZ.flashMobInfo) != null && (str = flashMobInfoStruct.text) != null && str.length() != 0) {
                        C743570SzQ c743570SzQ2 = c743570SzQ;
                        if (c743570SzQ2.LIZIZ.invoke(c743570SzQ2.LIZ).booleanValue()) {
                            recordFlashMobStickerViewModel.u.setValue(interactStickerStructLIZ);
                        } else {
                            recordFlashMobStickerViewModel.al1();
                        }
                        recordFlashMobStickerViewModel.f10964t.put(c743570SzQ.LIZ, C2325508x8.LIZ(C2325508x8.LIZJ(flashMobEffectBindResponse), FlashMobEffectBindResponse.class));
                        C743850Szs c743850Szs = C743850Szs.LIZJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("effectId:");
                        sb.append(c743570SzQ.LIZ);
                        sb.append(" onSuccess struct:");
                        sb.append(interactStickerStructLIZ);
                        c743850Szs.LJIILIIL("RecordFlashMob", "bindEffectFlashMobSticker", StringBuilderCache.release(sb));
                        return Unit.INSTANCE;
                    }
                    C743570SzQ c743570SzQ3 = c743570SzQ;
                    c743570SzQ3.LIZJ.invoke(c743570SzQ3.LIZ);
                    recordFlashMobStickerViewModel.al1();
                    C743850Szs c743850Szs2 = C743850Szs.LIZJ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("fail response:");
                    sb2.append(flashMobEffectBindResponse);
                    c743850Szs2.LJIILJJIL("RecordFlashMob", "bindEffectFlashMobSticker", StringBuilderCache.release(sb2));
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
