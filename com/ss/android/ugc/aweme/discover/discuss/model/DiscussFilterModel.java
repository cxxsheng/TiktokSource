package com.ss.android.ugc.aweme.discover.discuss.model;

import X.C0Z4G;
import X.C0Z4M;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class DiscussFilterModel extends SearchMixFeed {

    @SerializedName("discuss_tab_data")
    public final C0Z4M a;

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DiscussFilterModel) && Intrinsics.areEqual(this.a, ((DiscussFilterModel) obj).a);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed
    public final int hashCode() {
        C0Z4M c0z4m = this.a;
        if (c0z4m == null) {
            return 0;
        }
        return c0z4m.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiscussFilterModel(data=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public DiscussFilterModel() {
        this(null);
    }

    public final List<C0Z4G> LJJLIIIJLLLLLLLZ() {
        C0Z4M c0z4m = this.a;
        if (c0z4m != null) {
            return c0z4m.LIZIZ();
        }
        return null;
    }

    public DiscussFilterModel(C0Z4M c0z4m) {
        this.a = c0z4m;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJJLIIIJLJLI(android.content.Context r8, kotlin.jvm.functions.Function1<? super X.C0Z4O, java.lang.String> r9) {
        /*
            r7 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "getter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            boolean r0 = X.C0Z8X.LIZ(r8)
            r6 = 0
            if (r0 == 0) goto L2f
            X.0Z4M r0 = r7.a
            if (r0 == 0) goto L3e
            X.0Z4N r0 = r0.LIZ()
            if (r0 == 0) goto L3e
            X.0Z4O r0 = r0.LIZ()
        L1f:
            java.lang.Object r1 = r9.invoke(r0)
            java.lang.String r1 = (java.lang.String) r1
            r5 = 0
            if (r1 == 0) goto L6f
            int r0 = r1.length()
            if (r0 == 0) goto L6f
            goto L40
        L2f:
            X.0Z4M r0 = r7.a
            if (r0 == 0) goto L3e
            X.0Z4N r0 = r0.LIZ()
            if (r0 == 0) goto L3e
            X.0Z4O r0 = r0.LIZIZ()
            goto L1f
        L3e:
            r0 = r6
            goto L1f
        L40:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r1)     // Catch: java.lang.Throwable -> L4c
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L4c
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L4c
            goto L5f
        L4c:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.d.dis5.mo.DiscussFilterModel"
            java.lang.String r2 = "gcol"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L5f:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L66
            r6 = r1
        L66:
            java.lang.Integer r6 = (java.lang.Integer) r6
            if (r6 == 0) goto L6e
            int r5 = r6.intValue()
        L6e:
            return r5
        L6f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.discuss.model.DiscussFilterModel.LJJLIIIJLJLI(android.content.Context, kotlin.jvm.functions.Function1):int");
    }
}
