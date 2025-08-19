package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class AdventureLynxPanelConfig {
    public static final Companion Companion = new Companion();

    @SerializedName("enabled")
    public boolean LIZ;

    @SerializedName("invite_panel_schema")
    public String LIZIZ;

    @SerializedName("invite_panel_url")
    public String LIZJ;

    @SerializedName("main_scene_schema")
    public String LIZLLL;

    @SerializedName("main_scene_url")
    public String LJ;

    @SerializedName("close_panel_schema")
    public String closePanelSchema;

    @SerializedName("close_panel_url")
    public String closePanelUrl;

    @SerializedName("guide_panel_schema")
    public String guidePanelSchema;

    @SerializedName("guide_panel_url")
    public String guidePanelUrl;

    @SerializedName("join_timeout_duration")
    public long joinTimeoutDuration;

    @SerializedName("start_panel_schema")
    public String startPanelSchema;

    @SerializedName("start_panel_url")
    public String startPanelUrl;

    public static final class Companion {
        public final AdventureLynxPanelConfig defaultConfig() {
            return new AdventureLynxPanelConfig(true, "sslocal://webcast_lynxview?type=popup&gravity=bottom&type=popup&height=460", "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/social_dynamic_adventure_lynx_douyin/pages/guide_panel/template.js?business_type=livelinkmic&business_group=livelinkmic&initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D", "sslocal://webcast_lynxview?type=popup&gravity=bottom&type=popup&height_percent=60", "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/social_dynamic_adventure_lynx_douyin/pages/start_panel/template.js?business_type=livelinkmic&business_group=livelinkmic&initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D", "sslocal://webcast_lynxview?type=popup&gravity=bottom&type=popup&height=460", "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/social_dynamic_adventure_lynx_douyin/pages/invite_panel/template.js?business_type=livelinkmic&business_group=livelinkmic&initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D", "sslocal://webcast_lynxview?gravity=bottom&type=popup&height_percent=30&url=", "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/social_dynamic_adventure_lynx_douyin/pages/close_panel/template.js?business_type=livelinkmic&business_group=livelinkmic&initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D", "sslocal://webcast_lynxview?type=popup&hide_nav_bar=1&gravity=bottom&height_percent=100", "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/social_dynamic_adventure_lynx_douyin/pages/main_scene/template.js?business_type=livelinkmic&business_group=livelinkmic&initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D", 10L);
        }
    }

    public AdventureLynxPanelConfig() {
        this(true, "", "", "", "", "", "", "", "", "", "", 10L);
    }

    public AdventureLynxPanelConfig(boolean z, String guidePanelSchema, String guidePanelUrl, String startPanelSchema, String startPanelUrl, String invitePanelSchema, String invitePanelUrl, String closePanelSchema, String closePanelUrl, String mainSceneSchema, String mainSceneUrl, long j) {
        Intrinsics.checkNotNullParameter(guidePanelSchema, "guidePanelSchema");
        Intrinsics.checkNotNullParameter(guidePanelUrl, "guidePanelUrl");
        Intrinsics.checkNotNullParameter(startPanelSchema, "startPanelSchema");
        Intrinsics.checkNotNullParameter(startPanelUrl, "startPanelUrl");
        Intrinsics.checkNotNullParameter(invitePanelSchema, "invitePanelSchema");
        Intrinsics.checkNotNullParameter(invitePanelUrl, "invitePanelUrl");
        Intrinsics.checkNotNullParameter(closePanelSchema, "closePanelSchema");
        Intrinsics.checkNotNullParameter(closePanelUrl, "closePanelUrl");
        Intrinsics.checkNotNullParameter(mainSceneSchema, "mainSceneSchema");
        Intrinsics.checkNotNullParameter(mainSceneUrl, "mainSceneUrl");
        this.LIZ = z;
        this.guidePanelSchema = guidePanelSchema;
        this.guidePanelUrl = guidePanelUrl;
        this.startPanelSchema = startPanelSchema;
        this.startPanelUrl = startPanelUrl;
        this.LIZIZ = invitePanelSchema;
        this.LIZJ = invitePanelUrl;
        this.closePanelSchema = closePanelSchema;
        this.closePanelUrl = closePanelUrl;
        this.LIZLLL = mainSceneSchema;
        this.LJ = mainSceneUrl;
        this.joinTimeoutDuration = j;
    }
}
