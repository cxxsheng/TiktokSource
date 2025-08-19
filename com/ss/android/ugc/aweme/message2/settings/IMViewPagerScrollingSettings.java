package com.ss.android.ugc.aweme.message2.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_viewpager_scrolling_set")
/* loaded from: classes.dex */
public final class IMViewPagerScrollingSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMViewPagerScrollingSettings$value$2) new Function0<Double>() { // from class: com.ss.android.ugc.aweme.message2.settings.IMViewPagerScrollingSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Double invoke() {
            double doubleValue = 30.0d;
            try {
                doubleValue = SettingsManager.getInstance().getDoubleValue("im_viewpager_scrolling_set", 30.0d);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mes11.set1.IMViewPagerScrollingSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = IMViewPagerScrollingSettings.LIZ;
            }
            return Double.valueOf(doubleValue);
        }
    });
}
