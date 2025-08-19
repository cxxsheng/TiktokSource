package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C1776250wDM;
import X.C1G59;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.AICreationAddEnable;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2$fetchEffectAndApply$3", f = "InfiniAICreationComponent2.kt", i = {0, 1, 2}, l = {1302, 1316, 1341, 1351, 1359}, m = "invokeSuspend", n = {"responseEffect", "responseEffect", "responseEffect"}, s = {"L$0", "L$0", "L$0"})
/* loaded from: classes2.dex */
public final class InfiniAICreationComponent2$fetchEffectAndApply$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<Effect> $bizEffect;
    public final /* synthetic */ boolean $clear;
    public final /* synthetic */ Ref.BooleanRef $needDownload;
    public final /* synthetic */ Effect $originalEffect;
    public final /* synthetic */ Effect $targetApplyEffect;
    public final /* synthetic */ String $targetApplyEffectId;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ InfiniAICreationComponent2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAICreationComponent2$fetchEffectAndApply$3(Effect effect, Ref.ObjectRef<Effect> objectRef, InfiniAICreationComponent2 infiniAICreationComponent2, String str, Ref.BooleanRef booleanRef, Effect effect2, boolean z, Continuation<? super InfiniAICreationComponent2$fetchEffectAndApply$3> continuation) {
        super(2, continuation);
        this.$targetApplyEffect = effect;
        this.$bizEffect = objectRef;
        this.this$0 = infiniAICreationComponent2;
        this.$targetApplyEffectId = str;
        this.$needDownload = booleanRef;
        this.$originalEffect = effect2;
        this.$clear = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniAICreationComponent2$fetchEffectAndApply$3(this.$targetApplyEffect, this.$bizEffect, this.this$0, this.$targetApplyEffectId, this.$needDownload, this.$originalEffect, this.$clear, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2$fetchEffectAndApply$3$5", f = "InfiniAICreationComponent2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2$fetchEffectAndApply$3$5, reason: invalid class name */
    public static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Exception $e;
        public int label;
        public final /* synthetic */ InfiniAICreationComponent2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(Exception exc, InfiniAICreationComponent2 infiniAICreationComponent2, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$e = exc;
            this.this$0 = infiniAICreationComponent2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass5(this.$e, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InfiniAICreationComponent2.EffectDownloadException effectDownloadException;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetchEffect: exception = ");
                sb.append(this.$e);
                C1G59.LJII(c1776250wDM, "AICreation_aigc_unify_2", StringBuilderCache.release(sb));
                InfiniAICreationComponent2 infiniAICreationComponent2 = this.this$0;
                Exception exc = this.$e;
                if (exc instanceof InfiniAICreationComponent2.EffectDownloadException) {
                    effectDownloadException = (InfiniAICreationComponent2.EffectDownloadException) exc;
                } else {
                    effectDownloadException = null;
                }
                InfiniAICreationComponent2.z0(infiniAICreationComponent2, effectDownloadException);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2$fetchEffectAndApply$3$1", f = "InfiniAICreationComponent2.kt", i = {0}, l = {1312, 1313}, m = "invokeSuspend", n = {"targetApplyEffectDef"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2$fetchEffectAndApply$3$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Effect>, Object> {
        public final /* synthetic */ Ref.ObjectRef<Effect> $bizEffect;
        public final /* synthetic */ String $targetApplyEffectId;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ InfiniAICreationComponent2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InfiniAICreationComponent2 infiniAICreationComponent2, String str, Ref.ObjectRef<Effect> objectRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = infiniAICreationComponent2;
            this.$targetApplyEffectId = str;
            this.$bizEffect = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$targetApplyEffectId, this.$bizEffect, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Effect> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Deferred deferredAsync$default;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                deferredAsync$default = (Deferred) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new InfiniAICreationComponent2$fetchEffectAndApply$3$1$targetApplyEffectDef$1(this.this$0, this.$targetApplyEffectId, null), 3, null);
                Deferred[] deferredArr = {deferredAsync$default, BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new InfiniAICreationComponent2$fetchEffectAndApply$3$1$originEffectDef$1(this.this$0, this.$bizEffect, null), 3, null)};
                this.L$0 = deferredAsync$default;
                this.label = 1;
                if (AwaitKt.awaitAll(deferredArr, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.L$0 = null;
            this.label = 2;
            obj = deferredAsync$default.await(this);
            if (obj != coroutine_suspended) {
                return obj;
            }
            return coroutine_suspended;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2$fetchEffectAndApply$3$3", f = "InfiniAICreationComponent2.kt", i = {}, l = {1343}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2$fetchEffectAndApply$3$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.ObjectRef<Effect> $responseEffect;
        public int label;
        public final /* synthetic */ InfiniAICreationComponent2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(InfiniAICreationComponent2 infiniAICreationComponent2, Ref.ObjectRef<Effect> objectRef, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = infiniAICreationComponent2;
            this.$responseEffect = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, this.$responseEffect, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AICreationQueueInfo aiCreationQueueInfo;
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
                AICreationEditModel aiCreationEditModel = this.this$0.c.getAiCreationEditModel();
                String effectId = null;
                if (aiCreationEditModel == null || (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) == null) {
                    return null;
                }
                InfiniAICreationComponent2 infiniAICreationComponent2 = this.this$0;
                Effect effect = this.$responseEffect.element;
                if (effect != null) {
                    effectId = effect.getEffectId();
                }
                this.label = 1;
                obj = infiniAICreationComponent2.u0(aiCreationQueueInfo, effectId, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (((Boolean) obj).booleanValue()) {
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("download async image failed");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2$fetchEffectAndApply$3$4", f = "InfiniAICreationComponent2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2$fetchEffectAndApply$3$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ boolean $clear;
        public final /* synthetic */ Ref.BooleanRef $needDownload;
        public final /* synthetic */ Ref.ObjectRef<Effect> $responseEffect;
        public int label;
        public final /* synthetic */ InfiniAICreationComponent2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Ref.ObjectRef<Effect> objectRef, InfiniAICreationComponent2 infiniAICreationComponent2, boolean z, Ref.BooleanRef booleanRef, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$responseEffect = objectRef;
            this.this$0 = infiniAICreationComponent2;
            this.$clear = z;
            this.$needDownload = booleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$responseEffect, this.this$0, this.$clear, this.$needDownload, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$responseEffect.element != null && this.this$0.c.getEffect() != null) {
                    InfiniAICreationComponent2 infiniAICreationComponent2 = this.this$0;
                    Effect effect = this.$responseEffect.element;
                    Intrinsics.checkNotNull(effect);
                    Effect effect2 = this.this$0.c.getEffect();
                    Intrinsics.checkNotNull(effect2);
                    infiniAICreationComponent2.W0(effect, effect2, this.$clear, true, !this.$needDownload.element);
                } else {
                    InfiniAICreationComponent2.z0(this.this$0, null);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2$fetchEffectAndApply$3$2", f = "InfiniAICreationComponent2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2$fetchEffectAndApply$3$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Effect $originalEffect;
        public final /* synthetic */ Ref.ObjectRef<Effect> $responseEffect;
        public int label;
        public final /* synthetic */ InfiniAICreationComponent2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Ref.ObjectRef<Effect> objectRef, InfiniAICreationComponent2 infiniAICreationComponent2, Effect effect, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$responseEffect = objectRef;
            this.this$0 = infiniAICreationComponent2;
            this.$originalEffect = effect;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$responseEffect, this.this$0, this.$originalEffect, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Effect effect;
            List<String> music;
            Effect effect2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                String str = null;
                if (this.$responseEffect.element == null) {
                    InfiniAICreationComponent2.z0(this.this$0, null);
                } else {
                    InfiniAICreationComponent2 infiniAICreationComponent2 = this.this$0;
                    infiniAICreationComponent2.getClass();
                    AICreationAddEnable.LIZ();
                    infiniAICreationComponent2.z = true;
                    if (this.$originalEffect == null && this.$responseEffect.element != null && !this.this$0.getCreationData().realFromDraft()) {
                        InfiniAICreationComponent2 infiniAICreationComponent22 = this.this$0;
                        if (!infiniAICreationComponent22.T ? !((effect = this.$responseEffect.element) == null || (music = effect.getMusic()) == null) : !((effect2 = infiniAICreationComponent22.c.getEffect()) == null || (music = effect2.getMusic()) == null)) {
                            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) music);
                        }
                        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fetchEffect: music fallback, musicId = ");
                        sb.append(str);
                        sb.append(", responseEffect = ");
                        sb.append(this.$responseEffect.element);
                        C1G59.LJII(c1776250wDM, "AICreation_aigc_unify_2", StringBuilderCache.release(sb));
                        this.this$0.s0(str);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072 A[Catch: Exception -> 0x0169, TryCatch #0 {Exception -> 0x0169, blocks: (B:12:0x0023, B:66:0x0145, B:67:0x0148, B:43:0x00f9, B:44:0x00fc, B:24:0x0068, B:26:0x0072, B:28:0x0078, B:48:0x0107, B:50:0x010f, B:52:0x0115, B:53:0x0119, B:55:0x011f, B:57:0x0123, B:63:0x012f, B:38:0x00d7, B:39:0x00da, B:17:0x0040, B:19:0x0049, B:21:0x004f, B:23:0x0061, B:31:0x0080, B:33:0x008c, B:34:0x00ad), top: B:80:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0107 A[Catch: Exception -> 0x0169, TryCatch #0 {Exception -> 0x0169, blocks: (B:12:0x0023, B:66:0x0145, B:67:0x0148, B:43:0x00f9, B:44:0x00fc, B:24:0x0068, B:26:0x0072, B:28:0x0078, B:48:0x0107, B:50:0x010f, B:52:0x0115, B:53:0x0119, B:55:0x011f, B:57:0x0123, B:63:0x012f, B:38:0x00d7, B:39:0x00da, B:17:0x0040, B:19:0x0049, B:21:0x004f, B:23:0x0061, B:31:0x0080, B:33:0x008c, B:34:0x00ad), top: B:80:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012f A[Catch: Exception -> 0x0169, TryCatch #0 {Exception -> 0x0169, blocks: (B:12:0x0023, B:66:0x0145, B:67:0x0148, B:43:0x00f9, B:44:0x00fc, B:24:0x0068, B:26:0x0072, B:28:0x0078, B:48:0x0107, B:50:0x010f, B:52:0x0115, B:53:0x0119, B:55:0x011f, B:57:0x0123, B:63:0x012f, B:38:0x00d7, B:39:0x00da, B:17:0x0040, B:19:0x0049, B:21:0x004f, B:23:0x0061, B:31:0x0080, B:33:0x008c, B:34:0x00ad), top: B:80:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0168  */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, com.ss.android.ugc.effectmanager.effect.model.Effect] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2$fetchEffectAndApply$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
