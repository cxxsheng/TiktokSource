package com.example.ug.explore.api.widget.guide.configsystem;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;

@SettingsKey("system_custom_install_dialog_setting")
/* loaded from: classes3.dex */
public final class SysCustomInstallDialogSetting {

    @Group(isDefault = true)
    public static final CustomSystemInstallDialogData LIZ = new CustomSystemInstallDialogData(true, "{\"rs_value\":31,\"rs_list\":[\"com.ss.android.lark.honorelink\",\"com.huawei.welink\",\"com.teamtalk.im\",\"com.sie.mp\",\"com.ss.android.lark.kami\"]}", "添加", "取消", "EmotionUI_10,EmotionUI_11");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(133));
}
