package com.bytedance.kmp.aweme;

import X.C2401011IsC;
import com.bytedance.kmp.aweme.DepositServiceInfo;
import com.bytedance.kmp.aweme.GrowthPlayConfig;
import com.bytedance.kmp.aweme.IntroducePrice;
import com.bytedance.kmp.aweme.LifeMerchantInfo;
import com.bytedance.kmp.aweme.MarketingLabel;
import com.bytedance.kmp.aweme.MarketingTool;
import com.bytedance.kmp.aweme.PoiSpuTag;
import com.bytedance.kmp.aweme.RawMapStruct;
import com.bytedance.kmp.aweme.SearchCornerTag;
import com.bytedance.kmp.aweme.SearchImageSinkTag;
import com.bytedance.kmp.aweme.SearchLifeServiceCoverConfig;
import com.bytedance.kmp.aweme.SearchMarketingCouponStruct;
import com.bytedance.kmp.aweme.SearchSpuData;
import com.bytedance.kmp.aweme.SearchSpuLiveInfo;
import com.bytedance.kmp.aweme.SecKillExtra;
import com.bytedance.kmp.aweme.ShelfMarketingLabel;
import com.bytedance.kmp.aweme.SpuActivityStruct;
import com.bytedance.kmp.aweme.SpuEnhanceInfo;
import com.bytedance.kmp.aweme.TextHighlightConfig;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonEncoder;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

@Serializable(with = C2401011IsC.class)
/* loaded from: classes50.dex */
public final class SearchSpuData {
    public static final Companion Companion = new Companion();
    public String LIZ;
    public UrlModel LIZIZ;
    public Long LIZJ;
    public String LIZLLL;
    public Long LJ;
    public UrlModel LJFF;
    public String LJI;
    public List<PoiSpuTag> LJII;
    public Long LJIIIIZZ;
    public String LJIIIZ;
    public Long LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public String LJIIZILJ;
    public String LJIJ;
    public Long LJIJI;
    public List<String> LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public Long LJJ;
    public Long LJJI;
    public String LJJIFFI;
    public String LJJII;
    public String LJJIII;
    public Boolean LJJIIJ;
    public UrlModel LJJIIJZLJL;
    public SpuActivityStruct LJJIIZ;
    public SearchMarketingCouponStruct LJJIIZI;
    public SpuEnhanceInfo LJJIJ;
    public List<SearchMarketingCouponStruct> LJJIJIIJI;
    public String LJJIJIIJIL;
    public Long LJJIJIL;
    public String LJJIJL;
    public String LJJIJLIJ;
    public String LJJIL;
    public Long LJJIZ;
    public String LJJJ;
    public String LJJJI;
    public MarketingTool LJJJIL;
    public List<String> LJJJJ;
    public Boolean LJJJJI;
    public Boolean LJJJJIZL;
    public String LJJJJJ;
    public String LJJJJJL;
    public Long LJJJJL;
    public Long LJJJJLI;
    public String LJJJJLL;
    public Long LJJJJZ;
    public List<SearchMarketingCouponStruct> LJJJJZI;
    public RawMapStruct LJJJLIIL;
    public MarketingLabel LJJJLL;
    public String LJJJLZIJ;
    public SearchLifeServiceCoverConfig LJJJZ;
    public SearchCornerTag LJJL;
    public Boolean LJJLI;
    public SearchImageSinkTag LJJLIIIIJ;
    public String LJJLIIIJ;
    public String LJJLIIIJILLIZJL;
    public Integer LJJLIIIJJI;
    public Boolean LJJLIIIJJIZ;
    public String LJJLIIIJL;
    public String LJJLIIIJLJLI;
    public String LJJLIIIJLLLLLLLZ;
    public Boolean LJJLIIJ;
    public Long LJJLIL;
    public List<TextHighlightConfig> LJJLJ;
    public Boolean LJJLJLI;
    public List<PoiSpuTag> LJJLL;
    public PoiSpuTag LJJZ;
    public SearchSpuLiveInfo LJJZZI;
    public String LJJZZIII;
    public Integer LJL;
    public String LJLI;
    public Boolean LJLIIIL;
    public IntroducePrice LJLIIL;
    public ShelfMarketingLabel LJLIL;
    public Float LJLILLLLZI;
    public String LJLJI;
    public String LJLJJI;
    public LifeMerchantInfo LJLJJL;
    public Boolean LJLJJLL;
    public Boolean LJLJL;
    public Long LJLJLJ;
    public String LJLJLLL;
    public DepositServiceInfo LJLL;
    public String LJLLI;
    public GrowthPlayConfig LJLLILLLL;
    public Long LJLLJ;
    public Long LJLLL;
    public RawMapStruct LJLLLL;
    public List<RawMapStruct> LJLLLLLL;
    public List<PoiSpuTag> LJLZ;
    public PoiSpuTag LJZ;
    public PoiSpuTag LJZI;
    public RawMapStruct LJZL;
    public String LL;
    public List<PoiSpuTag> LLD;
    public Long LLF;
    public String LLFF;
    public SecKillExtra LLFFF;

    public static final class Companion {
        public final KSerializer<SearchSpuData> serializer() {
            return new KSerializer<SearchSpuData>() { // from class: X.1IsC
                public static final SerialDescriptor LIZIZ = SerialDescriptorsKt.buildClassSerialDescriptor$default("SearchSpuDataJsonSerializer", new SerialDescriptor[0], null, 4, null);

                @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
                public final SerialDescriptor getDescriptor() {
                    return LIZIZ;
                }

                public static void LIZ(JsonDecoder decoder, JsonObject jsonObj, SearchSpuData newObj) {
                    JsonPrimitive jsonPrimitive;
                    String content;
                    JsonPrimitive jsonPrimitive2;
                    String content2;
                    JsonPrimitive jsonPrimitive3;
                    String content3;
                    JsonPrimitive jsonPrimitive4;
                    String content4;
                    JsonPrimitive jsonPrimitive5;
                    String content5;
                    JsonPrimitive jsonPrimitive6;
                    String content6;
                    JsonPrimitive jsonPrimitive7;
                    String content7;
                    JsonPrimitive jsonPrimitive8;
                    String content8;
                    JsonPrimitive jsonPrimitive9;
                    String content9;
                    JsonPrimitive jsonPrimitive10;
                    String content10;
                    JsonPrimitive jsonPrimitive11;
                    String content11;
                    JsonPrimitive jsonPrimitive12;
                    String content12;
                    JsonPrimitive jsonPrimitive13;
                    String content13;
                    JsonPrimitive jsonPrimitive14;
                    String content14;
                    JsonPrimitive jsonPrimitive15;
                    String content15;
                    JsonPrimitive jsonPrimitive16;
                    String content16;
                    JsonPrimitive jsonPrimitive17;
                    String content17;
                    JsonPrimitive jsonPrimitive18;
                    String content18;
                    JsonPrimitive jsonPrimitive19;
                    String content19;
                    JsonPrimitive jsonPrimitive20;
                    String content20;
                    JsonPrimitive jsonPrimitive21;
                    String content21;
                    JsonPrimitive jsonPrimitive22;
                    String content22;
                    JsonPrimitive jsonPrimitive23;
                    String content23;
                    JsonPrimitive jsonPrimitive24;
                    String content24;
                    JsonPrimitive jsonPrimitive25;
                    String content25;
                    JsonPrimitive jsonPrimitive26;
                    String content26;
                    JsonPrimitive jsonPrimitive27;
                    String content27;
                    JsonPrimitive jsonPrimitive28;
                    String content28;
                    JsonPrimitive jsonPrimitive29;
                    String content29;
                    JsonPrimitive jsonPrimitive30;
                    String content30;
                    JsonPrimitive jsonPrimitive31;
                    String content31;
                    JsonPrimitive jsonPrimitive32;
                    String content32;
                    JsonPrimitive jsonPrimitive33;
                    String content33;
                    JsonPrimitive jsonPrimitive34;
                    String content34;
                    JsonPrimitive jsonPrimitive35;
                    String content35;
                    JsonPrimitive jsonPrimitive36;
                    String content36;
                    JsonPrimitive jsonPrimitive37;
                    String content37;
                    JsonPrimitive jsonPrimitive38;
                    String content38;
                    JsonPrimitive jsonPrimitive39;
                    String content39;
                    JsonPrimitive jsonPrimitive40;
                    String content40;
                    JsonPrimitive jsonPrimitive41;
                    String content41;
                    JsonPrimitive jsonPrimitive42;
                    String content42;
                    JsonPrimitive jsonPrimitive43;
                    String content43;
                    JsonPrimitive jsonPrimitive44;
                    String content44;
                    JsonPrimitive jsonPrimitive45;
                    String content45;
                    JsonPrimitive jsonPrimitive46;
                    String content46;
                    JsonPrimitive jsonPrimitive47;
                    String content47;
                    JsonPrimitive jsonPrimitive48;
                    String content48;
                    JsonPrimitive jsonPrimitive49;
                    String content49;
                    JsonPrimitive jsonPrimitive50;
                    String content50;
                    JsonPrimitive jsonPrimitive51;
                    String content51;
                    JsonPrimitive jsonPrimitive52;
                    String content52;
                    JsonPrimitive jsonPrimitive53;
                    String content53;
                    JsonPrimitive jsonPrimitive54;
                    String content54;
                    JsonPrimitive jsonPrimitive55;
                    String content55;
                    JsonPrimitive jsonPrimitive56;
                    String content56;
                    JsonPrimitive jsonPrimitive57;
                    String content57;
                    JsonPrimitive jsonPrimitive58;
                    String content58;
                    JsonPrimitive jsonPrimitive59;
                    String content59;
                    JsonPrimitive jsonPrimitive60;
                    String content60;
                    JsonPrimitive jsonPrimitive61;
                    String content61;
                    JsonPrimitive jsonPrimitive62;
                    String content62;
                    JsonPrimitive jsonPrimitive63;
                    String content63;
                    JsonPrimitive jsonPrimitive64;
                    String content64;
                    JsonPrimitive jsonPrimitive65;
                    String content65;
                    JsonPrimitive jsonPrimitive66;
                    String content66;
                    JsonPrimitive jsonPrimitive67;
                    String content67;
                    JsonPrimitive jsonPrimitive68;
                    String content68;
                    Intrinsics.checkNotNullParameter(decoder, "decoder");
                    Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
                    Intrinsics.checkNotNullParameter(newObj, "newObj");
                    JsonElement jsonElement = (JsonElement) jsonObj.get("spu_name");
                    if (jsonElement != null && (jsonPrimitive68 = JsonElementKt.getJsonPrimitive(jsonElement)) != null && (content68 = jsonPrimitive68.getContent()) != null) {
                        newObj.LLLLIILL(content68);
                    }
                    JsonElement jsonElement2 = (JsonElement) jsonObj.get("icon");
                    if (jsonElement2 != null && (jsonElement2 instanceof JsonObject)) {
                        Json json = decoder.getJson();
                        json.getSerializersModule();
                        newObj.LLILZIL((UrlModel) json.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement2));
                    }
                    JsonElement jsonElement3 = (JsonElement) jsonObj.get("price");
                    if (jsonElement3 != null && (jsonPrimitive67 = JsonElementKt.getJsonPrimitive(jsonElement3)) != null && (content67 = jsonPrimitive67.getContent()) != null) {
                        newObj.LLL(Long.valueOf(Long.parseLong(content67)));
                    }
                    JsonElement jsonElement4 = (JsonElement) jsonObj.get("spu_id");
                    if (jsonElement4 != null && (jsonPrimitive66 = JsonElementKt.getJsonPrimitive(jsonElement4)) != null && (content66 = jsonPrimitive66.getContent()) != null) {
                        newObj.LLLLIIL(content66);
                    }
                    JsonElement jsonElement5 = (JsonElement) jsonObj.get("origin_price");
                    if (jsonElement5 != null && (jsonPrimitive65 = JsonElementKt.getJsonPrimitive(jsonElement5)) != null && (content65 = jsonPrimitive65.getContent()) != null) {
                        newObj.LLJLLL(Long.valueOf(Long.parseLong(content65)));
                    }
                    JsonElement jsonElement6 = (JsonElement) jsonObj.get("cover");
                    if (jsonElement6 != null && (jsonElement6 instanceof JsonObject)) {
                        Json json2 = decoder.getJson();
                        json2.getSerializersModule();
                        newObj.LLIIII((UrlModel) json2.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement6));
                    }
                    JsonElement jsonElement7 = (JsonElement) jsonObj.get("discount_info");
                    if (jsonElement7 != null && (jsonPrimitive64 = JsonElementKt.getJsonPrimitive(jsonElement7)) != null && (content64 = jsonPrimitive64.getContent()) != null) {
                        newObj.LLIIL(content64);
                    }
                    JsonElement jsonElement8 = (JsonElement) jsonObj.get("sale_tags");
                    if (jsonElement8 != null && (jsonElement8 instanceof JsonArray)) {
                        Json json3 = decoder.getJson();
                        json3.getSerializersModule();
                        newObj.LLLILZJ((List) json3.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(PoiSpuTag.Companion.serializer())), jsonElement8));
                    }
                    JsonElement jsonElement9 = (JsonElement) jsonObj.get("sale_count");
                    if (jsonElement9 != null && (jsonPrimitive63 = JsonElementKt.getJsonPrimitive(jsonElement9)) != null && (content63 = jsonPrimitive63.getContent()) != null) {
                        newObj.LLLIILIL(Long.valueOf(Long.parseLong(content63)));
                    }
                    JsonElement jsonElement10 = (JsonElement) jsonObj.get("schema");
                    if (jsonElement10 != null && (jsonPrimitive62 = JsonElementKt.getJsonPrimitive(jsonElement10)) != null && (content62 = jsonPrimitive62.getContent()) != null) {
                        newObj.LLLILZLLLI(content62);
                    }
                    JsonElement jsonElement11 = (JsonElement) jsonObj.get("poi_count");
                    if (jsonElement11 != null && (jsonPrimitive61 = JsonElementKt.getJsonPrimitive(jsonElement11)) != null && (content61 = jsonPrimitive61.getContent()) != null) {
                        newObj.LLJZ(Long.valueOf(Long.parseLong(content61)));
                    }
                    JsonElement jsonElement12 = (JsonElement) jsonObj.get("shop_info");
                    if (jsonElement12 != null && (jsonPrimitive60 = JsonElementKt.getJsonPrimitive(jsonElement12)) != null && (content60 = jsonPrimitive60.getContent()) != null) {
                        newObj.LLLL(content60);
                    }
                    JsonElement jsonElement13 = (JsonElement) jsonObj.get("distance");
                    if (jsonElement13 != null && (jsonPrimitive59 = JsonElementKt.getJsonPrimitive(jsonElement13)) != null && (content59 = jsonPrimitive59.getContent()) != null) {
                        newObj.LLIIZ(content59);
                    }
                    JsonElement jsonElement14 = (JsonElement) jsonObj.get("customer_name");
                    if (jsonElement14 != null && (jsonPrimitive58 = JsonElementKt.getJsonPrimitive(jsonElement14)) != null && (content58 = jsonPrimitive58.getContent()) != null) {
                        newObj.LLIIIJ(content58);
                    }
                    JsonElement jsonElement15 = (JsonElement) jsonObj.get("marketing_tag_url");
                    if (jsonElement15 != null && (jsonPrimitive57 = JsonElementKt.getJsonPrimitive(jsonElement15)) != null && (content57 = jsonPrimitive57.getContent()) != null) {
                        newObj.LLJJJJLIIL(content57);
                    }
                    JsonElement jsonElement16 = (JsonElement) jsonObj.get("price_description");
                    if (jsonElement16 != null && (jsonPrimitive56 = JsonElementKt.getJsonPrimitive(jsonElement16)) != null && (content56 = jsonPrimitive56.getContent()) != null) {
                        newObj.LLLFF(content56);
                    }
                    JsonElement jsonElement17 = (JsonElement) jsonObj.get("origin_display_price");
                    if (jsonElement17 != null && (jsonPrimitive55 = JsonElementKt.getJsonPrimitive(jsonElement17)) != null && (content55 = jsonPrimitive55.getContent()) != null) {
                        newObj.LLJLLIL(content55);
                    }
                    JsonElement jsonElement18 = (JsonElement) jsonObj.get("sale_count_description");
                    if (jsonElement18 != null && (jsonPrimitive54 = JsonElementKt.getJsonPrimitive(jsonElement18)) != null && (content54 = jsonPrimitive54.getContent()) != null) {
                        newObj.LLLIL(content54);
                    }
                    JsonElement jsonElement19 = (JsonElement) jsonObj.get("display_price");
                    if (jsonElement19 != null && (jsonPrimitive53 = JsonElementKt.getJsonPrimitive(jsonElement19)) != null && (content53 = jsonPrimitive53.getContent()) != null) {
                        newObj.LLIILZL(content53);
                    }
                    JsonElement jsonElement20 = (JsonElement) jsonObj.get("tab_id");
                    if (jsonElement20 != null && (jsonPrimitive52 = JsonElementKt.getJsonPrimitive(jsonElement20)) != null && (content52 = jsonPrimitive52.getContent()) != null) {
                        newObj.LLLLLILLIL(Long.valueOf(Long.parseLong(content52)));
                    }
                    JsonElement jsonElement21 = (JsonElement) jsonObj.get("activity_ids");
                    if (jsonElement21 != null && (jsonElement21 instanceof JsonArray)) {
                        Json json4 = decoder.getJson();
                        json4.getSerializersModule();
                        newObj.LLF((List) json4.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(StringSerializer.INSTANCE)), jsonElement21));
                    }
                    JsonElement jsonElement22 = (JsonElement) jsonObj.get("delivery_text");
                    if (jsonElement22 != null && (jsonPrimitive51 = JsonElementKt.getJsonPrimitive(jsonElement22)) != null && (content51 = jsonPrimitive51.getContent()) != null) {
                        newObj.LLIIIZ(content51);
                    }
                    JsonElement jsonElement23 = (JsonElement) jsonObj.get("price_suffix");
                    if (jsonElement23 != null && (jsonPrimitive50 = JsonElementKt.getJsonPrimitive(jsonElement23)) != null && (content50 = jsonPrimitive50.getContent()) != null) {
                        newObj.LLLFFI(content50);
                    }
                    JsonElement jsonElement24 = (JsonElement) jsonObj.get("spu_type");
                    if (jsonElement24 != null && (jsonPrimitive49 = JsonElementKt.getJsonPrimitive(jsonElement24)) != null && (content49 = jsonPrimitive49.getContent()) != null) {
                        newObj.LLLLJI(Long.valueOf(Long.parseLong(content49)));
                    }
                    JsonElement jsonElement25 = (JsonElement) jsonObj.get("schema_entry_type");
                    if (jsonElement25 != null && (jsonPrimitive48 = JsonElementKt.getJsonPrimitive(jsonElement25)) != null && (content48 = jsonPrimitive48.getContent()) != null) {
                        newObj.LLLIZZ(Long.valueOf(Long.parseLong(content48)));
                    }
                    JsonElement jsonElement26 = (JsonElement) jsonObj.get("food_main_dish");
                    if (jsonElement26 != null && (jsonPrimitive47 = JsonElementKt.getJsonPrimitive(jsonElement26)) != null && (content47 = jsonPrimitive47.getContent()) != null) {
                        newObj.LLILII(content47);
                    }
                    JsonElement jsonElement27 = (JsonElement) jsonObj.get("product_notice");
                    if (jsonElement27 != null && (jsonPrimitive46 = JsonElementKt.getJsonPrimitive(jsonElement27)) != null && (content46 = jsonPrimitive46.getContent()) != null) {
                        newObj.LLLFZ(content46);
                    }
                    JsonElement jsonElement28 = (JsonElement) jsonObj.get("lading_page_schema");
                    if (jsonElement28 != null && (jsonPrimitive45 = JsonElementKt.getJsonPrimitive(jsonElement28)) != null && (content45 = jsonPrimitive45.getContent()) != null) {
                        newObj.LLJ(content45);
                    }
                    JsonElement jsonElement29 = (JsonElement) jsonObj.get("is_instant_buy");
                    if (jsonElement29 != null && (jsonPrimitive44 = JsonElementKt.getJsonPrimitive(jsonElement29)) != null && (content44 = jsonPrimitive44.getContent()) != null) {
                        newObj.LLLLLLLLLL(Boolean.valueOf(Boolean.parseBoolean(content44)));
                    }
                    JsonElement jsonElement30 = (JsonElement) jsonObj.get("origin_cover");
                    if (jsonElement30 != null && (jsonElement30 instanceof JsonObject)) {
                        Json json5 = decoder.getJson();
                        json5.getSerializersModule();
                        newObj.LLJLL((UrlModel) json5.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement30));
                    }
                    JsonElement jsonElement31 = (JsonElement) jsonObj.get("spu_activity_struct");
                    if (jsonElement31 != null && (jsonElement31 instanceof JsonObject)) {
                        Json json6 = decoder.getJson();
                        json6.getSerializersModule();
                        newObj.LLLLII((SpuActivityStruct) json6.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SpuActivityStruct.Companion.serializer()), jsonElement31));
                    }
                    JsonElement jsonElement32 = (JsonElement) jsonObj.get("marketing_coupon");
                    if (jsonElement32 != null && (jsonElement32 instanceof JsonObject)) {
                        Json json7 = decoder.getJson();
                        json7.getSerializersModule();
                        newObj.LLJJIII((SearchMarketingCouponStruct) json7.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SearchMarketingCouponStruct.Companion.serializer()), jsonElement32));
                    }
                    JsonElement jsonElement33 = (JsonElement) jsonObj.get("spu_enhance_info");
                    if (jsonElement33 != null && (jsonElement33 instanceof JsonObject)) {
                        Json json8 = decoder.getJson();
                        json8.getSerializersModule();
                        newObj.LLLLIIIILLL((SpuEnhanceInfo) json8.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SpuEnhanceInfo.Companion.serializer()), jsonElement33));
                    }
                    JsonElement jsonElement34 = (JsonElement) jsonObj.get("marketing_coupon_list");
                    if (jsonElement34 != null && (jsonElement34 instanceof JsonArray)) {
                        Json json9 = decoder.getJson();
                        json9.getSerializersModule();
                        newObj.LLJJIJI((List) json9.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(SearchMarketingCouponStruct.Companion.serializer())), jsonElement34));
                    }
                    JsonElement jsonElement35 = (JsonElement) jsonObj.get("reach_btn_text");
                    if (jsonElement35 != null && (jsonPrimitive43 = JsonElementKt.getJsonPrimitive(jsonElement35)) != null && (content43 = jsonPrimitive43.getContent()) != null) {
                        newObj.LLLIIII(content43);
                    }
                    JsonElement jsonElement36 = (JsonElement) jsonObj.get("marketing_info_style");
                    if (jsonElement36 != null && (jsonPrimitive42 = JsonElementKt.getJsonPrimitive(jsonElement36)) != null && (content42 = jsonPrimitive42.getContent()) != null) {
                        newObj.LLJJJIL(Long.valueOf(Long.parseLong(content42)));
                    }
                    JsonElement jsonElement37 = (JsonElement) jsonObj.get("marketing_summary");
                    if (jsonElement37 != null && (jsonPrimitive41 = JsonElementKt.getJsonPrimitive(jsonElement37)) != null && (content41 = jsonPrimitive41.getContent()) != null) {
                        newObj.LLJJJJJIL(content41);
                    }
                    JsonElement jsonElement38 = (JsonElement) jsonObj.get("marketing_amount_text");
                    if (jsonElement38 != null && (jsonPrimitive40 = JsonElementKt.getJsonPrimitive(jsonElement38)) != null && (content40 = jsonPrimitive40.getContent()) != null) {
                        newObj.LLJJI(content40);
                    }
                    JsonElement jsonElement39 = (JsonElement) jsonObj.get("discount_amount_text");
                    if (jsonElement39 != null && (jsonPrimitive39 = JsonElementKt.getJsonPrimitive(jsonElement39)) != null && (content39 = jsonPrimitive39.getContent()) != null) {
                        newObj.LLIIJLIL(content39);
                    }
                    JsonElement jsonElement40 = (JsonElement) jsonObj.get("member_marketing_type");
                    if (jsonElement40 != null && (jsonPrimitive38 = JsonElementKt.getJsonPrimitive(jsonElement40)) != null && (content38 = jsonPrimitive38.getContent()) != null) {
                        newObj.LLJJLIIIJLLLLLLLZ(Long.valueOf(Long.parseLong(content38)));
                    }
                    JsonElement jsonElement41 = (JsonElement) jsonObj.get("marketing_degraded_summary");
                    if (jsonElement41 != null && (jsonPrimitive37 = JsonElementKt.getJsonPrimitive(jsonElement41)) != null && (content37 = jsonPrimitive37.getContent()) != null) {
                        newObj.LLJJJ(content37);
                    }
                    JsonElement jsonElement42 = (JsonElement) jsonObj.get("marketing_degraded_amount_text");
                    if (jsonElement42 != null && (jsonPrimitive36 = JsonElementKt.getJsonPrimitive(jsonElement42)) != null && (content36 = jsonPrimitive36.getContent()) != null) {
                        newObj.LLJJIJIIJIL(content36);
                    }
                    JsonElement jsonElement43 = (JsonElement) jsonObj.get("best_mkt_tool");
                    if (jsonElement43 != null && (jsonElement43 instanceof JsonObject)) {
                        Json json10 = decoder.getJson();
                        json10.getSerializersModule();
                        newObj.LLFZ((MarketingTool) json10.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MarketingTool.Companion.serializer()), jsonElement43));
                    }
                    JsonElement jsonElement44 = (JsonElement) jsonObj.get("live_tags");
                    if (jsonElement44 != null && (jsonElement44 instanceof JsonArray)) {
                        Json json11 = decoder.getJson();
                        json11.getSerializersModule();
                        newObj.LLJJ((List) json11.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(StringSerializer.INSTANCE)), jsonElement44));
                    }
                    JsonElement jsonElement45 = (JsonElement) jsonObj.get("only_live_channel");
                    if (jsonElement45 != null && (jsonPrimitive35 = JsonElementKt.getJsonPrimitive(jsonElement45)) != null && (content35 = jsonPrimitive35.getContent()) != null) {
                        newObj.LLJLILLLLZIIL(Boolean.valueOf(Boolean.parseBoolean(content35)));
                    }
                    JsonElement jsonElement46 = (JsonElement) jsonObj.get("is_live_spu");
                    if (jsonElement46 != null && (jsonPrimitive34 = JsonElementKt.getJsonPrimitive(jsonElement46)) != null && (content34 = jsonPrimitive34.getContent()) != null) {
                        newObj.LLLLLLLZIL(Boolean.valueOf(Boolean.parseBoolean(content34)));
                    }
                    JsonElement jsonElement47 = (JsonElement) jsonObj.get("left_tag_image_url");
                    if (jsonElement47 != null && (jsonPrimitive33 = JsonElementKt.getJsonPrimitive(jsonElement47)) != null && (content33 = jsonPrimitive33.getContent()) != null) {
                        newObj.LLJIJIL(content33);
                    }
                    JsonElement jsonElement48 = (JsonElement) jsonObj.get("left_title_tag");
                    if (jsonElement48 != null && (jsonPrimitive32 = JsonElementKt.getJsonPrimitive(jsonElement48)) != null && (content32 = jsonPrimitive32.getContent()) != null) {
                        newObj.LLJILJIL(content32);
                    }
                    JsonElement jsonElement49 = (JsonElement) jsonObj.get("marketing_degraded_style");
                    if (jsonElement49 != null && (jsonPrimitive31 = JsonElementKt.getJsonPrimitive(jsonElement49)) != null && (content31 = jsonPrimitive31.getContent()) != null) {
                        newObj.LLJJIJIL(Long.valueOf(Long.parseLong(content31)));
                    }
                    JsonElement jsonElement50 = (JsonElement) jsonObj.get("stock");
                    if (jsonElement50 != null && (jsonPrimitive30 = JsonElementKt.getJsonPrimitive(jsonElement50)) != null && (content30 = jsonPrimitive30.getContent()) != null) {
                        newObj.LLLLL(Long.valueOf(Long.parseLong(content30)));
                    }
                    JsonElement jsonElement51 = (JsonElement) jsonObj.get("mspu_id");
                    if (jsonElement51 != null && (jsonPrimitive29 = JsonElementKt.getJsonPrimitive(jsonElement51)) != null && (content29 = jsonPrimitive29.getContent()) != null) {
                        newObj.LLJLIL(content29);
                    }
                    JsonElement jsonElement52 = (JsonElement) jsonObj.get("hotel_apply_night");
                    if (jsonElement52 != null && (jsonPrimitive28 = JsonElementKt.getJsonPrimitive(jsonElement52)) != null && (content28 = jsonPrimitive28.getContent()) != null) {
                        newObj.LLILLL(Long.valueOf(Long.parseLong(content28)));
                    }
                    JsonElement jsonElement53 = (JsonElement) jsonObj.get("banner_candidate_coupon_list");
                    if (jsonElement53 != null && (jsonElement53 instanceof JsonArray)) {
                        Json json12 = decoder.getJson();
                        json12.getSerializersModule();
                        newObj.LLFFF((List) json12.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(SearchMarketingCouponStruct.Companion.serializer())), jsonElement53));
                    }
                    JsonElement jsonElement54 = (JsonElement) jsonObj.get("dcm_info");
                    if (jsonElement54 != null && (jsonElement54 instanceof JsonObject)) {
                        Json json13 = decoder.getJson();
                        json13.getSerializersModule();
                        newObj.LLIIIL((RawMapStruct) json13.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RawMapStruct.Companion.serializer()), jsonElement54));
                    }
                    JsonElement jsonElement55 = (JsonElement) jsonObj.get("marketing_label");
                    if (jsonElement55 != null && (jsonElement55 instanceof JsonObject)) {
                        Json json14 = decoder.getJson();
                        json14.getSerializersModule();
                        newObj.LLJJJJ((MarketingLabel) json14.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MarketingLabel.Companion.serializer()), jsonElement55));
                    }
                    JsonElement jsonElement56 = (JsonElement) jsonObj.get("reach_btn_text_after_draw");
                    if (jsonElement56 != null && (jsonPrimitive27 = JsonElementKt.getJsonPrimitive(jsonElement56)) != null && (content27 = jsonPrimitive27.getContent()) != null) {
                        newObj.LLLIIIIL(content27);
                    }
                    JsonElement jsonElement57 = (JsonElement) jsonObj.get("cover_config");
                    if (jsonElement57 != null && (jsonElement57 instanceof JsonObject)) {
                        Json json15 = decoder.getJson();
                        json15.getSerializersModule();
                        newObj.LLIIIILZ((SearchLifeServiceCoverConfig) json15.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SearchLifeServiceCoverConfig.Companion.serializer()), jsonElement57));
                    }
                    JsonElement jsonElement58 = (JsonElement) jsonObj.get("corner_mark_text_l_t");
                    if (jsonElement58 != null && (jsonElement58 instanceof JsonObject)) {
                        Json json16 = decoder.getJson();
                        json16.getSerializersModule();
                        newObj.LLII((SearchCornerTag) json16.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SearchCornerTag.Companion.serializer()), jsonElement58));
                    }
                    JsonElement jsonElement59 = (JsonElement) jsonObj.get("spu_struct_optimize");
                    if (jsonElement59 != null && (jsonPrimitive26 = JsonElementKt.getJsonPrimitive(jsonElement59)) != null && (content26 = jsonPrimitive26.getContent()) != null) {
                        newObj.LLLLJ(Boolean.valueOf(Boolean.parseBoolean(content26)));
                    }
                    JsonElement jsonElement60 = (JsonElement) jsonObj.get("image_sink_tag");
                    if (jsonElement60 != null && (jsonElement60 instanceof JsonObject)) {
                        Json json17 = decoder.getJson();
                        json17.getSerializersModule();
                        newObj.LLIZ((SearchImageSinkTag) json17.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SearchImageSinkTag.Companion.serializer()), jsonElement60));
                    }
                    JsonElement jsonElement61 = (JsonElement) jsonObj.get("spu_short_name");
                    if (jsonElement61 != null && (jsonPrimitive25 = JsonElementKt.getJsonPrimitive(jsonElement61)) != null && (content25 = jsonPrimitive25.getContent()) != null) {
                        newObj.LLLLILI(content25);
                    }
                    JsonElement jsonElement62 = (JsonElement) jsonObj.get("spu_name_type");
                    if (jsonElement62 != null && (jsonPrimitive24 = JsonElementKt.getJsonPrimitive(jsonElement62)) != null && (content24 = jsonPrimitive24.getContent()) != null) {
                        newObj.LLLLIILLL(content24);
                    }
                    JsonElement jsonElement63 = (JsonElement) jsonObj.get("is_delivery_order");
                    if (jsonElement63 != null && (jsonPrimitive23 = JsonElementKt.getJsonPrimitive(jsonElement63)) != null && (content23 = jsonPrimitive23.getContent()) != null) {
                        newObj.LLLLLLJ(Integer.valueOf(Integer.parseInt(content23)));
                    }
                    JsonElement jsonElement64 = (JsonElement) jsonObj.get("is_hotel_hourly_room");
                    if (jsonElement64 != null && (jsonPrimitive22 = JsonElementKt.getJsonPrimitive(jsonElement64)) != null && (content22 = jsonPrimitive22.getContent()) != null) {
                        newObj.LLLLLLLLL(Boolean.valueOf(Boolean.parseBoolean(content22)));
                    }
                    JsonElement jsonElement65 = (JsonElement) jsonObj.get("image_left_top_text");
                    if (jsonElement65 != null && (jsonPrimitive21 = JsonElementKt.getJsonPrimitive(jsonElement65)) != null && (content21 = jsonPrimitive21.getContent()) != null) {
                        newObj.LLILZLL(content21);
                    }
                    JsonElement jsonElement66 = (JsonElement) jsonObj.get("track_params");
                    if (jsonElement66 != null && (jsonPrimitive20 = JsonElementKt.getJsonPrimitive(jsonElement66)) != null && (content20 = jsonPrimitive20.getContent()) != null) {
                        newObj.LLLLLL(content20);
                    }
                    JsonElement jsonElement67 = (JsonElement) jsonObj.get("selling_info");
                    if (jsonElement67 != null && (jsonPrimitive19 = JsonElementKt.getJsonPrimitive(jsonElement67)) != null && (content19 = jsonPrimitive19.getContent()) != null) {
                        newObj.LLLJ(content19);
                    }
                    JsonElement jsonElement68 = (JsonElement) jsonObj.get("hide_reach_btn");
                    if (jsonElement68 != null && (jsonPrimitive18 = JsonElementKt.getJsonPrimitive(jsonElement68)) != null && (content18 = jsonPrimitive18.getContent()) != null) {
                        newObj.LLILLIZIL(Boolean.valueOf(Boolean.parseBoolean(content18)));
                    }
                    JsonElement jsonElement69 = (JsonElement) jsonObj.get("rank");
                    if (jsonElement69 != null && (jsonPrimitive17 = JsonElementKt.getJsonPrimitive(jsonElement69)) != null && (content17 = jsonPrimitive17.getContent()) != null) {
                        newObj.LLLII(Long.valueOf(Long.parseLong(content17)));
                    }
                    JsonElement jsonElement70 = (JsonElement) jsonObj.get("title_highlight_conf");
                    if (jsonElement70 != null && (jsonElement70 instanceof JsonArray)) {
                        Json json18 = decoder.getJson();
                        json18.getSerializersModule();
                        newObj.LLLLLJLJLL((List) json18.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(TextHighlightConfig.Companion.serializer())), jsonElement70));
                    }
                    JsonElement jsonElement71 = (JsonElement) jsonObj.get("is_clue");
                    if (jsonElement71 != null && (jsonPrimitive16 = JsonElementKt.getJsonPrimitive(jsonElement71)) != null && (content16 = jsonPrimitive16.getContent()) != null) {
                        newObj.LLLLLLIL(Boolean.valueOf(Boolean.parseBoolean(content16)));
                    }
                    JsonElement jsonElement72 = (JsonElement) jsonObj.get("benefit_tags");
                    if (jsonElement72 != null && (jsonElement72 instanceof JsonArray)) {
                        Json json19 = decoder.getJson();
                        json19.getSerializersModule();
                        newObj.LLFII((List) json19.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(PoiSpuTag.Companion.serializer())), jsonElement72));
                    }
                    JsonElement jsonElement73 = (JsonElement) jsonObj.get("hotel_calendar_tag");
                    if (jsonElement73 != null && (jsonElement73 instanceof JsonObject)) {
                        Json json20 = decoder.getJson();
                        json20.getSerializersModule();
                        newObj.LLILZ((PoiSpuTag) json20.decodeFromJsonElement(BuiltinSerializersKt.getNullable(PoiSpuTag.Companion.serializer()), jsonElement73));
                    }
                    JsonElement jsonElement74 = (JsonElement) jsonObj.get("live_info");
                    if (jsonElement74 != null && (jsonElement74 instanceof JsonObject)) {
                        Json json21 = decoder.getJson();
                        json21.getSerializersModule();
                        newObj.LLJILLL((SearchSpuLiveInfo) json21.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SearchSpuLiveInfo.Companion.serializer()), jsonElement74));
                    }
                    JsonElement jsonElement75 = (JsonElement) jsonObj.get("activity_marketing_tag_text");
                    if (jsonElement75 != null && (jsonPrimitive15 = JsonElementKt.getJsonPrimitive(jsonElement75)) != null && (content15 = jsonPrimitive15.getContent()) != null) {
                        newObj.LLFF(content15);
                    }
                    JsonElement jsonElement76 = (JsonElement) jsonObj.get("discount_info_display_style");
                    if (jsonElement76 != null && (jsonPrimitive14 = JsonElementKt.getJsonPrimitive(jsonElement76)) != null && (content14 = jsonPrimitive14.getContent()) != null) {
                        newObj.LLIILII(Integer.valueOf(Integer.parseInt(content14)));
                    }
                    JsonElement jsonElement77 = (JsonElement) jsonObj.get("launch_tag_id");
                    if (jsonElement77 != null && (jsonPrimitive13 = JsonElementKt.getJsonPrimitive(jsonElement77)) != null && (content13 = jsonPrimitive13.getContent()) != null) {
                        newObj.LLJI(content13);
                    }
                    JsonElement jsonElement78 = (JsonElement) jsonObj.get("is_ecom_instant");
                    if (jsonElement78 != null && (jsonPrimitive12 = JsonElementKt.getJsonPrimitive(jsonElement78)) != null && (content12 = jsonPrimitive12.getContent()) != null) {
                        newObj.LLLLLLL(Boolean.valueOf(Boolean.parseBoolean(content12)));
                    }
                    JsonElement jsonElement79 = (JsonElement) jsonObj.get("introduce_price");
                    if (jsonElement79 != null && (jsonElement79 instanceof JsonObject)) {
                        Json json22 = decoder.getJson();
                        json22.getSerializersModule();
                        newObj.LLIZLLLIL((IntroducePrice) json22.decodeFromJsonElement(BuiltinSerializersKt.getNullable(IntroducePrice.Companion.serializer()), jsonElement79));
                    }
                    JsonElement jsonElement80 = (JsonElement) jsonObj.get("shelf_mkt_label");
                    if (jsonElement80 != null && (jsonElement80 instanceof JsonObject)) {
                        Json json23 = decoder.getJson();
                        json23.getSerializersModule();
                        newObj.LLLJL((ShelfMarketingLabel) json23.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ShelfMarketingLabel.Companion.serializer()), jsonElement80));
                    }
                    JsonElement jsonElement81 = (JsonElement) jsonObj.get("positive_rate_cnt");
                    if (jsonElement81 != null && (jsonPrimitive11 = JsonElementKt.getJsonPrimitive(jsonElement81)) != null && (content11 = jsonPrimitive11.getContent()) != null) {
                        newObj.LLJZIJLIL(Float.valueOf(Float.parseFloat(content11)));
                    }
                    JsonElement jsonElement82 = (JsonElement) jsonObj.get("tag_impr");
                    if (jsonElement82 != null && (jsonPrimitive10 = JsonElementKt.getJsonPrimitive(jsonElement82)) != null && (content10 = jsonPrimitive10.getContent()) != null) {
                        newObj.LLLLLJIL(content10);
                    }
                    JsonElement jsonElement83 = (JsonElement) jsonObj.get("marketing_tools");
                    if (jsonElement83 != null && (jsonPrimitive9 = JsonElementKt.getJsonPrimitive(jsonElement83)) != null && (content9 = jsonPrimitive9.getContent()) != null) {
                        newObj.LLJJL(content9);
                    }
                    JsonElement jsonElement84 = (JsonElement) jsonObj.get("merchant_info");
                    if (jsonElement84 != null && (jsonElement84 instanceof JsonObject)) {
                        Json json24 = decoder.getJson();
                        json24.getSerializersModule();
                        newObj.LLJL((LifeMerchantInfo) json24.decodeFromJsonElement(BuiltinSerializersKt.getNullable(LifeMerchantInfo.Companion.serializer()), jsonElement84));
                    }
                    JsonElement jsonElement85 = (JsonElement) jsonObj.get("is_mix_benefit_spu");
                    if (jsonElement85 != null && (jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement85)) != null && (content8 = jsonPrimitive8.getContent()) != null) {
                        newObj.LLLLLLZ(Boolean.valueOf(Boolean.parseBoolean(content8)));
                    }
                    JsonElement jsonElement86 = (JsonElement) jsonObj.get("has_strong_btn");
                    if (jsonElement86 != null && (jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement86)) != null && (content7 = jsonPrimitive7.getContent()) != null) {
                        newObj.LLILL(Boolean.valueOf(Boolean.parseBoolean(content7)));
                    }
                    JsonElement jsonElement87 = (JsonElement) jsonObj.get("strong_btn_style");
                    if (jsonElement87 != null && (jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement87)) != null && (content6 = jsonPrimitive6.getContent()) != null) {
                        newObj.LLLLLIL(Long.valueOf(Long.parseLong(content6)));
                    }
                    JsonElement jsonElement88 = (JsonElement) jsonObj.get("bg_color_style");
                    if (jsonElement88 != null && (jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement88)) != null && (content5 = jsonPrimitive5.getContent()) != null) {
                        newObj.LLI(content5);
                    }
                    JsonElement jsonElement89 = (JsonElement) jsonObj.get("deposit_service_info");
                    if (jsonElement89 != null && (jsonElement89 instanceof JsonObject)) {
                        Json json25 = decoder.getJson();
                        json25.getSerializersModule();
                        newObj.LLIIJI((DepositServiceInfo) json25.decodeFromJsonElement(BuiltinSerializersKt.getNullable(DepositServiceInfo.Companion.serializer()), jsonElement89));
                    }
                    JsonElement jsonElement90 = (JsonElement) jsonObj.get("brand_name");
                    if (jsonElement90 != null && (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement90)) != null && (content4 = jsonPrimitive4.getContent()) != null) {
                        newObj.LLIFFJFJJ(content4);
                    }
                    JsonElement jsonElement91 = (JsonElement) jsonObj.get("growth_play_config");
                    if (jsonElement91 != null && (jsonElement91 instanceof JsonObject)) {
                        Json json26 = decoder.getJson();
                        json26.getSerializersModule();
                        newObj.LLILIL((GrowthPlayConfig) json26.decodeFromJsonElement(BuiltinSerializersKt.getNullable(GrowthPlayConfig.Companion.serializer()), jsonElement91));
                    }
                    JsonElement jsonElement92 = (JsonElement) jsonObj.get("price_area_strong");
                    if (jsonElement92 != null && (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement92)) != null && (content3 = jsonPrimitive3.getContent()) != null) {
                        newObj.LLLF(Long.valueOf(Long.parseLong(content3)));
                    }
                    JsonElement jsonElement93 = (JsonElement) jsonObj.get("reach_button_strong");
                    if (jsonElement93 != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement93)) != null && (content2 = jsonPrimitive2.getContent()) != null) {
                        newObj.LLLIIIL(Long.valueOf(Long.parseLong(content2)));
                    }
                    JsonElement jsonElement94 = (JsonElement) jsonObj.get("spu_region");
                    if (jsonElement94 != null && (jsonElement94 instanceof JsonObject)) {
                        Json json27 = decoder.getJson();
                        json27.getSerializersModule();
                        newObj.LLLLIL((RawMapStruct) json27.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RawMapStruct.Companion.serializer()), jsonElement94));
                    }
                    JsonElement jsonElement95 = (JsonElement) jsonObj.get("life_track_params");
                    if (jsonElement95 != null && (jsonElement95 instanceof JsonArray)) {
                        Json json28 = decoder.getJson();
                        json28.getSerializersModule();
                        newObj.LLJILJILJ((List) json28.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(RawMapStruct.Companion.serializer())), jsonElement95));
                    }
                    JsonElement jsonElement96 = (JsonElement) jsonObj.get("sale_popularity");
                    if (jsonElement96 != null && (jsonElement96 instanceof JsonArray)) {
                        Json json29 = decoder.getJson();
                        json29.getSerializersModule();
                        newObj.LLLILZ((List) json29.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(PoiSpuTag.Companion.serializer())), jsonElement96));
                    }
                    JsonElement jsonElement97 = (JsonElement) jsonObj.get("expert_recommend");
                    if (jsonElement97 != null && (jsonElement97 instanceof JsonObject)) {
                        Json json30 = decoder.getJson();
                        json30.getSerializersModule();
                        newObj.LLIL((PoiSpuTag) json30.decodeFromJsonElement(BuiltinSerializersKt.getNullable(PoiSpuTag.Companion.serializer()), jsonElement97));
                    }
                    JsonElement jsonElement98 = (JsonElement) jsonObj.get("recommend_dish");
                    if (jsonElement98 != null && (jsonElement98 instanceof JsonObject)) {
                        Json json31 = decoder.getJson();
                        json31.getSerializersModule();
                        newObj.LLLIIL((PoiSpuTag) json31.decodeFromJsonElement(BuiltinSerializersKt.getNullable(PoiSpuTag.Companion.serializer()), jsonElement98));
                    }
                    JsonElement jsonElement99 = (JsonElement) jsonObj.get("product_point");
                    if (jsonElement99 != null && (jsonElement99 instanceof JsonObject)) {
                        Json json32 = decoder.getJson();
                        json32.getSerializersModule();
                        newObj.LLLI((RawMapStruct) json32.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RawMapStruct.Companion.serializer()), jsonElement99));
                    }
                    JsonElement jsonElement100 = (JsonElement) jsonObj.get("highlight_info");
                    if (jsonElement100 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement100)) != null && (content = jsonPrimitive.getContent()) != null) {
                        newObj.LLILLJJLI(content);
                    }
                    JsonElement jsonElement101 = (JsonElement) jsonObj.get("service_guarantee");
                    if (jsonElement101 != null && (jsonElement101 instanceof JsonArray)) {
                        Json json33 = decoder.getJson();
                        json33.getSerializersModule();
                        newObj.LLLJIL((List) json33.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(PoiSpuTag.Companion.serializer())), jsonElement101));
                    }
                }

                @Override // kotlinx.serialization.SerializationStrategy
                public final void serialize(Encoder encoder, Object obj) {
                    SearchSpuData value = (SearchSpuData) obj;
                    Intrinsics.checkNotNullParameter(encoder, "encoder");
                    Intrinsics.checkNotNullParameter(value, "value");
                    JsonEncoder jsonEncoder = (JsonEncoder) encoder;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Intrinsics.checkNotNullParameter(jsonEncoder, "jsonEncoder");
                    String strLJLJJI = value.LJLJJI();
                    if (strLJLJJI != null) {
                        Json json = jsonEncoder.getJson();
                        json.getSerializersModule();
                        linkedHashMap.put("spu_name", json.encodeToJsonElement(StringSerializer.INSTANCE, strLJLJJI));
                    }
                    UrlModel urlModelLJJIII = value.LJJIII();
                    if (urlModelLJJIII != null) {
                        Json json2 = jsonEncoder.getJson();
                        json2.getSerializersModule();
                        linkedHashMap.put("icon", json2.encodeToJsonElement(C0E83.LIZLLL, urlModelLJJIII));
                    }
                    Long lLJJLI = value.LJJLI();
                    if (lLJJLI != null) {
                        long jLongValue = lLJJLI.longValue();
                        Json json3 = jsonEncoder.getJson();
                        Long lValueOf = Long.valueOf(jLongValue);
                        json3.getSerializersModule();
                        linkedHashMap.put("price", json3.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf));
                    }
                    String strLJLJI = value.LJLJI();
                    if (strLJLJI != null) {
                        Json json4 = jsonEncoder.getJson();
                        json4.getSerializersModule();
                        linkedHashMap.put("spu_id", json4.encodeToJsonElement(StringSerializer.INSTANCE, strLJLJI));
                    }
                    Long lLJJJLZIJ = value.LJJJLZIJ();
                    if (lLJJJLZIJ != null) {
                        long jLongValue2 = lLJJJLZIJ.longValue();
                        Json json5 = jsonEncoder.getJson();
                        Long lValueOf2 = Long.valueOf(jLongValue2);
                        json5.getSerializersModule();
                        linkedHashMap.put("origin_price", json5.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf2));
                    }
                    UrlModel urlModelLJIIIIZZ = value.LJIIIIZZ();
                    if (urlModelLJIIIIZZ != null) {
                        Json json6 = jsonEncoder.getJson();
                        json6.getSerializersModule();
                        linkedHashMap.put("cover", json6.encodeToJsonElement(C0E83.LIZLLL, urlModelLJIIIIZZ));
                    }
                    String strLJIILL = value.LJIILL();
                    if (strLJIILL != null) {
                        Json json7 = jsonEncoder.getJson();
                        json7.getSerializersModule();
                        linkedHashMap.put("discount_info", json7.encodeToJsonElement(StringSerializer.INSTANCE, strLJIILL));
                    }
                    List<PoiSpuTag> listLJJZ = value.LJJZ();
                    if (listLJJZ != null) {
                        Json json8 = jsonEncoder.getJson();
                        json8.getSerializersModule();
                        linkedHashMap.put("sale_tags", json8.encodeToJsonElement(new ArrayListSerializer(PoiSpuTag.Companion.serializer()), listLJJZ));
                    }
                    Long lLJJLJ = value.LJJLJ();
                    if (lLJJLJ != null) {
                        long jLongValue3 = lLJJLJ.longValue();
                        Json json9 = jsonEncoder.getJson();
                        Long lValueOf3 = Long.valueOf(jLongValue3);
                        json9.getSerializersModule();
                        linkedHashMap.put("sale_count", json9.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf3));
                    }
                    String strLJJZZI = value.LJJZZI();
                    if (strLJJZZI != null) {
                        Json json10 = jsonEncoder.getJson();
                        json10.getSerializersModule();
                        linkedHashMap.put("schema", json10.encodeToJsonElement(StringSerializer.INSTANCE, strLJJZZI));
                    }
                    Long lLJJJZ = value.LJJJZ();
                    if (lLJJJZ != null) {
                        long jLongValue4 = lLJJJZ.longValue();
                        Json json11 = jsonEncoder.getJson();
                        Long lValueOf4 = Long.valueOf(jLongValue4);
                        json11.getSerializersModule();
                        linkedHashMap.put("poi_count", json11.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf4));
                    }
                    String strLJLIIL = value.LJLIIL();
                    if (strLJLIIL != null) {
                        Json json12 = jsonEncoder.getJson();
                        json12.getSerializersModule();
                        linkedHashMap.put("shop_info", json12.encodeToJsonElement(StringSerializer.INSTANCE, strLJLIIL));
                    }
                    String strLJIJ = value.LJIJ();
                    if (strLJIJ != null) {
                        Json json13 = jsonEncoder.getJson();
                        json13.getSerializersModule();
                        linkedHashMap.put("distance", json13.encodeToJsonElement(StringSerializer.INSTANCE, strLJIJ));
                    }
                    String strLJIIJ = value.LJIIJ();
                    if (strLJIIJ != null) {
                        Json json14 = jsonEncoder.getJson();
                        json14.getSerializersModule();
                        linkedHashMap.put("customer_name", json14.encodeToJsonElement(StringSerializer.INSTANCE, strLJIIJ));
                    }
                    String strLJJJJJL = value.LJJJJJL();
                    if (strLJJJJJL != null) {
                        Json json15 = jsonEncoder.getJson();
                        json15.getSerializersModule();
                        linkedHashMap.put("marketing_tag_url", json15.encodeToJsonElement(StringSerializer.INSTANCE, strLJJJJJL));
                    }
                    String strLJJLIIIJ = value.LJJLIIIJ();
                    if (strLJJLIIIJ != null) {
                        Json json16 = jsonEncoder.getJson();
                        json16.getSerializersModule();
                        linkedHashMap.put("price_description", json16.encodeToJsonElement(StringSerializer.INSTANCE, strLJJLIIIJ));
                    }
                    String strLJJJLL = value.LJJJLL();
                    if (strLJJJLL != null) {
                        Json json17 = jsonEncoder.getJson();
                        json17.getSerializersModule();
                        linkedHashMap.put("origin_display_price", json17.encodeToJsonElement(StringSerializer.INSTANCE, strLJJJLL));
                    }
                    String strLJJLJLI = value.LJJLJLI();
                    if (strLJJLJLI != null) {
                        Json json18 = jsonEncoder.getJson();
                        json18.getSerializersModule();
                        linkedHashMap.put("sale_count_description", json18.encodeToJsonElement(StringSerializer.INSTANCE, strLJJLJLI));
                    }
                    String strLJIIZILJ = value.LJIIZILJ();
                    if (strLJIIZILJ != null) {
                        Json json19 = jsonEncoder.getJson();
                        json19.getSerializersModule();
                        linkedHashMap.put("display_price", json19.encodeToJsonElement(StringSerializer.INSTANCE, strLJIIZILJ));
                    }
                    Long lLJLLILLLL = value.LJLLILLLL();
                    if (lLJLLILLLL != null) {
                        long jLongValue5 = lLJLLILLLL.longValue();
                        Json json20 = jsonEncoder.getJson();
                        Long lValueOf5 = Long.valueOf(jLongValue5);
                        json20.getSerializersModule();
                        linkedHashMap.put("tab_id", json20.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf5));
                    }
                    List<String> listLIZ = value.LIZ();
                    if (listLIZ != null) {
                        Json json21 = jsonEncoder.getJson();
                        json21.getSerializersModule();
                        linkedHashMap.put("activity_ids", json21.encodeToJsonElement(new ArrayListSerializer(StringSerializer.INSTANCE), listLIZ));
                    }
                    String strLJIIL = value.LJIIL();
                    if (strLJIIL != null) {
                        Json json22 = jsonEncoder.getJson();
                        json22.getSerializersModule();
                        linkedHashMap.put("delivery_text", json22.encodeToJsonElement(StringSerializer.INSTANCE, strLJIIL));
                    }
                    String strLJJLIIIJILLIZJL = value.LJJLIIIJILLIZJL();
                    if (strLJJLIIIJILLIZJL != null) {
                        Json json23 = jsonEncoder.getJson();
                        json23.getSerializersModule();
                        linkedHashMap.put("price_suffix", json23.encodeToJsonElement(StringSerializer.INSTANCE, strLJJLIIIJILLIZJL));
                    }
                    Long lLJLJLLL = value.LJLJLLL();
                    if (lLJLJLLL != null) {
                        long jLongValue6 = lLJLJLLL.longValue();
                        Json json24 = jsonEncoder.getJson();
                        Long lValueOf6 = Long.valueOf(jLongValue6);
                        json24.getSerializersModule();
                        linkedHashMap.put("spu_type", json24.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf6));
                    }
                    Long lLJJZZIII = value.LJJZZIII();
                    if (lLJJZZIII != null) {
                        long jLongValue7 = lLJJZZIII.longValue();
                        Json json25 = jsonEncoder.getJson();
                        Long lValueOf7 = Long.valueOf(jLongValue7);
                        json25.getSerializersModule();
                        linkedHashMap.put("schema_entry_type", json25.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf7));
                    }
                    String strLJIJJ = value.LJIJJ();
                    if (strLJIJJ != null) {
                        Json json26 = jsonEncoder.getJson();
                        json26.getSerializersModule();
                        linkedHashMap.put("food_main_dish", json26.encodeToJsonElement(StringSerializer.INSTANCE, strLJIJJ));
                    }
                    String strLJJLIIIJJI = value.LJJLIIIJJI();
                    if (strLJJLIIIJJI != null) {
                        Json json27 = jsonEncoder.getJson();
                        json27.getSerializersModule();
                        linkedHashMap.put("product_notice", json27.encodeToJsonElement(StringSerializer.INSTANCE, strLJJLIIIJJI));
                    }
                    String strLJJIIZI = value.LJJIIZI();
                    if (strLJJIIZI != null) {
                        Json json28 = jsonEncoder.getJson();
                        json28.getSerializersModule();
                        linkedHashMap.put("lading_page_schema", json28.encodeToJsonElement(StringSerializer.INSTANCE, strLJJIIZI));
                    }
                    Boolean boolLJZL = value.LJZL();
                    if (boolLJZL != null) {
                        boolean zBooleanValue = boolLJZL.booleanValue();
                        Json json29 = jsonEncoder.getJson();
                        Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
                        json29.getSerializersModule();
                        linkedHashMap.put("is_instant_buy", json29.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf));
                    }
                    UrlModel urlModelLJJJLIIL = value.LJJJLIIL();
                    if (urlModelLJJJLIIL != null) {
                        Json json30 = jsonEncoder.getJson();
                        json30.getSerializersModule();
                        linkedHashMap.put("origin_cover", json30.encodeToJsonElement(C0E83.LIZLLL, urlModelLJJJLIIL));
                    }
                    SpuActivityStruct spuActivityStructLJLIL = value.LJLIL();
                    if (spuActivityStructLJLIL != null) {
                        Json json31 = jsonEncoder.getJson();
                        json31.getSerializersModule();
                        linkedHashMap.put("spu_activity_struct", json31.encodeToJsonElement(SpuActivityStruct.Companion.serializer(), spuActivityStructLJLIL));
                    }
                    SearchMarketingCouponStruct searchMarketingCouponStructLJJIZ = value.LJJIZ();
                    if (searchMarketingCouponStructLJJIZ != null) {
                        Json json32 = jsonEncoder.getJson();
                        json32.getSerializersModule();
                        linkedHashMap.put("marketing_coupon", json32.encodeToJsonElement(SearchMarketingCouponStruct.Companion.serializer(), searchMarketingCouponStructLJJIZ));
                    }
                    SpuEnhanceInfo spuEnhanceInfoLJLILLLLZI = value.LJLILLLLZI();
                    if (spuEnhanceInfoLJLILLLLZI != null) {
                        Json json33 = jsonEncoder.getJson();
                        json33.getSerializersModule();
                        linkedHashMap.put("spu_enhance_info", json33.encodeToJsonElement(SpuEnhanceInfo.Companion.serializer(), spuEnhanceInfoLJLILLLLZI));
                    }
                    List<SearchMarketingCouponStruct> listLJJJ = value.LJJJ();
                    if (listLJJJ != null) {
                        Json json34 = jsonEncoder.getJson();
                        json34.getSerializersModule();
                        linkedHashMap.put("marketing_coupon_list", json34.encodeToJsonElement(new ArrayListSerializer(SearchMarketingCouponStruct.Companion.serializer()), listLJJJ));
                    }
                    String strLJJLIIIJLJLI = value.LJJLIIIJLJLI();
                    if (strLJJLIIIJLJLI != null) {
                        Json json35 = jsonEncoder.getJson();
                        json35.getSerializersModule();
                        linkedHashMap.put("reach_btn_text", json35.encodeToJsonElement(StringSerializer.INSTANCE, strLJJLIIIJLJLI));
                    }
                    Long lLJJJJI = value.LJJJJI();
                    if (lLJJJJI != null) {
                        long jLongValue8 = lLJJJJI.longValue();
                        Json json36 = jsonEncoder.getJson();
                        Long lValueOf8 = Long.valueOf(jLongValue8);
                        json36.getSerializersModule();
                        linkedHashMap.put("marketing_info_style", json36.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf8));
                    }
                    String strLJJJJJ = value.LJJJJJ();
                    if (strLJJJJJ != null) {
                        Json json37 = jsonEncoder.getJson();
                        json37.getSerializersModule();
                        linkedHashMap.put("marketing_summary", json37.encodeToJsonElement(StringSerializer.INSTANCE, strLJJJJJ));
                    }
                    String strLJJIL = value.LJJIL();
                    if (strLJJIL != null) {
                        Json json38 = jsonEncoder.getJson();
                        json38.getSerializersModule();
                        linkedHashMap.put("marketing_amount_text", json38.encodeToJsonElement(StringSerializer.INSTANCE, strLJJIL));
                    }
                    String strLJIILJJIL = value.LJIILJJIL();
                    if (strLJIILJJIL != null) {
                        Json json39 = jsonEncoder.getJson();
                        json39.getSerializersModule();
                        linkedHashMap.put("discount_amount_text", json39.encodeToJsonElement(StringSerializer.INSTANCE, strLJIILJJIL));
                    }
                    Long lLJJJJLI = value.LJJJJLI();
                    if (lLJJJJLI != null) {
                        long jLongValue9 = lLJJJJLI.longValue();
                        Json json40 = jsonEncoder.getJson();
                        Long lValueOf9 = Long.valueOf(jLongValue9);
                        json40.getSerializersModule();
                        linkedHashMap.put("member_marketing_type", json40.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf9));
                    }
                    String strLJJJJ = value.LJJJJ();
                    if (strLJJJJ != null) {
                        Json json41 = jsonEncoder.getJson();
                        json41.getSerializersModule();
                        linkedHashMap.put("marketing_degraded_summary", json41.encodeToJsonElement(StringSerializer.INSTANCE, strLJJJJ));
                    }
                    String strLJJJI = value.LJJJI();
                    if (strLJJJI != null) {
                        Json json42 = jsonEncoder.getJson();
                        json42.getSerializersModule();
                        linkedHashMap.put("marketing_degraded_amount_text", json42.encodeToJsonElement(StringSerializer.INSTANCE, strLJJJI));
                    }
                    MarketingTool marketingToolLJ = value.LJ();
                    if (marketingToolLJ != null) {
                        Json json43 = jsonEncoder.getJson();
                        json43.getSerializersModule();
                        linkedHashMap.put("best_mkt_tool", json43.encodeToJsonElement(MarketingTool.Companion.serializer(), marketingToolLJ));
                    }
                    List<String> listLJJIJLIJ = value.LJJIJLIJ();
                    if (listLJJIJLIJ != null) {
                        Json json44 = jsonEncoder.getJson();
                        json44.getSerializersModule();
                        linkedHashMap.put("live_tags", json44.encodeToJsonElement(new ArrayListSerializer(StringSerializer.INSTANCE), listLJJIJLIJ));
                    }
                    Boolean boolLJJJJZI = value.LJJJJZI();
                    if (boolLJJJJZI != null) {
                        boolean zBooleanValue2 = boolLJJJJZI.booleanValue();
                        Json json45 = jsonEncoder.getJson();
                        Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue2);
                        json45.getSerializersModule();
                        linkedHashMap.put("only_live_channel", json45.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf2));
                    }
                    Boolean boolLL = value.LL();
                    if (boolLL != null) {
                        boolean zBooleanValue3 = boolLL.booleanValue();
                        Json json46 = jsonEncoder.getJson();
                        Boolean boolValueOf3 = Boolean.valueOf(zBooleanValue3);
                        json46.getSerializersModule();
                        linkedHashMap.put("is_live_spu", json46.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf3));
                    }
                    String strLJJIJIIJI = value.LJJIJIIJI();
                    if (strLJJIJIIJI != null) {
                        Json json47 = jsonEncoder.getJson();
                        json47.getSerializersModule();
                        linkedHashMap.put("left_tag_image_url", json47.encodeToJsonElement(StringSerializer.INSTANCE, strLJJIJIIJI));
                    }
                    String strLJJIJIIJIL = value.LJJIJIIJIL();
                    if (strLJJIJIIJIL != null) {
                        Json json48 = jsonEncoder.getJson();
                        json48.getSerializersModule();
                        linkedHashMap.put("left_title_tag", json48.encodeToJsonElement(StringSerializer.INSTANCE, strLJJIJIIJIL));
                    }
                    Long lLJJJIL = value.LJJJIL();
                    if (lLJJJIL != null) {
                        long jLongValue10 = lLJJJIL.longValue();
                        Json json49 = jsonEncoder.getJson();
                        Long lValueOf10 = Long.valueOf(jLongValue10);
                        json49.getSerializersModule();
                        linkedHashMap.put("marketing_degraded_style", json49.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf10));
                    }
                    Long lLJLL = value.LJLL();
                    if (lLJLL != null) {
                        long jLongValue11 = lLJLL.longValue();
                        Json json50 = jsonEncoder.getJson();
                        Long lValueOf11 = Long.valueOf(jLongValue11);
                        json50.getSerializersModule();
                        linkedHashMap.put("stock", json50.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf11));
                    }
                    String strLJJJJZ = value.LJJJJZ();
                    if (strLJJJJZ != null) {
                        Json json51 = jsonEncoder.getJson();
                        json51.getSerializersModule();
                        linkedHashMap.put("mspu_id", json51.encodeToJsonElement(StringSerializer.INSTANCE, strLJJJJZ));
                    }
                    Long lLJJIFFI = value.LJJIFFI();
                    if (lLJJIFFI != null) {
                        long jLongValue12 = lLJJIFFI.longValue();
                        Json json52 = jsonEncoder.getJson();
                        Long lValueOf12 = Long.valueOf(jLongValue12);
                        json52.getSerializersModule();
                        linkedHashMap.put("hotel_apply_night", json52.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf12));
                    }
                    List<SearchMarketingCouponStruct> listLIZJ = value.LIZJ();
                    if (listLIZJ != null) {
                        Json json53 = jsonEncoder.getJson();
                        json53.getSerializersModule();
                        linkedHashMap.put("banner_candidate_coupon_list", json53.encodeToJsonElement(new ArrayListSerializer(SearchMarketingCouponStruct.Companion.serializer()), listLIZJ));
                    }
                    RawMapStruct rawMapStructLJIIJJI = value.LJIIJJI();
                    if (rawMapStructLJIIJJI != null) {
                        Json json54 = jsonEncoder.getJson();
                        json54.getSerializersModule();
                        linkedHashMap.put("dcm_info", json54.encodeToJsonElement(RawMapStruct.Companion.serializer(), rawMapStructLJIIJJI));
                    }
                    MarketingLabel marketingLabelLJJJJIZL = value.LJJJJIZL();
                    if (marketingLabelLJJJJIZL != null) {
                        Json json55 = jsonEncoder.getJson();
                        json55.getSerializersModule();
                        linkedHashMap.put("marketing_label", json55.encodeToJsonElement(MarketingLabel.Companion.serializer(), marketingLabelLJJJJIZL));
                    }
                    String strLJJLIIIJLLLLLLLZ = value.LJJLIIIJLLLLLLLZ();
                    if (strLJJLIIIJLLLLLLLZ != null) {
                        Json json56 = jsonEncoder.getJson();
                        json56.getSerializersModule();
                        linkedHashMap.put("reach_btn_text_after_draw", json56.encodeToJsonElement(StringSerializer.INSTANCE, strLJJLIIIJLLLLLLLZ));
                    }
                    SearchLifeServiceCoverConfig searchLifeServiceCoverConfigLJIIIZ = value.LJIIIZ();
                    if (searchLifeServiceCoverConfigLJIIIZ != null) {
                        Json json57 = jsonEncoder.getJson();
                        json57.getSerializersModule();
                        linkedHashMap.put("cover_config", json57.encodeToJsonElement(SearchLifeServiceCoverConfig.Companion.serializer(), searchLifeServiceCoverConfigLJIIIZ));
                    }
                    SearchCornerTag searchCornerTagLJII = value.LJII();
                    if (searchCornerTagLJII != null) {
                        Json json58 = jsonEncoder.getJson();
                        json58.getSerializersModule();
                        linkedHashMap.put("corner_mark_text_l_t", json58.encodeToJsonElement(SearchCornerTag.Companion.serializer(), searchCornerTagLJII));
                    }
                    Boolean boolLJLJLJ = value.LJLJLJ();
                    if (boolLJLJLJ != null) {
                        boolean zBooleanValue4 = boolLJLJLJ.booleanValue();
                        Json json59 = jsonEncoder.getJson();
                        Boolean boolValueOf4 = Boolean.valueOf(zBooleanValue4);
                        json59.getSerializersModule();
                        linkedHashMap.put("spu_struct_optimize", json59.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf4));
                    }
                    SearchImageSinkTag searchImageSinkTagLJJIIJZLJL = value.LJJIIJZLJL();
                    if (searchImageSinkTagLJJIIJZLJL != null) {
                        Json json60 = jsonEncoder.getJson();
                        json60.getSerializersModule();
                        linkedHashMap.put("image_sink_tag", json60.encodeToJsonElement(SearchImageSinkTag.Companion.serializer(), searchImageSinkTagLJJIIJZLJL));
                    }
                    String strLJLJL = value.LJLJL();
                    if (strLJLJL != null) {
                        Json json61 = jsonEncoder.getJson();
                        json61.getSerializersModule();
                        linkedHashMap.put("spu_short_name", json61.encodeToJsonElement(StringSerializer.INSTANCE, strLJLJL));
                    }
                    String strLJLJJL = value.LJLJJL();
                    if (strLJLJJL != null) {
                        Json json62 = jsonEncoder.getJson();
                        json62.getSerializersModule();
                        linkedHashMap.put("spu_name_type", json62.encodeToJsonElement(StringSerializer.INSTANCE, strLJLJJL));
                    }
                    Integer numLJLZ = value.LJLZ();
                    if (numLJLZ != null) {
                        int iIntValue = numLJLZ.intValue();
                        Json json63 = jsonEncoder.getJson();
                        Integer numValueOf = Integer.valueOf(iIntValue);
                        json63.getSerializersModule();
                        linkedHashMap.put("is_delivery_order", json63.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf));
                    }
                    Boolean boolLJZI = value.LJZI();
                    if (boolLJZI != null) {
                        boolean zBooleanValue5 = boolLJZI.booleanValue();
                        Json json64 = jsonEncoder.getJson();
                        Boolean boolValueOf5 = Boolean.valueOf(zBooleanValue5);
                        json64.getSerializersModule();
                        linkedHashMap.put("is_hotel_hourly_room", json64.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf5));
                    }
                    String strLJJIIJ = value.LJJIIJ();
                    if (strLJJIIJ != null) {
                        Json json65 = jsonEncoder.getJson();
                        json65.getSerializersModule();
                        linkedHashMap.put("image_left_top_text", json65.encodeToJsonElement(StringSerializer.INSTANCE, strLJJIIJ));
                    }
                    String strLJLLLL = value.LJLLLL();
                    if (strLJLLLL != null) {
                        Json json66 = jsonEncoder.getJson();
                        json66.getSerializersModule();
                        linkedHashMap.put("track_params", json66.encodeToJsonElement(StringSerializer.INSTANCE, strLJLLLL));
                    }
                    String strLJL = value.LJL();
                    if (strLJL != null) {
                        Json json67 = jsonEncoder.getJson();
                        json67.getSerializersModule();
                        linkedHashMap.put("selling_info", json67.encodeToJsonElement(StringSerializer.INSTANCE, strLJL));
                    }
                    Boolean boolLJJ = value.LJJ();
                    if (boolLJJ != null) {
                        boolean zBooleanValue6 = boolLJJ.booleanValue();
                        Json json68 = jsonEncoder.getJson();
                        Boolean boolValueOf6 = Boolean.valueOf(zBooleanValue6);
                        json68.getSerializersModule();
                        linkedHashMap.put("hide_reach_btn", json68.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf6));
                    }
                    Long lLJJLIIIJL = value.LJJLIIIJL();
                    if (lLJJLIIIJL != null) {
                        long jLongValue13 = lLJJLIIIJL.longValue();
                        Json json69 = jsonEncoder.getJson();
                        Long lValueOf13 = Long.valueOf(jLongValue13);
                        json69.getSerializersModule();
                        linkedHashMap.put("rank", json69.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf13));
                    }
                    List<TextHighlightConfig> listLJLLL = value.LJLLL();
                    if (listLJLLL != null) {
                        Json json70 = jsonEncoder.getJson();
                        json70.getSerializersModule();
                        linkedHashMap.put("title_highlight_conf", json70.encodeToJsonElement(new ArrayListSerializer(TextHighlightConfig.Companion.serializer()), listLJLLL));
                    }
                    Boolean boolLJLLLLLL = value.LJLLLLLL();
                    if (boolLJLLLLLL != null) {
                        boolean zBooleanValue7 = boolLJLLLLLL.booleanValue();
                        Json json71 = jsonEncoder.getJson();
                        Boolean boolValueOf7 = Boolean.valueOf(zBooleanValue7);
                        json71.getSerializersModule();
                        linkedHashMap.put("is_clue", json71.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf7));
                    }
                    List<PoiSpuTag> listLIZLLL = value.LIZLLL();
                    if (listLIZLLL != null) {
                        Json json72 = jsonEncoder.getJson();
                        json72.getSerializersModule();
                        linkedHashMap.put("benefit_tags", json72.encodeToJsonElement(new ArrayListSerializer(PoiSpuTag.Companion.serializer()), listLIZLLL));
                    }
                    PoiSpuTag poiSpuTagLJJII = value.LJJII();
                    if (poiSpuTagLJJII != null) {
                        Json json73 = jsonEncoder.getJson();
                        json73.getSerializersModule();
                        linkedHashMap.put("hotel_calendar_tag", json73.encodeToJsonElement(PoiSpuTag.Companion.serializer(), poiSpuTagLJJII));
                    }
                    SearchSpuLiveInfo searchSpuLiveInfoLJJIJL = value.LJJIJL();
                    if (searchSpuLiveInfoLJJIJL != null) {
                        Json json74 = jsonEncoder.getJson();
                        json74.getSerializersModule();
                        linkedHashMap.put("live_info", json74.encodeToJsonElement(SearchSpuLiveInfo.Companion.serializer(), searchSpuLiveInfoLJJIJL));
                    }
                    String strLIZIZ = value.LIZIZ();
                    if (strLIZIZ != null) {
                        Json json75 = jsonEncoder.getJson();
                        json75.getSerializersModule();
                        linkedHashMap.put("activity_marketing_tag_text", json75.encodeToJsonElement(StringSerializer.INSTANCE, strLIZIZ));
                    }
                    Integer numLJIILLIIL = value.LJIILLIIL();
                    if (numLJIILLIIL != null) {
                        int iIntValue2 = numLJIILLIIL.intValue();
                        Json json76 = jsonEncoder.getJson();
                        Integer numValueOf2 = Integer.valueOf(iIntValue2);
                        json76.getSerializersModule();
                        linkedHashMap.put("discount_info_display_style", json76.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf2));
                    }
                    String strLJJIJ = value.LJJIJ();
                    if (strLJJIJ != null) {
                        Json json77 = jsonEncoder.getJson();
                        json77.getSerializersModule();
                        linkedHashMap.put("launch_tag_id", json77.encodeToJsonElement(StringSerializer.INSTANCE, strLJJIJ));
                    }
                    Boolean boolLJZ = value.LJZ();
                    if (boolLJZ != null) {
                        boolean zBooleanValue8 = boolLJZ.booleanValue();
                        Json json78 = jsonEncoder.getJson();
                        Boolean boolValueOf8 = Boolean.valueOf(zBooleanValue8);
                        json78.getSerializersModule();
                        linkedHashMap.put("is_ecom_instant", json78.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf8));
                    }
                    IntroducePrice introducePriceLJJIIZ = value.LJJIIZ();
                    if (introducePriceLJJIIZ != null) {
                        Json json79 = jsonEncoder.getJson();
                        json79.getSerializersModule();
                        linkedHashMap.put("introduce_price", json79.encodeToJsonElement(IntroducePrice.Companion.serializer(), introducePriceLJJIIZ));
                    }
                    ShelfMarketingLabel shelfMarketingLabelLJLIIIL = value.LJLIIIL();
                    if (shelfMarketingLabelLJLIIIL != null) {
                        Json json80 = jsonEncoder.getJson();
                        json80.getSerializersModule();
                        linkedHashMap.put("shelf_mkt_label", json80.encodeToJsonElement(ShelfMarketingLabel.Companion.serializer(), shelfMarketingLabelLJLIIIL));
                    }
                    Float fLJJL = value.LJJL();
                    if (fLJJL != null) {
                        float fFloatValue = fLJJL.floatValue();
                        Json json81 = jsonEncoder.getJson();
                        Float fValueOf = Float.valueOf(fFloatValue);
                        json81.getSerializersModule();
                        linkedHashMap.put("positive_rate_cnt", json81.encodeToJsonElement(FloatSerializer.INSTANCE, fValueOf));
                    }
                    String strLJLLJ = value.LJLLJ();
                    if (strLJLLJ != null) {
                        Json json82 = jsonEncoder.getJson();
                        json82.getSerializersModule();
                        linkedHashMap.put("tag_impr", json82.encodeToJsonElement(StringSerializer.INSTANCE, strLJLLJ));
                    }
                    String strLJJJJL = value.LJJJJL();
                    if (strLJJJJL != null) {
                        Json json83 = jsonEncoder.getJson();
                        json83.getSerializersModule();
                        linkedHashMap.put("marketing_tools", json83.encodeToJsonElement(StringSerializer.INSTANCE, strLJJJJL));
                    }
                    LifeMerchantInfo lifeMerchantInfoLJJJJLL = value.LJJJJLL();
                    if (lifeMerchantInfoLJJJJLL != null) {
                        Json json84 = jsonEncoder.getJson();
                        json84.getSerializersModule();
                        linkedHashMap.put("merchant_info", json84.encodeToJsonElement(LifeMerchantInfo.Companion.serializer(), lifeMerchantInfoLJJJJLL));
                    }
                    Boolean boolLLD = value.LLD();
                    if (boolLLD != null) {
                        boolean zBooleanValue9 = boolLLD.booleanValue();
                        Json json85 = jsonEncoder.getJson();
                        Boolean boolValueOf9 = Boolean.valueOf(zBooleanValue9);
                        json85.getSerializersModule();
                        linkedHashMap.put("is_mix_benefit_spu", json85.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf9));
                    }
                    Boolean boolLJIL = value.LJIL();
                    if (boolLJIL != null) {
                        boolean zBooleanValue10 = boolLJIL.booleanValue();
                        Json json86 = jsonEncoder.getJson();
                        Boolean boolValueOf10 = Boolean.valueOf(zBooleanValue10);
                        json86.getSerializersModule();
                        linkedHashMap.put("has_strong_btn", json86.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf10));
                    }
                    Long lLJLLI = value.LJLLI();
                    if (lLJLLI != null) {
                        long jLongValue14 = lLJLLI.longValue();
                        Json json87 = jsonEncoder.getJson();
                        Long lValueOf14 = Long.valueOf(jLongValue14);
                        json87.getSerializersModule();
                        linkedHashMap.put("strong_btn_style", json87.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf14));
                    }
                    String strLJFF = value.LJFF();
                    if (strLJFF != null) {
                        Json json88 = jsonEncoder.getJson();
                        json88.getSerializersModule();
                        linkedHashMap.put("bg_color_style", json88.encodeToJsonElement(StringSerializer.INSTANCE, strLJFF));
                    }
                    DepositServiceInfo depositServiceInfoLJIILIIL = value.LJIILIIL();
                    if (depositServiceInfoLJIILIIL != null) {
                        Json json89 = jsonEncoder.getJson();
                        json89.getSerializersModule();
                        linkedHashMap.put("deposit_service_info", json89.encodeToJsonElement(DepositServiceInfo.Companion.serializer(), depositServiceInfoLJIILIIL));
                    }
                    String strLJI = value.LJI();
                    if (strLJI != null) {
                        Json json90 = jsonEncoder.getJson();
                        json90.getSerializersModule();
                        linkedHashMap.put("brand_name", json90.encodeToJsonElement(StringSerializer.INSTANCE, strLJI));
                    }
                    GrowthPlayConfig growthPlayConfigLJIJJLI = value.LJIJJLI();
                    if (growthPlayConfigLJIJJLI != null) {
                        Json json91 = jsonEncoder.getJson();
                        json91.getSerializersModule();
                        linkedHashMap.put("growth_play_config", json91.encodeToJsonElement(GrowthPlayConfig.Companion.serializer(), growthPlayConfigLJIJJLI));
                    }
                    Long lLJJLIIIIJ = value.LJJLIIIIJ();
                    if (lLJJLIIIIJ != null) {
                        long jLongValue15 = lLJJLIIIIJ.longValue();
                        Json json92 = jsonEncoder.getJson();
                        Long lValueOf15 = Long.valueOf(jLongValue15);
                        json92.getSerializersModule();
                        linkedHashMap.put("price_area_strong", json92.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf15));
                    }
                    Long lLJJLIIJ = value.LJJLIIJ();
                    if (lLJJLIIJ != null) {
                        long jLongValue16 = lLJJLIIJ.longValue();
                        Json json93 = jsonEncoder.getJson();
                        Long lValueOf16 = Long.valueOf(jLongValue16);
                        json93.getSerializersModule();
                        linkedHashMap.put("reach_button_strong", json93.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf16));
                    }
                    RawMapStruct rawMapStructLJLJJLL = value.LJLJJLL();
                    if (rawMapStructLJLJJLL != null) {
                        Json json94 = jsonEncoder.getJson();
                        json94.getSerializersModule();
                        linkedHashMap.put("spu_region", json94.encodeToJsonElement(RawMapStruct.Companion.serializer(), rawMapStructLJLJJLL));
                    }
                    List<RawMapStruct> listLJJIJIL = value.LJJIJIL();
                    if (listLJJIJIL != null) {
                        Json json95 = jsonEncoder.getJson();
                        json95.getSerializersModule();
                        linkedHashMap.put("life_track_params", json95.encodeToJsonElement(new ArrayListSerializer(RawMapStruct.Companion.serializer()), listLJJIJIL));
                    }
                    List<PoiSpuTag> listLJJLL = value.LJJLL();
                    if (listLJJLL != null) {
                        Json json96 = jsonEncoder.getJson();
                        json96.getSerializersModule();
                        linkedHashMap.put("sale_popularity", json96.encodeToJsonElement(new ArrayListSerializer(PoiSpuTag.Companion.serializer()), listLJJLL));
                    }
                    PoiSpuTag poiSpuTagLJIJI = value.LJIJI();
                    if (poiSpuTagLJIJI != null) {
                        Json json97 = jsonEncoder.getJson();
                        json97.getSerializersModule();
                        linkedHashMap.put("expert_recommend", json97.encodeToJsonElement(PoiSpuTag.Companion.serializer(), poiSpuTagLJIJI));
                    }
                    PoiSpuTag poiSpuTagLJJLIL = value.LJJLIL();
                    if (poiSpuTagLJJLIL != null) {
                        Json json98 = jsonEncoder.getJson();
                        json98.getSerializersModule();
                        linkedHashMap.put("recommend_dish", json98.encodeToJsonElement(PoiSpuTag.Companion.serializer(), poiSpuTagLJJLIL));
                    }
                    RawMapStruct rawMapStructLJJLIIIJJIZ = value.LJJLIIIJJIZ();
                    if (rawMapStructLJJLIIIJJIZ != null) {
                        Json json99 = jsonEncoder.getJson();
                        json99.getSerializersModule();
                        linkedHashMap.put("product_point", json99.encodeToJsonElement(RawMapStruct.Companion.serializer(), rawMapStructLJJLIIIJJIZ));
                    }
                    String strLJJI = value.LJJI();
                    if (strLJJI != null) {
                        Json json100 = jsonEncoder.getJson();
                        json100.getSerializersModule();
                        linkedHashMap.put("highlight_info", json100.encodeToJsonElement(StringSerializer.INSTANCE, strLJJI));
                    }
                    List<PoiSpuTag> listLJLI = value.LJLI();
                    if (listLJLI != null) {
                        Json json101 = jsonEncoder.getJson();
                        json101.getSerializersModule();
                        linkedHashMap.put("service_guarantee", json101.encodeToJsonElement(new ArrayListSerializer(PoiSpuTag.Companion.serializer()), listLJLI));
                    }
                    Long l = value.LLF;
                    if (l != null) {
                        long jLongValue17 = l.longValue();
                        Json json102 = jsonEncoder.getJson();
                        Long lValueOf17 = Long.valueOf(jLongValue17);
                        json102.getSerializersModule();
                        linkedHashMap.put("detail_type", json102.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf17));
                    }
                    String str = value.LLFF;
                    if (str != null) {
                        Json json103 = jsonEncoder.getJson();
                        json103.getSerializersModule();
                        linkedHashMap.put("origin_display_price_without_line", json103.encodeToJsonElement(StringSerializer.INSTANCE, str));
                    }
                    SecKillExtra secKillExtra = value.LLFFF;
                    if (secKillExtra != null) {
                        Json json104 = jsonEncoder.getJson();
                        json104.getSerializersModule();
                        linkedHashMap.put("sec_kill_extra", json104.encodeToJsonElement(SecKillExtra.Companion.serializer(), secKillExtra));
                    }
                    jsonEncoder.encodeJsonElement(new JsonObject(linkedHashMap));
                }

                @Override // kotlinx.serialization.DeserializationStrategy
                public final Object deserialize(Decoder decoder) {
                    JsonPrimitive jsonPrimitive;
                    String content;
                    JsonPrimitive jsonPrimitive2;
                    String content2;
                    Intrinsics.checkNotNullParameter(decoder, "decoder");
                    JsonDecoder jsonDecoder = (JsonDecoder) decoder;
                    JsonElement jsonElementDecodeJsonElement = jsonDecoder.decodeJsonElement();
                    Intrinsics.checkNotNull(jsonElementDecodeJsonElement, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
                    JsonObject jsonObj = (JsonObject) jsonElementDecodeJsonElement;
                    SearchSpuData searchSpuData = new SearchSpuData();
                    LIZ(jsonDecoder, jsonObj, searchSpuData);
                    Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
                    JsonElement jsonElement = (JsonElement) jsonObj.get((Object) "detail_type");
                    if (jsonElement != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement)) != null && (content2 = jsonPrimitive2.getContent()) != null) {
                        searchSpuData.LLF = Long.valueOf(Long.parseLong(content2));
                    }
                    JsonElement jsonElement2 = (JsonElement) jsonObj.get((Object) "origin_display_price_without_line");
                    if (jsonElement2 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement2)) != null && (content = jsonPrimitive.getContent()) != null) {
                        searchSpuData.LLFF = content;
                    }
                    JsonElement jsonElement3 = (JsonElement) jsonObj.get((Object) "sec_kill_extra");
                    if (jsonElement3 != null && (jsonElement3 instanceof JsonObject)) {
                        Json json = jsonDecoder.getJson();
                        json.getSerializersModule();
                        searchSpuData.LLFFF = (SecKillExtra) json.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SecKillExtra.Companion.serializer()), jsonElement3);
                    }
                    return searchSpuData;
                }
            };
        }
    }

    public final List<String> LIZ() {
        return this.LJIJJ;
    }

    public final String LIZIZ() {
        return this.LJJZZIII;
    }

    public final List<SearchMarketingCouponStruct> LIZJ() {
        return this.LJJJJZI;
    }

    public final List<PoiSpuTag> LIZLLL() {
        return this.LJJLL;
    }

    public final MarketingTool LJ() {
        return this.LJJJIL;
    }

    public final String LJFF() {
        return this.LJLJLLL;
    }

    public final String LJI() {
        return this.LJLLI;
    }

    public final SearchCornerTag LJII() {
        return this.LJJL;
    }

    public final UrlModel LJIIIIZZ() {
        return this.LJFF;
    }

    public final SearchLifeServiceCoverConfig LJIIIZ() {
        return this.LJJJZ;
    }

    public final String LJIIJ() {
        return this.LJIILIIL;
    }

    public final RawMapStruct LJIIJJI() {
        return this.LJJJLIIL;
    }

    public final String LJIIL() {
        return this.LJIJJLI;
    }

    public final DepositServiceInfo LJIILIIL() {
        return this.LJLL;
    }

    public final String LJIILJJIL() {
        return this.LJJIL;
    }

    public final String LJIILL() {
        return this.LJI;
    }

    public final Integer LJIILLIIL() {
        return this.LJL;
    }

    public final String LJIIZILJ() {
        return this.LJIJ;
    }

    public final String LJIJ() {
        return this.LJIIL;
    }

    public final PoiSpuTag LJIJI() {
        return this.LJZ;
    }

    public final String LJIJJ() {
        return this.LJJIFFI;
    }

    public final GrowthPlayConfig LJIJJLI() {
        return this.LJLLILLLL;
    }

    public final Boolean LJIL() {
        return this.LJLJL;
    }

    public final Boolean LJJ() {
        return this.LJJLIIJ;
    }

    public final String LJJI() {
        return this.LL;
    }

    public final Long LJJIFFI() {
        return this.LJJJJZ;
    }

    public final PoiSpuTag LJJII() {
        return this.LJJZ;
    }

    public final UrlModel LJJIII() {
        return this.LIZIZ;
    }

    public final String LJJIIJ() {
        return this.LJJLIIIJL;
    }

    public final SearchImageSinkTag LJJIIJZLJL() {
        return this.LJJLIIIIJ;
    }

    public final IntroducePrice LJJIIZ() {
        return this.LJLIIL;
    }

    public final String LJJIIZI() {
        return this.LJJIII;
    }

    public final String LJJIJ() {
        return this.LJLI;
    }

    public final String LJJIJIIJI() {
        return this.LJJJJJ;
    }

    public final String LJJIJIIJIL() {
        return this.LJJJJJL;
    }

    public final List<RawMapStruct> LJJIJIL() {
        return this.LJLLLLLL;
    }

    public final SearchSpuLiveInfo LJJIJL() {
        return this.LJJZZI;
    }

    public final List<String> LJJIJLIJ() {
        return this.LJJJJ;
    }

    public final String LJJIL() {
        return this.LJJIJLIJ;
    }

    public final SearchMarketingCouponStruct LJJIZ() {
        return this.LJJIIZI;
    }

    public final List<SearchMarketingCouponStruct> LJJJ() {
        return this.LJJIJIIJI;
    }

    public final String LJJJI() {
        return this.LJJJI;
    }

    public final Long LJJJIL() {
        return this.LJJJJL;
    }

    public final String LJJJJ() {
        return this.LJJJ;
    }

    public final Long LJJJJI() {
        return this.LJJIJIL;
    }

    public final MarketingLabel LJJJJIZL() {
        return this.LJJJLL;
    }

    public final String LJJJJJ() {
        return this.LJJIJL;
    }

    public final String LJJJJJL() {
        return this.LJIILJJIL;
    }

    public final String LJJJJL() {
        return this.LJLJJI;
    }

    public final Long LJJJJLI() {
        return this.LJJIZ;
    }

    public final LifeMerchantInfo LJJJJLL() {
        return this.LJLJJL;
    }

    public final String LJJJJZ() {
        return this.LJJJJLL;
    }

    public final Boolean LJJJJZI() {
        return this.LJJJJI;
    }

    public final UrlModel LJJJLIIL() {
        return this.LJJIIJZLJL;
    }

    public final String LJJJLL() {
        return this.LJIILLIIL;
    }

    public final Long LJJJLZIJ() {
        return this.LJ;
    }

    public final Long LJJJZ() {
        return this.LJIIJ;
    }

    public final Float LJJL() {
        return this.LJLILLLLZI;
    }

    public final Long LJJLI() {
        return this.LIZJ;
    }

    public final Long LJJLIIIIJ() {
        return this.LJLLJ;
    }

    public final String LJJLIIIJ() {
        return this.LJIILL;
    }

    public final String LJJLIIIJILLIZJL() {
        return this.LJIL;
    }

    public final String LJJLIIIJJI() {
        return this.LJJII;
    }

    public final RawMapStruct LJJLIIIJJIZ() {
        return this.LJZL;
    }

    public final Long LJJLIIIJL() {
        return this.LJJLIL;
    }

    public final String LJJLIIIJLJLI() {
        return this.LJJIJIIJIL;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.LJJJLZIJ;
    }

    public final Long LJJLIIJ() {
        return this.LJLLL;
    }

    public final PoiSpuTag LJJLIL() {
        return this.LJZI;
    }

    public final Long LJJLJ() {
        return this.LJIIIIZZ;
    }

    public final String LJJLJLI() {
        return this.LJIIZILJ;
    }

    public final List<PoiSpuTag> LJJLL() {
        return this.LJLZ;
    }

    public final List<PoiSpuTag> LJJZ() {
        return this.LJII;
    }

    public final String LJJZZI() {
        return this.LJIIIZ;
    }

    public final Long LJJZZIII() {
        return this.LJJI;
    }

    public final String LJL() {
        return this.LJJLIIIJLLLLLLLZ;
    }

    public final List<PoiSpuTag> LJLI() {
        return this.LLD;
    }

    public final ShelfMarketingLabel LJLIIIL() {
        return this.LJLIL;
    }

    public final String LJLIIL() {
        return this.LJIIJJI;
    }

    public final SpuActivityStruct LJLIL() {
        return this.LJJIIZ;
    }

    public final SpuEnhanceInfo LJLILLLLZI() {
        return this.LJJIJ;
    }

    public final String LJLJI() {
        return this.LIZLLL;
    }

    public final String LJLJJI() {
        return this.LIZ;
    }

    public final String LJLJJL() {
        return this.LJJLIIIJILLIZJL;
    }

    public final RawMapStruct LJLJJLL() {
        return this.LJLLLL;
    }

    public final String LJLJL() {
        return this.LJJLIIIJ;
    }

    public final Boolean LJLJLJ() {
        return this.LJJLI;
    }

    public final Long LJLJLLL() {
        return this.LJJ;
    }

    public final Long LJLL() {
        return this.LJJJJLI;
    }

    public final Long LJLLI() {
        return this.LJLJLJ;
    }

    public final Long LJLLILLLL() {
        return this.LJIJI;
    }

    public final String LJLLJ() {
        return this.LJLJI;
    }

    public final List<TextHighlightConfig> LJLLL() {
        return this.LJJLJ;
    }

    public final String LJLLLL() {
        return this.LJJLIIIJLJLI;
    }

    public final Boolean LJLLLLLL() {
        return this.LJJLJLI;
    }

    public final Integer LJLZ() {
        return this.LJJLIIIJJI;
    }

    public final Boolean LJZ() {
        return this.LJLIIIL;
    }

    public final Boolean LJZI() {
        return this.LJJLIIIJJIZ;
    }

    public final Boolean LJZL() {
        return this.LJJIIJ;
    }

    public final Boolean LL() {
        return this.LJJJJIZL;
    }

    public final Boolean LLD() {
        return this.LJLJJLL;
    }

    public final void LLF(List<String> list) {
        this.LJIJJ = list;
    }

    public final void LLFF(String str) {
        this.LJJZZIII = str;
    }

    public final void LLFFF(List<SearchMarketingCouponStruct> list) {
        this.LJJJJZI = list;
    }

    public final void LLFII(List<PoiSpuTag> list) {
        this.LJJLL = list;
    }

    public final void LLFZ(MarketingTool marketingTool) {
        this.LJJJIL = marketingTool;
    }

    public final void LLI(String str) {
        this.LJLJLLL = str;
    }

    public final void LLIFFJFJJ(String str) {
        this.LJLLI = str;
    }

    public final void LLII(SearchCornerTag searchCornerTag) {
        this.LJJL = searchCornerTag;
    }

    public final void LLIIII(UrlModel urlModel) {
        this.LJFF = urlModel;
    }

    public final void LLIIIILZ(SearchLifeServiceCoverConfig searchLifeServiceCoverConfig) {
        this.LJJJZ = searchLifeServiceCoverConfig;
    }

    public final void LLIIIJ(String str) {
        this.LJIILIIL = str;
    }

    public final void LLIIIL(RawMapStruct rawMapStruct) {
        this.LJJJLIIL = rawMapStruct;
    }

    public final void LLIIIZ(String str) {
        this.LJIJJLI = str;
    }

    public final void LLIIJI(DepositServiceInfo depositServiceInfo) {
        this.LJLL = depositServiceInfo;
    }

    public final void LLIIJLIL(String str) {
        this.LJJIL = str;
    }

    public final void LLIIL(String str) {
        this.LJI = str;
    }

    public final void LLIILII(Integer num) {
        this.LJL = num;
    }

    public final void LLIILZL(String str) {
        this.LJIJ = str;
    }

    public final void LLIIZ(String str) {
        this.LJIIL = str;
    }

    public final void LLIL(PoiSpuTag poiSpuTag) {
        this.LJZ = poiSpuTag;
    }

    public final void LLILII(String str) {
        this.LJJIFFI = str;
    }

    public final void LLILIL(GrowthPlayConfig growthPlayConfig) {
        this.LJLLILLLL = growthPlayConfig;
    }

    public final void LLILL(Boolean bool) {
        this.LJLJL = bool;
    }

    public final void LLILLIZIL(Boolean bool) {
        this.LJJLIIJ = bool;
    }

    public final void LLILLJJLI(String str) {
        this.LL = str;
    }

    public final void LLILLL(Long l) {
        this.LJJJJZ = l;
    }

    public final void LLILZ(PoiSpuTag poiSpuTag) {
        this.LJJZ = poiSpuTag;
    }

    public final void LLILZIL(UrlModel urlModel) {
        this.LIZIZ = urlModel;
    }

    public final void LLILZLL(String str) {
        this.LJJLIIIJL = str;
    }

    public final void LLIZ(SearchImageSinkTag searchImageSinkTag) {
        this.LJJLIIIIJ = searchImageSinkTag;
    }

    public final void LLIZLLLIL(IntroducePrice introducePrice) {
        this.LJLIIL = introducePrice;
    }

    public final void LLJ(String str) {
        this.LJJIII = str;
    }

    public final void LLJI(String str) {
        this.LJLI = str;
    }

    public final void LLJIJIL(String str) {
        this.LJJJJJ = str;
    }

    public final void LLJILJIL(String str) {
        this.LJJJJJL = str;
    }

    public final void LLJILJILJ(List<RawMapStruct> list) {
        this.LJLLLLLL = list;
    }

    public final void LLJILLL(SearchSpuLiveInfo searchSpuLiveInfo) {
        this.LJJZZI = searchSpuLiveInfo;
    }

    public final void LLJJ(List<String> list) {
        this.LJJJJ = list;
    }

    public final void LLJJI(String str) {
        this.LJJIJLIJ = str;
    }

    public final void LLJJIII(SearchMarketingCouponStruct searchMarketingCouponStruct) {
        this.LJJIIZI = searchMarketingCouponStruct;
    }

    public final void LLJJIJI(List<SearchMarketingCouponStruct> list) {
        this.LJJIJIIJI = list;
    }

    public final void LLJJIJIIJIL(String str) {
        this.LJJJI = str;
    }

    public final void LLJJIJIL(Long l) {
        this.LJJJJL = l;
    }

    public final void LLJJJ(String str) {
        this.LJJJ = str;
    }

    public final void LLJJJIL(Long l) {
        this.LJJIJIL = l;
    }

    public final void LLJJJJ(MarketingLabel marketingLabel) {
        this.LJJJLL = marketingLabel;
    }

    public final void LLJJJJJIL(String str) {
        this.LJJIJL = str;
    }

    public final void LLJJJJLIIL(String str) {
        this.LJIILJJIL = str;
    }

    public final void LLJJL(String str) {
        this.LJLJJI = str;
    }

    public final void LLJJLIIIJLLLLLLLZ(Long l) {
        this.LJJIZ = l;
    }

    public final void LLJL(LifeMerchantInfo lifeMerchantInfo) {
        this.LJLJJL = lifeMerchantInfo;
    }

    public final void LLJLIL(String str) {
        this.LJJJJLL = str;
    }

    public final void LLJLILLLLZIIL(Boolean bool) {
        this.LJJJJI = bool;
    }

    public final void LLJLL(UrlModel urlModel) {
        this.LJJIIJZLJL = urlModel;
    }

    public final void LLJLLIL(String str) {
        this.LJIILLIIL = str;
    }

    public final void LLJLLL(Long l) {
        this.LJ = l;
    }

    public final void LLJZ(Long l) {
        this.LJIIJ = l;
    }

    public final void LLJZIJLIL(Float f) {
        this.LJLILLLLZI = f;
    }

    public final void LLL(Long l) {
        this.LIZJ = l;
    }

    public final void LLLF(Long l) {
        this.LJLLJ = l;
    }

    public final void LLLFF(String str) {
        this.LJIILL = str;
    }

    public final void LLLFFI(String str) {
        this.LJIL = str;
    }

    public final void LLLFZ(String str) {
        this.LJJII = str;
    }

    public final void LLLI(RawMapStruct rawMapStruct) {
        this.LJZL = rawMapStruct;
    }

    public final void LLLII(Long l) {
        this.LJJLIL = l;
    }

    public final void LLLIIII(String str) {
        this.LJJIJIIJIL = str;
    }

    public final void LLLIIIIL(String str) {
        this.LJJJLZIJ = str;
    }

    public final void LLLIIIL(Long l) {
        this.LJLLL = l;
    }

    public final void LLLIIL(PoiSpuTag poiSpuTag) {
        this.LJZI = poiSpuTag;
    }

    public final void LLLIILIL(Long l) {
        this.LJIIIIZZ = l;
    }

    public final void LLLIL(String str) {
        this.LJIIZILJ = str;
    }

    public final void LLLILZ(List<PoiSpuTag> list) {
        this.LJLZ = list;
    }

    public final void LLLILZJ(List<PoiSpuTag> list) {
        this.LJII = list;
    }

    public final void LLLILZLLLI(String str) {
        this.LJIIIZ = str;
    }

    public final void LLLIZZ(Long l) {
        this.LJJI = l;
    }

    public final void LLLJ(String str) {
        this.LJJLIIIJLLLLLLLZ = str;
    }

    public final void LLLJIL(List<PoiSpuTag> list) {
        this.LLD = list;
    }

    public final void LLLJL(ShelfMarketingLabel shelfMarketingLabel) {
        this.LJLIL = shelfMarketingLabel;
    }

    public final void LLLL(String str) {
        this.LJIIJJI = str;
    }

    public final void LLLLII(SpuActivityStruct spuActivityStruct) {
        this.LJJIIZ = spuActivityStruct;
    }

    public final void LLLLIIIILLL(SpuEnhanceInfo spuEnhanceInfo) {
        this.LJJIJ = spuEnhanceInfo;
    }

    public final void LLLLIIL(String str) {
        this.LIZLLL = str;
    }

    public final void LLLLIILL(String str) {
        this.LIZ = str;
    }

    public final void LLLLIILLL(String str) {
        this.LJJLIIIJILLIZJL = str;
    }

    public final void LLLLIL(RawMapStruct rawMapStruct) {
        this.LJLLLL = rawMapStruct;
    }

    public final void LLLLILI(String str) {
        this.LJJLIIIJ = str;
    }

    public final void LLLLJ(Boolean bool) {
        this.LJJLI = bool;
    }

    public final void LLLLJI(Long l) {
        this.LJJ = l;
    }

    public final void LLLLL(Long l) {
        this.LJJJJLI = l;
    }

    public final void LLLLLIL(Long l) {
        this.LJLJLJ = l;
    }

    public final void LLLLLILLIL(Long l) {
        this.LJIJI = l;
    }

    public final void LLLLLJIL(String str) {
        this.LJLJI = str;
    }

    public final void LLLLLJLJLL(List<TextHighlightConfig> list) {
        this.LJJLJ = list;
    }

    public final void LLLLLL(String str) {
        this.LJJLIIIJLJLI = str;
    }

    public final void LLLLLLIL(Boolean bool) {
        this.LJJLJLI = bool;
    }

    public final void LLLLLLJ(Integer num) {
        this.LJJLIIIJJI = num;
    }

    public final void LLLLLLL(Boolean bool) {
        this.LJLIIIL = bool;
    }

    public final void LLLLLLLLL(Boolean bool) {
        this.LJJLIIIJJIZ = bool;
    }

    public final void LLLLLLLLLL(Boolean bool) {
        this.LJJIIJ = bool;
    }

    public final void LLLLLLLZIL(Boolean bool) {
        this.LJJJJIZL = bool;
    }

    public final void LLLLLLZ(Boolean bool) {
        this.LJLJJLL = bool;
    }
}
