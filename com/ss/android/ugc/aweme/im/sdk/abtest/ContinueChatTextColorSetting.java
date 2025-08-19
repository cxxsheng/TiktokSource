package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@SettingsKey("im_consecutive_chat_days_color_config_android")
/* loaded from: classes36.dex */
public final class ContinueChatTextColorSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final Map<String, String> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("disable", "#99161823"), TuplesKt.to("purple", "#FF9662FF"), TuplesKt.to(LiveAudienceAvatarConfig.DEFAULT, "#FFFF4C13"), TuplesKt.to("blue", "#FF168EF9"), TuplesKt.to("gold", "#FFEE8F00"), TuplesKt.to("green", "#FF4FD22A"), TuplesKt.to("newFriend", "#FF51B154"), TuplesKt.to("moment_inside_disable", "#989898"));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(562));
}
