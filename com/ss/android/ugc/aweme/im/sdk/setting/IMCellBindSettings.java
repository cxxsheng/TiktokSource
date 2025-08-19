package com.ss.android.ugc.aweme.im.sdk.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_cell_bind_settings")
/* loaded from: classes.dex */
public final class IMCellBindSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMCellBindSettings$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.im.sdk.setting.IMCellBindSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 10;
            try {
                intValue = SettingsManager.getInstance().getIntValue("im_cell_bind_settings", 10);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.set.IMCellBindSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = IMCellBindSettings.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });
}
