package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("hp_land_tab_url_white_list")
/* loaded from: classes.dex */
public final class HpLandTabUrlAllowListConfig {

    @Group(isDefault = true, value = "default")
    public static final String[] LIZ = new String[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((HpLandTabUrlAllowListConfig$enableList$2) new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.experiment.HpLandTabUrlAllowListConfig$enableList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            String[] strArr;
            try {
                strArr = (String[]) SettingsManager.getInstance().getValueSafely("hp_land_tab_url_white_list", String[].class, HpLandTabUrlAllowListConfig.LIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.HpLandTabUrlAllowListConfig$enableList$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                strArr = null;
            }
            if (strArr == null) {
                String[] strArr2 = HpLandTabUrlAllowListConfig.LIZ;
                return HpLandTabUrlAllowListConfig.LIZ;
            }
            return strArr;
        }
    });
}
