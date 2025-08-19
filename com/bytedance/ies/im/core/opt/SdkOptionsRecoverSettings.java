package com.bytedance.ies.im.core.opt;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_sdk_recover_version")
/* loaded from: classes.dex */
public final class SdkOptionsRecoverSettings {

    @Group(isDefault = true, value = "Default")
    public static final int DEFAULT = 0;
    public static final SdkOptionsRecoverSettings INSTANCE = new SdkOptionsRecoverSettings();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((SdkOptionsRecoverSettings$value$2) new Function0<Integer>() { // from class: com.bytedance.ies.im.core.opt.SdkOptionsRecoverSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_sdk_recover_version", 0));
        }
    });

    public final int getDEFAULT() {
        return DEFAULT;
    }

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }
}
