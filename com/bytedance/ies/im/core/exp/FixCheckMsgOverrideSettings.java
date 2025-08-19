package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_sdk_fix_check_msg_override_settings")
/* loaded from: classes.dex */
public final class FixCheckMsgOverrideSettings {
    public static final FixCheckMsgOverrideSettings INSTANCE = new FixCheckMsgOverrideSettings();

    /* renamed from: default, reason: not valid java name */
    @Group(isDefault = true)
    public static final boolean f11default = true;
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((FixCheckMsgOverrideSettings$value$2) new Function0<Boolean>() { // from class: com.bytedance.ies.im.core.exp.FixCheckMsgOverrideSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_sdk_fix_check_msg_override_settings", true));
        }
    });

    public final boolean getDefault() {
        return f11default;
    }

    public final boolean enable() {
        return getValue();
    }

    private final boolean getValue() {
        return ((Boolean) value$delegate.getValue()).booleanValue();
    }
}
