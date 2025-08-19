package com.ss.android.ugc.aweme.experiment;

import X.C0U97;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("enable_multi_effect_follow_shoot_insert")
/* loaded from: classes11.dex */
public final class EnableMultiEffectFollowShootConfig {

    @Group(isDefault = true, value = "default")
    public static final C0U97 LIZ = new C0U97(false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(94));

    @JvmStatic
    public static final boolean LIZIZ() {
        return ((C0U97) LIZIZ.getValue()).LIZIZ();
    }

    @JvmStatic
    public static final boolean LIZ() {
        if (((C0U97) LIZIZ.getValue()).LIZ() && LIZIZ()) {
            return true;
        }
        return false;
    }
}
