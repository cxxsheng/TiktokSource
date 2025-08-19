package com.ss.android.ugc.aweme.lvideo.theater.dynamic.exp;

import X.C2395609Kd;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.idl.ListDecoration;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.idl.LvTheaterSettingData;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("lv_theater_dynamic_setting")
/* loaded from: classes45.dex */
public final class LvTheaterSettingExp {

    @Group(isDefault = true)
    public static final LvTheaterSettingData LIZ = new LvTheaterSettingData(new ListDecoration(), new ArrayList(), new ArrayList());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(727));

    public static LvTheaterSettingData LIZ() {
        return (LvTheaterSettingData) LIZIZ.getValue();
    }

    public static int LIZJ() {
        ListDecoration listDecoration = LIZ().getListDecoration();
        if (listDecoration != null) {
            return listDecoration.getSpanSize();
        }
        return 1;
    }

    public static int LIZIZ(Direction direction) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        int i = C2395609Kd.LIZ[direction.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        ListDecoration listDecoration = LIZ().getListDecoration();
                        if (listDecoration != null) {
                            return UtilityKotlinExtentionsKt.getDpInt(listDecoration.getRightGap());
                        }
                        return 0;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                ListDecoration listDecoration2 = LIZ().getListDecoration();
                if (listDecoration2 != null) {
                    return UtilityKotlinExtentionsKt.getDpInt(listDecoration2.getBottomGap());
                }
                return 0;
            }
            ListDecoration listDecoration3 = LIZ().getListDecoration();
            if (listDecoration3 != null) {
                return UtilityKotlinExtentionsKt.getDpInt(listDecoration3.getLeftGap());
            }
            return 0;
        }
        ListDecoration listDecoration4 = LIZ().getListDecoration();
        if (listDecoration4 != null) {
            return UtilityKotlinExtentionsKt.getDpInt(listDecoration4.getTopGap());
        }
        return 0;
    }
}
