package com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager", f = "UploadThirdAppInfoManager.kt", i = {0, 0, 0, 0, 0}, l = {88, 100}, m = "uploadData", n = {"this", "job", "dbHelper", "requestBody", "localRetryTimes"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
/* loaded from: classes3.dex */
public final class UploadThirdAppInfoManager$uploadData$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ UploadThirdAppInfoManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadThirdAppInfoManager$uploadData$1(UploadThirdAppInfoManager uploadThirdAppInfoManager, Continuation<? super UploadThirdAppInfoManager$uploadData$1> continuation) {
        super(continuation);
        this.this$0 = uploadThirdAppInfoManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJFF(null, null, null, 0, false, this);
    }
}
