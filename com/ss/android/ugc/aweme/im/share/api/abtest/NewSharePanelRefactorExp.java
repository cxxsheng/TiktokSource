package com.ss.android.ugc.aweme.im.share.api.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

@ABKey("im_share_panel_arrangement_strategy")
/* loaded from: classes18.dex */
public final class NewSharePanelRefactorExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(521));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static boolean LIZIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (LIZ() != 0) {
            ArrayList<String> arrayList = NewSharePanelV2EnableSceneSetting.LIZ;
            if (((List) NewSharePanelV2EnableSceneSetting.LIZIZ.getValue()).contains(scene)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
