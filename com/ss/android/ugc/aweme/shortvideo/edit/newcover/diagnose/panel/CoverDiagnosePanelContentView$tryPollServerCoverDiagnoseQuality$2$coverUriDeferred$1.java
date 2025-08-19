package com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanelContentView$tryPollServerCoverDiagnoseQuality$2$coverUriDeferred$1", f = "CoverDiagnosePanelContentView.kt", i = {}, l = {603}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CoverDiagnosePanelContentView$tryPollServerCoverDiagnoseQuality$2$coverUriDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends String>>, Object> {
    public final /* synthetic */ String $coverPath;
    public int label;
    public final /* synthetic */ CoverDiagnosePanelContentView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverDiagnosePanelContentView$tryPollServerCoverDiagnoseQuality$2$coverUriDeferred$1(CoverDiagnosePanelContentView coverDiagnosePanelContentView, String str, Continuation<? super CoverDiagnosePanelContentView$tryPollServerCoverDiagnoseQuality$2$coverUriDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = coverDiagnosePanelContentView;
        this.$coverPath = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CoverDiagnosePanelContentView$tryPollServerCoverDiagnoseQuality$2$coverUriDeferred$1(this.this$0, this.$coverPath, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends String>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<String>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<String>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objD1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objD1 = ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoverDiagnosePanelContentView coverDiagnosePanelContentView = this.this$0;
            String str = this.$coverPath;
            this.label = 1;
            objD1 = coverDiagnosePanelContentView.D1(str, this);
            if (objD1 == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Result.m1865boximpl(objD1);
    }
}
