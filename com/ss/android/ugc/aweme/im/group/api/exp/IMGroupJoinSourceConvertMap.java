package com.ss.android.ugc.aweme.im.group.api.exp;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("im_group_list_enter_from_source_map")
/* loaded from: classes31.dex */
public final class IMGroupJoinSourceConvertMap {

    @Group(isDefault = true, value = "无")
    public static final Map<String, String> LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("live_profile_card", "7"), TuplesKt.to("live_fans_club", "74"), TuplesKt.to("ecom_fans_club", "73"), TuplesKt.to("video_dispatch_group", "78"));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(348));
}
