package com.bytedance.novel.auth;

import X.AbstractC795330V1s;
import X.C795340V1t;
import X.C810030VjK;
import X.InterfaceC795310V1q;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class NovelBindResultTransfor extends AbstractC795330V1s {
    public final InterfaceC795310V1q c;

    public NovelBindResultTransfor(NovelTouTiaoAuthHandler$result$2$1 result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.c = result;
    }

    @Override // X.AbstractC795330V1s
    public final void LIZJ(C795340V1t c795340V1t) {
        C810030VjK c810030VjK;
        InterfaceC795310V1q interfaceC795310V1q = this.c;
        JSONObject jSONObject = null;
        if (c795340V1t != null) {
            c810030VjK = c795340V1t.LIZ;
            C810030VjK c810030VjK2 = c795340V1t.LIZ;
            if (c810030VjK2 != null) {
                jSONObject = c810030VjK2.LJIILJJIL;
            }
        } else {
            c810030VjK = null;
        }
        interfaceC795310V1q.LLLLLLZ(c810030VjK, jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0012 A[PHI: r3
      0x0012: PHI (r3v5 java.lang.String) = (r3v0 java.lang.String), (r3v6 java.lang.String) binds: [B:10:0x0010, B:8:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0016 A[PHI: r3
      0x0016: PHI (r3v4 java.lang.String) = (r3v0 java.lang.String), (r3v5 java.lang.String) binds: [B:10:0x0010, B:12:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0019 A[PHI: r3 r4
      0x0019: PHI (r3v1 java.lang.String) = (r3v4 java.lang.String), (r3v5 java.lang.String) binds: [B:14:0x0017, B:12:0x0014] A[DONT_GENERATE, DONT_INLINE]
      0x0019: PHI (r4v0 java.lang.String) = (r4v3 java.lang.String), (r4v4 java.lang.String) binds: [B:14:0x0017, B:12:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x001d A[PHI: r3 r4
      0x001d: PHI (r3v3 java.lang.String) = (r3v1 java.lang.String), (r3v4 java.lang.String) binds: [B:16:0x001b, B:14:0x0017] A[DONT_GENERATE, DONT_INLINE]
      0x001d: PHI (r4v2 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:16:0x001b, B:14:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC795330V1s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C795340V1t r8) {
        /*
            r7 = this;
            X.0V1q r1 = r7.c
            r6 = r8
            if (r6 == 0) goto L22
            int r2 = r6.error
        L7:
            java.lang.String r0 = ""
            if (r6 == 0) goto Lf
            java.lang.String r3 = r6.errorMsg
            if (r3 != 0) goto L12
        Lf:
            r3 = r0
            if (r6 == 0) goto L16
        L12:
            java.lang.String r4 = r6.LIZIZ
            if (r4 != 0) goto L19
        L16:
            r4 = r0
            if (r6 == 0) goto L1d
        L19:
            java.lang.String r5 = r6.LIZLLL
            if (r5 != 0) goto L1e
        L1d:
            r5 = r0
        L1e:
            r1.W1(r2, r3, r4, r5, r6)
            return
        L22:
            r2 = -1
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.novel.auth.NovelBindResultTransfor.LIZ(X.0V1t):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0012 A[PHI: r3
      0x0012: PHI (r3v3 java.lang.String) = (r3v0 java.lang.String), (r3v4 java.lang.String) binds: [B:10:0x0010, B:8:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0016 A[PHI: r3
      0x0016: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v3 java.lang.String) binds: [B:10:0x0010, B:12:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC795330V1s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C795340V1t r8, java.lang.String r9) {
        /*
            r7 = this;
            X.0V1q r1 = r7.c
            r6 = r8
            if (r6 == 0) goto L1c
            int r2 = r6.error
        L7:
            java.lang.String r0 = ""
            if (r6 == 0) goto Lf
            java.lang.String r3 = r6.errorMsg
            if (r3 != 0) goto L12
        Lf:
            r3 = r0
            if (r6 == 0) goto L16
        L12:
            java.lang.String r5 = r6.LIZLLL
            if (r5 != 0) goto L17
        L16:
            r5 = r0
        L17:
            r4 = r9
            r1.W1(r2, r3, r4, r5, r6)
            return
        L1c:
            r2 = -1
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.novel.auth.NovelBindResultTransfor.LIZIZ(X.0V1t, java.lang.String):void");
    }
}
