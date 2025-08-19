package com.ss.android.ugc.aweme.im.share.bullet;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.Map;

/* loaded from: classes17.dex */
public final class BulletContentModel extends BaseResponse {

    @SerializedName("msg_type")
    public final Integer a;

    @SerializedName("msg_content")
    public final Map<String, Object> b;

    public final Map<String, Object> LJJLIIIJLJLI() {
        return this.b;
    }

    public final Integer LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public BulletContentModel() {
        this(null, null);
    }

    public BulletContentModel(Integer num, Map<String, ? extends Object> map) {
        this.a = num;
        this.b = map;
    }
}
