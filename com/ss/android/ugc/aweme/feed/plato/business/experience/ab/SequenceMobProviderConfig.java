package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("sequence_mob_provider_config")
/* loaded from: classes12.dex */
public final class SequenceMobProviderConfig {
    public static final SequenceMobProviderConfig LIZ = new SequenceMobProviderConfig();

    @Group(isDefault = true)
    public static final SequenceMobProviderConfigData[] LIZIZ = {new SequenceMobProviderConfigData("poi_act", CollectionsKt__CollectionsKt.listOf((Object[]) new NameMobActionMask[]{new NameMobActionMask("enter_poi_detail", 1, MapsKt__MapsKt.emptyMap()), new NameMobActionMask("project_click_card", 2, MapsKt__MapsKt.emptyMap()), new NameMobActionMask("project_click_pay", 4, MapsKt__MapsKt.emptyMap())})), new SequenceMobProviderConfigData("user_act", CollectionsKt__CollectionsKt.listOf((Object[]) new NameMobActionMask[]{new NameMobActionMask("video_play", 0, MapsKt__MapsKt.emptyMap()), new NameMobActionMask("video_play_finish", 1, MapsKt__MapsKt.emptyMap()), new NameMobActionMask("like", 2, MapsKt__MapsKt.emptyMap()), new NameMobActionMask("post_comment", 4, MapsKt__MapsKt.emptyMap()), new NameMobActionMask("share_video", 8, MapsKt__MapsKt.emptyMap()), new NameMobActionMask("follow", 16, MapsKt__MapsKt.emptyMap()), new NameMobActionMask("enter_music_detail", 64, MapsKt__MapsKt.emptyMap()), new NameMobActionMask("click_comment_button", 256, MapsKt__MapsKt.emptyMap()), new NameMobActionMask("click_more_button", 512, MapsKt__MapsKt.emptyMap()), new NameMobActionMask("enter_tag_detail", 1024, MapsKt__MapsKt.emptyMap()), new NameMobActionMask("real_time_play", 2048, MapsKt__MapsKt.emptyMap())})), new SequenceMobProviderConfigData("tuji_act", CollectionsKt__CollectionsKt.listOf((Object[]) new NameMobActionMask[]{new NameMobActionMask("multi_photo_slide", 1, MapsKt__MapsKt.emptyMap()), new NameMobActionMask("enter_graphic_detail", 2, MapsKt__MapsKt.emptyMap())})), new SequenceMobProviderConfigData("action_for_item_filter", CollectionsKt__CollectionsKt.listOf((Object[]) new NameMobActionMask[]{new NameMobActionMask("head", "enter_personal_detail", 1, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_method", new String[]{"click_head", "click_name", "slide_left", "video_at"}))), new NameMobActionMask("finish", "video_play_finish", 2, MapsKt__MapsKt.emptyMap()), new NameMobActionMask("favourite", "favourite_video", 4, MapsKt__MapsKt.emptyMap()), new NameMobActionMask("click_comment", "click_comment_button", 8, MapsKt__MapsKt.emptyMap())})), new SequenceMobProviderConfigData("comment_act_for_item", CollectionsKt__CollectionsKt.listOf((Object[]) new NameMobActionMask[]{new NameMobActionMask("like_comment", 1, MapsKt__MapsKt.emptyMap()), new NameMobActionMask("post_comment", 2, MapsKt__MapsKt.emptyMap()), new NameMobActionMask("show_more_reply", 4, MapsKt__MapsKt.emptyMap()), new NameMobActionMask("dislike_comment", 8, MapsKt__MapsKt.emptyMap()), new NameMobActionMask("delete_comment", 16, MapsKt__MapsKt.emptyMap()), new NameMobActionMask("enter_group_id", "trending_words_click", "trending_words_click", 32, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("words_source", new String[]{"comment_named_entity", "comment_named_entity_outer"}))), new NameMobActionMask("enter_personal_detail", 64, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_method", new String[]{"click_comment_name", "click_comment_head", "comment_at"})))}))};
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(416));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(415));
}
