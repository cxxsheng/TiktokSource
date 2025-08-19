package com.ss.android.ugc.aweme.pad_impl.icon_modify;

import X.C1DEG;
import X.C1DEH;
import X.C2256581DDx;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@ABKey("pad_icon_modify_experiment")
/* loaded from: classes44.dex */
public final class PadIconModifyExperiment {

    @Group(isDefault = true, value = "线上对照")
    public static final C1DEG LIZ = new C1DEG(0, CollectionsKt__CollectionsKt.arrayListOf("huawei", "himatepad", "honor", "oppo", "xiaomi", "redmi"), new ArrayList(), new ArrayList(), 5, 86400, CollectionsKt__CollectionsKt.arrayListOf(new C2256581DDx("android.intent.action.VIEW", null, null, null, null), new C2256581DDx("android.intent.action.MAIN", null, null, null, null), new C2256581DDx(null, null, "com.minigame.merge.miniapphost.placeholder.MiniGameActivity", null, null)), ImSdkSlowDbOpCostLimitSettings.DEFAULT, 30, new ArrayList(), CollectionsKt__CollectionsKt.arrayListOf("homepage_home", "homepage_profile", "search_result"), new ArrayList(), 1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(446));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(447));

    public static C1DEG LIZLLL() {
        return (C1DEG) LIZIZ.getValue();
    }

    public static boolean LJ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (LJ() && LIZLLL().LJIILIIL() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        if (LJ() && LIZLLL().LJIILIIL() == 2) {
            return true;
        }
        return false;
    }

    public static boolean LIZ() {
        if (!LJ()) {
            return false;
        }
        C1DEH.a.getClass();
        boolean zLIZLLL = C1DEH.LIZLLL();
        if (!LIZIZ() && !LIZJ()) {
            return zLIZLLL;
        }
        if (zLIZLLL) {
            return false;
        }
        return true;
    }
}
