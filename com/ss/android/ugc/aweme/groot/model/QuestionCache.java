package com.ss.android.ugc.aweme.groot.model;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes36.dex */
public final class QuestionCache extends BaseResponse {

    @SerializedName("task_id")
    public String a;

    @SerializedName("questionnaire")
    public QuestionnaireInfo b;

    @SerializedName("question_aweme")
    public Aweme c;

    @SerializedName("deadline_time")
    public Long d = 0L;

    @SerializedName("interact_rule")
    public String e;

    @SerializedName(Scene.SCENE_SERVICE)
    public Integer f;

    @SerializedName("sub_scene")
    public Integer g;

    public final Long LJJLIIIJLJLI() {
        return this.d;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.e;
    }

    public final Aweme LJJLIIJ() {
        return this.c;
    }

    public final QuestionnaireInfo LJJLJ() {
        return this.b;
    }

    public final Integer LJJLJLI() {
        return this.g;
    }

    public final String getTaskId() {
        return this.a;
    }
}
