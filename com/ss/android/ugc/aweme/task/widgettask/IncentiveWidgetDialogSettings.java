package com.ss.android.ugc.aweme.task.widgettask;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("mall_incentive_widget_click_dialog")
/* loaded from: classes.dex */
public final class IncentiveWidgetDialogSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IncentiveWidgetDialogSettings$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.task.widgettask.IncentiveWidgetDialogSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("mall_incentive_widget_click_dialog", true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.wid18.IncentiveWidgetDialogSettings$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = IncentiveWidgetDialogSettings.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
