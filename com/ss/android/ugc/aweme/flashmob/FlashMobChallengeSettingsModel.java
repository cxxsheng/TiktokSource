package com.ss.android.ugc.aweme.flashmob;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes22.dex */
public final class FlashMobChallengeSettingsModel {

    @SerializedName("schema_challenge")
    public final String schemaChallenge = "aweme://lynxview?surl=https%3A%2F%2Flf-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fgrowth%2Fluckycat%2Flynx%2Fsocial_camera_top%2Fflash_rank_page%2Ftemplate.js&hide_loading=1&hide_nav_bar=1&use_gecko_first=1&dynamic=1&use_bdx=1&should_full_screen=1&enable_prefetch=1&status_font_mode=dark&container_bg_color=ffffff&loading_bg_color=ffffff&bdx_launch_mode=clear_top&bdx_tag=flash_rank_page";

    @SerializedName("schema_challenge_half")
    public final String schemaChallengeHalf = "aweme://lynxview_popup?surl=https%3A%2F%2Flf-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fgrowth%2Fluckycat%2Flynx%2Fsocial_camera_top%2Fflash_rank_popup%2Ftemplate.js&hide_loading=1&use_gecko_first=1&dynamic=1&use_bdx=1&enable_prefetch=1&container_bg_color=ffffff&loading_bg_color=ffffff&height_percent=73&disable_outside_click_close=0&gravity=bottom&drag_by_gesture=1&drag_height_percent=73&enable_pull_down_close=1&radius=20&bdx_launch_mode=clear_top&bdx_tag=flash_rank_popup&mask_bg_color=00000080&radius_use_dp=1";

    public final String getSchemaChallenge() {
        return this.schemaChallenge;
    }

    public final String getSchemaChallengeHalf() {
        return this.schemaChallengeHalf;
    }
}
