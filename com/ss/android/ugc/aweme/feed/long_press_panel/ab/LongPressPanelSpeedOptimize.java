package com.ss.android.ugc.aweme.feed.long_press_panel.ab;

import X.C1674780tZh;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("long_press_panel_speed_optimize")
/* loaded from: classes28.dex */
public final class LongPressPanelSpeedOptimize {
    public static final Float[] LIZ;

    @Group(isDefault = true, value = "默认配置")
    public static final C1674780tZh LIZIZ;
    public static final Lazy LIZJ;

    public static List LIZ() {
        Float[] fArrLIZ = ((C1674780tZh) LIZJ.getValue()).LIZ();
        if (fArrLIZ.length == 0) {
            fArrLIZ = LIZ;
        }
        return ArraysKt___ArraysKt.toList(fArrLIZ);
    }

    static {
        Float[] fArr = {Float.valueOf(0.75f), Float.valueOf(1.0f), Float.valueOf(1.25f), Float.valueOf(1.5f), Float.valueOf(2.0f), Float.valueOf(3.0f)};
        LIZ = fArr;
        LIZIZ = new C1674780tZh(fArr);
        LIZJ = FeedDescExternalKt.LIZLLL(AFLambdaS331S0000000_33.get$arr$(293));
    }
}
