package com.ss.android.ugc.aweme.account.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("full_screen_force_theme")
/* loaded from: classes.dex */
public final class FullScreenShowThemForTest {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<String>() { // from class: com.ss.android.ugc.aweme.account.experiment.FullScreenShowThemForTest$forceThemeId$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = "";
            try {
                stringValue = SettingsManager.getInstance().getStringValue("full_screen_force_theme", "");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.ex.FullScreenShowThemForTest$forceThemeId$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = FullScreenShowThemForTest.LIZ;
            }
            Intrinsics.checkNotNull(stringValue);
            return stringValue;
        }
    });
}
