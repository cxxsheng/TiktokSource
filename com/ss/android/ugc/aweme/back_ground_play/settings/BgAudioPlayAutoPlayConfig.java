package com.ss.android.ugc.aweme.back_ground_play.settings;

import X.C2062207vl;
import android.text.TextUtils;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

@ABKey("bg_play_auto_play_config")
/* loaded from: classes45.dex */
public final class BgAudioPlayAutoPlayConfig {

    @Group(isDefault = true, value = "线上对照")
    public static final C2062207vl LIZ = new C2062207vl(false, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(182));

    public static C2062207vl LIZ() {
        return (C2062207vl) LIZIZ.getValue();
    }

    public static boolean LIZIZ() {
        return LIZ().LIZ();
    }

    public static boolean LIZJ(String str) {
        List<String> listLIZIZ;
        if (!LIZ().LIZ() || TextUtils.isEmpty(str) || (listLIZIZ = LIZ().LIZIZ()) == null || !listLIZIZ.contains(str)) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(String str) {
        List<String> listLIZJ;
        if (str == null || !LIZ().LIZ() || TextUtils.isEmpty(str) || (listLIZJ = LIZ().LIZJ()) == null || !listLIZJ.contains(str)) {
            return false;
        }
        return true;
    }

    public static boolean LJ(String str, String str2) {
        List<String> listLIZLLL;
        if (!Intrinsics.areEqual(str, "personal_homepage") && !Intrinsics.areEqual(str, "others_homepage")) {
            return LIZJ(str);
        }
        if (LIZJ(str) && LIZ().LIZ() && !TextUtils.isEmpty(str2) && (listLIZLLL = LIZ().LIZLLL()) != null && listLIZLLL.contains(str2)) {
            return true;
        }
        return false;
    }
}
