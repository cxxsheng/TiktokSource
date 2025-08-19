package com.ss.ugc.android.cachalot.common.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

@ABKey("cachalot_replace_refresh_experiment")
/* loaded from: classes15.dex */
public final class CachalotReplaceRefreshExperiment {

    @Group(isDefault = true, value = "关闭")
    public static final ArrayList<String> LIZ = new ArrayList<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(632));

    public static boolean LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        List list = (List) LIZIZ.getValue();
        if (list != null) {
            return list.contains(scene);
        }
        return false;
    }
}
