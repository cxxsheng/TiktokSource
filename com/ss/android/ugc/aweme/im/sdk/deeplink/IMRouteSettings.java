package com.ss.android.ugc.aweme.im.sdk.deeplink;

import X.C1IRX;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;

@SettingsKey("im_deeplink_white_list")
/* loaded from: classes49.dex */
public final class IMRouteSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final C1IRX LIZ = new C1IRX(CollectionsKt__CollectionsKt.emptyList(), true, true, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"enter_person_detail", "sky_eye", "vs_live", "top_recommend", "song_group_float_bar", "fans_group_dynamic_area", "create_new_group", "add_group_command", "game_station", "game_in_station", "creator_batch_management_invite", "red_packet_detail", "push_enter_chat", "share_web"}));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(368));
}
