package com.ss.android.ugc.aweme.aicreation.utils;

import X.C417920GKd;
import X.C421900GZl;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aicreation.utils.AIGCUgcFusionToolsImageUtils$processHeifImage$2", f = "AIGCUgcFusionToolsImageUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class AIGCUgcFusionToolsImageUtils$processHeifImage$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ String $filePath;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsImageUtils$processHeifImage$2(String str, Continuation<? super AIGCUgcFusionToolsImageUtils$processHeifImage$2> continuation) {
        super(2, continuation);
        this.$filePath = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCUgcFusionToolsImageUtils$processHeifImage$2(this.$filePath, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C421900GZl c421900GZl = C421900GZl.LIZ;
            String str = this.$filePath;
            c421900GZl.getClass();
            String strLIZJ = C421900GZl.LIZJ(str);
            String str2 = this.$filePath;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("processHeifImage, filePath ");
            sb.append(str2);
            sb.append(", res ");
            sb.append(strLIZJ);
            C417920GKd.LJI("FusionToolsPage", StringBuilderCache.release(sb));
            return strLIZJ;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
