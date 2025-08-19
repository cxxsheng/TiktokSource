package com.bytedance.retrofit2;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.CoroutineHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Method;
import kotlin.KotlinNullPointerException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* loaded from: classes40.dex */
public final class KotlinExtensions {
    public static final /* synthetic */ <T> T create(Retrofit create) {
        Intrinsics.checkNotNullParameter(create, "$this$create");
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T) create.create(Object.class);
    }

    public static final <T> Object await(Call<T> call, Continuation<? super T> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        cancellableContinuationImpl.invokeOnCancellation(new ALambdaS928S0100000_44(call, 22));
        call.enqueue(new Callback<T>() { // from class: com.bytedance.retrofit2.KotlinExtensions$await$2$2
            @Override // com.bytedance.retrofit2.Callback
            public void onFailure(Call<T> call2, Throwable t2) {
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(t2, "t");
                CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
                Object objCreateFailure = ResultKt.createFailure(t2);
                Result.m1866constructorimpl(objCreateFailure);
                cancellableContinuation.resumeWith(objCreateFailure);
            }

            @Override // com.bytedance.retrofit2.Callback
            public void onResponse(Call<T> call2, SsResponse<T> response) {
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                if (response.isSuccessful()) {
                    T tBody = response.body();
                    if (tBody == null) {
                        Object objTag = call2.request().tag(Invocation.class);
                        Intrinsics.checkNotNull(objTag);
                        Method method = ((Invocation) objTag).method();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Response from ");
                        Intrinsics.checkNotNullExpressionValue(method, "method");
                        Class<?> declaringClass = method.getDeclaringClass();
                        Intrinsics.checkNotNullExpressionValue(declaringClass, "method.declaringClass");
                        sb.append(declaringClass.getName());
                        sb.append('.');
                        sb.append(method.getName());
                        sb.append(" was null but response body type was declared as non-null");
                        KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException(StringBuilderCache.release(sb));
                        CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
                        Object objCreateFailure = ResultKt.createFailure(kotlinNullPointerException);
                        Result.m1866constructorimpl(objCreateFailure);
                        cancellableContinuation.resumeWith(objCreateFailure);
                        return;
                    }
                    CancellableContinuation cancellableContinuation2 = cancellableContinuationImpl;
                    Result.m1866constructorimpl(tBody);
                    cancellableContinuation2.resumeWith(tBody);
                    return;
                }
                CancellableContinuation cancellableContinuation3 = cancellableContinuationImpl;
                Object objCreateFailure2 = ResultKt.createFailure(new HttpException(response));
                Result.m1866constructorimpl(objCreateFailure2);
                cancellableContinuation3.resumeWith(objCreateFailure2);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static final <T> Object awaitNullable(Call<T> call, Continuation<? super T> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        cancellableContinuationImpl.invokeOnCancellation(new ALambdaS928S0100000_44(call, 23));
        call.enqueue(new Callback<T>() { // from class: com.bytedance.retrofit2.KotlinExtensions$await$4$2
            @Override // com.bytedance.retrofit2.Callback
            public void onFailure(Call<T> call2, Throwable t2) {
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(t2, "t");
                CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
                Object objCreateFailure = ResultKt.createFailure(t2);
                Result.m1866constructorimpl(objCreateFailure);
                cancellableContinuation.resumeWith(objCreateFailure);
            }

            @Override // com.bytedance.retrofit2.Callback
            public void onResponse(Call<T> call2, SsResponse<T> response) {
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                if (response.isSuccessful()) {
                    CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
                    T tBody = response.body();
                    Result.m1866constructorimpl(tBody);
                    cancellableContinuation.resumeWith(tBody);
                    return;
                }
                CancellableContinuation cancellableContinuation2 = cancellableContinuationImpl;
                Object objCreateFailure = ResultKt.createFailure(new HttpException(response));
                Result.m1866constructorimpl(objCreateFailure);
                cancellableContinuation2.resumeWith(objCreateFailure);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static final <T> Object awaitResponse(Call<T> call, Continuation<? super SsResponse<T>> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        cancellableContinuationImpl.invokeOnCancellation(new ALambdaS928S0100000_44(call, 24));
        call.enqueue(new Callback<T>() { // from class: com.bytedance.retrofit2.KotlinExtensions$awaitResponse$2$2
            @Override // com.bytedance.retrofit2.Callback
            public void onFailure(Call<T> call2, Throwable t2) {
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(t2, "t");
                CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
                Object objCreateFailure = ResultKt.createFailure(t2);
                Result.m1866constructorimpl(objCreateFailure);
                cancellableContinuation.resumeWith(objCreateFailure);
            }

            @Override // com.bytedance.retrofit2.Callback
            public void onResponse(Call<T> call2, SsResponse<T> response) {
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
                Result.m1866constructorimpl(response);
                cancellableContinuation.resumeWith(response);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static final Object suspendAndThrow(final Exception exc, final Continuation<?> continuation) {
        CoroutineHook.dispatch(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), continuation.getContext(), new Runnable() { // from class: com.bytedance.retrofit2.KotlinExtensions$suspendAndThrow$$inlined$suspendCoroutineUninterceptedOrReturn$lambda$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Continuation continuationIntercepted = IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation);
                Object objCreateFailure = ResultKt.createFailure(exc);
                Result.m1866constructorimpl(objCreateFailure);
                continuationIntercepted.resumeWith(objCreateFailure);
            }
        });
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (coroutine_suspended == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        if (coroutine_suspended == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
