package com.ss.android.ugc.aweme.profile.experiment;

import X.C961190b0k;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("profile_background_mask_color_exp")
/* loaded from: classes17.dex */
public final class BackgroundMaskOpt {

    @Group(isDefault = true, value = "线上")
    public static final C961190b0k LIZ = new C961190b0k(0, 0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(802));

    @JvmStatic
    public static final boolean LIZIZ() {
        if (((C961190b0k) LIZIZ.getValue()).LIZIZ() > 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZ(String str) {
        if (((C961190b0k) LIZIZ.getValue()).LIZ() <= 0) {
            return false;
        }
        if (str == null) {
            ArrayList<String> arrayList = ProfileBackgroundMaskColorWhiteList.LIZ;
        } else if (((List) ProfileBackgroundMaskColorWhiteList.LIZIZ.getValue()).contains(str)) {
            return false;
        }
        return true;
    }
}
