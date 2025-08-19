package com.ss.android.ugc.aweme.search.abtest.settings;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

@ABKey("search_mix_bullet_vh_active_list")
/* loaded from: classes.dex */
public final class SearchMixBulletActiveCardListConfig {

    @Group(isDefault = true, value = "默认")
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf("toutiao_article", "douyin_selected_answer", "douyin_weitoutiao", "xiaohe_tuwen", "aweme_wenda", "baike_wiki_doc", "douyin_global_lvideo", "xiaohe_note", "douyin_disease", "xiaohe_disease", "baikemy_disease", "baikemy_symptom", "medicines_baikemy", "moji_weather", "tt_stock", "jingji_zhibiao_new", "channel_stock", "future_weather", "air_quality", "aft_chengyu_detail", "aft_ciyu", "aft_ciyu_detail", "biaoqian_chengyu", "biaoqian_shici", "chengyu_detail", "ciyu_detail", "ciyu_pinyin", "constellation_match_top", "deepqa", "duilian", "entity_answer_age", "entity_answer_def", "entity_answer_new", "entity_answer_op", "entity_answer_subj", "exchange_rate", "fanyici", "forex_bank", "guijinshu_new", "guoxue_bihuazi", "hanzi_pianpang", "huanpianpang", "huanpianpangzuci", "interest_rate", "jiapianpang", "jiapianpangzuci", "jinfanyici", "lightapp_caibao", "lightapp_medpro", "local_service_guide", "med_consulation", "miyu", "number_capital", "price_oil_calendar", "price_oil_general", "province_weather", "shengxiao", "tongbihua", "tongbushou", "tongyici", "tongyinzi", "tt_market_value", "twelve_constellation", "twelve_zodiac", "xianxing_new", "xingzuo", "zhufuyu", "zuci_card", "zuowen", "baikemy_baby", "baikemy_mobaby", "baikemy_pregnancy", "baikemy_vaccine", "biaoqian_juzi", "comic_bilibili", "comic_billboard", "ershouche", "holiday_plan", "hospital_new", "lottery_chart", "lottery_rank2", "med_inspect", "music_notation", "pinpaibangdan", "price_farm_list", "tax_enquiry", "tianyancha", "douyin_xfl_court_card", "douyin_xfl_house_card", "douyin_game_sports", "douyin_novel_zhannei", "douyin_novel_tag", "douyin_novel_author", "constellation_detail", "zodiac_detail", "douyin_college", "bitcorn", "forex_trend", "gold_trend", "douyin_dcd_brand", "douyin_exam");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SearchMixBulletActiveCardListConfig$value$2) new Function0<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.search.abtest.settings.SearchMixBulletActiveCardListConfig$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            List<? extends String> list;
            ABManager aBManager = ABManager.getInstance();
            List<String> list2 = SearchMixBulletActiveCardListConfig.LIZ;
            List list3 = (List) aBManager.getValueSafely(true, "search_mix_bullet_vh_active_list", 31744, List.class, list2);
            if (list3 != null && (list = CollectionsKt___CollectionsKt.toList(list3)) != null) {
                return list;
            }
            List<String> list4 = SearchMixBulletActiveCardListConfig.LIZ;
            return list2;
        }
    });
}
