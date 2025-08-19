package com.ss.android.ugc.aweme.emoji.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_danmu_emoji_settings")
/* loaded from: classes29.dex */
public final class DanmuEmojiSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final DanmuEmojiSettingData LIZ = new DanmuEmojiSettingData();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(27));

    public static DanmuEmojiSettingData LIZ() {
        return (DanmuEmojiSettingData) LIZIZ.getValue();
    }
}
