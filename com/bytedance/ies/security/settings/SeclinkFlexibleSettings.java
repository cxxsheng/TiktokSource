package com.bytedance.ies.security.settings;

import X.C783880UiF;
import X.C783890UiG;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.seclink.Mode;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("seclink_flexible_options")
/* loaded from: classes13.dex */
public final class SeclinkFlexibleSettings {
    public static final C783890UiG LIZ = new C783890UiG(Mode.TYPE_FULLY_ASYNC.getValue(), false, 9);

    @Group
    public static final C783880UiF LIZIZ = new C783880UiF(null, 1, null);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(129));
}
