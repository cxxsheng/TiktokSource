package com.ss.android.ugc.aweme.homepage.experiment;

import X.C14HP;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@SettingsKey("tabbar_config")
/* loaded from: classes36.dex */
public final class HomepageTabBarConfigSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final C14HP LIZ = new C14HP(false, false, false, false, false, "", "", "", 0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(515));

    public static C14HP LIZIZ() {
        return (C14HP) LIZIZ.getValue();
    }

    @JvmStatic
    public static final String LIZ() {
        String strLIZ;
        if (!LIZIZ().LIZIZ() || (strLIZ = LIZIZ().LIZ()) == null) {
            return "";
        }
        return strLIZ;
    }

    public static boolean LJ() {
        if (!LIZIZ().LIZIZ()) {
            return false;
        }
        return LIZIZ().LJFF();
    }

    public static boolean LJFF() {
        if (!LIZIZ().LIZIZ()) {
            return false;
        }
        return LIZIZ().LJI();
    }

    @JvmStatic
    public static final boolean LIZJ() {
        String strLIZ;
        String strLIZLLL;
        String strLJ;
        if (!LIZIZ().LIZIZ() || (strLIZ = LIZIZ().LIZ()) == null || strLIZ.length() == 0 || (strLIZLLL = LIZIZ().LIZLLL()) == null || strLIZLLL.length() == 0 || (strLJ = LIZIZ().LJ()) == null || strLJ.length() == 0) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZLLL() {
        String strLIZ;
        String strLIZLLL;
        String strLJ;
        if (!LIZIZ().LIZIZ() || !LIZIZ().LIZJ() || (strLIZ = LIZIZ().LIZ()) == null || strLIZ.length() == 0 || (strLIZLLL = LIZIZ().LIZLLL()) == null || strLIZLLL.length() == 0 || (strLJ = LIZIZ().LJ()) == null || strLJ.length() == 0) {
            return false;
        }
        return true;
    }
}
