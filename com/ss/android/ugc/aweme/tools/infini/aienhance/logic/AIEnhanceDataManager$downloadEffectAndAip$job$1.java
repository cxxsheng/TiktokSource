package com.ss.android.ugc.aweme.tools.infini.aienhance.logic;

import X.C1376410loS;
import X.C1G59;
import X.C765390TtW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhanceSwitch;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager$downloadEffectAndAip$job$1", f = "AIEnhanceDataManager.kt", i = {}, l = {569}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class AIEnhanceDataManager$downloadEffectAndAip$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1376410loS $input;
    public int label;
    public final /* synthetic */ AIEnhanceDataManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIEnhanceDataManager$downloadEffectAndAip$job$1(C1376410loS c1376410loS, AIEnhanceDataManager aIEnhanceDataManager, Continuation<? super AIEnhanceDataManager$downloadEffectAndAip$job$1> continuation) {
        super(2, continuation);
        this.$input = c1376410loS;
        this.this$0 = aIEnhanceDataManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIEnhanceDataManager$downloadEffectAndAip$job$1(this.$input, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$input, this.this$0, null);
                this.label = 1;
                if (TimeoutKt.withTimeout(reqTimeoutInS, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.aie3.log1.AIEnhanceDataManager$downloadEffectAndAip$job$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            C765390TtW c765390TtW = C765390TtW.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[downloadEffectAndAip] handleException: ");
            sb.append(this.$input);
            sb.append(", error: ");
            sb.append(e.getMessage());
            C1G59.LJIILIIL(c765390TtW, StringBuilderCache.release(sb));
            this.this$0.LJIIIZ(this.$input, e);
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager$downloadEffectAndAip$job$1$1", f = "AIEnhanceDataManager.kt", i = {0, 1}, l = {573, 574, 577}, m = "invokeSuspend", n = {"aipDeferred", "effectResult"}, s = {"L$0", "L$0"})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager$downloadEffectAndAip$job$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C1376410loS $input;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ AIEnhanceDataManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C1376410loS c1376410loS, AIEnhanceDataManager aIEnhanceDataManager, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$input = c1376410loS;
            this.this$0 = aIEnhanceDataManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$input, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x00e3  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00e7 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instructions count: 240
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager$downloadEffectAndAip$job$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
