package com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager", f = "UploadThirdAppInfoManager.kt", i = {0, 0, 0}, l = {109}, m = "retryFunction", n = {"function", "times", "index"}, s = {"L$0", "I$0", "I$1"})
/* loaded from: classes3.dex */
public final class UploadThirdAppInfoManager$retryFunction$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ UploadThirdAppInfoManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadThirdAppInfoManager$retryFunction$1(UploadThirdAppInfoManager uploadThirdAppInfoManager, Continuation<? super UploadThirdAppInfoManager$retryFunction$1> continuation) {
        super(continuation);
        this.this$0 = uploadThirdAppInfoManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(0, null, this);
    }
}
