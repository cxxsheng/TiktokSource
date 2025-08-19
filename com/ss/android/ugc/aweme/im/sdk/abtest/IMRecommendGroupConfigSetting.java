package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C0K4F;
import X.C1754050vdY;
import X.C1856880yJP;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_recommend_group_configuration")
/* loaded from: classes31.dex */
public final class IMRecommendGroupConfigSetting {

    @Group(isDefault = true)
    public static final C1856880yJP LIZ = new C1856880yJP();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(463));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(462));

    public static boolean LIZ() {
        int iLIZLLL;
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        Intrinsics.checkNotNullExpressionValue(c1754050vdYLJ, "get(...)");
        C1856880yJP c1856880yJP = (C1856880yJP) C0K4F.LIZIZ(C1856880yJP.class, c1754050vdYLJ.LIZ.getString("IM_LAST_RECOMMEND_GROUP_CONFIG", ""));
        Lazy lazy = LIZIZ;
        int iLIZLLL2 = ((C1856880yJP) lazy.getValue()).LIZLLL();
        if (c1856880yJP != null) {
            iLIZLLL = c1856880yJP.LIZLLL();
        } else {
            iLIZLLL = -1;
        }
        if (iLIZLLL2 > iLIZLLL) {
            C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
            Intrinsics.checkNotNullExpressionValue(c1754050vdYLJ2, "get(...)");
            Object config = lazy.getValue();
            Intrinsics.checkNotNullParameter(config, "config");
            String strLIZJ = C0K4F.LIZJ(config);
            if (strLIZJ != null) {
                c1754050vdYLJ2.LIZ.storeString("IM_LAST_RECOMMEND_GROUP_CONFIG", strLIZJ);
            }
            return true;
        }
        C1754050vdY c1754050vdYLJ3 = C1754050vdY.LJ();
        Intrinsics.checkNotNullExpressionValue(c1754050vdYLJ3, "get(...)");
        if (System.currentTimeMillis() - c1754050vdYLJ3.LIZ.getLong("IM_RECOMMEND_GROUP_API_LAST_FETCH_TIME", 0L) > ((C1856880yJP) lazy.getValue()).LIZJ() * 1000) {
            return true;
        }
        return ((C1856880yJP) lazy.getValue()).LIZIZ();
    }
}
