package com.ss.android.ugc.aweme.tools.infini.aienhance.logic;

import X.C1376410loS;
import X.C1G59;
import X.C765390TtW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.aienhance.model.AIEnhanceApplyResourceModel;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhanceSwitch;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager$downloadAipOnly$job$1", f = "AIEnhanceDataManager.kt", i = {}, l = {494}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class AIEnhanceDataManager$downloadAipOnly$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Effect> $effectCache;
    public final /* synthetic */ C1376410loS $input;
    public int label;
    public final /* synthetic */ AIEnhanceDataManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AIEnhanceDataManager$downloadAipOnly$job$1(AIEnhanceDataManager aIEnhanceDataManager, C1376410loS c1376410loS, List<? extends Effect> list, Continuation<? super AIEnhanceDataManager$downloadAipOnly$job$1> continuation) {
        super(2, continuation);
        this.this$0 = aIEnhanceDataManager;
        this.$input = c1376410loS;
        this.$effectCache = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIEnhanceDataManager$downloadAipOnly$job$1(this.this$0, this.$input, this.$effectCache, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager$downloadAipOnly$job$1$1", f = "AIEnhanceDataManager.kt", i = {}, l = {496}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager$downloadAipOnly$job$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<Effect> $effectCache;
        public final /* synthetic */ C1376410loS $input;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ AIEnhanceDataManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(C1376410loS c1376410loS, AIEnhanceDataManager aIEnhanceDataManager, List<? extends Effect> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$input = c1376410loS;
            this.this$0 = aIEnhanceDataManager;
            this.$effectCache = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$input, this.this$0, this.$effectCache, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x009c  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x009e  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r11.label
                r3 = 1
                r2 = 0
                if (r0 == 0) goto La1
                if (r0 != r3) goto Ld1
                kotlin.ResultKt.throwOnFailure(r12)
            Lf:
                X.0loZ r12 = (X.AbstractC1376480loZ) r12
            L11:
                boolean r0 = r12 instanceof X.C1376470loY
                if (r0 == 0) goto L9e
                r5 = r12
                X.0loY r5 = (X.C1376470loY) r5
            L18:
                boolean r0 = r12 instanceof X.C1376460loX
                com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager r0 = r11.this$0
                java.util.HashMap r1 = r0.LJII()
                X.0loS r0 = r11.$input
                java.lang.String r0 = r0.LIZIZ
                r1.remove(r0)
                if (r5 == 0) goto L3c
                X.07kj r0 = r5.LIZ
                if (r0 == 0) goto L3c
                java.lang.String r3 = r0.LIZ
                if (r3 == 0) goto L3c
                com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager r1 = r11.this$0
                X.0loS r0 = r11.$input
                java.util.Map<java.lang.String, java.lang.String> r1 = r1.LJFF
                java.lang.String r0 = r0.LIZIZ
                r1.put(r0, r3)
            L3c:
                com.ss.android.ugc.aweme.tools.infini.aienhance.model.AIEnhanceApplyResourceModel r4 = new com.ss.android.ugc.aweme.tools.infini.aienhance.model.AIEnhanceApplyResourceModel
                X.0loS r0 = r11.$input
                com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceAlgorithmModel r3 = r0.LIZJ
                java.util.List<com.ss.android.ugc.effectmanager.effect.model.Effect> r1 = r11.$effectCache
                if (r5 == 0) goto L9c
                X.07kj r0 = r5.LIZ
                if (r0 == 0) goto L9c
                java.lang.String r0 = r0.LIZ
            L4c:
                r4.<init>(r3, r1, r0)
                X.0TtW r3 = X.C765390TtW.LIZIZ
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "[downloadAipOnly] success, filePath: "
                r1.append(r0)
                X.0loS r0 = r11.$input
                java.lang.String r0 = r0.LIZIZ
                r1.append(r0)
                java.lang.String r0 = ", result: "
                r1.append(r0)
                r1.append(r4)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                X.C1G59.LJIILIIL(r3, r0)
                com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager r1 = r11.this$0
                X.0loS r0 = r11.$input
                java.lang.String r0 = r0.LIZIZ
                r1.LJIIJ(r0, r4)
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "[downloadAipOnly] filePath: "
                r1.append(r0)
                X.0loS r0 = r11.$input
                java.lang.String r0 = r0.LIZIZ
                r1.append(r0)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhancePerfHelper.LIZ(r0, r2)
                X.0loS r0 = r11.$input
                java.util.HashMap<java.lang.String, java.lang.Object> r1 = r0.LIZLLL
                java.lang.String r0 = "[downloadAipOnly]"
                com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhancePerfHelper.LIZ(r0, r1)
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L9c:
                r0 = r2
                goto L4c
            L9e:
                r5 = r2
                goto L18
            La1:
                kotlin.ResultKt.throwOnFailure(r12)
                java.lang.Object r5 = r11.L$0
                kotlinx.coroutines.CoroutineScope r5 = (kotlinx.coroutines.CoroutineScope) r5
                X.0loS r0 = r11.$input
                com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceAlgorithmModel r0 = r0.LIZJ
                boolean r0 = r0.needAip()
                if (r0 == 0) goto Lce
                r6 = 0
                com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager$downloadAipOnly$job$1$1$aipDeferred$1 r8 = new com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager$downloadAipOnly$job$1$1$aipDeferred$1
                com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager r1 = r11.this$0
                X.0loS r0 = r11.$input
                r8.<init>(r1, r0, r2)
                r9 = 3
                r7 = r6
                r10 = r6
                kotlinx.coroutines.Deferred r0 = kotlinx.coroutines.BuildersKt.async$default(r5, r6, r7, r8, r9, r10)
                if (r0 == 0) goto Lce
                r11.label = r3
                java.lang.Object r12 = r0.await(r11)
                if (r12 != r4) goto Lf
                return r4
            Lce:
                r12 = r2
                goto L11
            Ld1:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager$downloadAipOnly$job$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                long reqTimeoutInS = AIEnhanceSwitch.LIZ().getReqTimeoutInS() * 1000;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$input, this.this$0, this.$effectCache, null);
                this.label = 1;
                if (TimeoutKt.withTimeout(reqTimeoutInS, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.aie3.log1.AIEnhanceDataManager$downloadAipOnly$job$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            this.this$0.LJII().remove(this.$input.LIZIZ);
            AIEnhanceApplyResourceModel aIEnhanceApplyResourceModel = new AIEnhanceApplyResourceModel(this.$input.LIZJ, this.$effectCache, null);
            C765390TtW c765390TtW = C765390TtW.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[downloadAipOnly] backSuccess, filePath: ");
            sb.append(this.$input.LIZIZ);
            sb.append(", result: ");
            sb.append(aIEnhanceApplyResourceModel);
            sb.append(", errorMsg: ");
            sb.append(e.getMessage());
            C1G59.LJI(c765390TtW, StringBuilderCache.release(sb));
            this.this$0.LJIIJ(this.$input.LIZIZ, aIEnhanceApplyResourceModel);
        }
        return Unit.INSTANCE;
    }
}
