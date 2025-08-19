package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.monitor;

import X.C1205550hMs;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class AiCardRenderInfo {
    public boolean card_has_default_content;
    public String card_id;
    public boolean card_is_reuse;
    public Integer card_rank;
    public int card_render_status;
    public String card_render_status_info;
    public String card_type_name;
    public Integer cnt_card_receive_media_count;
    public Integer cnt_card_receive_text_words;
    public Integer cnt_card_render_origin_text_words;
    public int cnt_card_render_stuck_times;
    public int cnt_card_render_text_stuck_times;
    public Integer cnt_card_render_text_words;
    public Integer cnt_card_show_media_count;
    public transient CopyOnWriteArrayList<JsonObject> displayList;
    public String engine_model_config_name;
    public String engine_model_config_version;
    public String enter_from;
    public String enter_from_second;
    public transient HashMap<String, Object> extraMap;
    public Long generation_type;
    public boolean hasReceiveFirstDataByServer;
    public transient boolean hasReplace;
    public transient boolean hasReported;
    public Long hit_cache;
    public transient boolean needMerge;
    public Integer offset;
    public String parent_id;
    public String request_id;
    public String search_id;
    public String search_source;
    public long stuck_duration;
    public long stuck_max_duration;
    public Integer sub_card_rank;
    public Long tc_card_loading_time;
    public Long tc_card_receive_text_time;
    public long tc_card_render_max_stuck_time;
    public Long tc_card_render_text_time;
    public Long tc_card_render_time;
    public transient boolean tsCardRenderDoneByCommonCardRendered;
    public transient Long tsCardRenderDoneLocal;
    public transient boolean tsRenderDoneReplace;
    public transient boolean tsRenderStartReplace;
    public Long ts_card_attach_to_window_done;
    public Long ts_card_attach_to_window_start;
    public Long ts_card_bind_done;
    public Long ts_card_bind_markdown_done;
    public Long ts_card_bind_markdown_start;
    public Long ts_card_bind_start;
    public Long ts_card_content_start;
    public Long ts_card_create_done;
    public Long ts_card_create_start;
    public Long ts_card_receive_first_data;
    public Long ts_card_receive_first_word;
    public Long ts_card_receive_last_data;
    public Long ts_card_receive_last_word;
    public Long ts_card_receive_loading_data;
    public Long ts_card_render_done;
    public Long ts_card_render_first_data;
    public Long ts_card_render_first_word;
    public Long ts_card_render_first_word_markdown_done;
    public Long ts_card_render_first_word_markdown_start;
    public Long ts_card_render_first_word_typing_done;
    public Long ts_card_render_first_word_typing_start;
    public Long ts_card_render_last_word;
    public Long ts_card_render_reference_done;
    public Long ts_card_render_start;
    public Long ts_card_show_loading_time;
    public Long ts_general_send;
    public transient Long ts_last_card_render;
    public transient Long ts_last_card_typing;
    public Long ts_send;

    public final AiCardRenderInfo copy(String str, String str2, String str3, String str4, Integer num, Integer num2, Integer num3, String str5, String str6, String str7, String str8, Long l, Long l2, String str9, String str10, Long l3, Long l4, Long l5, Long l6, Long l7, boolean z, Long l8, Long l9, Long l10, Long l11, Long l12, Long l13, boolean z2, Long l14, Long l15, Long l16, Long l17, Long l18, Long l19, Long l20, Long l21, Long l22, Long l23, Long l24, Long l25, Long l26, Long l27, Long l28, Long l29, Integer num4, Integer num5, String card_render_status_info, long j, long j2, int i, int i2, Integer num6, Integer num7, Integer num8, long j3, boolean z3, HashMap<String, Object> extraMap, boolean z4, boolean z5, boolean z6, Long l30, Long l31, CopyOnWriteArrayList<JsonObject> displayList, Long l32, boolean z7, boolean z8, boolean z9) {
        Intrinsics.checkNotNullParameter(card_render_status_info, "card_render_status_info");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        Intrinsics.checkNotNullParameter(displayList, "displayList");
        return new AiCardRenderInfo(str, str2, str3, str4, num, num2, num3, str5, str6, str7, str8, l, l2, str9, str10, l3, l4, l5, l6, l7, z, l8, l9, l10, l11, l12, l13, z2, l14, l15, l16, l17, l18, l19, l20, l21, l22, l23, l24, l25, l26, l27, l28, l29, num4, num5, card_render_status_info, j, j2, i, i2, num6, num7, num8, j3, z3, extraMap, z4, z5, z6, l30, l31, displayList, l32, z7, z8, z9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiCardRenderInfo)) {
            return false;
        }
        AiCardRenderInfo aiCardRenderInfo = (AiCardRenderInfo) obj;
        return Intrinsics.areEqual(this.card_id, aiCardRenderInfo.card_id) && Intrinsics.areEqual(this.card_type_name, aiCardRenderInfo.card_type_name) && Intrinsics.areEqual(this.search_id, aiCardRenderInfo.search_id) && Intrinsics.areEqual(this.request_id, aiCardRenderInfo.request_id) && Intrinsics.areEqual(this.card_rank, aiCardRenderInfo.card_rank) && Intrinsics.areEqual(this.sub_card_rank, aiCardRenderInfo.sub_card_rank) && Intrinsics.areEqual(this.offset, aiCardRenderInfo.offset) && Intrinsics.areEqual(this.search_source, aiCardRenderInfo.search_source) && Intrinsics.areEqual(this.enter_from, aiCardRenderInfo.enter_from) && Intrinsics.areEqual(this.enter_from_second, aiCardRenderInfo.enter_from_second) && Intrinsics.areEqual(this.parent_id, aiCardRenderInfo.parent_id) && Intrinsics.areEqual(this.generation_type, aiCardRenderInfo.generation_type) && Intrinsics.areEqual(this.hit_cache, aiCardRenderInfo.hit_cache) && Intrinsics.areEqual(this.engine_model_config_name, aiCardRenderInfo.engine_model_config_name) && Intrinsics.areEqual(this.engine_model_config_version, aiCardRenderInfo.engine_model_config_version) && Intrinsics.areEqual(this.ts_general_send, aiCardRenderInfo.ts_general_send) && Intrinsics.areEqual(this.ts_send, aiCardRenderInfo.ts_send) && Intrinsics.areEqual(this.ts_card_receive_loading_data, aiCardRenderInfo.ts_card_receive_loading_data) && Intrinsics.areEqual(this.ts_card_show_loading_time, aiCardRenderInfo.ts_card_show_loading_time) && Intrinsics.areEqual(this.ts_card_receive_first_data, aiCardRenderInfo.ts_card_receive_first_data) && this.hasReceiveFirstDataByServer == aiCardRenderInfo.hasReceiveFirstDataByServer && Intrinsics.areEqual(this.ts_card_receive_last_data, aiCardRenderInfo.ts_card_receive_last_data) && Intrinsics.areEqual(this.ts_card_render_first_data, aiCardRenderInfo.ts_card_render_first_data) && Intrinsics.areEqual(this.ts_card_receive_first_word, aiCardRenderInfo.ts_card_receive_first_word) && Intrinsics.areEqual(this.ts_card_render_first_word, aiCardRenderInfo.ts_card_render_first_word) && Intrinsics.areEqual(this.ts_card_create_start, aiCardRenderInfo.ts_card_create_start) && Intrinsics.areEqual(this.ts_card_create_done, aiCardRenderInfo.ts_card_create_done) && this.card_is_reuse == aiCardRenderInfo.card_is_reuse && Intrinsics.areEqual(this.ts_card_bind_start, aiCardRenderInfo.ts_card_bind_start) && Intrinsics.areEqual(this.ts_card_bind_done, aiCardRenderInfo.ts_card_bind_done) && Intrinsics.areEqual(this.ts_card_attach_to_window_start, aiCardRenderInfo.ts_card_attach_to_window_start) && Intrinsics.areEqual(this.ts_card_attach_to_window_done, aiCardRenderInfo.ts_card_attach_to_window_done) && Intrinsics.areEqual(this.ts_card_bind_markdown_start, aiCardRenderInfo.ts_card_bind_markdown_start) && Intrinsics.areEqual(this.ts_card_bind_markdown_done, aiCardRenderInfo.ts_card_bind_markdown_done) && Intrinsics.areEqual(this.ts_card_render_first_word_typing_start, aiCardRenderInfo.ts_card_render_first_word_typing_start) && Intrinsics.areEqual(this.ts_card_render_first_word_typing_done, aiCardRenderInfo.ts_card_render_first_word_typing_done) && Intrinsics.areEqual(this.ts_card_render_first_word_markdown_start, aiCardRenderInfo.ts_card_render_first_word_markdown_start) && Intrinsics.areEqual(this.ts_card_render_first_word_markdown_done, aiCardRenderInfo.ts_card_render_first_word_markdown_done) && Intrinsics.areEqual(this.ts_card_render_reference_done, aiCardRenderInfo.ts_card_render_reference_done) && Intrinsics.areEqual(this.ts_card_content_start, aiCardRenderInfo.ts_card_content_start) && Intrinsics.areEqual(this.tc_card_render_time, aiCardRenderInfo.tc_card_render_time) && Intrinsics.areEqual(this.tc_card_loading_time, aiCardRenderInfo.tc_card_loading_time) && Intrinsics.areEqual(this.tc_card_render_text_time, aiCardRenderInfo.tc_card_render_text_time) && Intrinsics.areEqual(this.tc_card_receive_text_time, aiCardRenderInfo.tc_card_receive_text_time) && Intrinsics.areEqual(this.cnt_card_render_text_words, aiCardRenderInfo.cnt_card_render_text_words) && Intrinsics.areEqual(this.cnt_card_render_origin_text_words, aiCardRenderInfo.cnt_card_render_origin_text_words) && Intrinsics.areEqual(this.card_render_status_info, aiCardRenderInfo.card_render_status_info) && this.tc_card_render_max_stuck_time == aiCardRenderInfo.tc_card_render_max_stuck_time && this.stuck_max_duration == aiCardRenderInfo.stuck_max_duration && this.cnt_card_render_stuck_times == aiCardRenderInfo.cnt_card_render_stuck_times && this.cnt_card_render_text_stuck_times == aiCardRenderInfo.cnt_card_render_text_stuck_times && Intrinsics.areEqual(this.cnt_card_receive_text_words, aiCardRenderInfo.cnt_card_receive_text_words) && Intrinsics.areEqual(this.cnt_card_receive_media_count, aiCardRenderInfo.cnt_card_receive_media_count) && Intrinsics.areEqual(this.cnt_card_show_media_count, aiCardRenderInfo.cnt_card_show_media_count) && this.stuck_duration == aiCardRenderInfo.stuck_duration && this.card_has_default_content == aiCardRenderInfo.card_has_default_content && Intrinsics.areEqual(this.extraMap, aiCardRenderInfo.extraMap) && this.hasReplace == aiCardRenderInfo.hasReplace && this.tsRenderStartReplace == aiCardRenderInfo.tsRenderStartReplace && this.tsRenderDoneReplace == aiCardRenderInfo.tsRenderDoneReplace && Intrinsics.areEqual(this.ts_last_card_render, aiCardRenderInfo.ts_last_card_render) && Intrinsics.areEqual(this.ts_last_card_typing, aiCardRenderInfo.ts_last_card_typing) && Intrinsics.areEqual(this.displayList, aiCardRenderInfo.displayList) && Intrinsics.areEqual(this.tsCardRenderDoneLocal, aiCardRenderInfo.tsCardRenderDoneLocal) && this.hasReported == aiCardRenderInfo.hasReported && this.tsCardRenderDoneByCommonCardRendered == aiCardRenderInfo.tsCardRenderDoneByCommonCardRendered && this.needMerge == aiCardRenderInfo.needMerge;
    }

    public int hashCode() {
        String str = this.card_id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.card_type_name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.search_id;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.request_id;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.card_rank;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.sub_card_rank;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.offset;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str5 = this.search_source;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.enter_from;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.enter_from_second;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.parent_id;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Long l = this.generation_type;
        int iHashCode12 = (iHashCode11 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.hit_cache;
        int iHashCode13 = (iHashCode12 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str9 = this.engine_model_config_name;
        int iHashCode14 = (iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.engine_model_config_version;
        int iHashCode15 = (iHashCode14 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Long l3 = this.ts_general_send;
        int iHashCode16 = (iHashCode15 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.ts_send;
        int iHashCode17 = (iHashCode16 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.ts_card_receive_loading_data;
        int iHashCode18 = (iHashCode17 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.ts_card_show_loading_time;
        int iHashCode19 = (iHashCode18 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.ts_card_receive_first_data;
        int iHashCode20 = (((iHashCode19 + (l7 == null ? 0 : l7.hashCode())) * 31) + (this.hasReceiveFirstDataByServer ? 1231 : 1237)) * 31;
        Long l8 = this.ts_card_receive_last_data;
        int iHashCode21 = (iHashCode20 + (l8 == null ? 0 : l8.hashCode())) * 31;
        Long l9 = this.ts_card_render_first_data;
        int iHashCode22 = (iHashCode21 + (l9 == null ? 0 : l9.hashCode())) * 31;
        Long l10 = this.ts_card_receive_first_word;
        int iHashCode23 = (iHashCode22 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.ts_card_render_first_word;
        int iHashCode24 = (iHashCode23 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.ts_card_create_start;
        int iHashCode25 = (iHashCode24 + (l12 == null ? 0 : l12.hashCode())) * 31;
        Long l13 = this.ts_card_create_done;
        int iHashCode26 = (((iHashCode25 + (l13 == null ? 0 : l13.hashCode())) * 31) + (this.card_is_reuse ? 1231 : 1237)) * 31;
        Long l14 = this.ts_card_bind_start;
        int iHashCode27 = (iHashCode26 + (l14 == null ? 0 : l14.hashCode())) * 31;
        Long l15 = this.ts_card_bind_done;
        int iHashCode28 = (iHashCode27 + (l15 == null ? 0 : l15.hashCode())) * 31;
        Long l16 = this.ts_card_attach_to_window_start;
        int iHashCode29 = (iHashCode28 + (l16 == null ? 0 : l16.hashCode())) * 31;
        Long l17 = this.ts_card_attach_to_window_done;
        int iHashCode30 = (iHashCode29 + (l17 == null ? 0 : l17.hashCode())) * 31;
        Long l18 = this.ts_card_bind_markdown_start;
        int iHashCode31 = (iHashCode30 + (l18 == null ? 0 : l18.hashCode())) * 31;
        Long l19 = this.ts_card_bind_markdown_done;
        int iHashCode32 = (iHashCode31 + (l19 == null ? 0 : l19.hashCode())) * 31;
        Long l20 = this.ts_card_render_first_word_typing_start;
        int iHashCode33 = (iHashCode32 + (l20 == null ? 0 : l20.hashCode())) * 31;
        Long l21 = this.ts_card_render_first_word_typing_done;
        int iHashCode34 = (iHashCode33 + (l21 == null ? 0 : l21.hashCode())) * 31;
        Long l22 = this.ts_card_render_first_word_markdown_start;
        int iHashCode35 = (iHashCode34 + (l22 == null ? 0 : l22.hashCode())) * 31;
        Long l23 = this.ts_card_render_first_word_markdown_done;
        int iHashCode36 = (iHashCode35 + (l23 == null ? 0 : l23.hashCode())) * 31;
        Long l24 = this.ts_card_render_reference_done;
        int iHashCode37 = (iHashCode36 + (l24 == null ? 0 : l24.hashCode())) * 31;
        Long l25 = this.ts_card_content_start;
        int iHashCode38 = (iHashCode37 + (l25 == null ? 0 : l25.hashCode())) * 31;
        Long l26 = this.tc_card_render_time;
        int iHashCode39 = (iHashCode38 + (l26 == null ? 0 : l26.hashCode())) * 31;
        Long l27 = this.tc_card_loading_time;
        int iHashCode40 = (iHashCode39 + (l27 == null ? 0 : l27.hashCode())) * 31;
        Long l28 = this.tc_card_render_text_time;
        int iHashCode41 = (iHashCode40 + (l28 == null ? 0 : l28.hashCode())) * 31;
        Long l29 = this.tc_card_receive_text_time;
        int iHashCode42 = (iHashCode41 + (l29 == null ? 0 : l29.hashCode())) * 31;
        Integer num4 = this.cnt_card_render_text_words;
        int iHashCode43 = (iHashCode42 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.cnt_card_render_origin_text_words;
        int iHashCode44 = (((iHashCode43 + (num5 == null ? 0 : num5.hashCode())) * 31) + this.card_render_status_info.hashCode()) * 31;
        long j = this.tc_card_render_max_stuck_time;
        int i = (iHashCode44 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.stuck_max_duration;
        int i2 = (((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.cnt_card_render_stuck_times) * 31) + this.cnt_card_render_text_stuck_times) * 31;
        Integer num6 = this.cnt_card_receive_text_words;
        int iHashCode45 = (i2 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.cnt_card_receive_media_count;
        int iHashCode46 = (iHashCode45 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.cnt_card_show_media_count;
        int iHashCode47 = num8 == null ? 0 : num8.hashCode();
        long j3 = this.stuck_duration;
        int iHashCode48 = (((((((((((((iHashCode46 + iHashCode47) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.card_has_default_content ? 1231 : 1237)) * 31) + this.extraMap.hashCode()) * 31) + (this.hasReplace ? 1231 : 1237)) * 31) + (this.tsRenderStartReplace ? 1231 : 1237)) * 31) + (this.tsRenderDoneReplace ? 1231 : 1237)) * 31;
        Long l30 = this.ts_last_card_render;
        int iHashCode49 = (iHashCode48 + (l30 == null ? 0 : l30.hashCode())) * 31;
        Long l31 = this.ts_last_card_typing;
        int iHashCode50 = (((iHashCode49 + (l31 == null ? 0 : l31.hashCode())) * 31) + this.displayList.hashCode()) * 31;
        Long l32 = this.tsCardRenderDoneLocal;
        return ((((((iHashCode50 + (l32 != null ? l32.hashCode() : 0)) * 31) + (this.hasReported ? 1231 : 1237)) * 31) + (this.tsCardRenderDoneByCommonCardRendered ? 1231 : 1237)) * 31) + (this.needMerge ? 1231 : 1237);
    }

    public String toString() {
        return "AiCardRenderInfo(card_id=" + this.card_id + ", card_type_name=" + this.card_type_name + ", search_id=" + this.search_id + ", request_id=" + this.request_id + ", card_rank=" + this.card_rank + ", sub_card_rank=" + this.sub_card_rank + ", offset=" + this.offset + ", search_source=" + this.search_source + ", enter_from=" + this.enter_from + ", enter_from_second=" + this.enter_from_second + ", parent_id=" + this.parent_id + ", generation_type=" + this.generation_type + ", hit_cache=" + this.hit_cache + ", engine_model_config_name=" + this.engine_model_config_name + ", engine_model_config_version=" + this.engine_model_config_version + ", ts_general_send=" + this.ts_general_send + ", ts_send=" + this.ts_send + ", ts_card_receive_loading_data=" + this.ts_card_receive_loading_data + ", ts_card_show_loading_time=" + this.ts_card_show_loading_time + ", ts_card_receive_first_data=" + this.ts_card_receive_first_data + ", hasReceiveFirstDataByServer=" + this.hasReceiveFirstDataByServer + ", ts_card_receive_last_data=" + this.ts_card_receive_last_data + ", ts_card_render_first_data=" + this.ts_card_render_first_data + ", ts_card_receive_first_word=" + this.ts_card_receive_first_word + ", ts_card_render_first_word=" + this.ts_card_render_first_word + ", ts_card_create_start=" + this.ts_card_create_start + ", ts_card_create_done=" + this.ts_card_create_done + ", card_is_reuse=" + this.card_is_reuse + ", ts_card_bind_start=" + this.ts_card_bind_start + ", ts_card_bind_done=" + this.ts_card_bind_done + ", ts_card_attach_to_window_start=" + this.ts_card_attach_to_window_start + ", ts_card_attach_to_window_done=" + this.ts_card_attach_to_window_done + ", ts_card_bind_markdown_start=" + this.ts_card_bind_markdown_start + ", ts_card_bind_markdown_done=" + this.ts_card_bind_markdown_done + ", ts_card_render_first_word_typing_start=" + this.ts_card_render_first_word_typing_start + ", ts_card_render_first_word_typing_done=" + this.ts_card_render_first_word_typing_done + ", ts_card_render_first_word_markdown_start=" + this.ts_card_render_first_word_markdown_start + ", ts_card_render_first_word_markdown_done=" + this.ts_card_render_first_word_markdown_done + ", ts_card_render_reference_done=" + this.ts_card_render_reference_done + ", ts_card_content_start=" + this.ts_card_content_start + ", tc_card_render_time=" + this.tc_card_render_time + ", tc_card_loading_time=" + this.tc_card_loading_time + ", tc_card_render_text_time=" + this.tc_card_render_text_time + ", tc_card_receive_text_time=" + this.tc_card_receive_text_time + ", cnt_card_render_text_words=" + this.cnt_card_render_text_words + ", cnt_card_render_origin_text_words=" + this.cnt_card_render_origin_text_words + ", card_render_status_info=" + this.card_render_status_info + ", tc_card_render_max_stuck_time=" + this.tc_card_render_max_stuck_time + ", stuck_max_duration=" + this.stuck_max_duration + ", cnt_card_render_stuck_times=" + this.cnt_card_render_stuck_times + ", cnt_card_render_text_stuck_times=" + this.cnt_card_render_text_stuck_times + ", cnt_card_receive_text_words=" + this.cnt_card_receive_text_words + ", cnt_card_receive_media_count=" + this.cnt_card_receive_media_count + ", cnt_card_show_media_count=" + this.cnt_card_show_media_count + ", stuck_duration=" + this.stuck_duration + ", card_has_default_content=" + this.card_has_default_content + ", extraMap=" + this.extraMap + ", hasReplace=" + this.hasReplace + ", tsRenderStartReplace=" + this.tsRenderStartReplace + ", tsRenderDoneReplace=" + this.tsRenderDoneReplace + ", ts_last_card_render=" + this.ts_last_card_render + ", ts_last_card_typing=" + this.ts_last_card_typing + ", displayList=" + this.displayList + ", tsCardRenderDoneLocal=" + this.tsCardRenderDoneLocal + ", hasReported=" + this.hasReported + ", tsCardRenderDoneByCommonCardRendered=" + this.tsCardRenderDoneByCommonCardRendered + ", needMerge=" + this.needMerge + ')';
    }

    public final boolean getCard_has_default_content() {
        return this.card_has_default_content;
    }

    public final String getCard_id() {
        return this.card_id;
    }

    public final boolean getCard_is_reuse() {
        return this.card_is_reuse;
    }

    public final Integer getCard_rank() {
        return this.card_rank;
    }

    public final int getCard_render_status() {
        return this.card_render_status;
    }

    public final String getCard_render_status_info() {
        return this.card_render_status_info;
    }

    public final String getCard_type_name() {
        return this.card_type_name;
    }

    public final Integer getCnt_card_receive_media_count() {
        return this.cnt_card_receive_media_count;
    }

    public final Integer getCnt_card_receive_text_words() {
        return this.cnt_card_receive_text_words;
    }

    public final Integer getCnt_card_render_origin_text_words() {
        return this.cnt_card_render_origin_text_words;
    }

    public final int getCnt_card_render_stuck_times() {
        return this.cnt_card_render_stuck_times;
    }

    public final int getCnt_card_render_text_stuck_times() {
        return this.cnt_card_render_text_stuck_times;
    }

    public final Integer getCnt_card_render_text_words() {
        return this.cnt_card_render_text_words;
    }

    public final Integer getCnt_card_show_media_count() {
        return this.cnt_card_show_media_count;
    }

    public final CopyOnWriteArrayList<JsonObject> getDisplayList() {
        return this.displayList;
    }

    public final String getEngine_model_config_name() {
        return this.engine_model_config_name;
    }

    public final String getEngine_model_config_version() {
        return this.engine_model_config_version;
    }

    public final String getEnter_from() {
        return this.enter_from;
    }

    public final String getEnter_from_second() {
        return this.enter_from_second;
    }

    public final HashMap<String, Object> getExtraMap() {
        return this.extraMap;
    }

    public final Long getGeneration_type() {
        return this.generation_type;
    }

    public final boolean getHasReceiveFirstDataByServer() {
        return this.hasReceiveFirstDataByServer;
    }

    public final boolean getHasReplace() {
        return this.hasReplace;
    }

    public final boolean getHasReported() {
        return this.hasReported;
    }

    public final Long getHit_cache() {
        return this.hit_cache;
    }

    public final boolean getNeedMerge() {
        return this.needMerge;
    }

    public final Integer getOffset() {
        return this.offset;
    }

    public final String getParent_id() {
        return this.parent_id;
    }

    public final String getRequest_id() {
        return this.request_id;
    }

    public final String getSearch_id() {
        return this.search_id;
    }

    public final String getSearch_source() {
        return this.search_source;
    }

    public final long getStuck_duration() {
        return this.stuck_duration;
    }

    public final long getStuck_max_duration() {
        return this.stuck_max_duration;
    }

    public final Integer getSub_card_rank() {
        return this.sub_card_rank;
    }

    public final Long getTc_card_loading_time() {
        return this.tc_card_loading_time;
    }

    public final Long getTc_card_receive_text_time() {
        return this.tc_card_receive_text_time;
    }

    public final long getTc_card_render_max_stuck_time() {
        return this.tc_card_render_max_stuck_time;
    }

    public final Long getTc_card_render_text_time() {
        return this.tc_card_render_text_time;
    }

    public final Long getTc_card_render_time() {
        return this.tc_card_render_time;
    }

    public final boolean getTsCardRenderDoneByCommonCardRendered() {
        return this.tsCardRenderDoneByCommonCardRendered;
    }

    public final Long getTsCardRenderDoneLocal() {
        return this.tsCardRenderDoneLocal;
    }

    public final boolean getTsRenderDoneReplace() {
        return this.tsRenderDoneReplace;
    }

    public final boolean getTsRenderStartReplace() {
        return this.tsRenderStartReplace;
    }

    public final Long getTs_card_attach_to_window_done() {
        return this.ts_card_attach_to_window_done;
    }

    public final Long getTs_card_attach_to_window_start() {
        return this.ts_card_attach_to_window_start;
    }

    public final Long getTs_card_bind_done() {
        return this.ts_card_bind_done;
    }

    public final Long getTs_card_bind_markdown_done() {
        return this.ts_card_bind_markdown_done;
    }

    public final Long getTs_card_bind_markdown_start() {
        return this.ts_card_bind_markdown_start;
    }

    public final Long getTs_card_bind_start() {
        return this.ts_card_bind_start;
    }

    public final Long getTs_card_content_start() {
        return this.ts_card_content_start;
    }

    public final Long getTs_card_create_done() {
        return this.ts_card_create_done;
    }

    public final Long getTs_card_create_start() {
        return this.ts_card_create_start;
    }

    public final Long getTs_card_receive_first_data() {
        return this.ts_card_receive_first_data;
    }

    public final Long getTs_card_receive_first_word() {
        return this.ts_card_receive_first_word;
    }

    public final Long getTs_card_receive_last_data() {
        return this.ts_card_receive_last_data;
    }

    public final Long getTs_card_receive_last_word() {
        return this.ts_card_receive_last_word;
    }

    public final Long getTs_card_receive_loading_data() {
        return this.ts_card_receive_loading_data;
    }

    public final Long getTs_card_render_done() {
        return this.ts_card_render_done;
    }

    public final Long getTs_card_render_first_data() {
        return this.ts_card_render_first_data;
    }

    public final Long getTs_card_render_first_word() {
        return this.ts_card_render_first_word;
    }

    public final Long getTs_card_render_first_word_markdown_done() {
        return this.ts_card_render_first_word_markdown_done;
    }

    public final Long getTs_card_render_first_word_markdown_start() {
        return this.ts_card_render_first_word_markdown_start;
    }

    public final Long getTs_card_render_first_word_typing_done() {
        return this.ts_card_render_first_word_typing_done;
    }

    public final Long getTs_card_render_first_word_typing_start() {
        return this.ts_card_render_first_word_typing_start;
    }

    public final Long getTs_card_render_last_word() {
        return this.ts_card_render_last_word;
    }

    public final Long getTs_card_render_reference_done() {
        return this.ts_card_render_reference_done;
    }

    public final Long getTs_card_render_start() {
        return this.ts_card_render_start;
    }

    public final Long getTs_card_show_loading_time() {
        return this.ts_card_show_loading_time;
    }

    public final Long getTs_general_send() {
        return this.ts_general_send;
    }

    public final Long getTs_last_card_render() {
        return this.ts_last_card_render;
    }

    public final Long getTs_last_card_typing() {
        return this.ts_last_card_typing;
    }

    public final Long getTs_send() {
        return this.ts_send;
    }

    public AiCardRenderInfo(String str, String str2, String str3, String str4, Integer num, Integer num2, Integer num3, String str5, String str6, String str7, String str8, Long l, Long l2, String str9, String str10, Long l3, Long l4, Long l5, Long l6, Long l7, boolean z, Long l8, Long l9, Long l10, Long l11, Long l12, Long l13, boolean z2, Long l14, Long l15, Long l16, Long l17, Long l18, Long l19, Long l20, Long l21, Long l22, Long l23, Long l24, Long l25, Long l26, Long l27, Long l28, Long l29, Integer num4, Integer num5, String card_render_status_info, long j, long j2, int i, int i2, Integer num6, Integer num7, Integer num8, long j3, boolean z3, HashMap<String, Object> extraMap, boolean z4, boolean z5, boolean z6, Long l30, Long l31, CopyOnWriteArrayList<JsonObject> displayList, Long l32, boolean z7, boolean z8, boolean z9) {
        Intrinsics.checkNotNullParameter(card_render_status_info, "card_render_status_info");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        Intrinsics.checkNotNullParameter(displayList, "displayList");
        this.card_id = str;
        this.card_type_name = str2;
        this.search_id = str3;
        this.request_id = str4;
        this.card_rank = num;
        this.sub_card_rank = num2;
        this.offset = num3;
        this.search_source = str5;
        this.enter_from = str6;
        this.enter_from_second = str7;
        this.parent_id = str8;
        this.generation_type = l;
        this.hit_cache = l2;
        this.engine_model_config_name = str9;
        this.engine_model_config_version = str10;
        this.ts_general_send = l3;
        this.ts_send = l4;
        this.ts_card_receive_loading_data = l5;
        this.ts_card_show_loading_time = l6;
        this.ts_card_receive_first_data = l7;
        this.hasReceiveFirstDataByServer = z;
        this.ts_card_receive_last_data = l8;
        this.ts_card_render_first_data = l9;
        this.ts_card_receive_first_word = l10;
        this.ts_card_render_first_word = l11;
        this.ts_card_create_start = l12;
        this.ts_card_create_done = l13;
        this.card_is_reuse = z2;
        this.ts_card_bind_start = l14;
        this.ts_card_bind_done = l15;
        this.ts_card_attach_to_window_start = l16;
        this.ts_card_attach_to_window_done = l17;
        this.ts_card_bind_markdown_start = l18;
        this.ts_card_bind_markdown_done = l19;
        this.ts_card_render_first_word_typing_start = l20;
        this.ts_card_render_first_word_typing_done = l21;
        this.ts_card_render_first_word_markdown_start = l22;
        this.ts_card_render_first_word_markdown_done = l23;
        this.ts_card_render_reference_done = l24;
        this.ts_card_content_start = l25;
        this.tc_card_render_time = l26;
        this.tc_card_loading_time = l27;
        this.tc_card_render_text_time = l28;
        this.tc_card_receive_text_time = l29;
        this.cnt_card_render_text_words = num4;
        this.cnt_card_render_origin_text_words = num5;
        this.card_render_status_info = card_render_status_info;
        this.tc_card_render_max_stuck_time = j;
        this.stuck_max_duration = j2;
        this.cnt_card_render_stuck_times = i;
        this.cnt_card_render_text_stuck_times = i2;
        this.cnt_card_receive_text_words = num6;
        this.cnt_card_receive_media_count = num7;
        this.cnt_card_show_media_count = num8;
        this.stuck_duration = j3;
        this.card_has_default_content = z3;
        this.extraMap = extraMap;
        this.hasReplace = z4;
        this.tsRenderStartReplace = z5;
        this.tsRenderDoneReplace = z6;
        this.ts_last_card_render = l30;
        this.ts_last_card_typing = l31;
        this.displayList = displayList;
        this.tsCardRenderDoneLocal = l32;
        this.hasReported = z7;
        this.tsCardRenderDoneByCommonCardRendered = z8;
        this.needMerge = z9;
    }

    public AiCardRenderInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "unknown", 0L, 0L, 0, 0, null, null, null, 0L, false, new HashMap(), false, false, false, null, null, new CopyOnWriteArrayList(), null, false, false, true);
    }

    public final JSONObject toJSONObject() throws JSONException {
        boolean z;
        JSONObject jSONObject = new JSONObject();
        String str = this.card_id;
        if (str != null) {
            jSONObject.put("card_id", str);
        }
        String str2 = this.card_type_name;
        if (str2 != null) {
            jSONObject.put("card_type_name", str2);
        }
        String str3 = this.search_id;
        if (str3 != null) {
            jSONObject.put("search_id", str3);
        }
        String str4 = this.request_id;
        if (str4 != null) {
            jSONObject.put("request_id", str4);
        }
        Integer num = this.card_rank;
        if (num != null) {
            jSONObject.put("card_rank", num.intValue());
        }
        jSONObject.putOpt("sub_card_rank", this.sub_card_rank);
        jSONObject.putOpt("offset", this.offset);
        String str5 = this.search_source;
        if (str5 != null) {
            jSONObject.put("search_source", str5);
        }
        String str6 = this.enter_from;
        if (str6 != null) {
            jSONObject.put("enter_from", str6);
        }
        String str7 = this.enter_from_second;
        if (str7 != null) {
            jSONObject.put("enter_from_second", str7);
        }
        jSONObject.putOpt("parent_id", this.parent_id);
        Long l = this.generation_type;
        if (l != null) {
            jSONObject.put("generation_type", l.longValue());
        }
        Long l2 = this.hit_cache;
        if (l2 != null) {
            jSONObject.put("hit_cache", l2.longValue());
        }
        String str8 = this.engine_model_config_name;
        if (str8 != null) {
            jSONObject.put("engine_model_config_name", str8);
        }
        String str9 = this.engine_model_config_version;
        if (str9 != null) {
            jSONObject.put("engine_model_config_version", str9);
        }
        Long l3 = this.ts_general_send;
        if (l3 != null) {
            jSONObject.put("ts_general_send", l3.longValue());
        }
        Long l4 = this.ts_send;
        if (l4 != null) {
            jSONObject.put("ts_send", l4.longValue());
        }
        Long l5 = this.ts_card_receive_loading_data;
        if (l5 != null) {
            jSONObject.put("ts_card_receive_loading_data", l5.longValue());
        }
        Long l6 = this.ts_card_show_loading_time;
        if (l6 != null) {
            jSONObject.put("ts_card_show_loading_time", l6.longValue());
        }
        Long l7 = this.ts_card_receive_first_data;
        if (l7 != null) {
            jSONObject.put("ts_card_receive_first_data", l7.longValue());
        }
        Long l8 = this.ts_card_receive_last_data;
        if (l8 != null) {
            jSONObject.put("ts_card_receive_last_data", l8.longValue());
        }
        Long l9 = this.ts_card_render_first_data;
        if (l9 != null) {
            jSONObject.put("ts_card_render_first_data", l9.longValue());
        }
        Long l10 = this.ts_card_render_start;
        if (l10 != null) {
            jSONObject.put("ts_card_render_start", l10.longValue());
        }
        Long l11 = this.ts_card_render_done;
        if (l11 != null) {
            jSONObject.put("ts_card_render_done", l11.longValue());
        }
        Long l12 = this.ts_card_receive_first_word;
        if (l12 != null) {
            jSONObject.put("ts_card_receive_first_word", l12.longValue());
        }
        Long l13 = this.ts_card_receive_last_word;
        if (l13 != null) {
            jSONObject.put("ts_card_receive_last_word", l13.longValue());
        }
        Long l14 = this.ts_card_render_first_word;
        if (l14 != null) {
            jSONObject.put("ts_card_render_first_word", l14.longValue());
        }
        Long l15 = this.ts_card_render_last_word;
        if (l15 != null) {
            jSONObject.put("ts_card_render_last_word", l15.longValue());
        }
        Long l16 = this.ts_card_create_start;
        if (l16 != null) {
            jSONObject.put("ts_card_create_start", l16.longValue());
        }
        Long l17 = this.ts_card_create_done;
        if (l17 != null) {
            jSONObject.put("ts_card_create_done", l17.longValue());
        }
        jSONObject.put("card_is_reuse", this.card_is_reuse);
        Long l18 = this.ts_card_bind_start;
        if (l18 != null) {
            jSONObject.put("ts_card_bind_start", l18.longValue());
        }
        Long l19 = this.ts_card_bind_done;
        if (l19 != null) {
            jSONObject.put("ts_card_bind_done", l19.longValue());
        }
        Long l20 = this.ts_card_attach_to_window_start;
        if (l20 != null) {
            jSONObject.put("ts_card_attach_to_window_start", l20.longValue());
        }
        Long l21 = this.ts_card_attach_to_window_done;
        if (l21 != null) {
            jSONObject.put("ts_card_attach_to_window_done", l21.longValue());
        }
        Long l22 = this.ts_card_bind_markdown_start;
        if (l22 != null) {
            jSONObject.put("ts_card_bind_markdown_start", l22.longValue());
        }
        Long l23 = this.ts_card_bind_markdown_done;
        if (l23 != null) {
            jSONObject.put("ts_card_bind_markdown_done", l23.longValue());
        }
        Long l24 = this.ts_card_render_first_word_typing_start;
        if (l24 != null) {
            jSONObject.put("ts_card_render_first_word_typing_start", l24.longValue());
        }
        Long l25 = this.ts_card_render_first_word_typing_done;
        if (l25 != null) {
            jSONObject.put("ts_card_render_first_word_typing_done", l25.longValue());
        }
        Long l26 = this.ts_card_render_first_word_markdown_start;
        if (l26 != null) {
            jSONObject.put("ts_card_render_first_word_markdown_start", l26.longValue());
        }
        Long l27 = this.ts_card_render_first_word_markdown_done;
        if (l27 != null) {
            jSONObject.put("ts_card_render_first_word_markdown_done", l27.longValue());
        }
        Long l28 = this.ts_card_render_reference_done;
        if (l28 != null) {
            jSONObject.put("ts_card_render_reference_done", l28.longValue());
        }
        Long l29 = this.ts_card_content_start;
        if (l29 != null) {
            jSONObject.put("ts_card_content_start", l29.longValue());
        }
        Long l30 = this.tc_card_render_time;
        if (l30 != null) {
            jSONObject.put("tc_card_render_time", l30.longValue());
        }
        Long l31 = this.tc_card_receive_text_time;
        if (l31 != null) {
            jSONObject.put("tc_card_receive_text_time", l31.longValue());
        }
        Long l32 = this.tc_card_loading_time;
        if (l32 != null) {
            jSONObject.put("tc_card_loading_time", l32.longValue());
        }
        Long l33 = this.tc_card_render_text_time;
        if (l33 != null) {
            jSONObject.put("tc_card_render_text_time", l33.longValue());
        }
        Integer num2 = this.cnt_card_render_text_words;
        if (num2 != null) {
            jSONObject.put("cnt_card_render_text_words", num2.intValue());
        }
        Integer num3 = this.cnt_card_render_origin_text_words;
        if (num3 != null) {
            jSONObject.put("cnt_card_render_origin_text_words", num3.intValue());
        }
        jSONObject.put("card_render_status", this.card_render_status);
        String str10 = this.card_render_status_info;
        if (str10 != null) {
            jSONObject.put("card_render_status_info", str10);
        }
        Long lValueOf = Long.valueOf(this.tc_card_render_max_stuck_time);
        if (lValueOf.longValue() >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            jSONObject.put("tc_card_render_max_stuck_time", lValueOf.longValue());
        }
        Long lValueOf2 = Long.valueOf(this.stuck_max_duration);
        if (lValueOf2.longValue() >= 0) {
            jSONObject.put("stuck_max_duration", lValueOf2.longValue());
        }
        Integer numValueOf = Integer.valueOf(this.cnt_card_render_stuck_times);
        if (numValueOf.intValue() >= 0) {
            jSONObject.put("cnt_card_render_stuck_times", numValueOf.intValue());
        }
        Integer numValueOf2 = Integer.valueOf(this.cnt_card_render_text_stuck_times);
        if (numValueOf2.intValue() >= 0) {
            jSONObject.put("cnt_card_render_text_stuck_times", numValueOf2.intValue());
        }
        Integer num4 = this.cnt_card_receive_media_count;
        if (num4 != null) {
            jSONObject.put("cnt_card_receive_media_count", num4.intValue());
        }
        Integer num5 = this.cnt_card_receive_text_words;
        if (num5 != null && num5.intValue() > 0) {
            jSONObject.put("cnt_card_receive_text_words", num5.intValue());
        }
        Integer num6 = this.cnt_card_show_media_count;
        if (num6 != null) {
            jSONObject.put("cnt_card_show_media_count", num6.intValue());
        }
        Long lValueOf3 = Long.valueOf(this.stuck_duration);
        if (lValueOf3.longValue() >= 0) {
            jSONObject.put("stuck_duration", lValueOf3.longValue());
        }
        jSONObject.putOpt("card_has_default_content", Boolean.valueOf(this.card_has_default_content));
        for (Map.Entry<String, Object> entry : this.extraMap.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                jSONObject.put(key, value);
            }
        }
        return jSONObject;
    }

    public final Map<String, Object> toMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = this.card_id;
        if (str != null) {
            linkedHashMap.put("card_id", str);
        }
        String str2 = this.card_type_name;
        if (str2 != null) {
            linkedHashMap.put("card_type_name", str2);
        }
        String str3 = this.search_id;
        if (str3 != null) {
            linkedHashMap.put("search_id", str3);
        }
        String str4 = this.request_id;
        if (str4 != null) {
            linkedHashMap.put("request_id", str4);
        }
        Integer num = this.card_rank;
        if (num != null) {
            linkedHashMap.put("card_rank", Integer.valueOf(num.intValue()));
        }
        Integer num2 = this.sub_card_rank;
        if (num2 != null) {
            linkedHashMap.put("sub_card_rank", Integer.valueOf(num2.intValue()));
        }
        Integer num3 = this.offset;
        if (num3 != null) {
            linkedHashMap.put("offset", Integer.valueOf(num3.intValue()));
        }
        String str5 = this.search_source;
        if (str5 != null) {
            linkedHashMap.put("search_source", str5);
        }
        String str6 = this.enter_from;
        if (str6 != null) {
            linkedHashMap.put("enter_from", str6);
        }
        String str7 = this.enter_from_second;
        if (str7 != null) {
            linkedHashMap.put("enter_from_second", str7);
        }
        String str8 = this.parent_id;
        if (str8 != null) {
            linkedHashMap.put("parent_id", str8);
        }
        Long l = this.generation_type;
        if (l != null) {
            linkedHashMap.put("generation_type", Long.valueOf(l.longValue()));
        }
        Long l2 = this.hit_cache;
        if (l2 != null) {
            linkedHashMap.put("hit_cache", Long.valueOf(l2.longValue()));
        }
        String str9 = this.engine_model_config_name;
        if (str9 != null) {
            linkedHashMap.put("engine_model_config_name", str9);
        }
        String str10 = this.engine_model_config_version;
        if (str10 != null) {
            linkedHashMap.put("engine_model_config_version", str10);
        }
        Long l3 = this.ts_general_send;
        if (l3 != null) {
            linkedHashMap.put("ts_general_send", Long.valueOf(l3.longValue()));
        }
        Long l4 = this.ts_send;
        if (l4 != null) {
            linkedHashMap.put("ts_send", Long.valueOf(l4.longValue()));
        }
        Long l5 = this.ts_card_receive_loading_data;
        if (l5 != null) {
            linkedHashMap.put("ts_card_receive_loading_data", Long.valueOf(l5.longValue()));
        }
        Long l6 = this.ts_card_show_loading_time;
        if (l6 != null) {
            linkedHashMap.put("ts_card_show_loading_time", Long.valueOf(l6.longValue()));
        }
        Long l7 = this.ts_card_receive_first_data;
        if (l7 != null) {
            linkedHashMap.put("ts_card_receive_first_data", Long.valueOf(l7.longValue()));
        }
        Long l8 = this.ts_card_receive_last_data;
        if (l8 != null) {
            linkedHashMap.put("ts_card_receive_last_data", Long.valueOf(l8.longValue()));
        }
        Long l9 = this.ts_card_render_first_data;
        if (l9 != null) {
            linkedHashMap.put("ts_card_render_first_data", Long.valueOf(l9.longValue()));
        }
        Long l10 = this.ts_card_render_start;
        if (l10 != null) {
            linkedHashMap.put("ts_card_render_start", Long.valueOf(l10.longValue()));
        }
        Long l11 = this.ts_card_render_done;
        if (l11 != null) {
            linkedHashMap.put("ts_card_render_done", Long.valueOf(l11.longValue()));
        }
        Long l12 = this.ts_card_receive_first_word;
        if (l12 != null) {
            linkedHashMap.put("ts_card_receive_first_word", Long.valueOf(l12.longValue()));
        }
        Long l13 = this.ts_card_receive_last_word;
        if (l13 != null) {
            linkedHashMap.put("ts_card_receive_last_word", Long.valueOf(l13.longValue()));
        }
        Long l14 = this.ts_card_render_first_word;
        if (l14 != null) {
            linkedHashMap.put("ts_card_render_first_word", Long.valueOf(l14.longValue()));
        }
        Long l15 = this.ts_card_render_last_word;
        if (l15 != null) {
            linkedHashMap.put("ts_card_render_last_word", Long.valueOf(l15.longValue()));
        }
        Long l16 = this.ts_card_create_start;
        if (l16 != null) {
            linkedHashMap.put("ts_card_create_start", Long.valueOf(l16.longValue()));
        }
        Long l17 = this.ts_card_create_done;
        if (l17 != null) {
            linkedHashMap.put("ts_card_create_done", Long.valueOf(l17.longValue()));
        }
        linkedHashMap.put("card_is_reuse", Boolean.valueOf(this.card_is_reuse));
        Long l18 = this.ts_card_bind_start;
        if (l18 != null) {
            linkedHashMap.put("ts_card_bind_start", Long.valueOf(l18.longValue()));
        }
        Long l19 = this.ts_card_bind_done;
        if (l19 != null) {
            linkedHashMap.put("ts_card_bind_done", Long.valueOf(l19.longValue()));
        }
        Long l20 = this.ts_card_attach_to_window_start;
        if (l20 != null) {
            linkedHashMap.put("ts_card_attach_to_window_start", Long.valueOf(l20.longValue()));
        }
        Long l21 = this.ts_card_attach_to_window_done;
        if (l21 != null) {
            linkedHashMap.put("ts_card_attach_to_window_done", Long.valueOf(l21.longValue()));
        }
        Long l22 = this.ts_card_bind_markdown_start;
        if (l22 != null) {
            linkedHashMap.put("ts_card_bind_markdown_start", Long.valueOf(l22.longValue()));
        }
        Long l23 = this.ts_card_bind_markdown_done;
        if (l23 != null) {
            linkedHashMap.put("ts_card_bind_markdown_done", Long.valueOf(l23.longValue()));
        }
        Long l24 = this.ts_card_render_first_word_typing_start;
        if (l24 != null) {
            linkedHashMap.put("ts_card_render_first_word_typing_start", Long.valueOf(l24.longValue()));
        }
        Long l25 = this.ts_card_render_first_word_typing_done;
        if (l25 != null) {
            linkedHashMap.put("ts_card_render_first_word_typing_done", Long.valueOf(l25.longValue()));
        }
        Long l26 = this.ts_card_render_first_word_markdown_start;
        if (l26 != null) {
            linkedHashMap.put("ts_card_render_first_word_markdown_start", Long.valueOf(l26.longValue()));
        }
        Long l27 = this.ts_card_render_first_word_markdown_done;
        if (l27 != null) {
            linkedHashMap.put("ts_card_render_first_word_markdown_done", Long.valueOf(l27.longValue()));
        }
        Long l28 = this.ts_card_render_reference_done;
        if (l28 != null) {
            linkedHashMap.put("ts_card_render_reference_done", Long.valueOf(l28.longValue()));
        }
        Long l29 = this.ts_card_content_start;
        if (l29 != null) {
            linkedHashMap.put("ts_card_content_start", Long.valueOf(l29.longValue()));
        }
        Long l30 = this.tc_card_render_time;
        if (l30 != null) {
            linkedHashMap.put("tc_card_render_time", Long.valueOf(l30.longValue()));
        }
        Long l31 = this.tc_card_loading_time;
        if (l31 != null) {
            linkedHashMap.put("tc_card_loading_time", Long.valueOf(l31.longValue()));
        }
        Long l32 = this.tc_card_render_text_time;
        if (l32 != null) {
            linkedHashMap.put("tc_card_render_text_time", Long.valueOf(l32.longValue()));
        }
        Long l33 = this.tc_card_receive_text_time;
        if (l33 != null) {
            linkedHashMap.put("tc_card_receive_text_time", Long.valueOf(l33.longValue()));
        }
        Integer num4 = this.cnt_card_render_text_words;
        if (num4 != null) {
            linkedHashMap.put("cnt_card_render_text_words", Integer.valueOf(num4.intValue()));
        }
        Integer num5 = this.cnt_card_render_origin_text_words;
        if (num5 != null) {
            linkedHashMap.put("cnt_card_render_origin_text_words", Integer.valueOf(num5.intValue()));
        }
        linkedHashMap.put("card_render_status", Integer.valueOf(this.card_render_status));
        linkedHashMap.put("card_render_status_info", this.card_render_status_info);
        linkedHashMap.put("tc_card_render_max_stuck_time", Long.valueOf(this.tc_card_render_max_stuck_time));
        linkedHashMap.put("stuck_max_duration", Long.valueOf(this.stuck_max_duration));
        linkedHashMap.put("cnt_card_render_stuck_times", Integer.valueOf(this.cnt_card_render_stuck_times));
        linkedHashMap.put("cnt_card_render_text_stuck_times", Integer.valueOf(this.cnt_card_render_text_stuck_times));
        Integer num6 = this.cnt_card_receive_media_count;
        if (num6 != null) {
            linkedHashMap.put("cnt_card_receive_media_count", Integer.valueOf(num6.intValue()));
        }
        Integer num7 = this.cnt_card_receive_text_words;
        if (num7 != null) {
            linkedHashMap.put("cnt_card_receive_text_words", Integer.valueOf(num7.intValue()));
        }
        Integer num8 = this.cnt_card_show_media_count;
        if (num8 != null) {
            linkedHashMap.put("cnt_card_show_count", Integer.valueOf(num8.intValue()));
        }
        linkedHashMap.put("stuck_duration", Long.valueOf(this.stuck_duration));
        linkedHashMap.put("card_has_default_content", Boolean.valueOf(this.card_has_default_content));
        linkedHashMap.putAll(this.extraMap);
        return linkedHashMap;
    }

    public final void setCard_has_default_content(boolean z) {
        this.card_has_default_content = z;
    }

    public final void setCard_id(String str) {
        this.card_id = str;
    }

    public final void setCard_is_reuse(boolean z) {
        this.card_is_reuse = z;
    }

    public final void setCard_rank(Integer num) {
        this.card_rank = num;
    }

    public final void setCard_type_name(String str) {
        this.card_type_name = str;
    }

    public final void setCnt_card_receive_media_count(Integer num) {
        this.cnt_card_receive_media_count = num;
    }

    public final void setCnt_card_receive_text_words(Integer num) {
        this.cnt_card_receive_text_words = num;
    }

    public final void setCnt_card_render_origin_text_words(Integer num) {
        this.cnt_card_render_origin_text_words = num;
    }

    public final void setCnt_card_render_stuck_times(int i) {
        this.cnt_card_render_stuck_times = i;
    }

    public final void setCnt_card_render_text_stuck_times(int i) {
        this.cnt_card_render_text_stuck_times = i;
    }

    public final void setCnt_card_render_text_words(Integer num) {
        this.cnt_card_render_text_words = num;
    }

    public final void setCnt_card_show_media_count(Integer num) {
        this.cnt_card_show_media_count = num;
    }

    public final void setEngine_model_config_name(String str) {
        this.engine_model_config_name = str;
    }

    public final void setEngine_model_config_version(String str) {
        this.engine_model_config_version = str;
    }

    public final void setEnter_from(String str) {
        this.enter_from = str;
    }

    public final void setEnter_from_second(String str) {
        this.enter_from_second = str;
    }

    public final void setGeneration_type(Long l) {
        this.generation_type = l;
    }

    public final void setHasReceiveFirstDataByServer(boolean z) {
        this.hasReceiveFirstDataByServer = z;
    }

    public final void setHasReplace(boolean z) {
        this.hasReplace = z;
    }

    public final void setHasReported(boolean z) {
        this.hasReported = z;
    }

    public final void setHit_cache(Long l) {
        this.hit_cache = l;
    }

    public final void setNeedMerge(boolean z) {
        this.needMerge = z;
    }

    public final void setOffset(Integer num) {
        this.offset = num;
    }

    public final void setParent_id(String str) {
        this.parent_id = str;
    }

    public final void setRequest_id(String str) {
        this.request_id = str;
    }

    public final void setSearch_id(String str) {
        this.search_id = str;
    }

    public final void setSearch_source(String str) {
        this.search_source = str;
    }

    public final void setStuck_duration(long j) {
        this.stuck_duration = j;
    }

    public final void setStuck_max_duration(long j) {
        this.stuck_max_duration = j;
    }

    public final void setSub_card_rank(Integer num) {
        this.sub_card_rank = num;
    }

    public final void setTc_card_loading_time(Long l) {
        this.tc_card_loading_time = l;
    }

    public final void setTc_card_receive_text_time(Long l) {
        this.tc_card_receive_text_time = l;
    }

    public final void setTc_card_render_max_stuck_time(long j) {
        this.tc_card_render_max_stuck_time = j;
    }

    public final void setTc_card_render_text_time(Long l) {
        this.tc_card_render_text_time = l;
    }

    public final void setTc_card_render_time(Long l) {
        this.tc_card_render_time = l;
    }

    public final void setTsCardRenderDoneByCommonCardRendered(boolean z) {
        this.tsCardRenderDoneByCommonCardRendered = z;
    }

    public final void setTsCardRenderDoneLocal(Long l) {
        this.tsCardRenderDoneLocal = l;
    }

    public final void setTsRenderDoneReplace(boolean z) {
        this.tsRenderDoneReplace = z;
    }

    public final void setTsRenderStartReplace(boolean z) {
        this.tsRenderStartReplace = z;
    }

    public final void setTs_card_attach_to_window_done(Long l) {
        this.ts_card_attach_to_window_done = l;
    }

    public final void setTs_card_attach_to_window_start(Long l) {
        this.ts_card_attach_to_window_start = l;
    }

    public final void setTs_card_bind_done(Long l) {
        this.ts_card_bind_done = l;
    }

    public final void setTs_card_bind_markdown_done(Long l) {
        this.ts_card_bind_markdown_done = l;
    }

    public final void setTs_card_bind_markdown_start(Long l) {
        this.ts_card_bind_markdown_start = l;
    }

    public final void setTs_card_bind_start(Long l) {
        this.ts_card_bind_start = l;
    }

    public final void setTs_card_content_start(Long l) {
        this.ts_card_content_start = l;
    }

    public final void setTs_card_create_done(Long l) {
        this.ts_card_create_done = l;
    }

    public final void setTs_card_create_start(Long l) {
        this.ts_card_create_start = l;
    }

    public final void setTs_card_receive_first_data(Long l) {
        this.ts_card_receive_first_data = l;
    }

    public final void setTs_card_receive_first_word(Long l) {
        this.ts_card_receive_first_word = l;
    }

    public final void setTs_card_receive_last_data(Long l) {
        this.ts_card_receive_last_data = l;
    }

    public final void setTs_card_receive_loading_data(Long l) {
        this.ts_card_receive_loading_data = l;
    }

    public final void setTs_card_render_first_data(Long l) {
        this.ts_card_render_first_data = l;
    }

    public final void setTs_card_render_first_word(Long l) {
        this.ts_card_render_first_word = l;
    }

    public final void setTs_card_render_first_word_markdown_done(Long l) {
        this.ts_card_render_first_word_markdown_done = l;
    }

    public final void setTs_card_render_first_word_markdown_start(Long l) {
        this.ts_card_render_first_word_markdown_start = l;
    }

    public final void setTs_card_render_first_word_typing_done(Long l) {
        this.ts_card_render_first_word_typing_done = l;
    }

    public final void setTs_card_render_first_word_typing_start(Long l) {
        this.ts_card_render_first_word_typing_start = l;
    }

    public final void setTs_card_render_reference_done(Long l) {
        this.ts_card_render_reference_done = l;
    }

    public final void setTs_card_show_loading_time(Long l) {
        this.ts_card_show_loading_time = l;
    }

    public final void setTs_general_send(Long l) {
        this.ts_general_send = l;
    }

    public final void setTs_last_card_render(Long l) {
        this.ts_last_card_render = l;
    }

    public final void setTs_last_card_typing(Long l) {
        this.ts_last_card_typing = l;
    }

    public final void setTs_send(Long l) {
        this.ts_send = l;
    }

    public final void setCard_render_status_info(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.card_render_status_info = str;
    }

    public final void setDisplayList(CopyOnWriteArrayList<JsonObject> copyOnWriteArrayList) {
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "<set-?>");
        this.displayList = copyOnWriteArrayList;
    }

    public final void setExtraMap(HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.extraMap = map;
    }

    public final void setTs_card_receive_last_word(Long l) {
        this.ts_card_receive_last_word = l;
        this.tc_card_receive_text_time = C1205550hMs.LIZ(l, this.ts_card_receive_first_word);
    }

    public final void setTs_card_render_done(Long l) {
        this.ts_card_render_done = l;
        this.tc_card_render_time = C1205550hMs.LIZ(l, this.ts_card_render_start);
    }

    public final void setTs_card_render_last_word(Long l) {
        this.ts_card_render_last_word = l;
        this.tc_card_render_text_time = C1205550hMs.LIZ(l, this.ts_card_render_first_word);
    }

    public final void setTs_card_render_start(Long l) {
        this.ts_card_render_start = l;
        this.tc_card_loading_time = C1205550hMs.LIZ(l, this.ts_card_show_loading_time);
    }

    public final void setCard_render_status(int i) {
        boolean z;
        this.card_render_status = i;
        if (this.card_render_status_info.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str = "unknown";
        if (z || Intrinsics.areEqual(this.card_render_status_info, "unknown")) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 5) {
                        str = "screen_attachment_failed";
                    }
                } else {
                    str = "timeout";
                }
            } else {
                str = "success";
            }
            this.card_render_status_info = str;
        }
    }
}
