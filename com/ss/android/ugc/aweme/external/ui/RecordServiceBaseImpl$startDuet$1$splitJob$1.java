package com.ss.android.ugc.aweme.external.ui;

import X.C0LLI;
import X.C0MDO;
import X.C1G59;
import X.C423330Gc4;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.external.ui.DuetConfig;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.android.HandlerDispatcher;
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.ugc.aweme.external.ui.RecordServiceBaseImpl$startDuet$1$splitJob$1", f = "RecordServiceBaseImpl.kt", i = {0}, l = {1059, 1073}, m = "invokeSuspend", n = {"splitJobTime"}, s = {"J$0"})
/* loaded from: classes2.dex */
public final class RecordServiceBaseImpl$startDuet$1$splitJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ IRecordService.UICallback $clientCallback;
    public final /* synthetic */ RecordConfig $config;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ DuetConfig $duetConfig;
    public long J$0;
    public int label;
    public final /* synthetic */ RecordServiceBaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordServiceBaseImpl$startDuet$1$splitJob$1(RecordServiceBaseImpl recordServiceBaseImpl, Context context, DuetConfig duetConfig, RecordConfig recordConfig, IRecordService.UICallback uICallback, Continuation<? super RecordServiceBaseImpl$startDuet$1$splitJob$1> continuation) {
        super(2, continuation);
        this.this$0 = recordServiceBaseImpl;
        this.$context = context;
        this.$duetConfig = duetConfig;
        this.$config = recordConfig;
        this.$clientCallback = uICallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecordServiceBaseImpl$startDuet$1$splitJob$1(this.this$0, this.$context, this.$duetConfig, this.$config, this.$clientCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.external.ui.RecordServiceBaseImpl$startDuet$1$splitJob$1$1", f = "RecordServiceBaseImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.external.ui.RecordServiceBaseImpl$startDuet$1$splitJob$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IRecordService.UICallback $clientCallback;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(IRecordService.UICallback uICallback, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$clientCallback = uICallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$clientCallback, continuation);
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
                IRecordService.UICallback uICallback = this.$clientCallback;
                if (uICallback != null) {
                    uICallback.preFail(-1);
                    return Unit.INSTANCE;
                }
                return null;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        long jCurrentTimeMillis;
        Object objLJII = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ext.ui.RecordServiceBaseImpl$startDuet$1$splitJob$1", "invokeSuspend", "java/lang/RuntimeException", ProfileManager.VERSION);
            HandlerDispatcher handlerDispatcher = C0MDO.LIZ;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$clientCallback, null);
            this.label = 2;
            if (BuildersKt.withContext(handlerDispatcher, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objLJII);
                    C1G59.LJIILJJIL(C423330Gc4.LIZIZ, "optimizeDuetLoadingTime", "splitJob failed");
                    return Boxing.boxBoolean(false);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jCurrentTimeMillis = this.J$0;
            ResultKt.throwOnFailure(objLJII);
        } else {
            ResultKt.throwOnFailure(objLJII);
            jCurrentTimeMillis = System.currentTimeMillis();
            RecordServiceBaseImpl recordServiceBaseImpl = this.this$0;
            Context context = this.$context;
            C0LLI c0lli = new C0LLI(this.$duetConfig.getOutputDir(), this.$duetConfig.getOriginVideo(), this.$duetConfig.getMinDuration(), this.$duetConfig.getWavPath(), false, this.$duetConfig.getMp4Path(), "duet");
            RecordConfig recordConfig = this.$config;
            this.J$0 = jCurrentTimeMillis;
            this.label = 1;
            objLJII = recordServiceBaseImpl.LJII(context, c0lli, true, recordConfig, this);
            if (objLJII == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Pair pair = (Pair) objLJII;
        DuetConfig duetConfig = this.$duetConfig;
        RecordServiceBaseImpl recordServiceBaseImpl2 = this.this$0;
        int iIntValue = ((Number) pair.getFirst()).intValue();
        recordServiceBaseImpl2.getClass();
        double d = 16;
        duetConfig.setDuetVideoWidth(((int) Math.round((iIntValue * 1.0d) / d)) * 16);
        DuetConfig duetConfig2 = this.$duetConfig;
        RecordServiceBaseImpl recordServiceBaseImpl3 = this.this$0;
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        recordServiceBaseImpl3.getClass();
        duetConfig2.setDuetVideoHeight(((int) Math.round((iIntValue2 * 1.0d) / d)) * 16);
        C423330Gc4 c423330Gc4 = C423330Gc4.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("splitJob costs: ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C1G59.LJIILJJIL(c423330Gc4, "optimizeDuetLoadingTime", StringBuilderCache.release(sb));
        return Boxing.boxBoolean(true);
    }
}
