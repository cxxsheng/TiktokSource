package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C1776250wDM;
import X.C1G59;
import X.C418540GMn;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent$fetchEffect$2", f = "InfiniAICreationComponent.kt", i = {0, 1, 2}, l = {2361, 2365, 2401, 2413, 2430, 2440}, m = "invokeSuspend", n = {"responseEffect", "responseEffect", "responseEffect"}, s = {"L$0", "L$0", "L$0"})
/* loaded from: classes2.dex */
public final class InfiniAICreationComponent$fetchEffect$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $clear;
    public final /* synthetic */ Effect $effect;
    public final /* synthetic */ Effect $originalEffect;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ InfiniAICreationComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAICreationComponent$fetchEffect$2(Effect effect, InfiniAICreationComponent infiniAICreationComponent, Effect effect2, boolean z, Continuation<? super InfiniAICreationComponent$fetchEffect$2> continuation) {
        super(2, continuation);
        this.$effect = effect;
        this.this$0 = infiniAICreationComponent;
        this.$originalEffect = effect2;
        this.$clear = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniAICreationComponent$fetchEffect$2(this.$effect, this.this$0, this.$originalEffect, this.$clear, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent$fetchEffect$2$2", f = "InfiniAICreationComponent.kt", i = {}, l = {2378}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent$fetchEffect$2$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Effect $effect;
        public final /* synthetic */ Effect $originalEffect;
        public final /* synthetic */ Ref.ObjectRef<Effect> $responseEffect;
        public Object L$0;
        public int label;
        public final /* synthetic */ InfiniAICreationComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Ref.ObjectRef<Effect> objectRef, InfiniAICreationComponent infiniAICreationComponent, Effect effect, Effect effect2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$responseEffect = objectRef;
            this.this$0 = infiniAICreationComponent;
            this.$originalEffect = effect;
            this.$effect = effect2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$responseEffect, this.this$0, this.$originalEffect, this.$effect, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent$fetchEffect$2$2$1", f = "InfiniAICreationComponent.kt", i = {}, l = {2379}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent$fetchEffect$2$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Effect>, Object> {
            public final /* synthetic */ Ref.ObjectRef<Effect> $responseEffect;
            public int label;
            public final /* synthetic */ InfiniAICreationComponent this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Ref.ObjectRef<Effect> objectRef, InfiniAICreationComponent infiniAICreationComponent, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$responseEffect = objectRef;
                this.this$0 = infiniAICreationComponent;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$responseEffect, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Effect> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String strLJII;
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
                    Effect effect = this.$responseEffect.element;
                    if (effect != null && (strLJII = C418540GMn.LJII(effect)) != null) {
                        InfiniAICreationComponent infiniAICreationComponent = this.this$0;
                        this.label = 1;
                        obj = infiniAICreationComponent.N0(strLJII, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        return null;
                    }
                }
                return obj;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<String> music;
            Effect effect;
            String strLJII;
            Ref.ObjectRef<Effect> objectRef;
            String str;
            List<String> music2;
            T t2;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    objectRef = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    t2 = obj;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Effect effect2 = this.$responseEffect.element;
                if (effect2 == null) {
                    InfiniAICreationComponent.T0(this.this$0, this.$effect);
                } else {
                    this.this$0.X1(effect2);
                    String str2 = null;
                    if (this.this$0.w && (effect = this.$responseEffect.element) != null && C418540GMn.LJJIZ(effect)) {
                        if (!this.this$0.getCreationData().realFromDraft()) {
                            InfiniAICreationComponent infiniAICreationComponent = this.this$0;
                            Effect effect3 = this.$responseEffect.element;
                            if (effect3 != null && (music2 = effect3.getMusic()) != null) {
                                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) music2);
                            } else {
                                str = null;
                            }
                            infiniAICreationComponent.u0(str);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fetchEffect: need download common effect: ");
                        Effect effect4 = this.$responseEffect.element;
                        if (effect4 != null) {
                            strLJII = C418540GMn.LJII(effect4);
                        } else {
                            strLJII = null;
                        }
                        sb.append(strLJII);
                        StringBuilderCache.release(sb);
                        objectRef = this.$responseEffect;
                        CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$responseEffect, this.this$0, null);
                        this.L$0 = objectRef;
                        this.label = 1;
                        Object objWithContext = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this);
                        t2 = objWithContext;
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else if (this.$originalEffect == null && this.$responseEffect.element != null && !this.this$0.getCreationData().realFromDraft()) {
                        Effect effect5 = this.$responseEffect.element;
                        if (effect5 != null && (music = effect5.getMusic()) != null) {
                            str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) music);
                        }
                        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("fetchEffect: music fallback, musicId = ");
                        sb2.append(str2);
                        sb2.append(", responseEffect = ");
                        sb2.append(this.$responseEffect.element);
                        C1G59.LJII(c1776250wDM, "AI_Creation_aigc_unify_old", StringBuilderCache.release(sb2));
                        this.this$0.u0(str2);
                    }
                }
                return Unit.INSTANCE;
            }
            objectRef.element = t2;
            if (this.$responseEffect.element == null) {
                InfiniAICreationComponent.T0(this.this$0, this.$effect);
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent$fetchEffect$2$1", f = "InfiniAICreationComponent.kt", i = {}, l = {2362}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent$fetchEffect$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Effect>, Object> {
        public final /* synthetic */ String $targetEffectId;
        public int label;
        public final /* synthetic */ InfiniAICreationComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InfiniAICreationComponent infiniAICreationComponent, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = infiniAICreationComponent;
            this.$targetEffectId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$targetEffectId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Effect> continuation) {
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
                InfiniAICreationComponent infiniAICreationComponent = this.this$0;
                String str = this.$targetEffectId;
                this.label = 1;
                obj = infiniAICreationComponent.N0(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent$fetchEffect$2$5", f = "InfiniAICreationComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent$fetchEffect$2$5, reason: invalid class name */
    public static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ boolean $clear;
        public final /* synthetic */ Effect $effect;
        public final /* synthetic */ Ref.ObjectRef<Effect> $responseEffect;
        public int label;
        public final /* synthetic */ InfiniAICreationComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(Ref.ObjectRef<Effect> objectRef, InfiniAICreationComponent infiniAICreationComponent, boolean z, Effect effect, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$responseEffect = objectRef;
            this.this$0 = infiniAICreationComponent;
            this.$clear = z;
            this.$effect = effect;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass5(this.$responseEffect, this.this$0, this.$clear, this.$effect, continuation);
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
                Effect effect = this.$responseEffect.element;
                if (effect != null) {
                    InfiniAICreationComponent.V0(this.this$0, effect);
                    InfiniAICreationComponent infiniAICreationComponent = this.this$0;
                    boolean z = this.$clear;
                    Effect effect2 = this.$responseEffect.element;
                    Intrinsics.checkNotNull(effect2);
                    InfiniAICreationComponent.X0(infiniAICreationComponent, z, effect2);
                } else {
                    InfiniAICreationComponent.T0(this.this$0, this.$effect);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent$fetchEffect$2$6", f = "InfiniAICreationComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent$fetchEffect$2$6, reason: invalid class name */
    public static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Exception $e;
        public final /* synthetic */ Effect $effect;
        public int label;
        public final /* synthetic */ InfiniAICreationComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(Exception exc, InfiniAICreationComponent infiniAICreationComponent, Effect effect, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.$e = exc;
            this.this$0 = infiniAICreationComponent;
            this.$effect = effect;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass6(this.$e, this.this$0, this.$effect, continuation);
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
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetchEffect: exception = ");
                sb.append(this.$e);
                C1G59.LJII(c1776250wDM, "AI_Creation_aigc_unify_old", StringBuilderCache.release(sb));
                InfiniAICreationComponent.T0(this.this$0, this.$effect);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent$fetchEffect$2$3", f = "InfiniAICreationComponent.kt", i = {}, l = {2403}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent$fetchEffect$2$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.ObjectRef<Effect> $responseEffect;
        public int label;
        public final /* synthetic */ InfiniAICreationComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(InfiniAICreationComponent infiniAICreationComponent, Ref.ObjectRef<Effect> objectRef, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = infiniAICreationComponent;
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
                AICreationEditModel aiCreationEditModel = this.this$0.d.getAiCreationEditModel();
                String effectId = null;
                if (aiCreationEditModel == null || (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) == null) {
                    return null;
                }
                InfiniAICreationComponent infiniAICreationComponent = this.this$0;
                Effect effect = this.$responseEffect.element;
                if (effect != null) {
                    effectId = effect.getEffectId();
                }
                this.label = 1;
                obj = infiniAICreationComponent.I0(aiCreationQueueInfo, effectId, this);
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

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent$fetchEffect$2$4", f = "InfiniAICreationComponent.kt", i = {0, 2}, l = {2416, 2417, 2421, 2422}, m = "invokeSuspend", n = {"it", "it"}, s = {"L$1", "L$1"})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent$fetchEffect$2$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ boolean $clear;
        public final /* synthetic */ Effect $effect;
        public final /* synthetic */ Effect $originalEffect;
        public final /* synthetic */ Ref.ObjectRef<Effect> $responseEffect;
        public Object L$0;
        public Object L$1;
        public boolean Z$0;
        public int label;
        public final /* synthetic */ InfiniAICreationComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Effect effect, Effect effect2, Ref.ObjectRef<Effect> objectRef, InfiniAICreationComponent infiniAICreationComponent, boolean z, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$effect = effect;
            this.$originalEffect = effect2;
            this.$responseEffect = objectRef;
            this.this$0 = infiniAICreationComponent;
            this.$clear = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$effect, this.$originalEffect, this.$responseEffect, this.this$0, this.$clear, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:41:0x00c5 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:64:0x013a A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instructions count: 321
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent$fetchEffect$2.AnonymousClass4.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005b A[Catch: Exception -> 0x01a3, TryCatch #0 {Exception -> 0x01a3, blocks: (B:69:0x013a, B:70:0x013d, B:72:0x0149, B:74:0x014f, B:76:0x0153, B:80:0x0179, B:81:0x017c, B:8:0x0022, B:16:0x0051, B:18:0x005b, B:20:0x0061, B:66:0x0123, B:59:0x00f7, B:60:0x00fa, B:11:0x0033, B:13:0x003c, B:15:0x004a, B:23:0x0069, B:25:0x006d, B:28:0x0075, B:32:0x007e, B:36:0x0085, B:38:0x0089, B:41:0x0091, B:45:0x009a, B:49:0x00a1, B:50:0x00ac, B:52:0x00b8, B:54:0x00be, B:55:0x00dc, B:79:0x0176, B:86:0x019f), top: B:94:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0123 A[Catch: Exception -> 0x01a3, TryCatch #0 {Exception -> 0x01a3, blocks: (B:69:0x013a, B:70:0x013d, B:72:0x0149, B:74:0x014f, B:76:0x0153, B:80:0x0179, B:81:0x017c, B:8:0x0022, B:16:0x0051, B:18:0x005b, B:20:0x0061, B:66:0x0123, B:59:0x00f7, B:60:0x00fa, B:11:0x0033, B:13:0x003c, B:15:0x004a, B:23:0x0069, B:25:0x006d, B:28:0x0075, B:32:0x007e, B:36:0x0085, B:38:0x0089, B:41:0x0091, B:45:0x009a, B:49:0x00a1, B:50:0x00ac, B:52:0x00b8, B:54:0x00be, B:55:0x00dc, B:79:0x0176, B:86:0x019f), top: B:94:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0149 A[Catch: Exception -> 0x01a3, TryCatch #0 {Exception -> 0x01a3, blocks: (B:69:0x013a, B:70:0x013d, B:72:0x0149, B:74:0x014f, B:76:0x0153, B:80:0x0179, B:81:0x017c, B:8:0x0022, B:16:0x0051, B:18:0x005b, B:20:0x0061, B:66:0x0123, B:59:0x00f7, B:60:0x00fa, B:11:0x0033, B:13:0x003c, B:15:0x004a, B:23:0x0069, B:25:0x006d, B:28:0x0075, B:32:0x007e, B:36:0x0085, B:38:0x0089, B:41:0x0091, B:45:0x009a, B:49:0x00a1, B:50:0x00ac, B:52:0x00b8, B:54:0x00be, B:55:0x00dc, B:79:0x0176, B:86:0x019f), top: B:94:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x019c A[RETURN] */
    /* JADX WARN: Type inference failed for: r5v29, types: [T, com.ss.android.ugc.effectmanager.effect.model.Effect] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent$fetchEffect$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
