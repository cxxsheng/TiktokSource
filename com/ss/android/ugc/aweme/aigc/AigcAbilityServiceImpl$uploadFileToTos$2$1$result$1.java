package com.ss.android.ugc.aweme.aigc;

import X.C0GFD;
import com.ss.android.ugc.aweme.aigc.net.AigcCoreUpload;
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
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AigcAbilityServiceImpl$uploadFileToTos$2$1$result$1", f = "AigcAbilityServiceImpl.kt", i = {}, l = {115, 118, 120}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AigcAbilityServiceImpl$uploadFileToTos$2$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String[]>, Object> {
    public final /* synthetic */ C0GFD $config;
    public final /* synthetic */ List<String> $filePath;
    public final /* synthetic */ Ref.LongRef $startAuthKey;
    public final /* synthetic */ Ref.LongRef $startUpload;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AigcAbilityServiceImpl$uploadFileToTos$2$1$result$1(Ref.LongRef longRef, C0GFD c0gfd, Ref.LongRef longRef2, List<String> list, Continuation<? super AigcAbilityServiceImpl$uploadFileToTos$2$1$result$1> continuation) {
        super(2, continuation);
        this.$startAuthKey = longRef;
        this.$config = c0gfd;
        this.$startUpload = longRef2;
        this.$filePath = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AigcAbilityServiceImpl$uploadFileToTos$2$1$result$1(this.$startAuthKey, this.$config, this.$startUpload, this.$filePath, continuation);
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
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            this.$startAuthKey.element = System.currentTimeMillis();
            String str = this.$config.LIZLLL().LIZ;
            this.label = 1;
            obj = AigcCoreUpload.LIZ(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        UploadAIGCConfig uploadAIGCConfig = (UploadAIGCConfig) obj;
        this.$startUpload.element = System.currentTimeMillis();
        if (this.$filePath.size() <= 10) {
            String str2 = this.$config.LIZLLL().LIZ;
            List<String> list = this.$filePath;
            this.label = 2;
            obj = AigcCoreUpload.LIZIZ(str2, list, uploadAIGCConfig, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            String str3 = this.$config.LIZLLL().LIZ;
            List<String> list2 = this.$filePath;
            this.label = 3;
            obj = AigcCoreUpload.LIZJ(str3, list2, uploadAIGCConfig, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
