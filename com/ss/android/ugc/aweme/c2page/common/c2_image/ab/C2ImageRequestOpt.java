package com.ss.android.ugc.aweme.c2page.common.c2_image.ab;

import X.C101C;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

@ABKey("c2_image_request_opt")
/* loaded from: classes33.dex */
public final class C2ImageRequestOpt {
    public static final C2ImageRequestOpt LIZ = new C2ImageRequestOpt();

    @Group(isDefault = true, value = "默认")
    public static final C101C LIZIZ = new C101C(0, 0, 15, 1, -1, null);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(111));
    public static final boolean LIZLLL;

    public static C101C LIZIZ() {
        return (C101C) LIZJ.getValue();
    }

    public static boolean LIZ() {
        Integer numLIZLLL;
        if (LIZLLL && (numLIZLLL = LIZIZ().LIZLLL()) != null && numLIZLLL.intValue() == 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0044  */
    static {
        /*
            com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2ImageRequestOpt r0 = new com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2ImageRequestOpt
            r0.<init>()
            com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2ImageRequestOpt.LIZ = r0
            X.101C r1 = new X.101C
            r8 = 0
            r0 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            r0 = 15
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            r0 = 1
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            r6 = -1
            r3 = r2
            r1.<init>(r2, r3, r4, r5, r6, r8)
            com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2ImageRequestOpt.LIZIZ = r1
            r0 = 111(0x6f, float:1.56E-43)
            kotlin.jvm.internal.AFLambdaS336S0000000_38 r0 = kotlin.jvm.internal.AFLambdaS336S0000000_38.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS336S0000000_38 r0 = (kotlin.jvm.internal.AFLambdaS336S0000000_38) r0
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2ImageRequestOpt.LIZJ = r0
            X.101C r0 = LIZIZ()
            java.lang.Integer r0 = r0.LIZIZ()
            if (r0 == 0) goto L44
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L44
        L41:
            com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2ImageRequestOpt.LIZLLL = r1
            return
        L44:
            r1 = 0
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2ImageRequestOpt.<clinit>():void");
    }

    public static boolean LIZJ(String scene) {
        List<String> listLIZ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (LIZLLL && (listLIZ = LIZIZ().LIZ()) != null && (!(listLIZ instanceof Collection) || !listLIZ.isEmpty())) {
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), scene)) {
                    return true;
                }
            }
        }
        return false;
    }
}
