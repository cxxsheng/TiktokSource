package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationUploadMethod", f = "LifeCreationUploadMethod.kt", i = {0, 0, 0, 0, 0}, l = {170}, m = "uploadVideo", n = {"this", "instance", AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "callback", "uploader"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
/* loaded from: classes5.dex */
public final class LifeCreationUploadMethod$uploadVideo$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LifeCreationUploadMethod this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeCreationUploadMethod$uploadVideo$1(LifeCreationUploadMethod lifeCreationUploadMethod, Continuation<? super LifeCreationUploadMethod$uploadVideo$1> continuation) {
        super(continuation);
        this.this$0 = lifeCreationUploadMethod;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(null, null, null, this);
    }
}
