package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;

@ABKey("fanta_aweme_extra_info_collect")
/* loaded from: classes.dex */
public final class FeedExtraInfoConfig {

    @Group(isDefault = true, value = "default")
    public static final Map<String, String> LIZ = MapsKt__MapsKt.emptyMap();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedExtraInfoConfig$abConfig$2) new Function0<Map<String, ? extends String>>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.ab.FeedExtraInfoConfig$abConfig$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends String> invoke() {
            ABManager aBManager = ABManager.getInstance();
            Map<String, String> map = FeedExtraInfoConfig.LIZ;
            Map<String, ? extends String> map2 = (Map) aBManager.getValueSafely(true, "fanta_aweme_extra_info_collect", 31744, Map.class, map);
            if (map2 == null) {
                Map<String, String> map3 = FeedExtraInfoConfig.LIZ;
                return map;
            }
            return map2;
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((FeedExtraInfoConfig$config$2) new Function0<Map<String, String>>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.ab.FeedExtraInfoConfig$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, String> invoke() {
            Map<String, String> map = FeedExtraInfoConfig.LIZLLL;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (true ^ ((Map) FeedExtraInfoConfig.LIZIZ.getValue()).containsKey(entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Map map2 = (Map) FeedExtraInfoConfig.LIZIZ.getValue();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : map2.entrySet()) {
                if ((!StringsKt__StringsKt.isBlank((CharSequence) entry2.getKey())) && (!StringsKt__StringsKt.isBlank((CharSequence) entry2.getValue()))) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.putAll(linkedHashMap);
            linkedHashMap3.putAll(linkedHashMap2);
            return linkedHashMap3;
        }
    });
    public static final Map<String, String> LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to("mm_cluster", "mm_cluster"), TuplesKt.to("copair_cluster", "copair_cluster"), TuplesKt.to("share_to_private_score", "share_to_private_score"), TuplesKt.to("share_to_group_score", "share_to_group_score"), TuplesKt.to("share_to_chat_score", "share_to_chat_score"), TuplesKt.to("share_triangle_score", "share_triangle_score"), TuplesKt.to("meta_song_id", "meta_song_id"), TuplesKt.to("ugid", "ugid"), TuplesKt.to("sticker", "sticker"), TuplesKt.to("kuaishan_info_id", "kuaishan_info_id"), TuplesKt.to("mv_id", "mv_id"), TuplesKt.to("copair_cluster", "copair_cluster"), TuplesKt.to("mm_cluster", "mm_cluster"), TuplesKt.to("aweme_image_template_id", "aweme_image_template_id"), TuplesKt.to("music_id", "music_id"), TuplesKt.to("challenge_id", "challenge_id"), TuplesKt.to("challenge_author", "challenge_author"), TuplesKt.to("tag_id", "tag_id"), TuplesKt.to("original", "is_original"), TuplesKt.to("g_city", "city"), TuplesKt.to("g_img_gender", "img_gender"), TuplesKt.to("g_seg_cnt", "seg_cnt"), TuplesKt.to("camera", "camera"), TuplesKt.to("create_time", "create_time"));
}
