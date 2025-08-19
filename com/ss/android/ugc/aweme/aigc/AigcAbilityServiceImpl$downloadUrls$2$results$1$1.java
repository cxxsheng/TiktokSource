package com.ss.android.ugc.aweme.aigc;

import X.C0GFD;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AigcAbilityServiceImpl$downloadUrls$2$results$1$1", f = "AigcAbilityServiceImpl.kt", i = {}, l = {414}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AigcAbilityServiceImpl$downloadUrls$2$results$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ C0GFD $config;
    public final /* synthetic */ String $fileName;
    public final /* synthetic */ int $retryCount;
    public final /* synthetic */ String $savePath;
    public final /* synthetic */ String $url;
    public int label;
    public final /* synthetic */ AigcAbilityServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AigcAbilityServiceImpl$downloadUrls$2$results$1$1(C0GFD c0gfd, String str, String str2, AigcAbilityServiceImpl aigcAbilityServiceImpl, String str3, int i, Continuation<? super AigcAbilityServiceImpl$downloadUrls$2$results$1$1> continuation) {
        super(2, continuation);
        this.$config = c0gfd;
        this.$url = str;
        this.$fileName = str2;
        this.this$0 = aigcAbilityServiceImpl;
        this.$savePath = str3;
        this.$retryCount = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AigcAbilityServiceImpl$downloadUrls$2$results$1$1(this.$config, this.$url, this.$fileName, this.this$0, this.$savePath, this.$retryCount, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AigcAbilityServiceImpl$downloadUrls$2$results$1$1$1", f = "AigcAbilityServiceImpl.kt", i = {}, l = {415}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.aigc.AigcAbilityServiceImpl$downloadUrls$2$results$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        public final /* synthetic */ C0GFD $config;
        public final /* synthetic */ String $fileName;
        public final /* synthetic */ int $retryCount;
        public final /* synthetic */ String $savePath;
        public final /* synthetic */ String $url;
        public int label;
        public final /* synthetic */ AigcAbilityServiceImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, AigcAbilityServiceImpl aigcAbilityServiceImpl, C0GFD c0gfd, String str3, int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$url = str;
            this.$fileName = str2;
            this.this$0 = aigcAbilityServiceImpl;
            this.$config = c0gfd;
            this.$savePath = str3;
            this.$retryCount = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$url, this.$fileName, this.this$0, this.$config, this.$savePath, this.$retryCount, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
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
                AigcAbilityServiceImpl aigcAbilityServiceImpl = this.this$0;
                C0GFD c0gfd = this.$config;
                String str = this.$savePath;
                int i2 = this.$retryCount;
                String str2 = this.$url;
                String str3 = this.$fileName;
                this.label = 1;
                obj = AigcAbilityServiceImpl$downloadUrls$2.invokeSuspend$syncDownloadUrl(aigcAbilityServiceImpl, c0gfd, str, i2, str2, str3, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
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
            long jLIZ = this.$config.LIZ();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$url, this.$fileName, this.this$0, this.$config, this.$savePath, this.$retryCount, null);
            this.label = 1;
            obj = TimeoutKt.withTimeoutOrNull(jLIZ, anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boxing.boxBoolean(zBooleanValue);
    }
}
