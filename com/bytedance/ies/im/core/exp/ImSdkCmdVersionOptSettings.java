package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_sdk_cmd_version_opt")
/* loaded from: classes.dex */
public final class ImSdkCmdVersionOptSettings {

    @Group(isDefault = true, value = "默认开启")
    public static final boolean DEFAULT = true;
    public static final ImSdkCmdVersionOptSettings INSTANCE = new ImSdkCmdVersionOptSettings();
    public static final Lazy isEnable$delegate = LazyKt__LazyJVMKt.lazy((AnonymousClass2) new Function0<Boolean>() { // from class: com.bytedance.ies.im.core.exp.ImSdkCmdVersionOptSettings.isEnable.2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_sdk_cmd_version_opt", true));
        }
    });

    public final boolean isEnable() {
        return ((Boolean) isEnable$delegate.getValue()).booleanValue();
    }
}
