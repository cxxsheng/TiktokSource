package com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.utils;

import X.C548080LUt;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.utils.DiagnoseImageUploadUtils", f = "DiagnoseImageUploadUtils.kt", i = {}, l = {GsonReflectExperiment.GSON_REDEX_CACHE_NEED}, m = "getImageUri-0E7RQCE", n = {}, s = {})
/* loaded from: classes45.dex */
public final class DiagnoseImageUploadUtils$getImageUri$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C548080LUt this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnoseImageUploadUtils$getImageUri$1(C548080LUt c548080LUt, Continuation<? super DiagnoseImageUploadUtils$getImageUri$1> continuation) {
        super(continuation);
        this.this$0 = c548080LUt;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLIZ = this.this$0.LIZ(null, null, this);
        return objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLIZ : Result.m1865boximpl(objLIZ);
    }
}
