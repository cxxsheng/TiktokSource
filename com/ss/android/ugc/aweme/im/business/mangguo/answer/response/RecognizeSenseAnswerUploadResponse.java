package com.ss.android.ugc.aweme.im.business.mangguo.answer.response;

import X.C0KVA;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.Map;

/* loaded from: classes5.dex */
public final class RecognizeSenseAnswerUploadResponse extends BaseResponse {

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
    @SerializedName("exercise_activity_status")
    public final Integer f10530m;

    @SerializedName("result_audio")
    public final String n;

    @SerializedName("ext_str")
    public final String o;

    public final Integer LJJLIIIJLJLI() {
        return this.l;
    }
}
