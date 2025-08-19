package com.ss.android.ugc.aweme.im.service.experiment;

import X.C0ISM;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("im_debug_share_guide_btn_setting")
/* loaded from: classes31.dex */
public final class ImDebugShareBtnSetting {

    @Group(isDefault = true)
    public static final C0ISM LIZ = new C0ISM(false, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{7, 8, 9, 12}), 0, false, true, -1, -1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(744));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(746));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(745));

    public static C0ISM LIZIZ() {
        return (C0ISM) LIZIZ.getValue();
    }

    public static final boolean LIZJ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    @JvmStatic
    public static final int LIZ() {
        if (!LIZJ()) {
            return 0;
        }
        return LIZIZ().LJ();
    }

    @JvmStatic
    public static final boolean LJ(Integer num) {
        int iIntValue = ((Number) LIZLLL.getValue()).intValue();
        if (num != null && iIntValue == num.intValue() && LIZJ()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZLLL(Integer num) {
        Lazy lazy = LIZLLL;
        int iIntValue = ((Number) lazy.getValue()).intValue();
        if (num == null || num.intValue() != iIntValue) {
            List<Integer> listLIZIZ = LIZIZ().LIZIZ();
            if (listLIZIZ == null) {
                listLIZIZ = CollectionsKt__CollectionsKt.emptyList();
            }
            if (listLIZIZ.contains(Integer.valueOf(((Number) lazy.getValue()).intValue())) && LIZJ()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
