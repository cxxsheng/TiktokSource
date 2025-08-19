package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes8.dex */
public final class LiveAudioSubtitleSetting {

    @SerializedName("anchor_enable")
    public boolean LIZ;

    @SerializedName("audio_subtitle_guest_enable")
    public boolean LIZIZ;

    @SerializedName("guest_subtitle_from_rtc")
    public boolean LJ;

    @SerializedName("subtitle_use_default_style_and_position")
    public boolean LJFF;

    @SerializedName("guest_can_close_subtitle")
    public int LJI;

    @SerializedName("guest_can_adjust_public_screen")
    public int LJII;

    @SerializedName("subtitle_patch_lynx_enable")
    public boolean LJIIL;

    @SerializedName("subtitle_enable_effect")
    public boolean LJIILJJIL;

    @SerializedName("subtitle_anim_duration")
    public int LIZJ = CameraPositionSearchWaitTime.DEFAULT;

    @SerializedName("audio_subtitle_switch_name")
    public String LIZLLL = "AUDIO_CAPTION_SWITCH";

    @SerializedName("exclusion_update_area_height")
    public boolean LJIIIIZZ = true;

    @SerializedName("enter_room_delay_adjust_public_screen_time")
    public long LJIIIZ = 1000;

    @SerializedName("same_subtitle_content_update_frequency_opt")
    public boolean LJIIJ = true;

    @SerializedName("same_subtitle_content_update_frequency_control_time")
    public long LJIIJJI = 100;

    @SerializedName("subtitle_patch_url")
    public String LJIILIIL = "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/audiochat_stage_douyin/pages/subtitle_patch/template.js?business_group=-1";

    @SerializedName("subtitle_effect_id")
    public String LJIILL = "50819813";

    @SerializedName("stage_enlarge_seat_position_list")
    public List<Integer> LJIILLIIL = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{15, 247});

    @SerializedName("dismiss_ktv_component_lyrics_and_midi_on_stage_subtitle")
    public boolean LJIIZILJ = true;

    @SerializedName("enlarge_stage_guide_dialog_schema")
    public String LJIJ = "sslocal://webcast_lynxview?type=popup&rate_height=350&gravity=bottom&web_bg_color=%23ffffffff&radius=12&url=https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/audiochat_stage_douyin/pages/enlarge_stage_guide/template.js&enable_latch=1&business_type=livelinkmic&business_group=livelinkmic&initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D";

    @SerializedName("radio_enable")
    public boolean LJIJI = true;

    @SerializedName("radio_anchor_enable")
    public boolean LJIJJ = true;

    @SerializedName("classic_team_fight_subtitle_bugfix")
    public final boolean LJIJJLI = true;

    public final boolean LIZ() {
        return this.LJIJJLI;
    }

    public final boolean LIZIZ() {
        return this.LJIIZILJ;
    }

    public final boolean LIZJ() {
        return this.LJIJJ;
    }

    public final boolean LIZLLL() {
        return this.LJIJI;
    }

    public final boolean getAnchorEnable() {
        return this.LIZ;
    }

    public final boolean getAudioSubtitleGuestEnable() {
        return this.LIZIZ;
    }

    public final String getAudioSubtitleSwitchName() {
        return this.LIZLLL;
    }

    public final String getEnlargeStageGuideDialogSchema() {
        return this.LJIJ;
    }

    public final long getEnterRoomDelayAdjustPublicScreenTime() {
        return this.LJIIIZ;
    }

    public final boolean getExclusionUpdateAreaHeight() {
        return this.LJIIIIZZ;
    }

    public final int getGuestCanAdjustPublicScreen() {
        return this.LJII;
    }

    public final int getGuestCanCloseSubtitle() {
        return this.LJI;
    }

    public final boolean getGuestSubtitleFromRtc() {
        return this.LJ;
    }

    public final long getSameSubtitleContentUpdateFrequencyControlTime() {
        return this.LJIIJJI;
    }

    public final boolean getSameSubtitleContentUpdateFrequencyOpt() {
        return this.LJIIJ;
    }

    public final int getSubtitleAnimDuration() {
        return this.LIZJ;
    }

    public final boolean getSubtitleEnableEffect() {
        return this.LJIILJJIL;
    }

    public final boolean getSubtitlePatchLynxEnable() {
        return this.LJIIL;
    }

    public final String getSubtitlePatchUrl() {
        return this.LJIILIIL;
    }

    public final boolean getSubtitleUseDefaultStyleAndPosition() {
        return this.LJFF;
    }
}
