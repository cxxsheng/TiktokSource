package com.ss.android.ugc.aweme.experiment;

import X.C1048270dHC;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("comment_opt_settings_for_title_height")
/* loaded from: classes18.dex */
public final class CommentOptSettingsForTitleHeight {

    @Group(isDefault = true, value = "默认优化")
    public static final C1048270dHC LIZ = new C1048270dHC();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(339));

    public static C1048270dHC LIZ() {
        return (C1048270dHC) LIZIZ.getValue();
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (LIZ().LIZIZ() != 0 && LIZ().LIZ() != 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZJ() {
        if (LIZ().LIZLLL() != 0 && LIZ().LIZJ() != 0 && LIZ().LJ() != 0) {
            return true;
        }
        return false;
    }
}
