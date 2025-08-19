package com.ss.android.ugc.aweme.innerpush.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("inner_push_set_id_preload_switch")
/* loaded from: classes.dex */
public final class InnerPushSetIdPreloadSettings {

    @Group(isDefault = true)
    public static final boolean DEFAULT = true;
    public static final InnerPushSetIdPreloadSettings INSTANCE = new InnerPushSetIdPreloadSettings();
    public static final Lazy isOpen$delegate = LazyKt__LazyJVMKt.lazy((AnonymousClass2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.innerpush.ab.InnerPushSetIdPreloadSettings.isOpen.2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("inner_push_set_id_preload_switch", true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inn.ab.InnerPushSetIdPreloadSettings$isOpen$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(booleanValue);
        }
    });

    public final boolean isOpen() {
        return ((Boolean) isOpen$delegate.getValue()).booleanValue();
    }
}
