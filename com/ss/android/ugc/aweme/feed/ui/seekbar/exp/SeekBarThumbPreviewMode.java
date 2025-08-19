package com.ss.android.ugc.aweme.feed.ui.seekbar.exp;

import X.C1681540tkb;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("progress_frame_selection_mode")
/* loaded from: classes28.dex */
public final class SeekBarThumbPreviewMode {

    @Group(isDefault = true, value = "线上对照")
    public static final C1681540tkb LIZ = new C1681540tkb();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(421));

    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r4) {
        /*
            kotlin.Lazy r3 = com.ss.android.ugc.aweme.feed.ui.seekbar.exp.SeekBarThumbPreviewMode.LIZIZ
            java.lang.Object r0 = r3.getValue()
            X.0tkb r0 = (X.C1681540tkb) r0
            boolean r0 = r0.LIZ()
            r2 = 0
            if (r0 == 0) goto L53
            r1 = 1
            if (r4 == 0) goto L64
            boolean r0 = r4.isAd()
            if (r0 == r1) goto L53
            java.lang.Integer r0 = r4.duration
            if (r0 == 0) goto L64
            int r0 = r0.intValue()
            int r0 = r0 / 1000
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L26:
            java.lang.Object r0 = r3.getValue()
            X.0tkb r0 = (X.C1681540tkb) r0
            int r0 = r0.LIZJ()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r1 == 0) goto L53
            int r0 = r1.compareTo(r0)
            if (r0 < 0) goto L53
            java.lang.Object r0 = r3.getValue()
            X.0tkb r0 = (X.C1681540tkb) r0
            int r0 = r0.LIZIZ()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r1 == 0) goto L54
            int r0 = r1.compareTo(r0)
            if (r0 > 0) goto L54
        L52:
            r2 = 1
        L53:
            return r2
        L54:
            java.lang.Object r0 = r3.getValue()
            X.0tkb r0 = (X.C1681540tkb) r0
            int r1 = r0.LIZIZ()
            r0 = 36000(0x8ca0, float:5.0447E-41)
            if (r1 < r0) goto L53
            goto L52
        L64:
            r1 = 0
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.seekbar.exp.SeekBarThumbPreviewMode.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }
}
