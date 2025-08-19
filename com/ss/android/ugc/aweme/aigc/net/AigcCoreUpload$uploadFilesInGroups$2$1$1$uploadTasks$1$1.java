package com.ss.android.ugc.aweme.aigc.net;

import com.ss.android.ugc.aweme.shortvideo.UploadAIGCConfig;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.net.AigcCoreUpload$uploadFilesInGroups$2$1$1$uploadTasks$1$1", f = "AigcCoreUpload.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AigcCoreUpload$uploadFilesInGroups$2$1$1$uploadTasks$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String[]>, Object> {
    public final /* synthetic */ UploadAIGCConfig $config;
    public final /* synthetic */ List<String> $group;
    public final /* synthetic */ String $scene;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AigcCoreUpload$uploadFilesInGroups$2$1$1$uploadTasks$1$1(String str, List<String> list, UploadAIGCConfig uploadAIGCConfig, Continuation<? super AigcCoreUpload$uploadFilesInGroups$2$1$1$uploadTasks$1$1> continuation) {
        super(2, continuation);
        this.$scene = str;
        this.$group = list;
        this.$config = uploadAIGCConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AigcCoreUpload$uploadFilesInGroups$2$1$1$uploadTasks$1$1(this.$scene, this.$group, this.$config, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String[]> continuation) {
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
            String str = this.$scene;
            List<String> list = this.$group;
            UploadAIGCConfig uploadAIGCConfig = this.$config;
            this.label = 1;
            obj = AigcCoreUpload.LIZIZ(str, list, uploadAIGCConfig, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
