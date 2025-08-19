package com.ss.android.ugc.aweme.experiment;

import X.C1BUC;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("hp_tab_refresh_style_config")
/* loaded from: classes42.dex */
public final class HpTabLoadingRefreshStyleExperiment {

    @Group(isDefault = true, value = "刷新样式配置")
    public static final C1BUC LIZ = new C1BUC(false, 0, "下拉刷新{tab_name}频道", 30000, 500, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hangout", "homepage_square"}));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(260));

    public static C1BUC LIZIZ() {
        return (C1BUC) LIZIZ.getValue();
    }

    @JvmStatic
    public static final List<String> LIZ() {
        if (LIZIZ().LIZIZ()) {
            List<String> listLIZ = LIZIZ().LIZ();
            if (listLIZ == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return listLIZ;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @JvmStatic
    public static final int LIZJ() {
        if (LIZIZ().LIZIZ()) {
            return LIZIZ().LJ();
        }
        return 0;
    }

    @JvmStatic
    public static final boolean LIZLLL() {
        if (LIZIZ().LIZIZ() && LIZIZ().LJ() != 0) {
            return true;
        }
        return false;
    }
}
