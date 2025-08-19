package com.ss.android.ugc.aweme.innerpush.ab;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("custom_inner_push_widget")
/* loaded from: classes.dex */
public final class CustomInnerPushWidgetSetting {
    public static final CustomInnerPushWidgetSetting INSTANCE = new CustomInnerPushWidgetSetting();

    @Group(isDefault = true, value = "默认值")
    public static final boolean DEFAULT = true;
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy((CustomInnerPushWidgetSetting$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.innerpush.ab.CustomInnerPushWidgetSetting$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("custom_inner_push_widget", true));
        }
    });

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    public final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
