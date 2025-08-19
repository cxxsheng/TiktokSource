package com.ss.android.ugc.aweme.im.share.sharelist.data;

/* loaded from: classes31.dex */
public final class ContactMatcherKt {
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        if (X.C098S.LIZIZ(r10) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0086, code lost:
    
        r1 = r12.iterator();
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0086 A[PHI: r1 r5 r6 r7 r8 r12
      0x0086: PHI (r1v3 java.util.Iterator) = (r1v1 java.util.Iterator), (r1v2 java.util.Iterator), (r1v4 java.util.Iterator) binds: [B:69:0x0086, B:33:0x0082, B:46:0x00d0] A[DONT_GENERATE, DONT_INLINE]
      0x0086: PHI (r5v3 java.lang.Object) = (r5v1 java.lang.Object), (r5v1 java.lang.Object), (r5v4 java.lang.Object) binds: [B:69:0x0086, B:33:0x0082, B:46:0x00d0] A[DONT_GENERATE, DONT_INLINE]
      0x0086: PHI (r6v3 java.util.Iterator) = (r6v1 java.util.Iterator), (r6v1 java.util.Iterator), (r6v4 java.util.Iterator) binds: [B:69:0x0086, B:33:0x0082, B:46:0x00d0] A[DONT_GENERATE, DONT_INLINE]
      0x0086: PHI (r7v4 java.util.Collection) = (r7v1 java.util.Collection), (r7v1 java.util.Collection), (r7v5 java.util.Collection) binds: [B:69:0x0086, B:33:0x0082, B:46:0x00d0] A[DONT_GENERATE, DONT_INLINE]
      0x0086: PHI (r8v2 com.ss.android.ugc.aweme.im.service.model.IMContact) = 
      (r8v1 com.ss.android.ugc.aweme.im.service.model.IMContact)
      (r8v1 com.ss.android.ugc.aweme.im.service.model.IMContact)
      (r8v3 com.ss.android.ugc.aweme.im.service.model.IMContact)
     binds: [B:69:0x0086, B:33:0x0082, B:46:0x00d0] A[DONT_GENERATE, DONT_INLINE]
      0x0086: PHI (r12v3 java.util.List<java.lang.String>) = 
      (r12v1 java.util.List<java.lang.String>)
      (r12v1 java.util.List<java.lang.String>)
      (r12v4 java.util.List<java.lang.String>)
     binds: [B:69:0x0086, B:33:0x0082, B:46:0x00d0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0114  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00aa -> B:44:0x00ca). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00ad -> B:45:0x00cc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x010e -> B:12:0x002e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x0111 -> B:13:0x0030). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZIZ(com.ss.android.ugc.aweme.im.service.model.IMContact r11, java.util.List<java.lang.String> r12, kotlin.coroutines.Continuation<? super java.lang.Boolean> r13) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.sharelist.data.ContactMatcherKt.LIZIZ(com.ss.android.ugc.aweme.im.service.model.IMContact, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZ(com.ss.android.ugc.aweme.im.service.model.IMContact r5, java.util.List<java.lang.String> r6, java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact> r7, kotlin.coroutines.Continuation<? super java.lang.Boolean> r8) {
        /*
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.im.share.sharelist.data.ContactMatcherKt$matchRules$1
            if (r0 == 0) goto L47
            r4 = r8
            com.ss.android.ugc.aweme.im.share.sharelist.data.ContactMatcherKt$matchRules$1 r4 = (com.ss.android.ugc.aweme.im.share.sharelist.data.ContactMatcherKt$matchRules$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L47
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L2f
            if (r0 != r1) goto L4d
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r0 = r3.booleanValue()
            r0 = r0 ^ 1
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
        L2f:
            kotlin.ResultKt.throwOnFailure(r3)
            boolean r0 = r7.contains(r5)
            if (r0 == 0) goto L3e
            r0 = 0
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
        L3e:
            r4.label = r1
            java.lang.Object r3 = LIZIZ(r5, r6, r4)
            if (r3 != r2) goto L22
            return r2
        L47:
            com.ss.android.ugc.aweme.im.share.sharelist.data.ContactMatcherKt$matchRules$1 r4 = new com.ss.android.ugc.aweme.im.share.sharelist.data.ContactMatcherKt$matchRules$1
            r4.<init>(r8)
            goto L12
        L4d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.sharelist.data.ContactMatcherKt.LIZ(com.ss.android.ugc.aweme.im.service.model.IMContact, java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
