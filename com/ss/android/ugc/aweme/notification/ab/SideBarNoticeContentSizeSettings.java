package com.ss.android.ugc.aweme.notification.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("side_bar_notice_content_size")
/* loaded from: classes.dex */
public final class SideBarNoticeContentSizeSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SideBarNoticeContentSizeSettings$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.notification.ab.SideBarNoticeContentSizeSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 2;
            try {
                intValue = SettingsManager.getInstance().getIntValue("side_bar_notice_content_size", 2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.no.ab.SideBarNoticeContentSizeSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Integer.valueOf(intValue);
        }
    });
}
