package retrofit2;

/* loaded from: classes6.dex */
public final class KotlinExtensions {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZ(final java.lang.Exception r5, kotlin.coroutines.Continuation<?> r6) throws java.lang.Throwable {
        /*
            boolean r0 = r6 instanceof retrofit2.KotlinExtensions$suspendAndThrow$1
            if (r0 == 0) goto L28
            r4 = r6
            retrofit2.KotlinExtensions$suspendAndThrow$1 r4 = (retrofit2.KotlinExtensions$suspendAndThrow$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L28
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r2 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L36
            if (r0 != r1) goto L2e
            boolean r0 = r2 instanceof kotlin.Result.Failure
            if (r0 == 0) goto L5e
            kotlin.Result$Failure r2 = (kotlin.Result.Failure) r2
            java.lang.Throwable r0 = r2.exception
            throw r0
        L28:
            retrofit2.KotlinExtensions$suspendAndThrow$1 r4 = new retrofit2.KotlinExtensions$suspendAndThrow$1
            r4.<init>(r6)
            goto L12
        L2e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L36:
            boolean r0 = r2 instanceof kotlin.Result.Failure
            if (r0 != 0) goto L61
            r4.L$0 = r5
            r4.label = r1
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()
            kotlin.coroutines.CoroutineContext r1 = r4.getContext()
            X.090m r0 = new X.090m
            r0.<init>()
            com.ss.android.ugc.bytex.async.stack.CoroutineHook.dispatch(r2, r1, r0)
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto L5b
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r4)
        L5b:
            if (r1 != r3) goto L5e
            return r3
        L5e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L61:
            kotlin.Result$Failure r2 = (kotlin.Result.Failure) r2
            java.lang.Throwable r0 = r2.exception
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.KotlinExtensions.LIZ(java.lang.Exception, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
