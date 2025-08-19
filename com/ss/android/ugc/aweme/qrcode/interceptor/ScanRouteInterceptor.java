package com.ss.android.ugc.aweme.qrcode.interceptor;

import X.C1882980yzV;
import android.net.Uri;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ScanRouteInterceptor implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "ScanRouteInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        Uri uri;
        String path;
        Uri uri2;
        Uri uri3;
        String host2 = null;
        if (routeIntent != null && (uri3 = routeIntent.getUri()) != null) {
            host = uri3.getHost();
        } else {
            host = null;
        }
        if (Intrinsics.areEqual(host, "aweme")) {
            if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
                path = uri2.getPath();
            } else {
                path = null;
            }
            if (Intrinsics.areEqual(path, "/scan")) {
                return true;
            }
        }
        if (C1882980yzV.LIZ("scan")) {
            if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                host2 = uri.getHost();
            }
            if (Intrinsics.areEqual(host2, "scan")) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02ab A[PHI: r15
      0x02ab: PHI (r15v3 boolean) = (r15v2 boolean), (r15v13 boolean) binds: [B:145:0x02a7, B:95:0x018a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02b0 A[PHI: r14 r15
      0x02b0: PHI (r14v1 boolean) = (r14v0 boolean), (r14v9 boolean) binds: [B:148:0x02ac, B:98:0x0196] A[DONT_GENERATE, DONT_INLINE]
      0x02b0: PHI (r15v4 boolean) = (r15v3 boolean), (r15v12 boolean) binds: [B:148:0x02ac, B:98:0x0196] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02b5 A[PHI: r12 r14 r15
      0x02b5: PHI (r12v1 boolean) = (r12v0 boolean), (r12v10 boolean) binds: [B:151:0x02b1, B:101:0x01a2] A[DONT_GENERATE, DONT_INLINE]
      0x02b5: PHI (r14v2 boolean) = (r14v1 boolean), (r14v8 boolean) binds: [B:151:0x02b1, B:101:0x01a2] A[DONT_GENERATE, DONT_INLINE]
      0x02b5: PHI (r15v5 boolean) = (r15v4 boolean), (r15v11 boolean) binds: [B:151:0x02b1, B:101:0x01a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02ba A[PHI: r10 r12 r14 r15
      0x02ba: PHI (r10v4 java.lang.String) = (r10v3 java.lang.String), (r10v9 java.lang.String) binds: [B:154:0x02b6, B:104:0x01ae] A[DONT_GENERATE, DONT_INLINE]
      0x02ba: PHI (r12v2 boolean) = (r12v1 boolean), (r12v9 boolean) binds: [B:154:0x02b6, B:104:0x01ae] A[DONT_GENERATE, DONT_INLINE]
      0x02ba: PHI (r14v3 boolean) = (r14v2 boolean), (r14v7 boolean) binds: [B:154:0x02b6, B:104:0x01ae] A[DONT_GENERATE, DONT_INLINE]
      0x02ba: PHI (r15v6 boolean) = (r15v5 boolean), (r15v10 boolean) binds: [B:154:0x02b6, B:104:0x01ae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02bf A[PHI: r9 r10 r12 r14 r15
      0x02bf: PHI (r9v8 java.lang.String) = (r9v7 java.lang.String), (r9v13 java.lang.String) binds: [B:157:0x02bb, B:107:0x01ba] A[DONT_GENERATE, DONT_INLINE]
      0x02bf: PHI (r10v5 java.lang.String) = (r10v4 java.lang.String), (r10v8 java.lang.String) binds: [B:157:0x02bb, B:107:0x01ba] A[DONT_GENERATE, DONT_INLINE]
      0x02bf: PHI (r12v3 boolean) = (r12v2 boolean), (r12v8 boolean) binds: [B:157:0x02bb, B:107:0x01ba] A[DONT_GENERATE, DONT_INLINE]
      0x02bf: PHI (r14v4 boolean) = (r14v3 boolean), (r14v6 boolean) binds: [B:157:0x02bb, B:107:0x01ba] A[DONT_GENERATE, DONT_INLINE]
      0x02bf: PHI (r15v7 boolean) = (r15v6 boolean), (r15v9 boolean) binds: [B:157:0x02bb, B:107:0x01ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02ee A[PHI: r9
      0x02ee: PHI (r9v16 java.util.Set) = (r9v15 java.util.Set), (r9v18 java.util.Set), (r9v18 java.util.Set) binds: [B:171:0x02ea, B:60:0x0112, B:62:0x0122] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0300 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0087 A[PHI: r10
      0x0087: PHI (r10v12 java.lang.String) = (r10v0 java.lang.String), (r10v13 java.lang.String) binds: [B:32:0x0085, B:30:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0095 A[PHI: r10
      0x0095: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v12 java.lang.String), (r10v12 java.lang.String) binds: [B:32:0x0085, B:34:0x008b, B:36:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0098 A[PHI: r0 r10
      0x0098: PHI (r0v75 java.lang.String) = (r0v9 java.lang.String), (r0v77 java.lang.String) binds: [B:38:0x0096, B:36:0x0093] A[DONT_GENERATE, DONT_INLINE]
      0x0098: PHI (r10v11 java.lang.String) = (r10v1 java.lang.String), (r10v12 java.lang.String) binds: [B:38:0x0096, B:36:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0198  */
    @Override // com.bytedance.router.interceptor.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptRoute(final android.content.Context r22, final com.bytedance.router.RouteIntent r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 960
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.qrcode.interceptor.ScanRouteInterceptor.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
    }
}
