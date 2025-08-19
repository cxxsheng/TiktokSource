package com.ss.android.ugc.aweme.im.service.security;

import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IMSecurityUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(758));

    public static IIMSecurityService LIZIZ() {
        return (IIMSecurityService) LIZ.getValue();
    }

    public static String LIZ(IMContact iMContact) {
        Intrinsics.checkNotNullParameter(iMContact, "<this>");
        return LIZIZ().LJ(iMContact, null);
    }

    public static String LIZJ(IMContact iMContact) {
        Intrinsics.checkNotNullParameter(iMContact, "<this>");
        return LIZ(iMContact);
    }
}
