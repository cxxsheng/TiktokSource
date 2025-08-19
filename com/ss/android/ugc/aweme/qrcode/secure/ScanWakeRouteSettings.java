package com.ss.android.ugc.aweme.qrcode.secure;

import X.C01O2;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("scan_route_guard_config")
/* loaded from: classes.dex */
public final class ScanWakeRouteSettings {

    @Group
    public static final C01O2 LIZ = new C01O2(true, CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ScanWakeRouteSettings$value$2) new Function0<C01O2>() { // from class: com.ss.android.ugc.aweme.qrcode.secure.ScanWakeRouteSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C01O2 invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C01O2 c01o2 = ScanWakeRouteSettings.LIZ;
            C01O2 c01o22 = (C01O2) settingsManager.getValueSafely("scan_route_guard_config", C01O2.class, c01o2);
            if (c01o22 != null) {
                return c01o22;
            }
            return c01o2;
        }
    });
}
