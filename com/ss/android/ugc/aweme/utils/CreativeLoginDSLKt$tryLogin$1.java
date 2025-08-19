package com.ss.android.ugc.aweme.utils;

import X.C1G59;
import X.C2268221DjV;
import X.C420420GTt;
import X.C430240GnD;
import X.C530450KkS;
import X.InterfaceC497820JXl;
import android.app.Activity;
import android.content.Context;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt$tryLogin$1", f = "CreativeLoginDSL.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class CreativeLoginDSLKt$tryLogin$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ C430240GnD $loginRequest;
    public final /* synthetic */ C420420GTt<T> $this_tryLogin;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreativeLoginDSLKt$tryLogin$1(C420420GTt<T> c420420GTt, C430240GnD c430240GnD, Continuation<? super CreativeLoginDSLKt$tryLogin$1> continuation) {
        super(2, continuation);
        this.$this_tryLogin = c420420GTt;
        this.$loginRequest = c430240GnD;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CreativeLoginDSLKt$tryLogin$1(this.$this_tryLogin, this.$loginRequest, continuation);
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
            C420420GTt<T> c420420GTt = this.$this_tryLogin;
            C430240GnD c430240GnD = this.$loginRequest;
            this.L$0 = c420420GTt;
            this.L$1 = c430240GnD;
            this.label = 1;
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            if (c420420GTt.LIZ) {
                C1G59.LJIILIIL(C530450KkS.LIZIZ, "CreativeLoginScope user is logged in");
            }
            Context context = c430240GnD.LIZ;
            if (context != null && (context instanceof Activity)) {
                C2268221DjV.LIZ().getAccountService().login(c430240GnD.LIZ, c430240GnD.LIZIZ, c430240GnD.LIZJ, c430240GnD.LIZLLL, new InterfaceC497820JXl() { // from class: X.0GnE
                    @Override // X.InterfaceC497820JXl
                    public final void onCancel() {
                        Continuation<Boolean> continuation = safeContinuation;
                        Boolean bool = Boolean.FALSE;
                        Result.m1866constructorimpl(bool);
                        continuation.resumeWith(bool);
                    }

                    @Override // X.InterfaceC497820JXl
                    public final void onSuccess() {
                        Continuation<Boolean> continuation = safeContinuation;
                        Boolean bool = Boolean.TRUE;
                        Result.m1866constructorimpl(bool);
                        continuation.resumeWith(bool);
                    }
                });
            } else {
                C1G59.LJI(C530450KkS.LIZIZ, "CreativeLoginScope error: null context, or context is not Activity!");
                Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                Result.m1866constructorimpl(boolBoxBoolean);
                safeContinuation.resumeWith(boolBoxBoolean);
            }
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
