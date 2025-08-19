package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C1721410umu;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_ai_hint_color_setting")
/* loaded from: classes29.dex */
public final class IMAIHintColorSetting {

    @Group(isDefault = true, value = "线上对照")
    public static final C1721410umu LIZ = new C1721410umu();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));

    public static C1721410umu LIZ() {
        return (C1721410umu) LIZIZ.getValue();
    }
}
