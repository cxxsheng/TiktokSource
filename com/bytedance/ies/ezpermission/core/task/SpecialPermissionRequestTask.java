package com.bytedance.ies.ezpermission.core.task;

import X.C1I24;
import X.C1I25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class SpecialPermissionRequestTask extends C1I25 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpecialPermissionRequestTask(C1I24 permissionContext) {
        super(permissionContext);
        Intrinsics.checkNotNullParameter(permissionContext, "permissionContext");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0164 A[PHI: r1 r2 r3 r4 r5 r6 r7 r8 r9 r10
      0x0164: PHI (r1v4 com.bytedance.ies.ezpermission.core.task.SpecialPermissionRequestTask) = 
      (r1v2 com.bytedance.ies.ezpermission.core.task.SpecialPermissionRequestTask)
      (r1v3 com.bytedance.ies.ezpermission.core.task.SpecialPermissionRequestTask)
      (r1v5 com.bytedance.ies.ezpermission.core.task.SpecialPermissionRequestTask)
     binds: [B:42:0x0160, B:34:0x00fb, B:24:0x0091] A[DONT_GENERATE, DONT_INLINE]
      0x0164: PHI (r2v5 X.12gT) = (r2v16 X.12gT), (r2v17 X.12gT), (r2v18 X.12gT) binds: [B:42:0x0160, B:34:0x00fb, B:24:0x0091] A[DONT_GENERATE, DONT_INLINE]
      0x0164: PHI (r3v5 java.util.Iterator<X.12gT>) = (r3v3 java.util.Iterator<X.12gT>), (r3v4 java.util.Iterator<X.12gT>), (r3v6 java.util.Iterator<X.12gT>) binds: [B:42:0x0160, B:34:0x00fb, B:24:0x0091] A[DONT_GENERATE, DONT_INLINE]
      0x0164: PHI (r4v4 java.util.List) = (r4v2 java.util.List), (r4v3 java.util.List), (r4v5 java.util.List) binds: [B:42:0x0160, B:34:0x00fb, B:24:0x0091] A[DONT_GENERATE, DONT_INLINE]
      0x0164: PHI (r5v3 java.util.List<X.12gT>) = (r5v1 java.util.List<X.12gT>), (r5v2 java.util.List<X.12gT>), (r5v4 java.util.List<X.12gT>) binds: [B:42:0x0160, B:34:0x00fb, B:24:0x0091] A[DONT_GENERATE, DONT_INLINE]
      0x0164: PHI (r6v3 X.1I20) = (r6v1 X.1I20), (r6v2 X.1I20), (r6v4 X.1I20) binds: [B:42:0x0160, B:34:0x00fb, B:24:0x0091] A[DONT_GENERATE, DONT_INLINE]
      0x0164: PHI (r7v5 X.1I20) = (r7v3 X.1I20), (r7v4 X.1I20), (r7v6 X.1I20) binds: [B:42:0x0160, B:34:0x00fb, B:24:0x0091] A[DONT_GENERATE, DONT_INLINE]
      0x0164: PHI (r8v3 java.util.List<X.1I27>) = (r8v1 java.util.List<X.1I27>), (r8v2 java.util.List<X.1I27>), (r8v4 java.util.List<X.1I27>) binds: [B:42:0x0160, B:34:0x00fb, B:24:0x0091] A[DONT_GENERATE, DONT_INLINE]
      0x0164: PHI (r9v3 X.1Ds5) = (r9v1 X.1Ds5), (r9v2 X.1Ds5), (r9v4 X.1Ds5) binds: [B:42:0x0160, B:34:0x00fb, B:24:0x0091] A[DONT_GENERATE, DONT_INLINE]
      0x0164: PHI (r10v3 android.content.Context) = (r10v1 android.content.Context), (r10v2 android.content.Context), (r10v4 android.content.Context) binds: [B:42:0x0160, B:34:0x00fb, B:24:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0091 -> B:25:0x0093). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00f9 -> B:25:0x0093). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0160 -> B:25:0x0093). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0174 -> B:25:0x0093). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x017c -> B:25:0x0093). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x01ad -> B:54:0x01d9). Please report as a decompilation issue!!! */
    @Override // X.C1I25
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(kotlin.coroutines.Continuation<? super kotlin.Unit> r22) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ezpermission.core.task.SpecialPermissionRequestTask.LIZIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
