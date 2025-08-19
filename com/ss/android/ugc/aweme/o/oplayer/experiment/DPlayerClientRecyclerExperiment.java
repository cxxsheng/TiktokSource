package com.ss.android.ugc.aweme.o.oplayer.experiment;

import X.C969860bEj;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

@ABKey("dplayer_client_recycler")
/* loaded from: classes17.dex */
public final class DPlayerClientRecyclerExperiment {

    @Group(isDefault = true, value = "默认")
    public static final C969860bEj LIZ = new C969860bEj(false, null, 6, 3, 10);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(769));

    public static C969860bEj LIZ() {
        return (C969860bEj) LIZIZ.getValue();
    }

    public static boolean LIZIZ(DPlayerScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!LIZ().LIZ()) {
            return false;
        }
        List<String> listLJ = LIZ().LJ();
        if (listLJ == null || listLJ.isEmpty()) {
            return true;
        }
        List<String> listLJ2 = LIZ().LJ();
        if (listLJ2 == null || !listLJ2.contains(scene.getValue())) {
            return false;
        }
        return true;
    }
}
