package com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanelContentView", f = "CoverDiagnosePanelContentView.kt", i = {}, l = {635}, m = "getImageUri-gIAlu-s", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CoverDiagnosePanelContentView$getImageUri$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CoverDiagnosePanelContentView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverDiagnosePanelContentView$getImageUri$1(CoverDiagnosePanelContentView coverDiagnosePanelContentView, Continuation<? super CoverDiagnosePanelContentView$getImageUri$1> continuation) {
        super(continuation);
        this.this$0 = coverDiagnosePanelContentView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objD1 = this.this$0.D1(null, this);
        return objD1 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD1 : Result.m1865boximpl(objD1);
    }
}
