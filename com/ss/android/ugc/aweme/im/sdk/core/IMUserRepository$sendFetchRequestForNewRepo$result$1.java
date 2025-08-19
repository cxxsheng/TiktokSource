package com.ss.android.ugc.aweme.im.sdk.core;

import X.C0FS6;
import X.C378740EmL;
import X.C380880Epn;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$sendFetchRequestForNewRepo$result$1", f = "IMUserRepository.kt", i = {}, l = {1616}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class IMUserRepository$sendFetchRequestForNewRepo$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super IMUser>, Object> {
    public final /* synthetic */ UserRequestParam $p;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMUserRepository$sendFetchRequestForNewRepo$result$1(UserRequestParam userRequestParam, Continuation<? super IMUserRepository$sendFetchRequestForNewRepo$result$1> continuation) {
        super(2, continuation);
        this.$p = userRequestParam;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMUserRepository$sendFetchRequestForNewRepo$result$1(this.$p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super IMUser> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$sendFetchRequestForNewRepo$result$1$1", f = "IMUserRepository.kt", i = {}, l = {1617}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$sendFetchRequestForNewRepo$result$1$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super IMUser>, Object> {
        public final /* synthetic */ C378740EmL $readNetParam;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C378740EmL c378740EmL, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$readNetParam = c378740EmL;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$readNetParam, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super IMUser> continuation) {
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
                IMContactAdaptDataLayer iMContactAdaptDataLayer = IMContactAdaptDataLayer.LIZ;
                C378740EmL c378740EmL = this.$readNetParam;
                this.label = 1;
                obj = iMContactAdaptDataLayer.LIZJ(c378740EmL, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return C0FS6.LIZ((C380880Epn) obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d6  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$sendFetchRequestForNewRepo$result$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
