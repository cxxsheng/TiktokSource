package com.ss.android.ugc.aweme.exp;

import X.C775770UOm;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("c2_pre_create_when_idle")
/* loaded from: classes13.dex */
public final class C2PreCreateWhenIdleExp {

    @Group(isDefault = true, value = "小窗视图布局配置")
    public static final C775770UOm LIZ = new C775770UOm(0, -1, -1, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(471));

    public static boolean LIZ() {
        if (((C775770UOm) LIZIZ.getValue()).LIZLLL() > 0) {
            return true;
        }
        return false;
    }
}
