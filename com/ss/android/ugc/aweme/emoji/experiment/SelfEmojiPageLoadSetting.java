package com.ss.android.ugc.aweme.emoji.experiment;

import X.C1741570vJQ;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_self_emoji_page_loading_settings")
/* loaded from: classes29.dex */
public final class SelfEmojiPageLoadSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final C1741570vJQ LIZ = new C1741570vJQ(CameraPositionSearchWaitTime.DEFAULT, 399);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(64));

    public static C1741570vJQ LIZ() {
        return (C1741570vJQ) LIZIZ.getValue();
    }
}
