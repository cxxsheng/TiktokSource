package com.ss.android.ugc.aweme.player.sdk.util;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DataFilter<T> {
    public static final Function1<String, Integer> LIZJ = (DataFilter$Companion$IntTransform$1) new Function1<String, Integer>() { // from class: com.ss.android.ugc.aweme.player.sdk.util.DataFilter$Companion$IntTransform$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(String str) {
            String it = str;
            Intrinsics.checkNotNullParameter(it, "it");
            return Integer.valueOf(it);
        }
    };
    public static final Function1<String, String> LIZLLL = (DataFilter$Companion$StringTransform$1) new Function1<String, String>() { // from class: com.ss.android.ugc.aweme.player.sdk.util.DataFilter$Companion$StringTransform$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ String invoke(String str) {
            String it = str;
            Intrinsics.checkNotNullParameter(it, "it");
            return it;
        }
    };
    public final int LIZ;
    public final List<T> LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DataFilter(java.lang.String r6, kotlin.jvm.functions.Function1 r7) {
        /*
            r5 = this;
            java.lang.String r0 = "transform"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5.<init>()
            r4 = 0
            r3 = 2
            r2 = 1
            r1 = 0
            if (r6 == 0) goto L35
            java.lang.String r0 = "___all___"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r6, r0, r1, r3, r4)
            if (r0 != r2) goto L23
            r3 = 1
        L18:
            r5.LIZ = r3
            r0 = 44
            java.util.List r0 = X.C436301g6.LIZIZ(r6, r0, r7)
            r5.LIZIZ = r0
            return
        L23:
            java.lang.String r0 = "___enable___"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r6, r0, r1, r3, r4)
            if (r0 == r2) goto L18
            java.lang.String r0 = "___disable___"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r6, r0, r1, r3, r4)
            if (r0 != r2) goto L35
            r3 = 3
            goto L18
        L35:
            r3 = 0
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.player.sdk.util.DataFilter.<init>(java.lang.String, kotlin.jvm.functions.Function1):void");
    }
}
