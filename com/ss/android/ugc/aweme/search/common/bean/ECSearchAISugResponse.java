package com.ss.android.ugc.aweme.search.common.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes20.dex */
public final class ECSearchAISugResponse extends BaseResponse {

    @SerializedName("sugs")
    public List<AISugEntity> a;

    public final List<AISugEntity> LJJLIIIJLJLI() {
        return this.a;
    }

    public final void LJJLIIIJLLLLLLLZ(List<AISugEntity> list) {
        this.a = list;
    }
}
