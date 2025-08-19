package com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi;

import com.ss.android.ugc.aweme.shortvideo.newcover.NleCoverEditExportModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene$updateDiagnoseCoverOptimization$2", f = "NaviScene.kt", i = {0}, l = {813, 821}, m = "invokeSuspend", n = {"itemId"}, s = {"J$0"})
/* loaded from: classes11.dex */
public final class NaviScene$updateDiagnoseCoverOptimization$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ NleCoverEditExportModel $nleCoverEditExportModel;
    public long J$0;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ NaviScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NaviScene$updateDiagnoseCoverOptimization$2(NaviScene naviScene, NleCoverEditExportModel nleCoverEditExportModel, Continuation<? super NaviScene$updateDiagnoseCoverOptimization$2> continuation) {
        super(2, continuation);
        this.this$0 = naviScene;
        this.$nleCoverEditExportModel = nleCoverEditExportModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NaviScene$updateDiagnoseCoverOptimization$2 naviScene$updateDiagnoseCoverOptimization$2 = new NaviScene$updateDiagnoseCoverOptimization$2(this.this$0, this.$nleCoverEditExportModel, continuation);
        naviScene$updateDiagnoseCoverOptimization$2.L$0 = obj;
        return naviScene$updateDiagnoseCoverOptimization$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00e2 A[Catch: Exception -> 0x0106, TryCatch #0 {Exception -> 0x0106, blocks: (B:49:0x00d9, B:50:0x00dc, B:53:0x00e2, B:55:0x00e8, B:58:0x00f0, B:60:0x0101, B:19:0x0073, B:20:0x0076, B:23:0x0089, B:26:0x008f, B:31:0x009a, B:33:0x009f, B:35:0x00a7, B:38:0x00af, B:43:0x00bd, B:44:0x00c2, B:46:0x00c8, B:11:0x0028, B:13:0x003f, B:14:0x0043), top: B:65:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f0 A[Catch: Exception -> 0x0106, TryCatch #0 {Exception -> 0x0106, blocks: (B:49:0x00d9, B:50:0x00dc, B:53:0x00e2, B:55:0x00e8, B:58:0x00f0, B:60:0x0101, B:19:0x0073, B:20:0x0076, B:23:0x0089, B:26:0x008f, B:31:0x009a, B:33:0x009f, B:35:0x00a7, B:38:0x00af, B:43:0x00bd, B:44:0x00c2, B:46:0x00c8, B:11:0x0028, B:13:0x003f, B:14:0x0043), top: B:65:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0101 A[Catch: Exception -> 0x0106, TryCatch #0 {Exception -> 0x0106, blocks: (B:49:0x00d9, B:50:0x00dc, B:53:0x00e2, B:55:0x00e8, B:58:0x00f0, B:60:0x0101, B:19:0x0073, B:20:0x0076, B:23:0x0089, B:26:0x008f, B:31:0x009a, B:33:0x009f, B:35:0x00a7, B:38:0x00af, B:43:0x00bd, B:44:0x00c2, B:46:0x00c8, B:11:0x0028, B:13:0x003f, B:14:0x0043), top: B:65:0x000e }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene$updateDiagnoseCoverOptimization$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
