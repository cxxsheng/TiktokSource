package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C776520URj;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("settings_im_mate_apply_config")
/* loaded from: classes13.dex */
public final class SettingsMateApplyConfig {

    @Group(isDefault = true, value = "默认配置")
    public static final C776520URj LIZ = new C776520URj("回复朋友申请消息", "回复朋友申请消息", "回复朋友申请消息", "回复朋友申请消息", "申请加你为朋友", 1, 2);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(707));

    public static C776520URj LIZ() {
        return (C776520URj) LIZIZ.getValue();
    }
}
