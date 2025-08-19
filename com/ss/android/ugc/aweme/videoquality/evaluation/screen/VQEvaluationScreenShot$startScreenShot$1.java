package com.ss.android.ugc.aweme.videoquality.evaluation.screen;

import X.C0S1H;
import android.view.SurfaceView;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.videoquality.evaluation.screen.VQEvaluationScreenShot$startScreenShot$1", f = "VQEvaluationScreenShot.kt", i = {0, 1, 2, 2}, l = {67, 70, 79}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "$this$launch", "matchTimePoint"}, s = {"L$0", "L$0", "L$0", "J$0"})
/* loaded from: classes24.dex */
public final class VQEvaluationScreenShot$startScreenShot$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0S1H $editor;
    public final /* synthetic */ Map<Long, Boolean> $processedTimePoints;
    public final /* synthetic */ SurfaceView $surfaceView;
    public long J$0;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ VQEvaluationScreenShot this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VQEvaluationScreenShot$startScreenShot$1(VQEvaluationScreenShot vQEvaluationScreenShot, Map<Long, Boolean> map, C0S1H c0s1h, SurfaceView surfaceView, Continuation<? super VQEvaluationScreenShot$startScreenShot$1> continuation) {
        super(2, continuation);
        this.this$0 = vQEvaluationScreenShot;
        this.$processedTimePoints = map;
        this.$editor = c0s1h;
        this.$surfaceView = surfaceView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VQEvaluationScreenShot$startScreenShot$1 vQEvaluationScreenShot$startScreenShot$1 = new VQEvaluationScreenShot$startScreenShot$1(this.this$0, this.$processedTimePoints, this.$editor, this.$surfaceView, continuation);
        vQEvaluationScreenShot$startScreenShot$1.L$0 = obj;
        return vQEvaluationScreenShot$startScreenShot$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00ce -> B:9:0x002a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00e6 -> B:9:0x002a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0104 -> B:8:0x001d). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.videoquality.evaluation.screen.VQEvaluationScreenShot$startScreenShot$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
