package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C01N2;
import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_send_state_config")
/* loaded from: classes.dex */
public final class ImSendStateConfigSetting {

    @Group(isDefault = true, value = "默认值")
    public static final C01N2 LIZ = new C01N2(MapsKt__MapsKt.emptyMap(), false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ImSendStateConfigSetting$value$2) new Function0<C01N2>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.ImSendStateConfigSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C01N2 invoke() {
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                C01N2 c01n2 = ImSendStateConfigSetting.LIZ;
                C01N2 c01n22 = (C01N2) settingsManager.getValueSafely("im_send_state_config", C01N2.class, c01n2);
                if (c01n22 != null) {
                    return c01n22;
                }
                return c01n2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.ImSendStateConfigSetting$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
                return ImSendStateConfigSetting.LIZ;
            }
        }
    });
}
