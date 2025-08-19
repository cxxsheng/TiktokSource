package com.ss.android.ugc.aweme.lancet.activities;

import X.C01CF;
import X.C01K1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("activities_arrayMap_hook_settings")
/* loaded from: classes.dex */
public final class ActivitiesArrayMapHookSettings {
    public static final ActivitiesArrayMapHookSettings INSTANCE = new ActivitiesArrayMapHookSettings();

    @Group("")
    public static final ActivitiesSettingsConfig config = null;
    public static final Lazy value$delegate;

    public final ActivitiesSettingsConfig getConfig() {
        return config;
    }

    private final ActivitiesSettingsConfig getValue() {
        return (ActivitiesSettingsConfig) value$delegate.getValue();
    }

    public final boolean isOpen() {
        ActivitiesSettingsConfig value = getValue();
        if (value != null) {
            return value.isOpen();
        }
        return false;
    }

    static {
        if (ToolUtils.isMainProcess(ApplicationHolder.getApplication())) {
            C01CF.LIZ.add(new C01K1() { // from class: com.ss.android.ugc.aweme.lancet.activities.ActivitiesArrayMapHookSettings.1
                @Override // X.C01K1
                public final void update(Keva keva) {
                    try {
                        Keva.getRepo("ab_repo_cold_boot").storeString("key_activities_arrayMap_hook_settings", GsonUtil.getGson().toJson((ActivitiesSettingsConfig) SettingsManager.getInstance().getValueSafely("activities_arrayMap_hook_settings", ActivitiesSettingsConfig.class, ActivitiesArrayMapHookSettings.config)));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.act18.ActivitiesArrayMapHookSettings$1", "u", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
        }
        value$delegate = LazyKt__LazyJVMKt.lazy((ActivitiesArrayMapHookSettings$value$2) new Function0<ActivitiesSettingsConfig>() { // from class: com.ss.android.ugc.aweme.lancet.activities.ActivitiesArrayMapHookSettings$value$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ActivitiesSettingsConfig invoke() {
                try {
                    if (ToolUtils.isMainProcess(ApplicationHolder.getApplication())) {
                        return (ActivitiesSettingsConfig) GsonUtil.getGson().fromJson(Keva.getRepo("ab_repo_cold_boot").getString("key_activities_arrayMap_hook_settings", ""), ActivitiesSettingsConfig.class);
                    }
                    return (ActivitiesSettingsConfig) SettingsManager.getInstance().getValue("activities_arrayMap_hook_settings", ActivitiesSettingsConfig.class);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.act18.ActivitiesArrayMapHookSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    return null;
                }
            }
        });
    }
}
