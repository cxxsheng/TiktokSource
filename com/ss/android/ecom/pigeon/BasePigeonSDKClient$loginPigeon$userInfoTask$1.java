package com.ss.android.ecom.pigeon;

import X.C1099700ec9;
import com.ss.android.ecom.pigeon.user.UserDomainService;
import com.ss.android.ecom.pigeon.user.dto.UserLoginResult;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ecom.pigeon.BasePigeonSDKClient$loginPigeon$userInfoTask$1", f = "BasePigeonSDKClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class BasePigeonSDKClient$loginPigeon$userInfoTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Deferred<? extends C1099700ec9<UserLoginResult>>>, Object> {
    public final /* synthetic */ String $pigeonBizType;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ BasePigeonSDKClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePigeonSDKClient$loginPigeon$userInfoTask$1(BasePigeonSDKClient basePigeonSDKClient, String str, Continuation<? super BasePigeonSDKClient$loginPigeon$userInfoTask$1> continuation) {
        super(2, continuation);
        this.this$0 = basePigeonSDKClient;
        this.$pigeonBizType = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BasePigeonSDKClient$loginPigeon$userInfoTask$1 basePigeonSDKClient$loginPigeon$userInfoTask$1 = new BasePigeonSDKClient$loginPigeon$userInfoTask$1(this.this$0, this.$pigeonBizType, continuation);
        basePigeonSDKClient$loginPigeon$userInfoTask$1.L$0 = obj;
        return basePigeonSDKClient$loginPigeon$userInfoTask$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Deferred<? extends C1099700ec9<UserLoginResult>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Deferred<C1099700ec9<UserLoginResult>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Deferred<C1099700ec9<UserLoginResult>>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ecom.pigeon.BasePigeonSDKClient$loginPigeon$userInfoTask$1$1", f = "BasePigeonSDKClient.kt", i = {}, l = {252}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ecom.pigeon.BasePigeonSDKClient$loginPigeon$userInfoTask$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C1099700ec9<UserLoginResult>>, Object> {
        public final /* synthetic */ String $pigeonBizType;
        public int label;
        public final /* synthetic */ BasePigeonSDKClient this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BasePigeonSDKClient basePigeonSDKClient, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = basePigeonSDKClient;
            this.$pigeonBizType = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$pigeonBizType, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C1099700ec9<UserLoginResult>> continuation) {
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
                UserDomainService userService = this.this$0.getUserService();
                String str = this.$pigeonBizType;
                this.label = 1;
                obj = userService.LIZ(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new AnonymousClass1(this.this$0, this.$pigeonBizType, null), 3, null);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
