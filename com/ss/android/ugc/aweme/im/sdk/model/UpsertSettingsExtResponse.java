package com.ss.android.ugc.aweme.im.sdk.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes12.dex */
public final class UpsertSettingsExtResponse extends BaseResponse {

    @SerializedName("err_keys")
    public List<String> a;

    @SerializedName("setting_err_keys")
    public final List<String> b = CollectionsKt__CollectionsKt.emptyList();

    public final List<String> LJJLIIIJLJLI() {
        return this.b;
    }
}
