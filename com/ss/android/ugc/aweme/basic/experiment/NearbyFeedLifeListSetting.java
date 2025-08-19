package com.ss.android.ugc.aweme.basic.experiment;

import X.C1003950c7i;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("nearby_life_list_settings")
/* loaded from: classes17.dex */
public final class NearbyFeedLifeListSetting {

    @Group(isDefault = true)
    public static final C1003950c7i LIZ = new C1003950c7i(80, 2, 1, 3, 3, 99, 99, 3);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(163));

    public static C1003950c7i LIZ() {
        return (C1003950c7i) LIZIZ.getValue();
    }
}
