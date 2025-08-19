package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@SettingsKey("im_edit_page_bottom_ui_key")
/* loaded from: classes9.dex */
public final class ImEditPageBottomUiSettingExperiment {
    public static final ImEditPageBottomUiSettingExperiment INSTANCE = new ImEditPageBottomUiSettingExperiment();

    @Group(isDefault = true, value = "线上")
    public static final ImBottomUiConfigConfig DEFAULT = new ImBottomUiConfigConfig(10, 4);
    public static final Lazy data$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(450));

    public final ImBottomUiConfigConfig getData() {
        return (ImBottomUiConfigConfig) data$delegate.getValue();
    }
}
