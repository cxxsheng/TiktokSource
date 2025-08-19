package com.ss.android.ugc.aweme.profile.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@SettingsKey("profile_firefox_load_more_unavailable_fix")
/* loaded from: classes.dex */
public final class ProfileFirefoxLoadMoreUnavailableFix {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.profile.settings.ProfileFirefoxLoadMoreUnavailableFix$enabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("profile_post_empty_with_private_scroll_fix", true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.set1.ProfileFirefoxLoadMoreUnavailableFix$enabled$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Boolean.valueOf(booleanValue);
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
