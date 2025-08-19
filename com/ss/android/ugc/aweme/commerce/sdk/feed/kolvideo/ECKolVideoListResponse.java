package com.ss.android.ugc.aweme.commerce.sdk.feed.kolvideo;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.model.CommerceBaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import java.util.Map;

/* loaded from: classes18.dex */
public final class ECKolVideoListResponse extends CommerceBaseResponse {

    @SerializedName("ecom_video_info_list")
    public List<Aweme> a;

    @SerializedName("total_count")
    public long b;

    @SerializedName("has_more")
    public boolean c;

    @SerializedName("item_source_type_map")
    public Map<String, Integer> d;

    public final boolean LIZ() {
        return this.c;
    }

    public final Map<String, Integer> LIZIZ() {
        return this.d;
    }

    public final long LIZJ() {
        return this.b;
    }

    public final List<Aweme> LIZLLL() {
        return this.a;
    }

    public final void LJ(boolean z) {
        this.c = z;
    }

    public final void LJFF(List<Aweme> list) {
        this.a = list;
    }
}
