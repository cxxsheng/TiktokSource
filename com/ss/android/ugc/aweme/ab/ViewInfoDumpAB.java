package com.ss.android.ugc.aweme.ab;

import X.C963140b3t;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("view_info_dump")
/* loaded from: classes17.dex */
public final class ViewInfoDumpAB {

    @Group(isDefault = true, value = "disable")
    public static final C963140b3t LIZ = new C963140b3t();
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;

    @JvmStatic
    public static final boolean LIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    public static C963140b3t LIZIZ() {
        return (C963140b3t) LIZIZ.getValue();
    }

    static {
        C963140b3t c963140b3t = new C963140b3t();
        c963140b3t.LJII();
        c963140b3t.LJIIIIZZ();
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(135));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(134));
    }
}
