package com.ss.android.ecom.pigeon;

import X.C1099700ec9;
import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.api.PigeonError;
import com.ss.android.ecom.pigeon.base.init.impl.PigeonOptions;
import com.ss.android.ecom.pigeon.conv.ConvDomainService;
import com.ss.android.ecom.pigeon.conv.dto.LinkInfo;
import com.ss.android.ecom.pigeon.user.dto.UserLoginResult;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ecom.pigeon.BasePigeonSDKClient$loginPigeon$linkInfoTask$1", f = "BasePigeonSDKClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class BasePigeonSDKClient$loginPigeon$linkInfoTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Deferred<? extends C1099700ec9<LinkInfo>>>, Object> {
    public final /* synthetic */ String $pigeonBizType;
    public final /* synthetic */ UserLoginResult $userLoginResultArg;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ BasePigeonSDKClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePigeonSDKClient$loginPigeon$linkInfoTask$1(BasePigeonSDKClient basePigeonSDKClient, UserLoginResult userLoginResult, String str, Continuation<? super BasePigeonSDKClient$loginPigeon$linkInfoTask$1> continuation) {
        super(2, continuation);
        this.this$0 = basePigeonSDKClient;
        this.$userLoginResultArg = userLoginResult;
        this.$pigeonBizType = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BasePigeonSDKClient$loginPigeon$linkInfoTask$1 basePigeonSDKClient$loginPigeon$linkInfoTask$1 = new BasePigeonSDKClient$loginPigeon$linkInfoTask$1(this.this$0, this.$userLoginResultArg, this.$pigeonBizType, continuation);
        basePigeonSDKClient$loginPigeon$linkInfoTask$1.L$0 = obj;
        return basePigeonSDKClient$loginPigeon$linkInfoTask$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Deferred<? extends C1099700ec9<LinkInfo>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Deferred<C1099700ec9<LinkInfo>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Deferred<C1099700ec9<LinkInfo>>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new AnonymousClass1(this.this$0, this.$userLoginResultArg, this.$pigeonBizType, null), 3, null);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @DebugMetadata(c = "com.ss.android.ecom.pigeon.BasePigeonSDKClient$loginPigeon$linkInfoTask$1$1", f = "BasePigeonSDKClient.kt", i = {}, l = {262}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ecom.pigeon.BasePigeonSDKClient$loginPigeon$linkInfoTask$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C1099700ec9<LinkInfo>>, Object> {
        public final /* synthetic */ String $pigeonBizType;
        public final /* synthetic */ UserLoginResult $userLoginResultArg;
        public int label;
        public final /* synthetic */ BasePigeonSDKClient this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BasePigeonSDKClient basePigeonSDKClient, UserLoginResult userLoginResult, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = basePigeonSDKClient;
            this.$userLoginResultArg = userLoginResult;
            this.$pigeonBizType = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$userLoginResultArg, this.$pigeonBizType, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C1099700ec9<LinkInfo>> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String pigeonId;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                ConvDomainService convService = this.this$0.getConvService();
                UserLoginResult userLoginResult = this.$userLoginResultArg;
                if (userLoginResult != null) {
                    pigeonId = userLoginResult.getPigeonId();
                } else {
                    pigeonId = null;
                }
                String str = this.$pigeonBizType;
                this.label = 1;
                convService.getClass();
                final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                PigeonOptions pigeonOptions = convService.LIZJ;
                if (!pigeonOptions.LJJJJJ || pigeonOptions.LJJJJJL <= 0) {
                    z = false;
                }
                convService.LIZ(z, pigeonId, str, new IOperationCallback<LinkInfo>() { // from class: X.0EvF
                    @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
                    public final void onFail(PigeonError error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        Continuation<C1099700ec9<LinkInfo>> continuation = safeContinuation;
                        C1099700ec9 c1099700ec9 = new C1099700ec9(null, error);
                        Result.m1866constructorimpl(c1099700ec9);
                        continuation.resumeWith(c1099700ec9);
                    }

                    @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
                    public final void onSuccess(LinkInfo data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        Continuation<C1099700ec9<LinkInfo>> continuation = safeContinuation;
                        C1099700ec9 c1099700ec9 = new C1099700ec9(data, null);
                        Result.m1866constructorimpl(c1099700ec9);
                        continuation.resumeWith(c1099700ec9);
                    }
                });
                obj = safeContinuation.getOrThrow();
                if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }
}
