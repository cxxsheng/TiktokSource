package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class RoomBattleMatchRefactorLynx {
    public static final Companion Companion = new Companion();

    @SerializedName("enable_use_lynx")
    public boolean LIZ;

    @SerializedName("team_contribute_panel_url")
    public String LIZIZ;

    @SerializedName("team_contribute_panel_schema")
    public String LIZJ;

    @SerializedName("search_panel_url")
    public String LIZLLL;

    @SerializedName("search_panel_schema")
    public String LJ;

    @SerializedName("receiver_panel_schema")
    public String receiverPanelSchema;

    @SerializedName("receiver_panel_url")
    public String receiverPanelUrl;

    @SerializedName("room_battle_main_panel_schema")
    public String roomBattleMainPanelSchema;

    @SerializedName("room_battle_main_panel_url")
    public String roomBattleMainPanelUrl;

    @SerializedName("setting_panel_schema")
    public String settingPanelSchema;

    @SerializedName("setting_panel_url")
    public String settingPanelUrl;

    public static final class Companion {
        public final RoomBattleMatchRefactorLynx defaultConfig() {
            return new RoomBattleMatchRefactorLynx(true, "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/social_play_mode_douyin/pages/team_fight_contribute_panel/template.js?initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D", "sslocal://webcast_lynxview?type=popup&gravity=bottom&type=popup&height_percent=60&radius=20", "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/social_play_mode_douyin/pages/room_battle_main/template.js?business_type=livelinkmic&business_group=livelinkmic&initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D", "sslocal://webcast_lynxview?type=popup&gravity=bottom&type=popup&height_percent=60&disable_back_press=1&enable_latch=1&radius=0&disable_input_scroll=1", "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/social_play_mode_douyin/pages/room_battle_search_panel/template.js?initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D&business_type=livelinkmic&business_group=livelinkmic", "sslocal://webcast_lynxview?type=popup&gravity=bottom&type=popup&height_percent=60&radius=20&disable_input_scroll=1", "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/social_play_mode_douyin/pages/room_battle_receiver_panel/template.js?initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D&business_type=livelinkmic&business_group=livelinkmic", "sslocal://webcast_lynxview?type=popup&gravity=bottom&type=popup&height_percent=100&radius=20&enable_latch=1", "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/social_play_mode_douyin/pages/room_battle_settings/template.js?initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D&business_type=livelinkmic&business_group=livelinkmic", "sslocal://webcast_lynxview?type=popup&gravity=bottom&mask_alpha=0.4&height_percent=60&enable_latch=1&disable_input_scroll=1&load_taro=0");
        }
    }

    public RoomBattleMatchRefactorLynx() {
        this(true, "", "", "", "", "", "", "", "", "", "");
    }

    public RoomBattleMatchRefactorLynx(boolean z, String teamContributionPanelUrl, String teamContributionPanelSchema, String roomBattleMainPanelUrl, String roomBattleMainPanelSchema, String searchPanelUrl, String searchPanelSchema, String receiverPanelUrl, String receiverPanelSchema, String settingPanelUrl, String settingPanelSchema) {
        Intrinsics.checkNotNullParameter(teamContributionPanelUrl, "teamContributionPanelUrl");
        Intrinsics.checkNotNullParameter(teamContributionPanelSchema, "teamContributionPanelSchema");
        Intrinsics.checkNotNullParameter(roomBattleMainPanelUrl, "roomBattleMainPanelUrl");
        Intrinsics.checkNotNullParameter(roomBattleMainPanelSchema, "roomBattleMainPanelSchema");
        Intrinsics.checkNotNullParameter(searchPanelUrl, "searchPanelUrl");
        Intrinsics.checkNotNullParameter(searchPanelSchema, "searchPanelSchema");
        Intrinsics.checkNotNullParameter(receiverPanelUrl, "receiverPanelUrl");
        Intrinsics.checkNotNullParameter(receiverPanelSchema, "receiverPanelSchema");
        Intrinsics.checkNotNullParameter(settingPanelUrl, "settingPanelUrl");
        Intrinsics.checkNotNullParameter(settingPanelSchema, "settingPanelSchema");
        this.LIZ = z;
        this.LIZIZ = teamContributionPanelUrl;
        this.LIZJ = teamContributionPanelSchema;
        this.roomBattleMainPanelUrl = roomBattleMainPanelUrl;
        this.roomBattleMainPanelSchema = roomBattleMainPanelSchema;
        this.LIZLLL = searchPanelUrl;
        this.LJ = searchPanelSchema;
        this.receiverPanelUrl = receiverPanelUrl;
        this.receiverPanelSchema = receiverPanelSchema;
        this.settingPanelUrl = settingPanelUrl;
        this.settingPanelSchema = settingPanelSchema;
    }
}
