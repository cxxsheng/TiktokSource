package com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanelContentView", f = "CoverDiagnosePanelContentView.kt", i = {0, 0, 0, 0, 0, 1}, l = {606, 624}, m = "tryPollServerCoverDiagnoseQuality", n = {"this", "result", "uploadUri", "p", "cutCoordinate", "uploadUri"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0"})
/* loaded from: classes45.dex */
public final class CoverDiagnosePanelContentView$tryPollServerCoverDiagnoseQuality$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CoverDiagnosePanelContentView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverDiagnosePanelContentView$tryPollServerCoverDiagnoseQuality$1(CoverDiagnosePanelContentView coverDiagnosePanelContentView, Continuation<? super CoverDiagnosePanelContentView$tryPollServerCoverDiagnoseQuality$1> continuation) {
        super(continuation);
        this.this$0 = coverDiagnosePanelContentView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.T1(null, this);
    }
}
