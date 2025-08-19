package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@SettingsKey("long_video_player_core_fix_config")
/* loaded from: classes45.dex */
public final class LongVideoPlayerCoreFixSetting {
    public static final LongVideoPlayerCoreFixSetting INSTANCE = new LongVideoPlayerCoreFixSetting();

    @Group(isDefault = true, value = "默认值")
    public static final LongVideoPlayerCoreFixConfig DEFAULT = new LongVideoPlayerCoreFixConfig(true);
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(895));

    public final LongVideoPlayerCoreFixConfig getConfig() {
        return (LongVideoPlayerCoreFixConfig) config$delegate.getValue();
    }
}
