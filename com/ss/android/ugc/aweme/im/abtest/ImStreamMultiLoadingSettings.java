package com.ss.android.ugc.aweme.im.abtest;

import X.C418001d9;
import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_stream_multi_loading_setting")
/* loaded from: classes.dex */
public final class ImStreamMultiLoadingSettings {

    @Group(isDefault = true, value = "默认")
    public static final C418001d9 LIZ = new C418001d9(Boolean.TRUE, 5000L);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ImStreamMultiLoadingSettings$value$2) new Function0<C418001d9>() { // from class: com.ss.android.ugc.aweme.im.abtest.ImStreamMultiLoadingSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C418001d9 invoke() {
            C418001d9 c418001d9;
            C418001d9 c418001d92;
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                c418001d9 = ImStreamMultiLoadingSettings.LIZ;
                c418001d92 = (C418001d9) settingsManager.getValueSafely("im_stream_multi_loading_setting", C418001d9.class, c418001d9);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.ImStreamMultiLoadingSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                C559630LqQ.LJI(th, false, false, 14);
            }
            if (c418001d92 != null) {
                return c418001d92;
            }
            if (c418001d9 != null) {
                return c418001d9;
            }
            return ImStreamMultiLoadingSettings.LIZ;
        }
    });

    public static boolean LIZ() {
        Boolean boolLIZ = ((C418001d9) LIZIZ.getValue()).LIZ();
        if (boolLIZ != null) {
            return boolLIZ.booleanValue();
        }
        return false;
    }
}
