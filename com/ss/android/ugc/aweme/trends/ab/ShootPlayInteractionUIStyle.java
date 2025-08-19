package com.ss.android.ugc.aweme.trends.ab;

import X.C1335070kjm;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@ABKey("shoot_play_interaction_ui_style")
/* loaded from: classes22.dex */
public final class ShootPlayInteractionUIStyle {

    @Group(isDefault = true, value = "默认")
    public static final C1335070kjm LIZ = new C1335070kjm(false, 0, false, false, "热门玩法", "拍同款");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(677));

    public static C1335070kjm LIZ() {
        return (C1335070kjm) LIZIZ.getValue();
    }
}
