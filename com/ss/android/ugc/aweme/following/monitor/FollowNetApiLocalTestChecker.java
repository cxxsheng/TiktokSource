package com.ss.android.ugc.aweme.following.monitor;

import X.C01AG;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class FollowNetApiLocalTestChecker implements Interceptor {
    public static final FollowNetApiLocalTestChecker a = new FollowNetApiLocalTestChecker();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(910));
    public static WeakReference<DuxAlertDialog> c = new WeakReference<>(null);
    public static final String d;

    static {
        new AtomicBoolean(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C01AG.LIZ);
        sb.append("@bytedance.com");
        d = StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c6 A[PHI: r5
      0x00c6: PHI (r5v1 java.lang.Integer) = (r5v0 java.lang.Integer), (r5v6 java.lang.Integer) binds: [B:44:0x00c3, B:13:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ca A[PHI: r4 r5
      0x00ca: PHI (r4v1 java.lang.Integer) = (r4v0 java.lang.Integer), (r4v4 java.lang.Integer) binds: [B:47:0x00c7, B:16:0x005b] A[DONT_GENERATE, DONT_INLINE]
      0x00ca: PHI (r5v2 java.lang.Integer) = (r5v1 java.lang.Integer), (r5v5 java.lang.Integer) binds: [B:47:0x00c7, B:16:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.retrofit2.SsResponse<?> intercept(com.bytedance.retrofit2.intercept.Interceptor.Chain r9) {
        /*
            r8 = this;
            java.lang.String r0 = "chain"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.bytedance.retrofit2.client.Request r3 = r9.request()
            boolean r0 = X.C01EK.LIZ()
            if (r0 == 0) goto Lce
            com.bytedance.retrofit2.SsResponse r7 = r9.proceedWithoutHook(r3)
        L13:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.following.monitor.FollowNetApiLocalTestChecker.b
            java.lang.Object r2 = r0.getValue()
            kotlin.text.Regex r2 = (kotlin.text.Regex) r2
            java.lang.String r1 = r3.getPath()
            java.lang.String r0 = "getPath(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r2.matches(r1)
            if (r0 == 0) goto L99
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.String r0 = r3.getUrl()
            android.net.Uri r1 = X.C778990UaM.LIZ(r0)
            r6 = 0
            if (r1 == 0) goto Lc2
            java.lang.String r0 = "channel_id"
            java.lang.String r0 = r1.getQueryParameter(r0)
            if (r0 == 0) goto Lc2
            java.lang.Integer r5 = kotlin.text.StringsKt.toIntOrNull(r0)
        L49:
            java.lang.String r0 = "from_action"
            java.lang.String r0 = r1.getQueryParameter(r0)
            if (r0 == 0) goto Lc6
            java.lang.Integer r4 = kotlin.text.StringsKt.toIntOrNull(r0)
        L55:
            java.lang.String r0 = "from"
            java.lang.String r0 = r1.getQueryParameter(r0)
            if (r0 == 0) goto Lca
            java.lang.Integer r3 = kotlin.text.StringsKt.toIntOrNull(r0)
        L61:
            java.lang.String r0 = "from_pre"
            java.lang.String r0 = r1.getQueryParameter(r0)
            if (r0 == 0) goto L6d
            java.lang.Integer r6 = kotlin.text.StringsKt.toIntOrNull(r0)
        L6d:
            if (r5 != 0) goto Lb5
            java.lang.String r0 = "参数 channel_id 不能为空。"
            r2.add(r0)
        L74:
            if (r4 != 0) goto L7b
            java.lang.String r0 = "参数 from_action 不能为空。"
            r2.add(r0)
        L7b:
            if (r3 != 0) goto La9
            java.lang.String r0 = "参数 from 不能为空。"
            r2.add(r0)
        L82:
            if (r6 != 0) goto L9d
            java.lang.String r0 = "参数 from_pre 不能为空。"
            r2.add(r0)
        L89:
            boolean r0 = r2.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L99
            X.0kQ7 r0 = new X.0kQ7
            r0.<init>()
            com.ss.android.ugc.aweme.base.utils.ThreadUtils.LIZIZ(r0)
        L99:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            return r7
        L9d:
            int r0 = r6.intValue()
            if (r0 != 0) goto L89
            java.lang.String r0 = "参数 from_pre 不合法。"
            r2.add(r0)
            goto L89
        La9:
            int r0 = r3.intValue()
            if (r0 != 0) goto L82
            java.lang.String r0 = "参数 from 不合法。"
            r2.add(r0)
            goto L82
        Lb5:
            r1 = -1
            int r0 = r5.intValue()
            if (r0 != r1) goto L74
            java.lang.String r0 = "参数 channel_id 不合法。"
            r2.add(r0)
            goto L74
        Lc2:
            r5 = r6
            if (r1 == 0) goto Lc6
            goto L49
        Lc6:
            r4 = r6
            if (r1 == 0) goto Lca
            goto L55
        Lca:
            r3 = r6
            if (r1 == 0) goto L6d
            goto L61
        Lce:
            com.bytedance.retrofit2.SsResponse r7 = r9.proceed(r3)
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.monitor.FollowNetApiLocalTestChecker.intercept(com.bytedance.retrofit2.intercept.Interceptor$Chain):com.bytedance.retrofit2.SsResponse");
    }
}
