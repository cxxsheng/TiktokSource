package com.ss.android.ugc.aweme.c2page.common.c2_image.ab;

import X.C534810KrU;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

@ABKey("c2_image_disk_cache_opt")
/* loaded from: classes5.dex */
public final class C2ImageDiskCacheOpt {
    public static final C2ImageDiskCacheOpt LIZ = new C2ImageDiskCacheOpt();

    @Group(isDefault = true, value = "默认")
    public static final C534810KrU LIZIZ = new C534810KrU(0, 0, null, null);
    public static final Lazy LIZJ;
    public static final boolean LIZLLL;

    /* JADX WARN: Removed duplicated region for block: B:8:0x0039  */
    static {
        /*
            com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2ImageDiskCacheOpt r0 = new com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2ImageDiskCacheOpt
            r0.<init>()
            com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2ImageDiskCacheOpt.LIZ = r0
            X.0KrU r3 = new X.0KrU
            r2 = 0
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r0 = r1
            r3.<init>(r1, r0, r2, r2)
            com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2ImageDiskCacheOpt.LIZIZ = r3
            r0 = 71
            kotlin.jvm.internal.AFLambdaS309S0000000_12 r0 = kotlin.jvm.internal.AFLambdaS309S0000000_12.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS309S0000000_12 r0 = (kotlin.jvm.internal.AFLambdaS309S0000000_12) r0
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2ImageDiskCacheOpt.LIZJ = r0
            java.lang.Object r0 = r0.getValue()
            X.0KrU r0 = (X.C534810KrU) r0
            java.lang.Integer r0 = r0.LIZJ()
            if (r0 == 0) goto L39
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L39
        L36:
            com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2ImageDiskCacheOpt.LIZLLL = r1
            return
        L39:
            r1 = 0
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2ImageDiskCacheOpt.<clinit>():void");
    }

    public static boolean LIZ(String tag) {
        List<String> listLIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (LIZLLL && (listLIZ = ((C534810KrU) LIZJ.getValue()).LIZ()) != null && (!(listLIZ instanceof Collection) || !listLIZ.isEmpty())) {
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), tag)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean LIZIZ(String scene) {
        List<String> listLIZIZ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (LIZLLL && (listLIZIZ = ((C534810KrU) LIZJ.getValue()).LIZIZ()) != null && (!(listLIZIZ instanceof Collection) || !listLIZIZ.isEmpty())) {
            Iterator<T> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), scene)) {
                    return true;
                }
            }
        }
        return false;
    }
}
