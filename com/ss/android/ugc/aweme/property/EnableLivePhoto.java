package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("enable_record_live_photo")
/* loaded from: classes2.dex */
public final class EnableLivePhoto {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(437));

    public static boolean LIZIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZ(int r4, java.lang.String r5) {
        /*
            boolean r0 = LIZIZ()
            r3 = 0
            if (r0 == 0) goto L2d
            r2 = 1
            if (r5 == 0) goto L2e
            X.0FuO r0 = com.ss.android.ugc.aweme.property.LivePhotoBlockList.LIZ
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)
            if (r0 != 0) goto L2e
            r1 = 0
        L13:
            X.0FuO r0 = com.ss.android.ugc.aweme.property.LivePhotoBlockList.LIZ
            if (r1 != 0) goto L30
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.property.LivePhotoBlockList.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0FuO r0 = (X.C409210FuO) r0
            if (r0 == 0) goto L30
            java.lang.String[] r0 = r0.LIZIZ()
            if (r0 == 0) goto L30
            boolean r0 = kotlin.collections.ArraysKt.contains(r0, r5)
            if (r0 != r2) goto L30
        L2d:
            return r3
        L2e:
            r1 = 1
            goto L13
        L30:
            if (r4 <= 0) goto L4d
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.property.LivePhotoBlockList.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0FuO r0 = (X.C409210FuO) r0
            if (r0 == 0) goto L4d
            java.lang.Integer[] r1 = r0.LIZ()
            if (r1 == 0) goto L4d
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            boolean r0 = kotlin.collections.ArraysKt.contains(r1, r0)
            if (r0 != r2) goto L4d
            return r3
        L4d:
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.property.EnableLivePhoto.LIZ(int, java.lang.String):boolean");
    }
}
