package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import X.C03TG;
import X.C03TH;
import X.C03TK;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("sequence_secondary_mob_provider_config")
/* loaded from: classes12.dex */
public final class SequenceSecondaryMobProviderConfig {

    @Group(isDefault = true)
    public static final C03TG[] LIZ = {new C03TG("comment_list", CollectionsKt__CollectionsKt.listOf((Object[]) new C03TH[]{new C03TH("comment_id", "comment_duration", new C03TK("set", "params", "comment_id", "comment_id", CollectionsKt__CollectionsKt.emptyList())), new C03TH("comment_id", "comment_duration", new C03TK("set", "params", "parent_position", "position", CollectionsKt__CollectionsKt.emptyList())), new C03TH("comment_id", "comment_duration", new C03TK("set", "params", "group_id", "group_id", CollectionsKt__CollectionsKt.emptyList())), new C03TH("comment_id", "comment_duration", new C03TK("set", "params_list", "", "is_cold_start", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"sort_tags", "cold_start"}))), new C03TH("comment_id", "comment_duration", new C03TK("set", "params_list", "", "is_hot", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"sort_tags", "top_list"}))), new C03TH("ANY", "close_comment", new C03TK("set", "params", "is_author", "is_author", CollectionsKt__CollectionsKt.emptyList())), new C03TH("comment_id", "comment_duration", new C03TK("set", "params", "duration", "comment_duration", CollectionsKt__CollectionsKt.emptyList())), new C03TH("group_id", "comment_id", "comment_duration", MapsKt__MapsKt.emptyMap(), new C03TK("set", "params", "content_type", "content_type", CollectionsKt__CollectionsKt.emptyList())), new C03TH("ANY", "close_comment", new C03TK("add", "params", "duration", "comment_staytime", CollectionsKt__CollectionsKt.emptyList())), new C03TH("comment_id", "like_comment", new C03TK("or", "instant", 1, "comment_act", CollectionsKt__CollectionsKt.emptyList())), new C03TH("reply_to_comment_id", "post_comment", new C03TK("or", "instant", 2, "comment_act", CollectionsKt__CollectionsKt.emptyList())), new C03TH("parent_comment_id", "show_more_reply", new C03TK("or", "instant", 4, "comment_act", CollectionsKt__CollectionsKt.emptyList())), new C03TH("comment_id", "dislike_comment", new C03TK("or", "instant", 8, "comment_act", CollectionsKt__CollectionsKt.emptyList())), new C03TH("comment_id", "delete_comment", new C03TK("or", "instant", 16, "comment_act", CollectionsKt__CollectionsKt.emptyList())), new C03TH("enter_group_id", "comment_id", "trending_words_click", MapsKt__MapsKt.emptyMap(), new C03TK("or", "instant", 32, "comment_act", CollectionsKt__CollectionsKt.emptyList())), new C03TH("group_id", "comment_id", "enter_personal_detail", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_method", new String[]{"click_comment_name", "click_comment_head", "comment_at"})), new C03TK("or", "instant", 64, "comment_act", CollectionsKt__CollectionsKt.emptyList()))}), CollectionsKt__CollectionsJVMKt.listOf("comment_act"))};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(418));
}
