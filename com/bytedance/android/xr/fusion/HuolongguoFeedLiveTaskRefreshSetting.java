package com.bytedance.android.xr.fusion;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("huolongguo_feed_live_task_refresh")
/* loaded from: classes.dex */
public final class HuolongguoFeedLiveTaskRefreshSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((HuolongguoFeedLiveTaskRefreshSetting$enable$2) new Function0<Boolean>() { // from class: com.bytedance.android.xr.fusion.HuolongguoFeedLiveTaskRefreshSetting$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("huolongguo_feed_live_task_refresh", true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.fus.HuolongguoFeedLiveTaskRefreshSetting$enable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                booleanValue = false;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
