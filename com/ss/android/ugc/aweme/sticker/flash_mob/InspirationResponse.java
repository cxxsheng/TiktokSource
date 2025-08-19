package com.ss.android.ugc.aweme.sticker.flash_mob;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes10.dex */
public final class InspirationResponse extends BaseResponse {

    @SerializedName("suggest_text")
    public List<String> a = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("force_insert_text")
    public List<String> b = CollectionsKt__CollectionsKt.emptyList();

    public final List<String> LJJLIIIJLJLI() {
        return this.b;
    }

    public final List<String> LJJLIIIJLLLLLLLZ() {
        return this.a;
    }
}
