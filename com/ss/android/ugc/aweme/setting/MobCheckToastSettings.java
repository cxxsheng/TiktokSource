package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@SettingsKey("mob_check_toast_settings")
/* loaded from: classes.dex */
public final class MobCheckToastSettings {

    @Group(isDefault = true, value = "关闭")
    public static final int CLOSE = 0;
    public static final MobCheckToastSettings INSTANCE = new MobCheckToastSettings();
    public static final Lazy isOpen$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.setting.MobCheckToastSettings.isOpen.2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = false;
            if (SettingsManager.getInstance().getIntValue("mob_check_toast_settings", 0) == 1) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });

    public final boolean isOpen() {
        return ((Boolean) isOpen$delegate.getValue()).booleanValue();
    }
}
