package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@SettingsKey("lv_publish_single_song_shoot_way_enabled")
/* loaded from: classes11.dex */
public final class LvPublishSingleSongShootWayEnabled {

    @Group(isDefault = true)
    public static final boolean DEFAULT = true;
    public static final LvPublishSingleSongShootWayEnabled INSTANCE = new LvPublishSingleSongShootWayEnabled();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(356));

    @JvmStatic
    public static /* synthetic */ void getValue$annotations() {
    }

    public static final boolean getValue() {
        return ((Boolean) value$delegate.getValue()).booleanValue();
    }
}
