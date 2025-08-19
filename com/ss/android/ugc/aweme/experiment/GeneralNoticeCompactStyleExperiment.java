package com.ss.android.ugc.aweme.experiment;

import X.C205155159i;
import X.C963000b3f;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("general_notice_compact_style_exp")
/* loaded from: classes17.dex */
public final class GeneralNoticeCompactStyleExperiment {

    @Group(isDefault = true, value = "默认配置")
    public static final C963000b3f LIZ = new C963000b3f(0, 5, 1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(459));

    @JvmStatic
    public static final boolean LIZ(String str) {
        Integer numLIZIZ = ((C963000b3f) LIZIZ.getValue()).LIZIZ();
        if (numLIZIZ != null && numLIZIZ.intValue() == 1 && C205155159i.LIZ(str)) {
            return true;
        }
        return false;
    }
}
