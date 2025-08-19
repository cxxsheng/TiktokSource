package com.ss.android.ugc.aweme.experiment;

import X.C963860b53;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

@ABKey("jx_content_manager_opt")
/* loaded from: classes17.dex */
public final class JxContentManagerOpt {

    @Group(isDefault = true, value = "旧样式")
    public static final C963860b53 LIZ = new C963860b53(Boolean.TRUE, Boolean.TRUE, Boolean.TRUE);
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;

    static {
        boolean zAreEqual;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(461));
        LIZIZ = lazy;
        C963860b53 c963860b53 = (C963860b53) lazy.getValue();
        boolean zAreEqual2 = false;
        if (c963860b53 != null) {
            zAreEqual = Intrinsics.areEqual(c963860b53.LIZJ(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        LIZJ = zAreEqual;
        C963860b53 c963860b532 = (C963860b53) lazy.getValue();
        if (c963860b532 != null) {
            Intrinsics.areEqual(c963860b532.LIZIZ(), Boolean.TRUE);
        }
        C963860b53 c963860b533 = (C963860b53) lazy.getValue();
        if (c963860b533 != null) {
            zAreEqual2 = Intrinsics.areEqual(c963860b533.LIZ(), Boolean.TRUE);
        }
        LIZLLL = zAreEqual2;
    }
}
