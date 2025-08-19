package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model;

import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo", f = "LoraRecordRepo.kt", i = {1, 1, 1}, l = {BuildConfig.VERSION_CODE, 140}, m = "fetchLoraRecord", n = {"this", "filterRecordList", "localCursor"}, s = {"L$0", "L$1", "I$0"})
/* loaded from: classes2.dex */
public final class LoraRecordRepo$fetchLoraRecord$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LoraRecordRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoraRecordRepo$fetchLoraRecord$1(LoraRecordRepo loraRecordRepo, Continuation<? super LoraRecordRepo$fetchLoraRecord$1> continuation) {
        super(continuation);
        this.this$0 = loraRecordRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(0, 0, null, null, false, null, false, this);
    }
}
