package com.ss.android.ugc.aweme.im.sdk.relations.core.active;

import X.C1849320y7D;
import X.C1853280yDb;
import X.C1866710yZG;
import X.C568800MCl;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.abtest.IMActiveStatusAccurateSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.UserActiveStatusConfigSettings;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes31.dex */
public final class ActiveStatusAccurateHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(643));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS334S0000000_36.get$arr$(642));

    public static boolean LIZ(IMUser iMUser) {
        if (iMUser == null || iMUser.getFollowStatus() != 2 || iMUser.isBlocked() || iMUser.isEnterprise() || C568800MCl.LJI(iMUser)) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(String scene) {
        Map<String, Float> mapLIZLLL;
        Float f;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!((Boolean) LIZ.getValue()).booleanValue() || (mapLIZLLL = ((C1853280yDb) IMActiveStatusAccurateSetting.LIZIZ.getValue()).LIZLLL()) == null || (f = mapLIZLLL.get(scene)) == null || f.floatValue() <= 0.0f) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(String scene) {
        Map<String, Float> mapLIZLLL;
        Float f;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!((Boolean) LIZ.getValue()).booleanValue() || !UserActiveStatusManager.LJIJJ() || (mapLIZLLL = ((C1853280yDb) IMActiveStatusAccurateSetting.LIZIZ.getValue()).LIZLLL()) == null || (f = mapLIZLLL.get(scene)) == null || f.floatValue() <= Random.Default.nextFloat()) {
            return false;
        }
        return true;
    }

    public static void LIZJ(int i, Long l, String scene, String str, boolean z) {
        long jLongValue;
        int i2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (l != null) {
            l.longValue();
            jLongValue = l.longValue() / 1000;
        } else {
            jLongValue = 0;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("show_uid", str);
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        c1849320y7D.LJIL(i2, "show_active");
        c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, scene);
        c1849320y7D.LJIL(i, "report_index");
        c1849320y7D.LJIJJLI(jLongValue, "last_active_time");
        c1849320y7D.LJIL(UserActiveStatusConfigSettings.LIZ().LIZIZ(), "threshold");
        C1866710yZG.LJFF("activity_status_accuracy", c1849320y7D.builder());
    }
}
