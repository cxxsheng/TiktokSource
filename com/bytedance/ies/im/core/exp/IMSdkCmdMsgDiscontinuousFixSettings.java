package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_sdk_cmd_discontinuous_fix_settings")
/* loaded from: classes.dex */
public final class IMSdkCmdMsgDiscontinuousFixSettings {
    public static final IMSdkCmdMsgDiscontinuousFixSettings INSTANCE = new IMSdkCmdMsgDiscontinuousFixSettings();

    @Group(isDefault = true)
    public static final boolean DEFAULT = true;
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((IMSdkCmdMsgDiscontinuousFixSettings$value$2) new Function0<Boolean>() { // from class: com.bytedance.ies.im.core.exp.IMSdkCmdMsgDiscontinuousFixSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_sdk_cmd_discontinuous_fix_settings", true));
        }
    });

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    public final boolean enable() {
        return getValue();
    }

    public final boolean getValue() {
        return ((Boolean) value$delegate.getValue()).booleanValue();
    }
}
