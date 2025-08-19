package com.ss.android.ugc.aweme.shortvideo.publish;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes11.dex */
public final class PublishCheckModel extends BaseResponse {

    @SerializedName("has_done")
    public boolean a;

    @SerializedName("is_hit")
    public boolean b;

    @SerializedName("bottom_text")
    public String c;

    @SerializedName("popUp_text")
    public String d;

    @SerializedName("hit_model_names")
    public List<String> e;

    public final String LJJLIIIJLJLI() {
        return this.c;
    }

    public final boolean LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public final List<String> LJJLIIJ() {
        return this.e;
    }

    public final String LJJLJ() {
        return this.d;
    }

    public final boolean LJJLJLI() {
        return this.b;
    }
}
