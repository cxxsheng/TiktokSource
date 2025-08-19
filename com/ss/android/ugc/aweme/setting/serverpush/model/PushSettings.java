package com.ss.android.ugc.aweme.setting.serverpush.model;

import X.C0W4E;
import X.C1920630zyE;
import X.C2214361Bep;
import X.C2555209t5;
import X.C358801Kt;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.setting.model.MentionToMeControl;
import java.util.List;

/* loaded from: classes13.dex */
public class PushSettings extends BaseResponse {

    @SerializedName("im_inner_push")
    public int A;

    @SerializedName("favorite_permission")
    public Integer A4;

    @SerializedName("chat_setting_everyone_enable_status")
    public int A5;

    @SerializedName("disable_image_comment_saved")
    public int A6;

    @SerializedName("im_push_vibrate_mode")
    public int B;

    @SerializedName("favorite_on_item_permission")
    public Integer B4;

    @SerializedName("chat_block_setting")
    public String B5;

    @SerializedName("comment_translate")
    public int B6;

    @SerializedName("friend_room_push")
    public int C1;

    @SerializedName("recommend_product_push")
    public int C2;

    @SerializedName("update_live_push")
    public int C3;

    @SerializedName("disable_favorite_permission")
    public Integer C4;

    @SerializedName("show_search_feed")
    public int C6;

    @SerializedName("im_to_pigeon_switch")
    public int D;

    @SerializedName("force_private_account")
    public boolean D4;

    @SerializedName("contact_upload_frequency")
    public int D5;

    @SerializedName("webcast_records")
    public int D6;

    @SerializedName("is_password_set")
    public int E4;

    @SerializedName("auto_accept_follow_request")
    public int E5;

    @SerializedName("allow_im_tickle_me")
    public int E6;

    @SerializedName("user_settings_dynamic_setting_pair_list")
    public List<C0W4E> F;

    @SerializedName("allow_sell_data")
    public int F4;

    @SerializedName("auto_follow_back")
    public int F5;

    @SerializedName("im_tickle_content")
    public String F6;

    @SerializedName("when_to_push")
    public int G;

    @SerializedName("recommend_business_push")
    public int G2;

    @SerializedName("mall_after_sales_push")
    public int G3;

    @SerializedName("agree_video_store_view")
    public int G4;

    @SerializedName("cf_status")
    public int G5;

    @SerializedName("search_restriction")
    public int G6;

    @SerializedName("inner_receive_push_range")
    public int H;

    @SerializedName("inner_user_rec_push")
    public int H0;

    @SerializedName("friend_online_push")
    public int H1;

    @SerializedName("finance_push")
    public int H2;

    @SerializedName("mall_logistics_push")
    public int H3;

    @SerializedName("grant_rec_vv")
    public int H4;

    @SerializedName("favorite_on_item_permission_new_text")
    public int H6;

    @SerializedName("inner_receive_push_batch")
    public int I;

    @SerializedName("agree_story_store_view")
    public int I4;

    @SerializedName("available_avatar_change_count")
    public int I6;

    /* renamed from: J, reason: collision with root package name */
    @SerializedName("inner_collect_push")
    public int f12270J;

    @SerializedName("im_pic_save2system")
    public int J4;

    @SerializedName("comment_manage_enable")
    public boolean J5;

    @SerializedName("available_signature_change_count")
    public int J6;

    @SerializedName("inner_digg_push")
    public int K;

    @SerializedName("item_valid_days")
    public int K5;

    @SerializedName("remind_to_rest")
    public int K6;

    @SerializedName("inner_comment_push")
    public int L;

    @SerializedName("inner_shoot_push")
    public int L0;

    @SerializedName("im_voip_push")
    public int L1;

    @SerializedName("mutual_friend_comment")
    public int L4;

    @SerializedName("item_valid_comment_count")
    public int L5;

    @SerializedName("remind_to_sleep_time")
    public int L6;

    @SerializedName("inner_follow_push")
    public int M;

    @SerializedName("show_mutual_friend_comment_button")
    public int M4;

    @SerializedName("decrease_recommend_user")
    public int M5;

    @SerializedName("inner_mention_push")
    public int N;

    @SerializedName("mutual_friend_comment_guidance_show_strategy")
    public int N4;

    @SerializedName("disable_recommend_user")
    public int N5;

    @SerializedName("webcast_have_viewed")
    public int N6;

    /* renamed from: O, reason: collision with root package name */
    @SerializedName("inner_mate_apply_push")
    public int f12271O;

    @SerializedName("show_comment_block_keyword_button")
    public int O4;

    @SerializedName("show_active_in_conv")
    public int O5;

    @SerializedName("search_same_style_permission")
    public int O6;

    @SerializedName("inner_other_recommend_video_push")
    public int P;

    @SerializedName("inner_other_subscribe_push")
    public int P0;

    @SerializedName("other_recommend_video_push")
    public int P2;

    @SerializedName("mall_platformact_push")
    public int P3;

    @SerializedName("enable_rec_emoticon")
    public int P4;

    @SerializedName("life_follow_spu_card")
    public Integer P5;

    @SerializedName("show_related_video_permission")
    public int P6;

    @SerializedName("inner_friend_online_push")
    public int Q;

    @SerializedName("im_send_msg_with_nl")
    public int Q4;

    @SerializedName("follow_disable_iron_fans")
    public int Q5;

    @SerializedName("friend_watch_attr")
    public long Q6;

    @SerializedName("inner_update_video_push")
    public int R;

    @SerializedName("screenshots_guide_sharing")
    public int R4;

    @SerializedName("follow_notice_greeting")
    public C358801Kt R5;

    @SerializedName("im_read_status_show")
    public int R6;

    @SerializedName("inner_update_live_push")
    public int S;

    @SerializedName("hide_followx_list")
    public Integer S5;

    @SerializedName("join_beta_entrance")
    public C2555209t5 S6;

    @SerializedName("inner_profile_visitor_push")
    public int T;

    @SerializedName("user_rec_push")
    public int T1;

    @SerializedName("user_security_push")
    public int T2;

    @SerializedName("disable_skylight_virtual_avatar")
    public int T4;

    @SerializedName("open_num_protect")
    public int T5;

    @SerializedName("notify_private_account")
    public int T6;

    @SerializedName("inner_mall_after_sales_push")
    public int U;

    @SerializedName("hide_search_stranger")
    public int U5;

    @SerializedName("disable_post_item_location")
    public int U6;

    @SerializedName("inner_mall_logistics_push")
    public int V;

    @SerializedName("hot_topics_push")
    public int V0;

    @SerializedName("rec_push")
    public int V1;

    @SerializedName("other_subscribe_push")
    public int V2;

    @SerializedName("download_setting")
    public int V3;

    @SerializedName("profile_visitor_permission")
    public int V4;

    @SerializedName("mobile_search")
    public Integer V5;

    @SerializedName("disable_post_item_scan")
    public int V6;

    @SerializedName("inner_mall_platformact_push")
    public int W;

    @SerializedName("profile_visitor_push")
    public int W4;

    @SerializedName("hide_reflow")
    public Integer W5;

    @SerializedName("social_friend_only_push")
    public int W6;

    /* renamed from: X, reason: collision with root package name */
    @SerializedName("inner_rec_push")
    public int f12272X;

    @SerializedName("enable_live_linkmic_status_delegated")
    public int X4;

    @SerializedName("screenshot_with_user")
    public int X5;

    @SerializedName("silence_mode_state")
    public int X6;

    /* renamed from: Y, reason: collision with root package name */
    @SerializedName("inner_recommend_product_push")
    public int f12273Y;

    @SerializedName("im_push_hide_detail")
    public int Y4;

    @SerializedName("screenshot_guide_pane")
    public int Y5;

    @SerializedName("enable_enhance_speech")
    public int Y6;

    @SerializedName("inner_recommend_business_push")
    public int Z;

    @SerializedName("follow_tab_yellow_point")
    public int Z4;

    @SerializedName("post_serial")
    public int Z5;

    @SerializedName("mentioned_list_show")
    public int a;

    @SerializedName("familiar_tab_yellow_point")
    public int a5;

    @SerializedName("post_use_dynamic_cover")
    public int a6;

    @SerializedName("client_set_cache")
    public Boolean a7;

    @SerializedName("open_collection_detail_tab_v2")
    public List<C1920630zyE> b;

    @SerializedName("reserved_live_push")
    public int b1;

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    public int b2;

    @SerializedName("download_prompt")
    public int b4;

    @SerializedName("recommend_visibility")
    public int b5;

    @SerializedName("select_item_valid_days")
    public int b6;

    @SerializedName("client_clear_cache")
    public Boolean b7;

    @SerializedName("reach_component_close_list")
    public List<String> c;

    @SerializedName("shoot_push")
    public int c5;

    @SerializedName("entertainment_tab")
    public int c6;

    @SerializedName("goods_rec_to_friend")
    public int c7;

    @SerializedName("everphoto_switch")
    public int d5;

    @SerializedName("not_mate_can_see")
    public int d6;

    @SerializedName("long_video_play_skip")
    public int d7;

    @SerializedName("digg_push")
    public int e;

    @SerializedName("everphoto_auth")
    public int e5;

    @SerializedName("continuation_state")
    public int e7;

    @SerializedName("view_history_push")
    public int f;

    @SerializedName("time_window_not_receive")
    public int f5;

    @SerializedName("replace_series_cover")
    public int f6;

    @SerializedName("douyin_elder_mode")
    public int f7;

    @SerializedName("comment_push")
    public int g;

    @SerializedName("activity_push")
    public int g1;

    @SerializedName("duet")
    public int g2;

    @SerializedName("recommend_live_push")
    public int g5;

    @SerializedName("continuous_cover_collection_detected")
    public int g6;

    @SerializedName("collect_push")
    public int h;

    @SerializedName("follow_live_push")
    public int h5;

    @SerializedName("mention_to_me_control")
    public MentionToMeControl h6;

    @SerializedName("enable_collect_push")
    public int i;

    @SerializedName("profile_visitor_offline")
    public int i5;

    @SerializedName("friend_new_video_inapp_push")
    public int i6;

    @SerializedName("follow_push")
    public int j;

    @SerializedName("friend_live_push")
    public int j5;

    @SerializedName("enable_friend_active")
    public int j6;

    @SerializedName("mate_apply_push")
    public int k;

    @SerializedName("sync_duoshan")
    public int k4;

    @SerializedName("duoshan25_push")
    public int k5;

    @SerializedName("enterprise_active")
    public int k6;

    @SerializedName("mention_push")
    public int l;

    @SerializedName("shake_camera")
    public int l4;

    @SerializedName("im_group_assistant_optimize_switch")
    public int l5;

    @SerializedName("consultants_num")
    public int l6;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("notice_inapp_push")
    public int f12274m;

    @SerializedName("sync_toast")
    public int m4;

    @SerializedName("comment_filter_status")
    public int m5;

    @SerializedName("game_permission")
    public int m6;

    @SerializedName("story_interaction_push")
    public int n;

    @SerializedName("story_view_permission")
    public int n4;

    @SerializedName("comment_offensive_filter")
    public int n5;

    @SerializedName("game_privacy_switch")
    public int n6;

    @SerializedName("follow_new_story_push")
    public int o;

    @SerializedName("update_video_push")
    public int o3;

    @SerializedName("story_reply_permission")
    public int o4;

    @SerializedName("following_follower_permission")
    public int o5;

    @SerializedName("show_comment_related_search_permission")
    public int o6;

    @SerializedName("follow_new_video_push")
    public int p;

    @SerializedName("signin_push")
    public int p1;

    @SerializedName("react")
    public int p2;

    @SerializedName("school_life_disabled")
    public int p4;

    @SerializedName("is_hit_active_fans_grayed")
    public boolean p5;

    @SerializedName("chapter_auto_apply")
    public int p6;

    @SerializedName("recommend_video_push")
    public int q;

    @SerializedName("teenmode_quick_switch")
    public int q4;

    @SerializedName("fans_page_permission")
    public int q5;

    @SerializedName("ds_ai_chapter_show")
    public int q6;

    @SerializedName("live_push")
    public int r;

    @SerializedName("show_teenmode_quick_switch")
    public int r4;

    @SerializedName("enable_pre_upload")
    public int r5;

    @SerializedName("close_g_video_cmts")
    public int r6;

    @SerializedName("in_app_live_push")
    public int s;

    @SerializedName("homepage_big_inbox")
    public int s4;

    @SerializedName("empty_profile_mission")
    public int s5;

    @SerializedName("disable_im_typing_push")
    public int s6;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("live_inner_push")
    public int f12275t;

    @SerializedName("close_friend_moment")
    public int t4;

    @SerializedName("shake_status")
    public Integer t5;

    @SerializedName("content_languages")
    public List<ContentLanguage> t6;

    @SerializedName("pigeon_kefu_outside_push")
    public int u;

    @SerializedName("price_reduce_push")
    public int u1;

    @SerializedName("im_private_push")
    public int u2;

    @SerializedName("share_rec_for_feed")
    public int u4;

    @SerializedName("shake_24h_status")
    public int u5;

    @SerializedName("unselected_content_languages")
    public List<ContentLanguage> u6;

    @SerializedName("pigeon_kefu_inside_push")
    public int v;

    @SerializedName("aweme_activity_push")
    public int v1;

    @SerializedName("im_group_push")
    public int v2;

    @SerializedName("enable_ai_double")
    public int v4;

    @SerializedName("enable_show_my_music_entry")
    public int v5;

    @SerializedName("selected_content_languages")
    public List<ContentLanguage> v6;

    @SerializedName("pigeon_poi_cs_push")
    public int w;

    @SerializedName("chat_set_v2")
    public String w4;

    @SerializedName("my_music_visible")
    public int w5;

    @SerializedName("notice_freq_control")
    public List<C2214361Bep> w6;

    @SerializedName("im_push")
    public int x;

    @SerializedName("official_push")
    public int x1;

    @SerializedName("im_kefu_push")
    public int x2;

    @SerializedName("close_consecutive_chat")
    public int x4;

    @SerializedName("my_playlist_visible")
    public int x5;

    @SerializedName("vpa_content_choice")
    public int x6;

    @SerializedName("im_other_user_push")
    public int y;

    @SerializedName("logistics_push")
    public int y1;

    @SerializedName("live_activity_logistics")
    public int y2;

    @SerializedName("msg_audio_auto_trans")
    public int y4;

    @SerializedName("sync_video_to_luna")
    public int y5;

    @SerializedName("view_history_permission")
    public int y6;

    @SerializedName("other_channel")
    public int z;

    @SerializedName("settings_version")
    public String z4;

    @SerializedName("is_my_music_visible_set")
    public int z5;

    @SerializedName("freq_visit_perm")
    public int z6;

    @SerializedName("save_with_watermark")
    public int d = -1;

    @SerializedName("im_urge_reply_push")
    public int C = -1;

    @SerializedName("receive_push_range")
    public int E = 4;

    @SerializedName("im_voip_ringtone")
    public String P1 = "";

    @SerializedName("enable_nearby_visible")
    public int K4 = 1;

    @SerializedName("elder_mode")
    public int S4 = -1;

    @SerializedName("push_comment_to_follower")
    public int U4 = -1;

    @SerializedName("sync_bg_to_comment")
    public int C5 = -1;

    @SerializedName("eye_protect_mode")
    public int H5 = -1;

    @SerializedName("color_correct_mode")
    public int I5 = -1;

    @SerializedName("mate_add_permission")
    public int e6 = -1;

    @SerializedName("addict_remind_state")
    public int M6 = 1;

    @SerializedName("works_title_support_search")
    public int Z6 = 1;

    @SerializedName("douyin_large_character_size")
    public int g7 = 1;

    public final int LJJLIIIJLJLI() {
        return this.g1;
    }

    public final int LJJLIIIJLLLLLLLZ() {
        return this.G4;
    }

    public final int LJJLIIJ() {
        return this.U6;
    }

    public final int LJJLJ() {
        return this.E5;
    }

    public final int LJJLJLI() {
        return this.F5;
    }

    public final int LJJLL() {
        return this.I6;
    }

    public final int LJJZ() {
        return this.p6;
    }

    public final int LJJZZI() {
        return this.q6;
    }

    public final String LJJZZIII() {
        return this.B5;
    }

    public final String LJLI() {
        return this.w4;
    }

    public final int LJLIIL() {
        return this.A5;
    }

    public final int LJLILLLLZI() {
        return this.t4;
    }

    public final int LJLJJI() {
        return this.K5;
    }

    public final int LJLJJL() {
        return this.L5;
    }

    public final int LJLJJLL() {
        return this.h;
    }

    public final int LJLJL() {
        return this.I5;
    }

    public final int LJLJLJ() {
        return this.b2;
    }

    public final int LJLJLLL() {
        return this.g;
    }

    public final int LJLL() {
        return this.l6;
    }

    public final int LJLLI() {
        return this.D5;
    }

    public final int LJLLILLLL() {
        return this.g6;
    }

    public final int LJLLJ() {
        return this.M5;
    }

    public final int LJLLL() {
        return this.e;
    }

    public final int LJLLLL() {
        return this.x4;
    }

    public final Integer LJLLLLLL() {
        return this.C4;
    }

    public final int LJLZ() {
        return this.N5;
    }

    public final int LJZI() {
        return this.s6;
    }

    public final int LL() {
        return this.l4;
    }

    public final int LLD() {
        return this.b4;
    }

    public final int LLF() {
        return this.V3;
    }

    public final int LLFF() {
        return this.k5;
    }

    public final int LLFFF() {
        return this.S4;
    }

    public final int LLI() {
        return this.s5;
    }

    public final int LLIFFJFJJ() {
        return this.v4;
    }

    public final int LLII() {
        return this.j6;
    }

    public final int LLIIII() {
        return this.i;
    }

    public final int LLIIIILZ() {
        return this.W4;
    }

    public final int LLIIIJ() {
        return this.X4;
    }

    public final int LLIIIL() {
        return this.K4;
    }

    public final int LLIIJI() {
        return this.r5;
    }

    public final int LLIIL() {
        return this.V4;
    }

    public final int LLIILII() {
        return this.P4;
    }

    public final int LLIILZL() {
        return this.R4;
    }

    public final Integer LLIIZ() {
        return this.V5;
    }

    public final int LLIL() {
        return this.Q4;
    }

    public final int LLILII() {
        return this.v5;
    }

    public final int LLILIL() {
        return this.Y6;
    }

    public final int LLILL() {
        return this.k6;
    }

    public final int LLILLIZIL() {
        return this.c6;
    }

    public final int LLILLJJLI() {
        return this.e5;
    }

    public final int LLILLL() {
        return this.d5;
    }

    public final int LLILZ() {
        return this.H5;
    }

    public final int LLILZIL() {
        return this.a5;
    }

    public final int LLILZLL() {
        return this.q5;
    }

    public final int LLIZ() {
        return this.H6;
    }

    public final int LLIZLLLIL() {
        return this.u4;
    }

    public final int LLJ() {
        return this.H2;
    }

    public final int LLJIJIL() {
        return this.p;
    }

    public final int LLJILJIL() {
        return this.Z4;
    }

    public final int LLJILJILJ() {
        return this.j;
    }

    public final int LLJILLL() {
        return this.o5;
    }

    public final int LLJJ() {
        return this.i6;
    }

    public final int LLJJI() {
        return this.H1;
    }

    public final int LLJJIII() {
        return this.r6;
    }

    public final int LLJJIJI() {
        return this.m6;
    }

    public final int LLJJIJIIJIL() {
        return this.n6;
    }

    public final int LLJJIJIL() {
        return this.c7;
    }

    public final Integer LLJJJIL() {
        return this.S5;
    }

    public final int LLJJJJ() {
        return this.U5;
    }

    public final int LLJJJJJIL() {
        return this.V0;
    }

    public final int LLJJJJLIIL() {
        return this.l5;
    }

    public final int LLJJL() {
        return this.A;
    }

    public final int LLJJLIIIJLLLLLLLZ() {
        return this.y;
    }

    public final int LLJL() {
        return this.x;
    }

    public final int LLJLIL() {
        return this.v2;
    }

    public final int LLJLILLLLZIIL() {
        return this.u2;
    }

    public final int LLJLL() {
        return this.x2;
    }

    public final int LLJLLIL() {
        return this.D;
    }

    public final int LLJLLL() {
        return this.C;
    }

    public final int LLJZ() {
        return this.B;
    }

    public final int LLJZIJLIL() {
        return this.L1;
    }

    public final String LLL() {
        return this.P1;
    }

    public final int LLLF() {
        return this.f12270J;
    }

    public final int LLLFF() {
        return this.L;
    }

    public final int LLLFFI() {
        return this.K;
    }

    public final int LLLFZ() {
        return this.M;
    }

    public final int LLLI() {
        return this.Q;
    }

    public final int LLLII() {
        return this.U;
    }

    public final int LLLIIII() {
        return this.V;
    }

    public final int LLLIIIIL() {
        return this.W;
    }

    public final int LLLIIL() {
        return this.N;
    }

    public final int LLLIILIL() {
        return this.P;
    }

    public final int LLLIL() {
        return this.P0;
    }

    public final int LLLILZ() {
        return this.T;
    }

    public final int LLLILZJ() {
        return this.f12272X;
    }

    public final int LLLILZLLLI() {
        return this.H;
    }

    public final int LLLIZZ() {
        return this.Z;
    }

    public final int LLLJ() {
        return this.f12273Y;
    }

    public final int LLLJIL() {
        return this.L0;
    }

    public final int LLLJL() {
        return this.S;
    }

    public final int LLLL() {
        return this.R;
    }

    public final int LLLLII() {
        return this.H0;
    }

    public final boolean LLLLIIIILLL() {
        return this.p5;
    }

    public final Integer LLLLIIL() {
        return this.B4;
    }

    public final Integer LLLLIILL() {
        return this.P5;
    }

    public final int LLLLIILLL() {
        return this.f12275t;
    }

    public final int LLLLIL() {
        return this.r;
    }

    public final int LLLLJ() {
        return this.y1;
    }

    public final int LLLLJI() {
        return this.d7;
    }

    public final int LLLLL() {
        return this.G3;
    }

    public final int LLLLLIL() {
        return this.H3;
    }

    public final int LLLLLILLIL() {
        return this.P3;
    }

    public final int LLLLLJIL() {
        return this.e6;
    }

    public final int LLLLLJLJLL() {
        return this.k;
    }

    public final int LLLLLL() {
        return this.l;
    }

    public final MentionToMeControl LLLLLLIL() {
        return this.h6;
    }

    public final int LLLLLLJ() {
        return this.a;
    }

    public final int LLLLLLL() {
        return this.y4;
    }

    public final int LLLLLLLLL() {
        return this.e7;
    }

    public final int LLLLLLLLLL() {
        return this.L4;
    }

    public final int LLLLLLLZIL() {
        return this.w5;
    }

    public final int LLLLLLZ() {
        return this.z5;
    }

    public final int LLLLLLZZ() {
        return this.x5;
    }

    public final int LLLLLZ() {
        return this.f12274m;
    }

    public final List<C1920630zyE> LLLLLZIL() {
        return this.b;
    }

    public final int LLLLLZL() {
        return this.T5;
    }

    public final int LLLLZ() {
        return this.z;
    }

    public final int LLLLZI() {
        return this.V2;
    }

    public final int LLLLZIL() {
        return this.P2;
    }

    public final int LLLLZLL() {
        return this.i5;
    }

    public final int LLLLZLLIL() {
        return this.U4;
    }

    public final List<String> LLLLZLLLI() {
        return this.c;
    }

    public final int LLLZ() {
        return this.E;
    }

    public final int LLLZI() {
        return this.G2;
    }

    public final int LLLZIIL() {
        return this.V1;
    }

    public final int LLLZIL() {
        return this.C2;
    }

    public final int LLLZL() {
        return this.q;
    }

    public final int LLLZLL() {
        return this.b5;
    }

    public final int LLLZLZ() {
        return this.f6;
    }

    public final int LLLZZ() {
        return this.p4;
    }

    public final int LLLZZIL() {
        return this.Y5;
    }

    public final int LLZ() {
        return this.X5;
    }

    public final int LLZIL() {
        return this.s4;
    }

    public final int LLZILL() {
        return this.O6;
    }

    public final List<ContentLanguage> LLZL() {
        return this.v6;
    }

    public final String LLZLI() {
        return this.z4;
    }

    public final int LLZLL() {
        return this.u5;
    }

    public final Integer LLZLLIL() {
        return this.t5;
    }

    public final int LLZLLLL() {
        return this.v;
    }

    public final int LLZZ() {
        return this.u;
    }

    public final int LLZZJLIL() {
        return this.O4;
    }

    public final int LLZZLLIL() {
        return this.M4;
    }

    public final int LLZZZIL() {
        return this.c5;
    }

    public final int LLZZZZ() {
        return this.P6;
    }

    public final int a() {
        return this.r4;
    }

    public final int b() {
        return this.J6;
    }

    public final int c() {
        return this.X6;
    }

    public final int d() {
        return this.o4;
    }

    public final int e() {
        return this.n4;
    }

    public final int f() {
        return this.C5;
    }

    public final int g() {
        return this.k4;
    }

    public final int h() {
        return this.m4;
    }

    public final int i() {
        return this.y5;
    }

    public final int j() {
        return this.q4;
    }

    public final int k() {
        return this.C3;
    }

    public final int l() {
        return this.o3;
    }

    public final int m() {
        return this.T1;
    }

    public final int n() {
        return this.T2;
    }

    public final List<C0W4E> o() {
        return this.F;
    }

    public final int p() {
        return this.f;
    }

    public final int q() {
        return this.G;
    }

    public final Integer r() {
        return this.A4;
    }

    public final int s() {
        return this.Z6;
    }

    public final boolean t() {
        return this.J5;
    }

    public final boolean LJLIL() {
        if (this.T4 == 0) {
            return true;
        }
        return false;
    }

    public final Boolean LLJI() {
        boolean z = true;
        if (this.Q5 != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public final void u(int i) {
        this.b5 = i;
    }
}
