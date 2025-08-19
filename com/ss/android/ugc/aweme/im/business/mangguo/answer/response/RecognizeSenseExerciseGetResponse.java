package com.ss.android.ugc.aweme.im.business.mangguo.answer.response;

import X.C504630Jju;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes5.dex */
public final class RecognizeSenseExerciseGetResponse extends BaseResponse {

    @SerializedName("recognize_sense_exercise_info")
    public C504630Jju a;

    @SerializedName("recognize_visit_user_type")
    public Integer b;

    @SerializedName("exercise_status")
    public Integer c;

    @SerializedName("exercise_answer_cnt")
    public int d;

    @SerializedName("exercise_activity_status")
    public Integer e;

    @SerializedName("ext_str")
    public final String f;

    public final Integer LJJLIIIJLJLI() {
        return this.e;
    }

    public final int LJJLIIIJLLLLLLLZ() {
        return this.d;
    }

    public final Integer LJJLIIJ() {
        return this.c;
    }

    public final C504630Jju LJJLJ() {
        return this.a;
    }
}
