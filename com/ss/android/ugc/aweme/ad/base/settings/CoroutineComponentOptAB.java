package com.ss.android.ugc.aweme.ad.base.settings;

import X.AnonymousClass1925;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("coroutine_component_opt")
/* loaded from: classes40.dex */
public final class CoroutineComponentOptAB {

    @Group(isDefault = true, value = "线上逻辑")
    public static final AnonymousClass1925 LIZ = new AnonymousClass1925(false, 0, false, false, false, false, false, 2);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(143));

    @JvmStatic
    public static final boolean LIZIZ() {
        return LIZJ().LIZLLL();
    }

    public static AnonymousClass1925 LIZJ() {
        return (AnonymousClass1925) LIZIZ.getValue();
    }

    @JvmStatic
    public static final boolean LIZ() {
        if (LIZIZ() && LIZJ().LIZ()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZLLL() {
        if (LIZIZ() && LIZJ().LJI()) {
            return true;
        }
        return false;
    }
}
