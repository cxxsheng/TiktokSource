package com.ss.android.ugc.aweme.im.business.mangguo.answer.response;

import X.C0KVA;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.Map;

/* loaded from: classes5.dex */
public final class RecognizeSenseAnswerGetResponse extends BaseResponse {

    @SerializedName("result_joint_pic")
    public C0KVA a;

    @SerializedName("use_time")
    public long b;

    @SerializedName("main_pic")
    public C0KVA c;

    @SerializedName("choose_answer_map")
    public Map<String, Integer> d;

    @SerializedName("sec_exercise_user_id")
    public String e;

    @SerializedName("sec_exercise_id")
    public String f;

    @SerializedName("sec_answer_user_id")
    public String g;

    @SerializedName("sec_exercise_answer_id")
    public String h;

    @SerializedName("recognize_visit_user_type")
    public Integer i;

    @SerializedName("answer_data_match_simple_str")
    public String j;

    @SerializedName("answer_data_match_str")
    public String k;

    @SerializedName("exercise_status")
    public Integer l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("answer_status")
    public Integer f10529m;

    @SerializedName("exercise_user_info_map")
    public Map<String, Object> n;

    @SerializedName("exercise_activity_status")
    public final Integer o;

    @SerializedName("result_audio")
    public final String p;

    @SerializedName("ext_str")
    public final String q;

    public final Integer LJJLIIIJLJLI() {
        return this.o;
    }

    public final Integer LJJLIIIJLLLLLLLZ() {
        return this.l;
    }

    public final C0KVA LJJLIIJ() {
        return this.a;
    }
}
