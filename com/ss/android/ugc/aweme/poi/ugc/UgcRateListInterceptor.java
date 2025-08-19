package com.ss.android.ugc.aweme.poi.ugc;

import com.bytedance.router.interceptor.IInterceptor;

/* loaded from: classes32.dex */
public final class UgcRateListInterceptor implements IInterceptor {
    public Long a;

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "UgcRateListInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000d A[PHI: r1
      0x000d: PHI (r1v4 java.lang.String) = (r1v0 java.lang.String), (r1v5 java.lang.String) binds: [B:7:0x000b, B:5:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.router.interceptor.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean matchInterceptRules(com.bytedance.router.RouteIntent r6) {
        /*
            r5 = this;
            java.lang.String r4 = ""
            if (r6 == 0) goto La
            java.lang.String r1 = r6.getHost()
            if (r1 != 0) goto Ld
        La:
            r1 = r4
            if (r6 == 0) goto L14
        Ld:
            java.lang.String r0 = r6.getPath()
            if (r0 == 0) goto L14
            r4 = r0
        L14:
            java.lang.String r0 = "poi"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r3 = 0
            if (r0 == 0) goto L4a
            java.lang.String r0 = "/ugc/rate/list"
            r2 = 2
            r1 = 0
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r4, r0, r3, r2, r1)
            if (r0 != 0) goto L2f
            java.lang.String r0 = "/extra/ugc"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r4, r0, r3, r2, r1)
            if (r0 == 0) goto L4a
        L2f:
            long r0 = android.os.SystemClock.elapsedRealtime()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r5.a = r0
            if (r6 == 0) goto L48
            android.content.Intent r2 = r6.getExtra()
            if (r2 == 0) goto L48
            java.lang.String r1 = "activity_create_timestamp"
            java.lang.Long r0 = r5.a
            r2.putExtra(r1, r0)
        L48:
            r0 = 1
            return r0
        L4a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.ugc.UgcRateListInterceptor.matchInterceptRules(com.bytedance.router.RouteIntent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03b1 A[PHI: r13
      0x03b1: PHI (r13v11 boolean) = (r13v9 boolean), (r13v12 boolean) binds: [B:247:0x0533, B:195:0x03af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x02c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:363:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.router.interceptor.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptRoute(android.content.Context r35, com.bytedance.router.RouteIntent r36) {
        /*
            Method dump skipped, instructions count: 1830
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.ugc.UgcRateListInterceptor.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
    }
}
