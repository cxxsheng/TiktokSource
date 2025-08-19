package com.ss.android.ugc.aweme.innerpush.ab;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("inner_push_global_switch")
/* loaded from: classes.dex */
public final class InnerPushGlobalSettings {
    public static final InnerPushGlobalSettings INSTANCE = new InnerPushGlobalSettings();
    public static final Lazy isGlobalOpen$delegate = LazyKt__LazyJVMKt.lazy((AnonymousClass2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.innerpush.ab.InnerPushGlobalSettings.isGlobalOpen.2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = false;
            try {
                if (SettingsManager.getInstance().getIntValue("inner_push_global_switch", 1) == 1) {
                    z = true;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inn.ab.InnerPushGlobalSettings$isGlobalOpen$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            return Boolean.valueOf(z);
        }
    });

    @Group(isDefault = true)
    public static final int openKey = 1;

    public final boolean isGlobalOpen() {
        return ((Boolean) isGlobalOpen$delegate.getValue()).booleanValue();
    }
}
