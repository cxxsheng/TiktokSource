package com.ss.android.ugc.aweme.ab;

import X.C2287141EXl;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;

@ABKey("slide_experience_opt")
/* loaded from: classes46.dex */
public final class SlideExpOpt {

    @Group(english = "open", isDefault = true, value = "默认截断距离")
    public static final C2287141EXl LIZ = new C2287141EXl();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(71));

    public static C2287141EXl LIZ() {
        return (C2287141EXl) LIZIZ.getValue();
    }
}
