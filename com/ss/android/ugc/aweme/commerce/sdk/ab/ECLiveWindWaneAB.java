package com.ss.android.ugc.aweme.commerce.sdk.ab;

import X.C08EO;
import X.C0NG9;
import com.bytedance.android.ec.host.api.search.MALLSCENE;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

@ABKey("show_live_windwane_expteriment")
/* loaded from: classes7.dex */
public final class ECLiveWindWaneAB {

    @Group(isDefault = true, value = "对照组：不展示风向标")
    public static final C08EO LIZ = new C08EO(false, CollectionsKt__CollectionsJVMKt.listOf(""));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(507));

    @JvmStatic
    public static final boolean LIZ(MALLSCENE scene) {
        String str;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Lazy lazy = LIZIZ;
        if (!((C08EO) lazy.getValue()).LIZ()) {
            return false;
        }
        List<String> listLIZIZ = ((C08EO) lazy.getValue()).LIZIZ();
        if (listLIZIZ != null && listLIZIZ.isEmpty()) {
            return false;
        }
        int i = C0NG9.LIZ[scene.ordinal()];
        if (i != 1) {
            if (i != 2) {
                str = "";
            } else {
                str = "profile";
            }
        } else {
            str = "order_list";
        }
        List<String> listLIZIZ2 = ((C08EO) lazy.getValue()).LIZIZ();
        if (listLIZIZ2 == null) {
            return false;
        }
        return listLIZIZ2.contains(str);
    }
}
