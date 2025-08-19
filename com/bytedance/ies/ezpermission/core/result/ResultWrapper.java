package com.bytedance.ies.ezpermission.core.result;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ezresult.EzResultFragment;
import com.bytedance.ies.ezresult.EzResultSupportFragment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ResultWrapper {
    public EzResultFragment LIZ;
    public EzResultSupportFragment LIZIZ;
    public volatile boolean LIZJ;
    public final Activity LIZLLL;
    public final Fragment LJ;

    public ResultWrapper(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZLLL = activity;
    }

    public ResultWrapper(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LJ = fragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            Method dump skipped, instructions count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ezpermission.core.result.ResultWrapper.LIZLLL(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0070 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.util.List<java.lang.String> r8, kotlin.jvm.functions.Function0<kotlin.Unit> r9, kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.bytedance.ies.ezpermission.core.result.ResultWrapper$requestPermissionsInner$2
            if (r0 == 0) goto Lbb
            r5 = r10
            com.bytedance.ies.ezpermission.core.result.ResultWrapper$requestPermissionsInner$2 r5 = (com.bytedance.ies.ezpermission.core.result.ResultWrapper$requestPermissionsInner$2) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lbb
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r3 = 3
            r2 = 2
            r0 = 1
            if (r1 == 0) goto L39
            if (r1 == r0) goto L29
            if (r1 == r2) goto L5f
            if (r1 != r3) goto Lc2
            kotlin.ResultKt.throwOnFailure(r4)
        L28:
            return r4
        L29:
            java.lang.Object r9 = r5.L$2
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            java.lang.Object r8 = r5.L$1
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r0 = r5.L$0
            com.bytedance.ies.ezpermission.core.result.ResultWrapper r0 = (com.bytedance.ies.ezpermission.core.result.ResultWrapper) r0
            kotlin.ResultKt.throwOnFailure(r4)
            goto L4c
        L39:
            kotlin.ResultKt.throwOnFailure(r4)
            r5.L$0 = r7
            r5.L$1 = r8
            r5.L$2 = r9
            r5.label = r0
            java.lang.Object r0 = r7.LIZLLL(r5)
            if (r0 != r6) goto L4b
            return r6
        L4b:
            r0 = r7
        L4c:
            com.bytedance.ies.ezresult.EzResultFragment r1 = r0.LIZ
            if (r1 == 0) goto L71
            r5.L$0 = r0
            r5.L$1 = r8
            r5.L$2 = r9
            r5.label = r2
            java.lang.Object r4 = r1.wV(r8, r9, r5)
            if (r4 != r6) goto L6e
            return r6
        L5f:
            java.lang.Object r9 = r5.L$2
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            java.lang.Object r8 = r5.L$1
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r0 = r5.L$0
            com.bytedance.ies.ezpermission.core.result.ResultWrapper r0 = (com.bytedance.ies.ezpermission.core.result.ResultWrapper) r0
            kotlin.ResultKt.throwOnFailure(r4)
        L6e:
            if (r4 == 0) goto L71
            return r4
        L71:
            com.bytedance.ies.ezresult.EzResultSupportFragment r4 = r0.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r0 = 0
            r5.L$0 = r0
            r5.L$1 = r0
            r5.L$2 = r0
            r5.label = r3
            r4.getClass()
            kotlin.coroutines.SafeContinuation r3 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r5)
            r3.<init>(r0)
            monitor-enter(r4)
            int r2 = r4.LIZ()     // Catch: java.lang.Throwable -> Lca
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, kotlin.coroutines.Continuation<java.util.List<java.lang.String>>> r1 = r4.c     // Catch: java.lang.Throwable -> Lca
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)     // Catch: java.lang.Throwable -> Lca
            r1.put(r0, r3)     // Catch: java.lang.Throwable -> Lca
            monitor-exit(r4)
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]
            java.lang.Object[] r0 = r8.toArray(r0)
            java.lang.String[] r0 = (java.lang.String[]) r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_PermissionLancet_requestPermissionsFragment(r4, r0, r2)
            if (r9 == 0) goto Lab
            r9.invoke()
        Lab:
            java.lang.Object r4 = r3.getOrThrow()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r4 != r0) goto Lb8
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r5)
        Lb8:
            if (r4 != r6) goto L28
            return r6
        Lbb:
            com.bytedance.ies.ezpermission.core.result.ResultWrapper$requestPermissionsInner$2 r5 = new com.bytedance.ies.ezpermission.core.result.ResultWrapper$requestPermissionsInner$2
            r5.<init>(r7, r10)
            goto L12
        Lc2:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lca:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ezpermission.core.result.ResultWrapper.LIZIZ(java.util.List, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.util.List<java.lang.String> r8, kotlin.jvm.functions.Function0<kotlin.Unit> r9, com.bytedance.bpea.basics.Cert r10, kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> r11) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ezpermission.core.result.ResultWrapper.LIZ(java.util.List, kotlin.jvm.functions.Function0, com.bytedance.bpea.basics.Cert, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0090 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> java.lang.Object LIZJ(android.content.Intent r16, kotlin.jvm.functions.Function0<kotlin.Unit> r17, java.lang.String r18, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super android.content.Intent, ? extends T> r19, kotlin.coroutines.Continuation<? super T> r20) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ezpermission.core.result.ResultWrapper.LIZJ(android.content.Intent, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
