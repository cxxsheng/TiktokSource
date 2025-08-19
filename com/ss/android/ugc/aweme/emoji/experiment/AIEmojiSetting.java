package com.ss.android.ugc.aweme.emoji.experiment;

import X.C1743990vNK;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_ai_emoji_config")
/* loaded from: classes29.dex */
public final class AIEmojiSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final C1743990vNK LIZ = new C1743990vNK(true, 30, 1, 2, 2, 2, 832, 2, 12, 3, 30, 0.3f, 8, 0.9f, 199);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(25));

    public static C1743990vNK LIZ() {
        return (C1743990vNK) LIZIZ.getValue();
    }
}
