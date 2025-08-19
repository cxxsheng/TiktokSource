package com.bytedance.android.livesdk.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes49.dex */
public final class PKSimpleAtmosphereAnimationUrl {

    @SerializedName("middle_url")
    public String LIZ;

    @SerializedName("pk_in_progress_url")
    public String LIZIZ;

    @SerializedName("pk_in_progress_in_additional_url")
    public String LIZJ;

    @SerializedName("live_pk_score_animation_url")
    public String LIZLLL;

    @SerializedName("pk_in_progress_in_additional_tail_url")
    public String LJ;

    @SerializedName("win_emoji_url")
    public String LJFF;

    @SerializedName("lose_emoji_url")
    public String LJI;

    @SerializedName("tie_emoji_url")
    public String LJII;

    @SerializedName("left_star_anim")
    public String LJIIIIZZ;

    @SerializedName("right_star_anim")
    public String LJIIIZ;

    @SerializedName("pk_season_left_anim")
    public String LJIIJ;

    @SerializedName("pk_seaon_right_anim")
    public final String LJIIJJI;

    @SerializedName("team_task_opt")
    public String LJIIL;

    @SerializedName("team_task_opt_gift_send")
    public String LJIILIIL;

    @SerializedName("pk_room_opt_steal_tower_tail")
    public String LJIILJJIL;

    @SerializedName("pk_room_opt_bar_up_bg")
    public String LJIILL;

    @SerializedName("pk_room_opt_team_task_gift_send_anim")
    public String LJIILLIIL;

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String getLoseEmojiUrl() {
        return this.LJI;
    }

    public final String getMiddleUrl() {
        return this.LIZ;
    }

    public final String getPkInProgressAdditionalTailUrl() {
        return this.LJ;
    }

    public final String getPkInProgressUrl() {
        return this.LIZIZ;
    }

    public final String getTeamTaskOpt() {
        return this.LJIIL;
    }

    public final String getTieEmojiUrl() {
        return this.LJII;
    }

    public final String getWinEmojiUrl() {
        return this.LJFF;
    }

    public PKSimpleAtmosphereAnimationUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/simple_pk_progressbar_middle_anim.webp");
        this.LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb2.append("/obj/live-android/simple_pk_progressbar_normal_anim.webp");
        this.LIZIZ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("https://");
        sb3.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb3.append("/obj/live-android/simple_pk_progressbar_anim_additional.webp");
        this.LIZJ = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("https://");
        sb4.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb4.append("/obj/live-android/live_pk_score_animation.webp");
        this.LIZLLL = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("https://");
        sb5.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb5.append("/obj/live-android/simple_pk_progressbar_anim_additional_tail2.webp");
        this.LJ = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("https://");
        sb6.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb6.append("/obj/live-android/simple_pk_win_emoji.webp");
        this.LJFF = StringBuilderCache.release(sb6);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("https://");
        sb7.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb7.append("/obj/live-android/simple_pk_lose_emoji.webp");
        this.LJI = StringBuilderCache.release(sb7);
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("https://");
        sb8.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb8.append("/obj/live-android/simple_pk_tie_emoji.webp");
        this.LJII = StringBuilderCache.release(sb8);
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("https://");
        sb9.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb9.append("/obj/live-android/pk_atmosphere_left_anim_douyin.webp");
        this.LJIIIIZZ = StringBuilderCache.release(sb9);
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("https://");
        sb10.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb10.append("/obj/live-android/pk_atmosphere_right_anim.webp");
        this.LJIIIZ = StringBuilderCache.release(sb10);
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append("https://");
        sb11.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb11.append("/obj/live-android/ttlive_pk_season_bg_left.png");
        this.LJIIJ = StringBuilderCache.release(sb11);
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append("https://");
        sb12.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb12.append("/obj/live-android/ttlive_pk_season_bg_right.png");
        this.LJIIJJI = StringBuilderCache.release(sb12);
        StringBuilder sb13 = StringBuilderCache.get();
        sb13.append("https://");
        sb13.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb13.append("/obj/live-android/ttlive_team_task_opt_progress.webp");
        this.LJIIL = StringBuilderCache.release(sb13);
        StringBuilder sb14 = StringBuilderCache.get();
        sb14.append("https://");
        sb14.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb14.append("/obj/live-android/ttlive_team_task_opt_gift_send_anim.webp");
        this.LJIILIIL = StringBuilderCache.release(sb14);
        StringBuilder sb15 = StringBuilderCache.get();
        sb15.append("https://");
        sb15.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb15.append("/obj/live-android/ttlive_pk_room_opt_steal_tower.webp");
        this.LJIILJJIL = StringBuilderCache.release(sb15);
        StringBuilder sb16 = StringBuilderCache.get();
        sb16.append("https://");
        sb16.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb16.append("/obj/live-android/ttlive_pk_room_opt_bar_bg.png");
        this.LJIILL = StringBuilderCache.release(sb16);
        StringBuilder sb17 = StringBuilderCache.get();
        sb17.append("https://");
        sb17.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb17.append("/obj/live-android/ttlive_pk_room_opt_team_task_gift_send_anim.webp");
        this.LJIILLIIL = StringBuilderCache.release(sb17);
    }
}
