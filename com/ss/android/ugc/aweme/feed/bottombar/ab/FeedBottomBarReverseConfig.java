package com.ss.android.ugc.aweme.feed.bottombar.ab;

import X.C0CX4;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;

@ABKey("feed_bottom_bar_reverse_config")
/* loaded from: classes53.dex */
public final class FeedBottomBarReverseConfig {

    @Group(isDefault = true, value = "线上，不反转")
    public static final C0CX4 LIZ = new C0CX4(null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(741));

    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.lang.String r6, java.lang.String r7, java.lang.String r8) {
        /*
            r5 = 0
            if (r6 != 0) goto L4
            return r5
        L4:
            if (r7 != 0) goto L7
            return r5
        L7:
            kotlin.Lazy r4 = com.ss.android.ugc.aweme.feed.bottombar.ab.FeedBottomBarReverseConfig.LIZIZ
            java.lang.Object r0 = r4.getValue()
            X.0CX4 r0 = (X.C0CX4) r0
            java.util.List r3 = r0.LIZIZ()
            r2 = 1
            if (r3 == 0) goto L53
            boolean r0 = r3.contains(r7)
            if (r0 != 0) goto L41
            java.lang.String r0 = "personal_homepage"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r0 == 0) goto L53
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r7)
            r0 = 46
            r1.append(r0)
            if (r8 != 0) goto L34
            java.lang.String r8 = ""
        L34:
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            boolean r0 = r3.contains(r0)
            if (r0 == 0) goto L53
        L41:
            java.lang.Object r0 = r4.getValue()
            X.0CX4 r0 = (X.C0CX4) r0
            java.util.List r0 = r0.LIZ()
            if (r0 == 0) goto L54
            boolean r0 = r0.contains(r6)
            if (r0 != r2) goto L54
        L53:
            return r5
        L54:
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.bottombar.ab.FeedBottomBarReverseConfig.LIZ(java.lang.String, java.lang.String, java.lang.String):boolean");
    }
}
