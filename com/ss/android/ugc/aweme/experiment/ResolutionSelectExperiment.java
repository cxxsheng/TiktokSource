package com.ss.android.ugc.aweme.experiment;

import X.C20123013hh;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("manual_select_resolution_experiment")
/* loaded from: classes36.dex */
public final class ResolutionSelectExperiment {

    @Group(isDefault = true, value = "默认")
    public static final C20123013hh LIZ = new C20123013hh(false, true, 5000, 3, 14, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(323));

    public static C20123013hh LIZ() {
        return (C20123013hh) LIZIZ.getValue();
    }

    public static boolean LIZJ() {
        return LIZ().LIZJ();
    }

    public static boolean LIZIZ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        return ArraysKt___ArraysKt.contains((int[]) ManualSelectedResolutionAwemeWhiteListSettings.LIZIZ.getValue(), aweme.getAwemeType());
    }

    public static boolean LIZLLL(String str) {
        if (!LIZJ() || str == null || str.length() == 0) {
            return false;
        }
        return ArraysKt___ArraysKt.contains((String[]) ManualSelectedResolutionLandscapePageSettings.LIZIZ.getValue(), str);
    }

    public static boolean LJ(String str) {
        if (!LIZJ() || str == null || str.length() == 0) {
            return false;
        }
        return ArraysKt___ArraysKt.contains((String[]) ManualSelectedResolutionVerticalPageSettings.LIZIZ.getValue(), str);
    }
}
