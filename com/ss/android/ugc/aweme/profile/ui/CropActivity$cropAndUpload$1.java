package com.ss.android.ugc.aweme.profile.ui;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.ui.CropActivity", f = "CropActivity.kt", i = {0, 0, 0, 0}, l = {395}, m = "cropAndUpload", n = {"this", "saveSuccess", "cropAndSaveSecureFrameSuccess", "file"}, s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes5.dex */
public final class CropActivity$cropAndUpload$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CropActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CropActivity$cropAndUpload$1(CropActivity cropActivity, Continuation<? super CropActivity$cropAndUpload$1> continuation) {
        super(continuation);
        this.this$0 = cropActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a4(this);
    }
}
