package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model;

import X.C529500Kiv;
import X.C529550Kj0;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes5.dex */
public final class GenMemoryResponse extends BaseResponse {

    @SerializedName("next_gen_time")
    public Long a;

    @SerializedName("estimated_second")
    public Integer b;

    @SerializedName("gen_topic_response")
    public C529550Kj0 c;

    @SerializedName("gen_archive_response")
    public C529500Kiv d;

    public final Integer LJJLIIIJLJLI() {
        return this.b;
    }

    public final C529500Kiv LJJLIIIJLLLLLLLZ() {
        return this.d;
    }

    public final C529550Kj0 LJJLIIJ() {
        return this.c;
    }

    public final Long LJJLJ() {
        return this.a;
    }
}
