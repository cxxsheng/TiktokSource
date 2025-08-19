package com.ss.android.ugc.aweme.servicimpl.aicreation.data;

import X.C0GFD;
import X.C0GFR;
import X.C2268221DjV;
import X.C417920GKd;
import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsImageUploader$upload$2$deferred$1", f = "AIGCUgcFusionToolsImageUploader.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_11}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsImageUploader$upload$2$deferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
    public final /* synthetic */ String $path;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsImageUploader$upload$2$deferred$1(String str, Continuation<? super AIGCUgcFusionToolsImageUploader$upload$2$deferred$1> continuation) {
        super(2, continuation);
        this.$path = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCUgcFusionToolsImageUploader$upload$2$deferred$1(this.$path, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends String>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<String>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<String>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object result = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(result);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(result);
            AIGCUgcFusionToolsImageUploader aIGCUgcFusionToolsImageUploader = AIGCUgcFusionToolsImageUploader.LIZ;
            List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf(this.$path);
            this.label = 1;
            aIGCUgcFusionToolsImageUploader.getClass();
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("upload pathList ");
            sb.append(listListOf);
            sb.append(", upload start...");
            C417920GKd.LJI("FusionToolsPage", StringBuilderCache.release(sb));
            C2268221DjV.LIZ().LJJJI().LIZIZ().LJIILLIIL(new C0GFD(C0GFR.LIZIZ, 30000L, 60000L, "", null, "", null), listListOf, new ALambdaS892S0100000_8(cancellableContinuationImpl, (CancellableContinuation<? super Boolean>) 356), new ALambdaS892S0100000_8(cancellableContinuationImpl, (CancellableContinuation<? super Boolean>) 357));
            result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return result;
    }
}
