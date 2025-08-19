package com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.newcover.NleCoverEditExportModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene$onDiagnoseCoverSave$1$1", f = "NaviScene.kt", i = {}, l = {749}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class NaviScene$onDiagnoseCoverSave$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ NleCoverEditExportModel $nleCoverEditExportModel;
    public int label;
    public final /* synthetic */ NaviScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NaviScene$onDiagnoseCoverSave$1$1(NaviScene naviScene, NleCoverEditExportModel nleCoverEditExportModel, Continuation<? super NaviScene$onDiagnoseCoverSave$1$1> continuation) {
        super(2, continuation);
        this.this$0 = naviScene;
        this.$nleCoverEditExportModel = nleCoverEditExportModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NaviScene$onDiagnoseCoverSave$1$1(this.this$0, this.$nleCoverEditExportModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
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
            NaviScene naviScene = this.this$0;
            NleCoverEditExportModel nleCoverEditExportModel = this.$nleCoverEditExportModel;
            this.label = 1;
            naviScene.getClass();
            if (BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), new NaviScene$updateDiagnoseCoverOptimization$2(naviScene, nleCoverEditExportModel, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
