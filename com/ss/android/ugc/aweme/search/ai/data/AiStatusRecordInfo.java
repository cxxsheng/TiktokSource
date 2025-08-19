package com.ss.android.ugc.aweme.search.ai.data;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class AiStatusRecordInfo {
    public Integer answer_length;
    public String answer_mission_key;
    public int answer_receive_status;
    public Integer answer_render_status;
    public String answer_render_type;
    public int answer_trigger_append_count;
    public transient HashMap<String, Object> cardMetricsMap;
    public Boolean card_has_default_content;
    public Boolean card_is_reuse;
    public Long cards_full_duration;
    public long cards_typing_stuck_max_duration;
    public Integer client_answers_length;
    public int client_dynamic_card_error_count;
    public String client_dynamic_card_error_latest_info;
    public int cnt_card_render_fail;
    public String conversation_id;
    public String enter_from;
    public String enter_from_second;
    public transient HashMap<String, Object> extra;
    public boolean first_card_render_finish;
    public Long full_duration;
    public String interrupted_reason;
    public final int mob_version;
    public Integer network_status;
    public Integer original_answer_length;
    public String page_name;
    public boolean paused;
    public String receive_answer_error_info;
    public Integer receive_answer_status;
    public Float receive_cost_per_word;
    public String receive_recommend_error_info;
    public int receive_recommend_status;
    public Float render_cost_per_word;
    public String request_id;
    public long request_recommend_to_receive_recommend;
    public int reuse_request;
    public String search_ai_type;
    public String search_id;
    public String search_query;
    public String search_source;
    public long send_to_answer_render_first_word;
    public long send_to_receive_answer;
    public long send_to_receive_first_word;
    public long send_to_show_query;
    public transient HashMap<String, Object> serverMetricsMap;
    public int sse_card_count;
    public int sse_cmd_append_count;
    public int sse_cmd_new_card_count;
    public int sse_cmd_remove_count;
    public int sse_cmd_replace_count;
    public int sse_retry_count;
    public Long stuck_duration;
    public long stuck_max_duration;
    public Long tc_card_render_text_time;
    public Long ts_answer_attach_to_window;
    public Long ts_answer_render_done;
    public Long ts_answer_render_first_word;
    public long ts_answer_render_last_word;
    public Long ts_card_attach_to_window;
    public Long ts_card_bind;
    public Long ts_card_render_first_word;
    public Long ts_card_render_first_word_prepared;
    public Long ts_card_render_first_word_typing;
    public Long ts_card_render_last_word;
    public Long ts_card_render_reference;
    public Long ts_card_render_reference_done;
    public long ts_click;
    public long ts_client_receive_first_card;
    public long ts_client_receive_last_word;
    public long ts_client_render_first_card_end;
    public long ts_client_render_first_card_start;
    public Long ts_client_request_prefetch;
    public long ts_client_send_first_word;
    public long ts_done;
    public Long ts_end;
    public long ts_general_request;
    public long ts_general_send;
    public Long ts_interrupted;
    public transient Long ts_last_card_render;
    public transient Long ts_last_card_render_first_word;
    public transient Long ts_last_card_typing;
    public long ts_receive_ai_placeholder;
    public long ts_receive_answer;
    public long ts_receive_first_word;
    public long ts_receive_last_word;
    public long ts_receive_recommend;
    public long ts_receive_recommend_request_signal;
    public Long ts_receive_security_card;
    public long ts_recommend_render_done;
    public long ts_recommend_render_start;
    public long ts_request_answer;
    public long ts_request_recommend;
    public long ts_send;
    public long ts_show_query;

    public final AiStatusRecordInfo copy(Float f, Integer num, Integer num2, Long l, String str, Long l2, Long l3, Integer num3, Integer num4, Integer num5, Long l4, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z, int i, Integer num6, Float f2, int i2, Long l5, String str10, Long l6, Long l7, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, String str11, long j9, long j10, long j11, long j12, long j13, long j14, Long l8, Long l9, Long l10, Long l11, Long l12, Long l13, Long l14, Long l15, long j15, long j16, Boolean bool, Boolean bool2, Long l16, Long l17, Long l18, long j17, long j18, long j19, int i3, String answer_mission_key, long j20, long j21, long j22, int i4, String receive_recommend_error_info, long j23, long j24, int i5, int i6, int i7, int i8, int i9, int i10, String str12, String conversation_id, int i11, Long l19, int i12, int i13, boolean z2, long j25, long j26, long j27, long j28, long j29, HashMap<String, Object> extra, HashMap<String, Object> serverMetricsMap, HashMap<String, Object> cardMetricsMap, Long l20, Long l21, Long l22) {
        Intrinsics.checkNotNullParameter(answer_mission_key, "answer_mission_key");
        Intrinsics.checkNotNullParameter(receive_recommend_error_info, "receive_recommend_error_info");
        Intrinsics.checkNotNullParameter(conversation_id, "conversation_id");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(serverMetricsMap, "serverMetricsMap");
        Intrinsics.checkNotNullParameter(cardMetricsMap, "cardMetricsMap");
        return new AiStatusRecordInfo(f, num, num2, l, str, l2, l3, num3, num4, num5, l4, str2, str3, str4, str5, str6, str7, str8, str9, z, i, num6, f2, i2, l5, str10, l6, l7, j, j2, j3, j4, j5, j6, j7, j8, str11, j9, j10, j11, j12, j13, j14, l8, l9, l10, l11, l12, l13, l14, l15, j15, j16, bool, bool2, l16, l17, l18, j17, j18, j19, i3, answer_mission_key, j20, j21, j22, i4, receive_recommend_error_info, j23, j24, i5, i6, i7, i8, i9, i10, str12, conversation_id, i11, l19, i12, i13, z2, j25, j26, j27, j28, j29, extra, serverMetricsMap, cardMetricsMap, l20, l21, l22);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiStatusRecordInfo)) {
            return false;
        }
        AiStatusRecordInfo aiStatusRecordInfo = (AiStatusRecordInfo) obj;
        return Intrinsics.areEqual((Object) this.render_cost_per_word, (Object) aiStatusRecordInfo.render_cost_per_word) && Intrinsics.areEqual(this.answer_render_status, aiStatusRecordInfo.answer_render_status) && Intrinsics.areEqual(this.receive_answer_status, aiStatusRecordInfo.receive_answer_status) && Intrinsics.areEqual(this.ts_answer_attach_to_window, aiStatusRecordInfo.ts_answer_attach_to_window) && Intrinsics.areEqual(this.interrupted_reason, aiStatusRecordInfo.interrupted_reason) && Intrinsics.areEqual(this.ts_answer_render_first_word, aiStatusRecordInfo.ts_answer_render_first_word) && Intrinsics.areEqual(this.ts_answer_render_done, aiStatusRecordInfo.ts_answer_render_done) && Intrinsics.areEqual(this.client_answers_length, aiStatusRecordInfo.client_answers_length) && Intrinsics.areEqual(this.original_answer_length, aiStatusRecordInfo.original_answer_length) && Intrinsics.areEqual(this.answer_length, aiStatusRecordInfo.answer_length) && Intrinsics.areEqual(this.ts_end, aiStatusRecordInfo.ts_end) && Intrinsics.areEqual(this.enter_from_second, aiStatusRecordInfo.enter_from_second) && Intrinsics.areEqual(this.enter_from, aiStatusRecordInfo.enter_from) && Intrinsics.areEqual(this.page_name, aiStatusRecordInfo.page_name) && Intrinsics.areEqual(this.search_ai_type, aiStatusRecordInfo.search_ai_type) && Intrinsics.areEqual(this.request_id, aiStatusRecordInfo.request_id) && Intrinsics.areEqual(this.search_id, aiStatusRecordInfo.search_id) && Intrinsics.areEqual(this.search_query, aiStatusRecordInfo.search_query) && Intrinsics.areEqual(this.search_source, aiStatusRecordInfo.search_source) && this.paused == aiStatusRecordInfo.paused && this.cnt_card_render_fail == aiStatusRecordInfo.cnt_card_render_fail && Intrinsics.areEqual(this.network_status, aiStatusRecordInfo.network_status) && Intrinsics.areEqual((Object) this.receive_cost_per_word, (Object) aiStatusRecordInfo.receive_cost_per_word) && this.sse_retry_count == aiStatusRecordInfo.sse_retry_count && Intrinsics.areEqual(this.ts_receive_security_card, aiStatusRecordInfo.ts_receive_security_card) && Intrinsics.areEqual(this.answer_render_type, aiStatusRecordInfo.answer_render_type) && Intrinsics.areEqual(this.stuck_duration, aiStatusRecordInfo.stuck_duration) && Intrinsics.areEqual(this.ts_interrupted, aiStatusRecordInfo.ts_interrupted) && this.ts_general_send == aiStatusRecordInfo.ts_general_send && this.ts_general_request == aiStatusRecordInfo.ts_general_request && this.ts_receive_ai_placeholder == aiStatusRecordInfo.ts_receive_ai_placeholder && this.ts_click == aiStatusRecordInfo.ts_click && this.ts_send == aiStatusRecordInfo.ts_send && this.ts_request_answer == aiStatusRecordInfo.ts_request_answer && this.ts_show_query == aiStatusRecordInfo.ts_show_query && this.ts_receive_answer == aiStatusRecordInfo.ts_receive_answer && Intrinsics.areEqual(this.receive_answer_error_info, aiStatusRecordInfo.receive_answer_error_info) && this.ts_client_receive_first_card == aiStatusRecordInfo.ts_client_receive_first_card && this.ts_client_render_first_card_start == aiStatusRecordInfo.ts_client_render_first_card_start && this.ts_client_render_first_card_end == aiStatusRecordInfo.ts_client_render_first_card_end && this.ts_client_send_first_word == aiStatusRecordInfo.ts_client_send_first_word && this.ts_client_receive_last_word == aiStatusRecordInfo.ts_client_receive_last_word && this.ts_done == aiStatusRecordInfo.ts_done && Intrinsics.areEqual(this.ts_card_bind, aiStatusRecordInfo.ts_card_bind) && Intrinsics.areEqual(this.ts_card_attach_to_window, aiStatusRecordInfo.ts_card_attach_to_window) && Intrinsics.areEqual(this.ts_card_render_first_word_prepared, aiStatusRecordInfo.ts_card_render_first_word_prepared) && Intrinsics.areEqual(this.ts_card_render_reference, aiStatusRecordInfo.ts_card_render_reference) && Intrinsics.areEqual(this.ts_card_render_reference_done, aiStatusRecordInfo.ts_card_render_reference_done) && Intrinsics.areEqual(this.ts_card_render_first_word_typing, aiStatusRecordInfo.ts_card_render_first_word_typing) && Intrinsics.areEqual(this.ts_card_render_first_word, aiStatusRecordInfo.ts_card_render_first_word) && Intrinsics.areEqual(this.ts_card_render_last_word, aiStatusRecordInfo.ts_card_render_last_word) && this.cards_typing_stuck_max_duration == aiStatusRecordInfo.cards_typing_stuck_max_duration && this.stuck_max_duration == aiStatusRecordInfo.stuck_max_duration && Intrinsics.areEqual(this.card_is_reuse, aiStatusRecordInfo.card_is_reuse) && Intrinsics.areEqual(this.card_has_default_content, aiStatusRecordInfo.card_has_default_content) && Intrinsics.areEqual(this.full_duration, aiStatusRecordInfo.full_duration) && Intrinsics.areEqual(this.tc_card_render_text_time, aiStatusRecordInfo.tc_card_render_text_time) && Intrinsics.areEqual(this.cards_full_duration, aiStatusRecordInfo.cards_full_duration) && this.ts_answer_render_last_word == aiStatusRecordInfo.ts_answer_render_last_word && this.ts_receive_first_word == aiStatusRecordInfo.ts_receive_first_word && this.ts_receive_last_word == aiStatusRecordInfo.ts_receive_last_word && this.answer_receive_status == aiStatusRecordInfo.answer_receive_status && Intrinsics.areEqual(this.answer_mission_key, aiStatusRecordInfo.answer_mission_key) && this.ts_receive_recommend_request_signal == aiStatusRecordInfo.ts_receive_recommend_request_signal && this.ts_request_recommend == aiStatusRecordInfo.ts_request_recommend && this.ts_receive_recommend == aiStatusRecordInfo.ts_receive_recommend && this.receive_recommend_status == aiStatusRecordInfo.receive_recommend_status && Intrinsics.areEqual(this.receive_recommend_error_info, aiStatusRecordInfo.receive_recommend_error_info) && this.ts_recommend_render_start == aiStatusRecordInfo.ts_recommend_render_start && this.ts_recommend_render_done == aiStatusRecordInfo.ts_recommend_render_done && this.sse_cmd_new_card_count == aiStatusRecordInfo.sse_cmd_new_card_count && this.sse_cmd_append_count == aiStatusRecordInfo.sse_cmd_append_count && this.sse_cmd_replace_count == aiStatusRecordInfo.sse_cmd_replace_count && this.sse_cmd_remove_count == aiStatusRecordInfo.sse_cmd_remove_count && this.sse_card_count == aiStatusRecordInfo.sse_card_count && this.client_dynamic_card_error_count == aiStatusRecordInfo.client_dynamic_card_error_count && Intrinsics.areEqual(this.client_dynamic_card_error_latest_info, aiStatusRecordInfo.client_dynamic_card_error_latest_info) && Intrinsics.areEqual(this.conversation_id, aiStatusRecordInfo.conversation_id) && this.reuse_request == aiStatusRecordInfo.reuse_request && Intrinsics.areEqual(this.ts_client_request_prefetch, aiStatusRecordInfo.ts_client_request_prefetch) && this.mob_version == aiStatusRecordInfo.mob_version && this.answer_trigger_append_count == aiStatusRecordInfo.answer_trigger_append_count && this.first_card_render_finish == aiStatusRecordInfo.first_card_render_finish && this.send_to_receive_answer == aiStatusRecordInfo.send_to_receive_answer && this.send_to_answer_render_first_word == aiStatusRecordInfo.send_to_answer_render_first_word && this.send_to_receive_first_word == aiStatusRecordInfo.send_to_receive_first_word && this.send_to_show_query == aiStatusRecordInfo.send_to_show_query && this.request_recommend_to_receive_recommend == aiStatusRecordInfo.request_recommend_to_receive_recommend && Intrinsics.areEqual(this.extra, aiStatusRecordInfo.extra) && Intrinsics.areEqual(this.serverMetricsMap, aiStatusRecordInfo.serverMetricsMap) && Intrinsics.areEqual(this.cardMetricsMap, aiStatusRecordInfo.cardMetricsMap) && Intrinsics.areEqual(this.ts_last_card_typing, aiStatusRecordInfo.ts_last_card_typing) && Intrinsics.areEqual(this.ts_last_card_render, aiStatusRecordInfo.ts_last_card_render) && Intrinsics.areEqual(this.ts_last_card_render_first_word, aiStatusRecordInfo.ts_last_card_render_first_word);
    }

    public int hashCode() {
        Float f = this.render_cost_per_word;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Integer num = this.answer_render_status;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.receive_answer_status;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.ts_answer_attach_to_window;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.interrupted_reason;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.ts_answer_render_first_word;
        int iHashCode6 = (iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.ts_answer_render_done;
        int iHashCode7 = (iHashCode6 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Integer num3 = this.client_answers_length;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.original_answer_length;
        int iHashCode9 = (iHashCode8 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.answer_length;
        int iHashCode10 = (iHashCode9 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Long l4 = this.ts_end;
        int iHashCode11 = (iHashCode10 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str2 = this.enter_from_second;
        int iHashCode12 = (iHashCode11 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.enter_from;
        int iHashCode13 = (iHashCode12 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.page_name;
        int iHashCode14 = (iHashCode13 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.search_ai_type;
        int iHashCode15 = (iHashCode14 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.request_id;
        int iHashCode16 = (iHashCode15 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.search_id;
        int iHashCode17 = (iHashCode16 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.search_query;
        int iHashCode18 = (iHashCode17 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.search_source;
        int iHashCode19 = (((((iHashCode18 + (str9 == null ? 0 : str9.hashCode())) * 31) + (this.paused ? 1231 : 1237)) * 31) + this.cnt_card_render_fail) * 31;
        Integer num6 = this.network_status;
        int iHashCode20 = (iHashCode19 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Float f2 = this.receive_cost_per_word;
        int iHashCode21 = (((iHashCode20 + (f2 == null ? 0 : f2.hashCode())) * 31) + this.sse_retry_count) * 31;
        Long l5 = this.ts_receive_security_card;
        int iHashCode22 = (iHashCode21 + (l5 == null ? 0 : l5.hashCode())) * 31;
        String str10 = this.answer_render_type;
        int iHashCode23 = (iHashCode22 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Long l6 = this.stuck_duration;
        int iHashCode24 = (iHashCode23 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.ts_interrupted;
        int iHashCode25 = l7 == null ? 0 : l7.hashCode();
        long j = this.ts_general_send;
        int i = (((iHashCode24 + iHashCode25) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.ts_general_request;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.ts_receive_ai_placeholder;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.ts_click;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.ts_send;
        int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.ts_request_answer;
        int i6 = (i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.ts_show_query;
        int i7 = (i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31;
        long j8 = this.ts_receive_answer;
        int i8 = (i7 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        String str11 = this.receive_answer_error_info;
        int iHashCode26 = str11 == null ? 0 : str11.hashCode();
        long j9 = this.ts_client_receive_first_card;
        int i9 = (((i8 + iHashCode26) * 31) + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        long j10 = this.ts_client_render_first_card_start;
        int i10 = (i9 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.ts_client_render_first_card_end;
        int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.ts_client_send_first_word;
        int i12 = (i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31;
        long j13 = this.ts_client_receive_last_word;
        int i13 = (i12 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
        long j14 = this.ts_done;
        int i14 = (i13 + ((int) (j14 ^ (j14 >>> 32)))) * 31;
        Long l8 = this.ts_card_bind;
        int iHashCode27 = (i14 + (l8 == null ? 0 : l8.hashCode())) * 31;
        Long l9 = this.ts_card_attach_to_window;
        int iHashCode28 = (iHashCode27 + (l9 == null ? 0 : l9.hashCode())) * 31;
        Long l10 = this.ts_card_render_first_word_prepared;
        int iHashCode29 = (iHashCode28 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.ts_card_render_reference;
        int iHashCode30 = (iHashCode29 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.ts_card_render_reference_done;
        int iHashCode31 = (iHashCode30 + (l12 == null ? 0 : l12.hashCode())) * 31;
        Long l13 = this.ts_card_render_first_word_typing;
        int iHashCode32 = (iHashCode31 + (l13 == null ? 0 : l13.hashCode())) * 31;
        Long l14 = this.ts_card_render_first_word;
        int iHashCode33 = (iHashCode32 + (l14 == null ? 0 : l14.hashCode())) * 31;
        Long l15 = this.ts_card_render_last_word;
        int iHashCode34 = l15 == null ? 0 : l15.hashCode();
        long j15 = this.cards_typing_stuck_max_duration;
        int i15 = (((iHashCode33 + iHashCode34) * 31) + ((int) (j15 ^ (j15 >>> 32)))) * 31;
        long j16 = this.stuck_max_duration;
        int i16 = (i15 + ((int) (j16 ^ (j16 >>> 32)))) * 31;
        Boolean bool = this.card_is_reuse;
        int iHashCode35 = (i16 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.card_has_default_content;
        int iHashCode36 = (iHashCode35 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Long l16 = this.full_duration;
        int iHashCode37 = (iHashCode36 + (l16 == null ? 0 : l16.hashCode())) * 31;
        Long l17 = this.tc_card_render_text_time;
        int iHashCode38 = (iHashCode37 + (l17 == null ? 0 : l17.hashCode())) * 31;
        Long l18 = this.cards_full_duration;
        int iHashCode39 = l18 == null ? 0 : l18.hashCode();
        long j17 = this.ts_answer_render_last_word;
        int i17 = (((iHashCode38 + iHashCode39) * 31) + ((int) (j17 ^ (j17 >>> 32)))) * 31;
        long j18 = this.ts_receive_first_word;
        int i18 = (i17 + ((int) (j18 ^ (j18 >>> 32)))) * 31;
        long j19 = this.ts_receive_last_word;
        int iHashCode40 = (((((i18 + ((int) (j19 ^ (j19 >>> 32)))) * 31) + this.answer_receive_status) * 31) + this.answer_mission_key.hashCode()) * 31;
        long j20 = this.ts_receive_recommend_request_signal;
        int i19 = (iHashCode40 + ((int) (j20 ^ (j20 >>> 32)))) * 31;
        long j21 = this.ts_request_recommend;
        int i20 = (i19 + ((int) (j21 ^ (j21 >>> 32)))) * 31;
        long j22 = this.ts_receive_recommend;
        int iHashCode41 = (((((i20 + ((int) (j22 ^ (j22 >>> 32)))) * 31) + this.receive_recommend_status) * 31) + this.receive_recommend_error_info.hashCode()) * 31;
        long j23 = this.ts_recommend_render_start;
        int i21 = (iHashCode41 + ((int) (j23 ^ (j23 >>> 32)))) * 31;
        long j24 = this.ts_recommend_render_done;
        int i22 = (((((((((((((i21 + ((int) (j24 ^ (j24 >>> 32)))) * 31) + this.sse_cmd_new_card_count) * 31) + this.sse_cmd_append_count) * 31) + this.sse_cmd_replace_count) * 31) + this.sse_cmd_remove_count) * 31) + this.sse_card_count) * 31) + this.client_dynamic_card_error_count) * 31;
        String str12 = this.client_dynamic_card_error_latest_info;
        int iHashCode42 = (((((i22 + (str12 == null ? 0 : str12.hashCode())) * 31) + this.conversation_id.hashCode()) * 31) + this.reuse_request) * 31;
        Long l19 = this.ts_client_request_prefetch;
        int iHashCode43 = (((((iHashCode42 + (l19 == null ? 0 : l19.hashCode())) * 31) + this.mob_version) * 31) + this.answer_trigger_append_count) * 31;
        int i23 = this.first_card_render_finish ? 1231 : 1237;
        long j25 = this.send_to_receive_answer;
        int i24 = (((iHashCode43 + i23) * 31) + ((int) (j25 ^ (j25 >>> 32)))) * 31;
        long j26 = this.send_to_answer_render_first_word;
        int i25 = (i24 + ((int) (j26 ^ (j26 >>> 32)))) * 31;
        long j27 = this.send_to_receive_first_word;
        int i26 = (i25 + ((int) (j27 ^ (j27 >>> 32)))) * 31;
        long j28 = this.send_to_show_query;
        int i27 = (i26 + ((int) (j28 ^ (j28 >>> 32)))) * 31;
        long j29 = this.request_recommend_to_receive_recommend;
        int iHashCode44 = (((((((i27 + ((int) (j29 ^ (j29 >>> 32)))) * 31) + this.extra.hashCode()) * 31) + this.serverMetricsMap.hashCode()) * 31) + this.cardMetricsMap.hashCode()) * 31;
        Long l20 = this.ts_last_card_typing;
        int iHashCode45 = (iHashCode44 + (l20 == null ? 0 : l20.hashCode())) * 31;
        Long l21 = this.ts_last_card_render;
        int iHashCode46 = (iHashCode45 + (l21 == null ? 0 : l21.hashCode())) * 31;
        Long l22 = this.ts_last_card_render_first_word;
        return iHashCode46 + (l22 != null ? l22.hashCode() : 0);
    }

    public String toString() {
        return "AiStatusRecordInfo(render_cost_per_word=" + this.render_cost_per_word + ", answer_render_status=" + this.answer_render_status + ", receive_answer_status=" + this.receive_answer_status + ", ts_answer_attach_to_window=" + this.ts_answer_attach_to_window + ", interrupted_reason=" + this.interrupted_reason + ", ts_answer_render_first_word=" + this.ts_answer_render_first_word + ", ts_answer_render_done=" + this.ts_answer_render_done + ", client_answers_length=" + this.client_answers_length + ", original_answer_length=" + this.original_answer_length + ", answer_length=" + this.answer_length + ", ts_end=" + this.ts_end + ", enter_from_second=" + this.enter_from_second + ", enter_from=" + this.enter_from + ", page_name=" + this.page_name + ", search_ai_type=" + this.search_ai_type + ", request_id=" + this.request_id + ", search_id=" + this.search_id + ", search_query=" + this.search_query + ", search_source=" + this.search_source + ", paused=" + this.paused + ", cnt_card_render_fail=" + this.cnt_card_render_fail + ", network_status=" + this.network_status + ", receive_cost_per_word=" + this.receive_cost_per_word + ", sse_retry_count=" + this.sse_retry_count + ", ts_receive_security_card=" + this.ts_receive_security_card + ", answer_render_type=" + this.answer_render_type + ", stuck_duration=" + this.stuck_duration + ", ts_interrupted=" + this.ts_interrupted + ", ts_general_send=" + this.ts_general_send + ", ts_general_request=" + this.ts_general_request + ", ts_receive_ai_placeholder=" + this.ts_receive_ai_placeholder + ", ts_click=" + this.ts_click + ", ts_send=" + this.ts_send + ", ts_request_answer=" + this.ts_request_answer + ", ts_show_query=" + this.ts_show_query + ", ts_receive_answer=" + this.ts_receive_answer + ", receive_answer_error_info=" + this.receive_answer_error_info + ", ts_client_receive_first_card=" + this.ts_client_receive_first_card + ", ts_client_render_first_card_start=" + this.ts_client_render_first_card_start + ", ts_client_render_first_card_end=" + this.ts_client_render_first_card_end + ", ts_client_send_first_word=" + this.ts_client_send_first_word + ", ts_client_receive_last_word=" + this.ts_client_receive_last_word + ", ts_done=" + this.ts_done + ", ts_card_bind=" + this.ts_card_bind + ", ts_card_attach_to_window=" + this.ts_card_attach_to_window + ", ts_card_render_first_word_prepared=" + this.ts_card_render_first_word_prepared + ", ts_card_render_reference=" + this.ts_card_render_reference + ", ts_card_render_reference_done=" + this.ts_card_render_reference_done + ", ts_card_render_first_word_typing=" + this.ts_card_render_first_word_typing + ", ts_card_render_first_word=" + this.ts_card_render_first_word + ", ts_card_render_last_word=" + this.ts_card_render_last_word + ", cards_typing_stuck_max_duration=" + this.cards_typing_stuck_max_duration + ", stuck_max_duration=" + this.stuck_max_duration + ", card_is_reuse=" + this.card_is_reuse + ", card_has_default_content=" + this.card_has_default_content + ", full_duration=" + this.full_duration + ", tc_card_render_text_time=" + this.tc_card_render_text_time + ", cards_full_duration=" + this.cards_full_duration + ", ts_answer_render_last_word=" + this.ts_answer_render_last_word + ", ts_receive_first_word=" + this.ts_receive_first_word + ", ts_receive_last_word=" + this.ts_receive_last_word + ", answer_receive_status=" + this.answer_receive_status + ", answer_mission_key=" + this.answer_mission_key + ", ts_receive_recommend_request_signal=" + this.ts_receive_recommend_request_signal + ", ts_request_recommend=" + this.ts_request_recommend + ", ts_receive_recommend=" + this.ts_receive_recommend + ", receive_recommend_status=" + this.receive_recommend_status + ", receive_recommend_error_info=" + this.receive_recommend_error_info + ", ts_recommend_render_start=" + this.ts_recommend_render_start + ", ts_recommend_render_done=" + this.ts_recommend_render_done + ", sse_cmd_new_card_count=" + this.sse_cmd_new_card_count + ", sse_cmd_append_count=" + this.sse_cmd_append_count + ", sse_cmd_replace_count=" + this.sse_cmd_replace_count + ", sse_cmd_remove_count=" + this.sse_cmd_remove_count + ", sse_card_count=" + this.sse_card_count + ", client_dynamic_card_error_count=" + this.client_dynamic_card_error_count + ", client_dynamic_card_error_latest_info=" + this.client_dynamic_card_error_latest_info + ", conversation_id=" + this.conversation_id + ", reuse_request=" + this.reuse_request + ", ts_client_request_prefetch=" + this.ts_client_request_prefetch + ", mob_version=" + this.mob_version + ", answer_trigger_append_count=" + this.answer_trigger_append_count + ", first_card_render_finish=" + this.first_card_render_finish + ", send_to_receive_answer=" + this.send_to_receive_answer + ", send_to_answer_render_first_word=" + this.send_to_answer_render_first_word + ", send_to_receive_first_word=" + this.send_to_receive_first_word + ", send_to_show_query=" + this.send_to_show_query + ", request_recommend_to_receive_recommend=" + this.request_recommend_to_receive_recommend + ", extra=" + this.extra + ", serverMetricsMap=" + this.serverMetricsMap + ", cardMetricsMap=" + this.cardMetricsMap + ", ts_last_card_typing=" + this.ts_last_card_typing + ", ts_last_card_render=" + this.ts_last_card_render + ", ts_last_card_render_first_word=" + this.ts_last_card_render_first_word + ')';
    }

    public final Integer getAnswer_length() {
        return this.answer_length;
    }

    public final String getAnswer_mission_key() {
        return this.answer_mission_key;
    }

    public final int getAnswer_receive_status() {
        return this.answer_receive_status;
    }

    public final Integer getAnswer_render_status() {
        return this.answer_render_status;
    }

    public final String getAnswer_render_type() {
        return this.answer_render_type;
    }

    public final int getAnswer_trigger_append_count() {
        return this.answer_trigger_append_count;
    }

    public final HashMap<String, Object> getCardMetricsMap() {
        return this.cardMetricsMap;
    }

    public final Boolean getCard_has_default_content() {
        return this.card_has_default_content;
    }

    public final Boolean getCard_is_reuse() {
        return this.card_is_reuse;
    }

    public final Long getCards_full_duration() {
        return this.cards_full_duration;
    }

    public final long getCards_typing_stuck_max_duration() {
        return this.cards_typing_stuck_max_duration;
    }

    public final Integer getClient_answers_length() {
        return this.client_answers_length;
    }

    public final int getClient_dynamic_card_error_count() {
        return this.client_dynamic_card_error_count;
    }

    public final String getClient_dynamic_card_error_latest_info() {
        return this.client_dynamic_card_error_latest_info;
    }

    public final int getCnt_card_render_fail() {
        return this.cnt_card_render_fail;
    }

    public final String getConversation_id() {
        return this.conversation_id;
    }

    public final String getEnter_from() {
        return this.enter_from;
    }

    public final String getEnter_from_second() {
        return this.enter_from_second;
    }

    public final HashMap<String, Object> getExtra() {
        return this.extra;
    }

    public final boolean getFirst_card_render_finish() {
        return this.first_card_render_finish;
    }

    public final Long getFull_duration() {
        return this.full_duration;
    }

    public final String getInterrupted_reason() {
        return this.interrupted_reason;
    }

    public final int getMob_version() {
        return this.mob_version;
    }

    public final Integer getNetwork_status() {
        return this.network_status;
    }

    public final Integer getOriginal_answer_length() {
        return this.original_answer_length;
    }

    public final String getPage_name() {
        return this.page_name;
    }

    public final boolean getPaused() {
        return this.paused;
    }

    public final String getReceive_answer_error_info() {
        return this.receive_answer_error_info;
    }

    public final Integer getReceive_answer_status() {
        return this.receive_answer_status;
    }

    public final Float getReceive_cost_per_word() {
        return this.receive_cost_per_word;
    }

    public final String getReceive_recommend_error_info() {
        return this.receive_recommend_error_info;
    }

    public final int getReceive_recommend_status() {
        return this.receive_recommend_status;
    }

    public final Float getRender_cost_per_word() {
        return this.render_cost_per_word;
    }

    public final String getRequest_id() {
        return this.request_id;
    }

    public final long getRequest_recommend_to_receive_recommend() {
        return this.request_recommend_to_receive_recommend;
    }

    public final int getReuse_request() {
        return this.reuse_request;
    }

    public final String getSearch_ai_type() {
        return this.search_ai_type;
    }

    public final String getSearch_id() {
        return this.search_id;
    }

    public final String getSearch_query() {
        return this.search_query;
    }

    public final String getSearch_source() {
        return this.search_source;
    }

    public final long getSend_to_answer_render_first_word() {
        return this.send_to_answer_render_first_word;
    }

    public final long getSend_to_receive_answer() {
        return this.send_to_receive_answer;
    }

    public final long getSend_to_receive_first_word() {
        return this.send_to_receive_first_word;
    }

    public final long getSend_to_show_query() {
        return this.send_to_show_query;
    }

    public final HashMap<String, Object> getServerMetricsMap() {
        return this.serverMetricsMap;
    }

    public final int getSse_card_count() {
        return this.sse_card_count;
    }

    public final int getSse_cmd_append_count() {
        return this.sse_cmd_append_count;
    }

    public final int getSse_cmd_new_card_count() {
        return this.sse_cmd_new_card_count;
    }

    public final int getSse_cmd_remove_count() {
        return this.sse_cmd_remove_count;
    }

    public final int getSse_cmd_replace_count() {
        return this.sse_cmd_replace_count;
    }

    public final int getSse_retry_count() {
        return this.sse_retry_count;
    }

    public final Long getStuck_duration() {
        return this.stuck_duration;
    }

    public final long getStuck_max_duration() {
        return this.stuck_max_duration;
    }

    public final Long getTc_card_render_text_time() {
        return this.tc_card_render_text_time;
    }

    public final Long getTs_answer_attach_to_window() {
        return this.ts_answer_attach_to_window;
    }

    public final Long getTs_answer_render_done() {
        return this.ts_answer_render_done;
    }

    public final Long getTs_answer_render_first_word() {
        return this.ts_answer_render_first_word;
    }

    public final long getTs_answer_render_last_word() {
        return this.ts_answer_render_last_word;
    }

    public final Long getTs_card_attach_to_window() {
        return this.ts_card_attach_to_window;
    }

    public final Long getTs_card_bind() {
        return this.ts_card_bind;
    }

    public final Long getTs_card_render_first_word() {
        return this.ts_card_render_first_word;
    }

    public final Long getTs_card_render_first_word_prepared() {
        return this.ts_card_render_first_word_prepared;
    }

    public final Long getTs_card_render_first_word_typing() {
        return this.ts_card_render_first_word_typing;
    }

    public final Long getTs_card_render_last_word() {
        return this.ts_card_render_last_word;
    }

    public final Long getTs_card_render_reference() {
        return this.ts_card_render_reference;
    }

    public final Long getTs_card_render_reference_done() {
        return this.ts_card_render_reference_done;
    }

    public final long getTs_click() {
        return this.ts_click;
    }

    public final long getTs_client_receive_first_card() {
        return this.ts_client_receive_first_card;
    }

    public final long getTs_client_receive_last_word() {
        return this.ts_client_receive_last_word;
    }

    public final long getTs_client_render_first_card_end() {
        return this.ts_client_render_first_card_end;
    }

    public final long getTs_client_render_first_card_start() {
        return this.ts_client_render_first_card_start;
    }

    public final Long getTs_client_request_prefetch() {
        return this.ts_client_request_prefetch;
    }

    public final long getTs_client_send_first_word() {
        return this.ts_client_send_first_word;
    }

    public final long getTs_done() {
        return this.ts_done;
    }

    public final Long getTs_end() {
        return this.ts_end;
    }

    public final long getTs_general_request() {
        return this.ts_general_request;
    }

    public final long getTs_general_send() {
        return this.ts_general_send;
    }

    public final Long getTs_interrupted() {
        return this.ts_interrupted;
    }

    public final Long getTs_last_card_render() {
        return this.ts_last_card_render;
    }

    public final Long getTs_last_card_render_first_word() {
        return this.ts_last_card_render_first_word;
    }

    public final Long getTs_last_card_typing() {
        return this.ts_last_card_typing;
    }

    public final long getTs_receive_ai_placeholder() {
        return this.ts_receive_ai_placeholder;
    }

    public final long getTs_receive_answer() {
        return this.ts_receive_answer;
    }

    public final long getTs_receive_first_word() {
        return this.ts_receive_first_word;
    }

    public final long getTs_receive_last_word() {
        return this.ts_receive_last_word;
    }

    public final long getTs_receive_recommend() {
        return this.ts_receive_recommend;
    }

    public final long getTs_receive_recommend_request_signal() {
        return this.ts_receive_recommend_request_signal;
    }

    public final Long getTs_receive_security_card() {
        return this.ts_receive_security_card;
    }

    public final long getTs_recommend_render_done() {
        return this.ts_recommend_render_done;
    }

    public final long getTs_recommend_render_start() {
        return this.ts_recommend_render_start;
    }

    public final long getTs_request_answer() {
        return this.ts_request_answer;
    }

    public final long getTs_request_recommend() {
        return this.ts_request_recommend;
    }

    public final long getTs_send() {
        return this.ts_send;
    }

    public final long getTs_show_query() {
        return this.ts_show_query;
    }

    public AiStatusRecordInfo(Float f, Integer num, Integer num2, Long l, String str, Long l2, Long l3, Integer num3, Integer num4, Integer num5, Long l4, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z, int i, Integer num6, Float f2, int i2, Long l5, String str10, Long l6, Long l7, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, String str11, long j9, long j10, long j11, long j12, long j13, long j14, Long l8, Long l9, Long l10, Long l11, Long l12, Long l13, Long l14, Long l15, long j15, long j16, Boolean bool, Boolean bool2, Long l16, Long l17, Long l18, long j17, long j18, long j19, int i3, String answer_mission_key, long j20, long j21, long j22, int i4, String receive_recommend_error_info, long j23, long j24, int i5, int i6, int i7, int i8, int i9, int i10, String str12, String conversation_id, int i11, Long l19, int i12, int i13, boolean z2, long j25, long j26, long j27, long j28, long j29, HashMap<String, Object> extra, HashMap<String, Object> serverMetricsMap, HashMap<String, Object> cardMetricsMap, Long l20, Long l21, Long l22) {
        Intrinsics.checkNotNullParameter(answer_mission_key, "answer_mission_key");
        Intrinsics.checkNotNullParameter(receive_recommend_error_info, "receive_recommend_error_info");
        Intrinsics.checkNotNullParameter(conversation_id, "conversation_id");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(serverMetricsMap, "serverMetricsMap");
        Intrinsics.checkNotNullParameter(cardMetricsMap, "cardMetricsMap");
        this.render_cost_per_word = f;
        this.answer_render_status = num;
        this.receive_answer_status = num2;
        this.ts_answer_attach_to_window = l;
        this.interrupted_reason = str;
        this.ts_answer_render_first_word = l2;
        this.ts_answer_render_done = l3;
        this.client_answers_length = num3;
        this.original_answer_length = num4;
        this.answer_length = num5;
        this.ts_end = l4;
        this.enter_from_second = str2;
        this.enter_from = str3;
        this.page_name = str4;
        this.search_ai_type = str5;
        this.request_id = str6;
        this.search_id = str7;
        this.search_query = str8;
        this.search_source = str9;
        this.paused = z;
        this.cnt_card_render_fail = i;
        this.network_status = num6;
        this.receive_cost_per_word = f2;
        this.sse_retry_count = i2;
        this.ts_receive_security_card = l5;
        this.answer_render_type = str10;
        this.stuck_duration = l6;
        this.ts_interrupted = l7;
        this.ts_general_send = j;
        this.ts_general_request = j2;
        this.ts_receive_ai_placeholder = j3;
        this.ts_click = j4;
        this.ts_send = j5;
        this.ts_request_answer = j6;
        this.ts_show_query = j7;
        this.ts_receive_answer = j8;
        this.receive_answer_error_info = str11;
        this.ts_client_receive_first_card = j9;
        this.ts_client_render_first_card_start = j10;
        this.ts_client_render_first_card_end = j11;
        this.ts_client_send_first_word = j12;
        this.ts_client_receive_last_word = j13;
        this.ts_done = j14;
        this.ts_card_bind = l8;
        this.ts_card_attach_to_window = l9;
        this.ts_card_render_first_word_prepared = l10;
        this.ts_card_render_reference = l11;
        this.ts_card_render_reference_done = l12;
        this.ts_card_render_first_word_typing = l13;
        this.ts_card_render_first_word = l14;
        this.ts_card_render_last_word = l15;
        this.cards_typing_stuck_max_duration = j15;
        this.stuck_max_duration = j16;
        this.card_is_reuse = bool;
        this.card_has_default_content = bool2;
        this.full_duration = l16;
        this.tc_card_render_text_time = l17;
        this.cards_full_duration = l18;
        this.ts_answer_render_last_word = j17;
        this.ts_receive_first_word = j18;
        this.ts_receive_last_word = j19;
        this.answer_receive_status = i3;
        this.answer_mission_key = answer_mission_key;
        this.ts_receive_recommend_request_signal = j20;
        this.ts_request_recommend = j21;
        this.ts_receive_recommend = j22;
        this.receive_recommend_status = i4;
        this.receive_recommend_error_info = receive_recommend_error_info;
        this.ts_recommend_render_start = j23;
        this.ts_recommend_render_done = j24;
        this.sse_cmd_new_card_count = i5;
        this.sse_cmd_append_count = i6;
        this.sse_cmd_replace_count = i7;
        this.sse_cmd_remove_count = i8;
        this.sse_card_count = i9;
        this.client_dynamic_card_error_count = i10;
        this.client_dynamic_card_error_latest_info = str12;
        this.conversation_id = conversation_id;
        this.reuse_request = i11;
        this.ts_client_request_prefetch = l19;
        this.mob_version = i12;
        this.answer_trigger_append_count = i13;
        this.first_card_render_finish = z2;
        this.send_to_receive_answer = j25;
        this.send_to_answer_render_first_word = j26;
        this.send_to_receive_first_word = j27;
        this.send_to_show_query = j28;
        this.request_recommend_to_receive_recommend = j29;
        this.extra = extra;
        this.serverMetricsMap = serverMetricsMap;
        this.cardMetricsMap = cardMetricsMap;
        this.ts_last_card_typing = l20;
        this.ts_last_card_render = l21;
        this.ts_last_card_render_first_word = l22;
    }

    public AiStatusRecordInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 0, null, null, 0, null, null, null, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, null, 0L, 0L, null, null, null, null, null, 0L, 0L, 0L, 0, "", 0L, 0L, 0L, 0, "", 0L, 0L, 0, 0, 0, 0, 0, 0, null, "", 0, null, 1, 0, false, 0L, 0L, 0L, 0L, 0L, new HashMap(), new HashMap(), new HashMap(), null, null, null);
    }

    public final JSONObject toJSONObject() {
        boolean z;
        JSONObject jSONObject = new JSONObject();
        try {
            Set<Map.Entry<String, Object>> setEntrySet = this.cardMetricsMap.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                jSONObject.putOpt((String) entry.getKey(), entry.getValue());
            }
            Float f = this.render_cost_per_word;
            Float f2 = null;
            boolean z2 = false;
            if (f != null) {
                if (f.floatValue() > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    f = null;
                }
                if (f != null) {
                    jSONObject.put("render_cost_per_word", Float.valueOf(f.floatValue()));
                }
            }
            Integer num = this.answer_render_status;
            if (num != null) {
                jSONObject.put("answer_render_status", num);
            }
            Integer num2 = this.receive_answer_status;
            if (num2 != null) {
                jSONObject.put("receive_answer_status", num2);
            }
            Long l = this.ts_answer_attach_to_window;
            if (l != null && l.longValue() != 0) {
                jSONObject.put("ts_answer_attach_to_window", this.ts_answer_attach_to_window);
            }
            jSONObject.putOpt("interrupted_reason", this.interrupted_reason);
            Long l2 = this.ts_answer_render_first_word;
            if (l2 != null && l2.longValue() != 0) {
                jSONObject.put("ts_answer_render_first_word", this.ts_answer_render_first_word);
            }
            Long l3 = this.ts_answer_render_done;
            if (l3 != null && l3.longValue() != 0) {
                jSONObject.put("ts_answer_render_done", this.ts_answer_render_done);
            }
            Integer num3 = this.client_answers_length;
            if (num3 != null && num3.intValue() != 0) {
                jSONObject.put("client_answers_length", this.client_answers_length);
            }
            Integer num4 = this.original_answer_length;
            if (num4 != null && num4.intValue() != 0) {
                jSONObject.put("original_answer_length", this.original_answer_length);
            }
            Integer num5 = this.answer_length;
            if (num5 != null && num5.intValue() != 0) {
                jSONObject.put("answer_length", this.answer_length);
            }
            Long l4 = this.ts_end;
            if (l4 != null && l4.longValue() != 0) {
                jSONObject.put("ts_end", this.ts_end);
            }
            jSONObject.putOpt("enter_from_second", this.enter_from_second);
            jSONObject.putOpt("enter_from", this.enter_from);
            jSONObject.putOpt("page_name", this.page_name);
            jSONObject.putOpt("search_ai_type", this.search_ai_type);
            jSONObject.putOpt("request_id", this.request_id);
            jSONObject.putOpt("search_id", this.search_id);
            jSONObject.putOpt("search_query", this.search_query);
            jSONObject.putOpt("search_source", this.search_source);
            jSONObject.putOpt("paused", Boolean.valueOf(this.paused));
            int i = this.cnt_card_render_fail;
            if (i >= 0) {
                jSONObject.put("cnt_card_render_fail", i);
            }
            Integer num6 = this.network_status;
            if (num6 != null && num6.intValue() != 0) {
                jSONObject.put("network_status", this.network_status);
            }
            Float f3 = this.receive_cost_per_word;
            if (f3 != null) {
                if (f3.floatValue() > 0.0f) {
                    z2 = true;
                }
                if (z2) {
                    f2 = f3;
                }
                if (f2 != null) {
                    jSONObject.put("receive_cost_per_word", Float.valueOf(f2.floatValue()));
                }
            }
            int i2 = this.sse_retry_count;
            if (i2 >= 0) {
                jSONObject.put("sse_retry_count", i2);
            }
            Long l5 = this.ts_receive_security_card;
            if (l5 != null && l5.longValue() != 0) {
                jSONObject.put("ts_receive_security_card", this.ts_receive_security_card);
            }
            jSONObject.putOpt("answer_render_type", this.answer_render_type);
            Long l6 = this.stuck_duration;
            if (l6 != null && l6.longValue() != 0) {
                jSONObject.put("stuck_duration", this.stuck_duration);
            }
            Long l7 = this.ts_interrupted;
            if (l7 != null && l7.longValue() != 0) {
                jSONObject.put("ts_interrupted", this.ts_interrupted);
            }
            long j = this.ts_general_send;
            if (j != 0) {
                jSONObject.put("ts_general_send", j);
            }
            long j2 = this.ts_general_request;
            if (j2 != 0) {
                jSONObject.put("ts_general_request", j2);
            }
            long j3 = this.ts_receive_ai_placeholder;
            if (j3 != 0) {
                jSONObject.put("ts_receive_ai_placeholder", j3);
            }
            long j4 = this.ts_click;
            if (j4 != 0) {
                jSONObject.put("ts_click", j4);
            }
            long j5 = this.ts_send;
            if (j5 != 0) {
                jSONObject.put("ts_send", j5);
            }
            long j6 = this.ts_request_answer;
            if (j6 != 0) {
                jSONObject.put("ts_request_answer", j6);
            }
            long j7 = this.ts_show_query;
            if (j7 != 0) {
                jSONObject.put("ts_show_query", j7);
            }
            long j8 = this.ts_receive_answer;
            if (j8 != 0) {
                jSONObject.put("ts_receive_answer", j8);
            }
            jSONObject.putOpt("receive_answer_error_info", this.receive_answer_error_info);
            long j9 = this.ts_client_receive_first_card;
            if (j9 != 0) {
                jSONObject.put("ts_client_receive_first_card", j9);
            }
            long j10 = this.ts_client_render_first_card_start;
            if (j10 != 0) {
                jSONObject.put("ts_client_render_first_card_start", j10);
            }
            long j11 = this.ts_client_render_first_card_end;
            if (j11 != 0) {
                jSONObject.put("ts_client_render_first_card_end", j11);
            }
            long j12 = this.ts_client_send_first_word;
            if (j12 != 0) {
                jSONObject.put("ts_client_send_first_word", j12);
            }
            long j13 = this.ts_client_receive_last_word;
            if (j13 != 0) {
                jSONObject.put("ts_client_receive_last_word", j13);
            }
            long j14 = this.ts_done;
            if (j14 != 0) {
                jSONObject.put("ts_done", j14);
            }
            Long l8 = this.ts_card_bind;
            if (l8 != null && l8.longValue() != 0) {
                jSONObject.put("ts_card_bind", this.ts_card_bind);
            }
            Long l9 = this.ts_card_attach_to_window;
            if (l9 != null && l9.longValue() != 0) {
                jSONObject.put("ts_card_attach_to_window", this.ts_card_attach_to_window);
            }
            Long l10 = this.ts_card_render_first_word_prepared;
            if (l10 != null && l10.longValue() != 0) {
                jSONObject.put("ts_card_render_first_word_prepared", this.ts_card_render_first_word_prepared);
            }
            Long l11 = this.ts_card_render_reference;
            if (l11 != null && l11.longValue() != 0) {
                jSONObject.put("ts_card_render_reference", this.ts_card_render_reference);
            }
            Long l12 = this.ts_card_render_reference_done;
            if (l12 != null && l12.longValue() != 0) {
                jSONObject.put("ts_card_render_reference_done", this.ts_card_render_reference_done);
            }
            Long l13 = this.ts_card_render_first_word_typing;
            if (l13 != null && l13.longValue() != 0) {
                jSONObject.put("ts_card_render_first_word_typing", this.ts_card_render_first_word_typing);
            }
            Long l14 = this.ts_card_render_first_word;
            if (l14 != null && l14.longValue() != 0) {
                jSONObject.put("ts_card_render_first_word", this.ts_card_render_first_word);
            }
            Long l15 = this.ts_card_render_last_word;
            if (l15 != null && l15.longValue() != 0) {
                jSONObject.put("ts_card_render_last_word", this.ts_card_render_last_word);
            }
            long j15 = this.cards_typing_stuck_max_duration;
            if (j15 != 0) {
                jSONObject.put("cards_typing_stuck_max_duration", j15);
            }
            long j16 = this.stuck_max_duration;
            if (j16 != 0) {
                jSONObject.put("stuck_max_duration", j16);
            }
            jSONObject.putOpt("card_is_reuse", this.card_is_reuse);
            jSONObject.putOpt("card_has_default_content", this.card_has_default_content);
            Long l16 = this.full_duration;
            if (l16 != null && l16.longValue() != 0) {
                jSONObject.put("full_duration", this.full_duration);
            }
            Long l17 = this.tc_card_render_text_time;
            if (l17 != null && l17.longValue() != 0) {
                jSONObject.put("tc_card_render_text_time", this.tc_card_render_text_time);
            }
            Long l18 = this.cards_full_duration;
            if (l18 != null && l18.longValue() != 0) {
                jSONObject.put("cards_full_duration", this.cards_full_duration);
            }
            long j17 = this.ts_answer_render_last_word;
            if (j17 != 0) {
                jSONObject.put("ts_answer_render_last_word", j17);
            }
            long j18 = this.ts_receive_first_word;
            if (j18 != 0) {
                jSONObject.put("ts_receive_first_word", j18);
            }
            long j19 = this.ts_receive_last_word;
            if (j19 != 0) {
                jSONObject.put("ts_receive_last_word", j19);
            }
            int i3 = this.answer_receive_status;
            if (i3 != 0) {
                jSONObject.put("answer_receive_status", i3);
            }
            if (!StringsKt__StringsKt.isBlank(this.answer_mission_key)) {
                jSONObject.put("answer_mission_key", this.answer_mission_key);
            }
            long j20 = this.ts_receive_recommend_request_signal;
            if (j20 != 0) {
                jSONObject.put("ts_receive_recommend_request_signal", j20);
            }
            long j21 = this.ts_request_recommend;
            if (j21 != 0) {
                jSONObject.put("ts_request_recommend", j21);
            }
            long j22 = this.ts_receive_recommend;
            if (j22 != 0) {
                jSONObject.put("ts_receive_recommend", j22);
            }
            int i4 = this.receive_recommend_status;
            if (i4 != 0) {
                jSONObject.put("receive_recommend_status", i4);
            }
            if (!StringsKt__StringsKt.isBlank(this.receive_recommend_error_info)) {
                jSONObject.put("receive_recommend_error_info", this.receive_recommend_error_info);
            }
            long j23 = this.ts_recommend_render_start;
            if (j23 != 0) {
                jSONObject.put("ts_recommend_render_start", j23);
            }
            long j24 = this.ts_recommend_render_done;
            if (j24 != 0) {
                jSONObject.put("ts_recommend_render_done", j24);
            }
            int i5 = this.sse_cmd_new_card_count;
            if (i5 != 0) {
                jSONObject.put("sse_cmd_new_card_count", i5);
            }
            int i6 = this.sse_cmd_append_count;
            if (i6 != 0) {
                jSONObject.put("sse_cmd_append_count", i6);
            }
            int i7 = this.sse_cmd_replace_count;
            if (i7 != 0) {
                jSONObject.put("sse_cmd_replace_count", i7);
            }
            int i8 = this.sse_cmd_remove_count;
            if (i8 != 0) {
                jSONObject.put("sse_cmd_remove_count", i8);
            }
            int i9 = this.sse_card_count;
            if (i9 != 0) {
                jSONObject.put("sse_card_count", i9);
            }
            int i10 = this.client_dynamic_card_error_count;
            if (i10 != 0) {
                jSONObject.put("client_dynamic_card_error_count", i10);
            }
            jSONObject.putOpt("client_dynamic_card_error_latest_info", this.client_dynamic_card_error_latest_info);
            if (!StringsKt__StringsKt.isBlank(this.conversation_id)) {
                jSONObject.put("conversation_id", this.conversation_id);
            }
            int i11 = this.reuse_request;
            if (i11 != 0) {
                jSONObject.put("reuse_request", i11);
            }
            Long l19 = this.ts_client_request_prefetch;
            if (l19 != null && l19.longValue() != 0) {
                jSONObject.put("ts_client_request_prefetch", this.ts_client_request_prefetch);
            }
            int i12 = this.mob_version;
            if (i12 != 0) {
                jSONObject.put("mob_version", i12);
            }
            int i13 = this.answer_trigger_append_count;
            if (i13 != 0) {
                jSONObject.put("answer_trigger_append_count", i13);
            }
            jSONObject.put("first_card_render_finish", this.first_card_render_finish);
            long j25 = this.send_to_receive_answer;
            if (j25 != 0) {
                jSONObject.put("send_to_receive_answer", j25);
            }
            long j26 = this.send_to_answer_render_first_word;
            if (j26 != 0) {
                jSONObject.put("send_to_answer_render_first_word", j26);
            }
            long j27 = this.send_to_receive_first_word;
            if (j27 != 0) {
                jSONObject.put("send_to_receive_first_word", j27);
            }
            long j28 = this.send_to_show_query;
            if (j28 != 0) {
                jSONObject.put("send_to_show_query", j28);
            }
            long j29 = this.request_recommend_to_receive_recommend;
            if (j29 != 0) {
                jSONObject.put("request_recommend_to_receive_recommend", j29);
            }
            for (Map.Entry<String, Object> entry2 : this.extra.entrySet()) {
                String key = entry2.getKey();
                Object value = entry2.getValue();
                if (value != null) {
                    jSONObject.putOpt(key, value);
                }
            }
            Set<Map.Entry<String, Object>> setEntrySet2 = this.serverMetricsMap.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet2, "<get-entries>(...)");
            Iterator<T> it2 = setEntrySet2.iterator();
            while (it2.hasNext()) {
                Map.Entry entry3 = (Map.Entry) it2.next();
                jSONObject.putOpt((String) entry3.getKey(), entry3.getValue());
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ai.dat.AiStatusRecordInfo", "tjsonob", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return jSONObject;
        }
    }

    public final void setAnswer_length(Integer num) {
        this.answer_length = num;
    }

    public final void setAnswer_receive_status(int i) {
        this.answer_receive_status = i;
    }

    public final void setAnswer_render_status(Integer num) {
        this.answer_render_status = num;
    }

    public final void setAnswer_render_type(String str) {
        this.answer_render_type = str;
    }

    public final void setAnswer_trigger_append_count(int i) {
        this.answer_trigger_append_count = i;
    }

    public final void setCard_has_default_content(Boolean bool) {
        this.card_has_default_content = bool;
    }

    public final void setCard_is_reuse(Boolean bool) {
        this.card_is_reuse = bool;
    }

    public final void setCards_full_duration(Long l) {
        this.cards_full_duration = l;
    }

    public final void setCards_typing_stuck_max_duration(long j) {
        this.cards_typing_stuck_max_duration = j;
    }

    public final void setClient_answers_length(Integer num) {
        this.client_answers_length = num;
    }

    public final void setClient_dynamic_card_error_count(int i) {
        this.client_dynamic_card_error_count = i;
    }

    public final void setClient_dynamic_card_error_latest_info(String str) {
        this.client_dynamic_card_error_latest_info = str;
    }

    public final void setCnt_card_render_fail(int i) {
        this.cnt_card_render_fail = i;
    }

    public final void setEnter_from(String str) {
        this.enter_from = str;
    }

    public final void setEnter_from_second(String str) {
        this.enter_from_second = str;
    }

    public final void setFirst_card_render_finish(boolean z) {
        this.first_card_render_finish = z;
    }

    public final void setFull_duration(Long l) {
        this.full_duration = l;
    }

    public final void setInterrupted_reason(String str) {
        this.interrupted_reason = str;
    }

    public final void setNetwork_status(Integer num) {
        this.network_status = num;
    }

    public final void setOriginal_answer_length(Integer num) {
        this.original_answer_length = num;
    }

    public final void setPage_name(String str) {
        this.page_name = str;
    }

    public final void setPaused(boolean z) {
        this.paused = z;
    }

    public final void setReceive_answer_error_info(String str) {
        this.receive_answer_error_info = str;
    }

    public final void setReceive_answer_status(Integer num) {
        this.receive_answer_status = num;
    }

    public final void setReceive_cost_per_word(Float f) {
        this.receive_cost_per_word = f;
    }

    public final void setReceive_recommend_status(int i) {
        this.receive_recommend_status = i;
    }

    public final void setRender_cost_per_word(Float f) {
        this.render_cost_per_word = f;
    }

    public final void setRequest_id(String str) {
        this.request_id = str;
    }

    public final void setRequest_recommend_to_receive_recommend(long j) {
        this.request_recommend_to_receive_recommend = j;
    }

    public final void setReuse_request(int i) {
        this.reuse_request = i;
    }

    public final void setSearch_ai_type(String str) {
        this.search_ai_type = str;
    }

    public final void setSearch_id(String str) {
        this.search_id = str;
    }

    public final void setSearch_query(String str) {
        this.search_query = str;
    }

    public final void setSearch_source(String str) {
        this.search_source = str;
    }

    public final void setSend_to_answer_render_first_word(long j) {
        this.send_to_answer_render_first_word = j;
    }

    public final void setSend_to_receive_answer(long j) {
        this.send_to_receive_answer = j;
    }

    public final void setSend_to_receive_first_word(long j) {
        this.send_to_receive_first_word = j;
    }

    public final void setSend_to_show_query(long j) {
        this.send_to_show_query = j;
    }

    public final void setSse_card_count(int i) {
        this.sse_card_count = i;
    }

    public final void setSse_cmd_append_count(int i) {
        this.sse_cmd_append_count = i;
    }

    public final void setSse_cmd_new_card_count(int i) {
        this.sse_cmd_new_card_count = i;
    }

    public final void setSse_cmd_remove_count(int i) {
        this.sse_cmd_remove_count = i;
    }

    public final void setSse_cmd_replace_count(int i) {
        this.sse_cmd_replace_count = i;
    }

    public final void setSse_retry_count(int i) {
        this.sse_retry_count = i;
    }

    public final void setStuck_duration(Long l) {
        this.stuck_duration = l;
    }

    public final void setStuck_max_duration(long j) {
        this.stuck_max_duration = j;
    }

    public final void setTc_card_render_text_time(Long l) {
        this.tc_card_render_text_time = l;
    }

    public final void setTs_answer_attach_to_window(Long l) {
        this.ts_answer_attach_to_window = l;
    }

    public final void setTs_answer_render_done(Long l) {
        this.ts_answer_render_done = l;
    }

    public final void setTs_answer_render_first_word(Long l) {
        this.ts_answer_render_first_word = l;
    }

    public final void setTs_answer_render_last_word(long j) {
        this.ts_answer_render_last_word = j;
    }

    public final void setTs_card_attach_to_window(Long l) {
        this.ts_card_attach_to_window = l;
    }

    public final void setTs_card_bind(Long l) {
        this.ts_card_bind = l;
    }

    public final void setTs_card_render_first_word(Long l) {
        this.ts_card_render_first_word = l;
    }

    public final void setTs_card_render_first_word_prepared(Long l) {
        this.ts_card_render_first_word_prepared = l;
    }

    public final void setTs_card_render_first_word_typing(Long l) {
        this.ts_card_render_first_word_typing = l;
    }

    public final void setTs_card_render_last_word(Long l) {
        this.ts_card_render_last_word = l;
    }

    public final void setTs_card_render_reference(Long l) {
        this.ts_card_render_reference = l;
    }

    public final void setTs_card_render_reference_done(Long l) {
        this.ts_card_render_reference_done = l;
    }

    public final void setTs_click(long j) {
        this.ts_click = j;
    }

    public final void setTs_client_receive_first_card(long j) {
        this.ts_client_receive_first_card = j;
    }

    public final void setTs_client_receive_last_word(long j) {
        this.ts_client_receive_last_word = j;
    }

    public final void setTs_client_render_first_card_end(long j) {
        this.ts_client_render_first_card_end = j;
    }

    public final void setTs_client_render_first_card_start(long j) {
        this.ts_client_render_first_card_start = j;
    }

    public final void setTs_client_request_prefetch(Long l) {
        this.ts_client_request_prefetch = l;
    }

    public final void setTs_client_send_first_word(long j) {
        this.ts_client_send_first_word = j;
    }

    public final void setTs_done(long j) {
        this.ts_done = j;
    }

    public final void setTs_end(Long l) {
        this.ts_end = l;
    }

    public final void setTs_general_request(long j) {
        this.ts_general_request = j;
    }

    public final void setTs_general_send(long j) {
        this.ts_general_send = j;
    }

    public final void setTs_interrupted(Long l) {
        this.ts_interrupted = l;
    }

    public final void setTs_last_card_render(Long l) {
        this.ts_last_card_render = l;
    }

    public final void setTs_last_card_render_first_word(Long l) {
        this.ts_last_card_render_first_word = l;
    }

    public final void setTs_last_card_typing(Long l) {
        this.ts_last_card_typing = l;
    }

    public final void setTs_receive_ai_placeholder(long j) {
        this.ts_receive_ai_placeholder = j;
    }

    public final void setTs_receive_answer(long j) {
        this.ts_receive_answer = j;
    }

    public final void setTs_receive_first_word(long j) {
        this.ts_receive_first_word = j;
    }

    public final void setTs_receive_last_word(long j) {
        this.ts_receive_last_word = j;
    }

    public final void setTs_receive_recommend(long j) {
        this.ts_receive_recommend = j;
    }

    public final void setTs_receive_recommend_request_signal(long j) {
        this.ts_receive_recommend_request_signal = j;
    }

    public final void setTs_receive_security_card(Long l) {
        this.ts_receive_security_card = l;
    }

    public final void setTs_recommend_render_done(long j) {
        this.ts_recommend_render_done = j;
    }

    public final void setTs_recommend_render_start(long j) {
        this.ts_recommend_render_start = j;
    }

    public final void setTs_request_answer(long j) {
        this.ts_request_answer = j;
    }

    public final void setTs_request_recommend(long j) {
        this.ts_request_recommend = j;
    }

    public final void setTs_send(long j) {
        this.ts_send = j;
    }

    public final void setTs_show_query(long j) {
        this.ts_show_query = j;
    }

    public final void setAnswer_mission_key(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.answer_mission_key = str;
    }

    public final void setCardMetricsMap(HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.cardMetricsMap = map;
    }

    public final void setConversation_id(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.conversation_id = str;
    }

    public final void setExtra(HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.extra = map;
    }

    public final void setReceive_recommend_error_info(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.receive_recommend_error_info = str;
    }

    public final void setServerMetricsMap(HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.serverMetricsMap = map;
    }
}
