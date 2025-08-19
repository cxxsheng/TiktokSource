package com.ss.android.ugc.aweme.plugin.xground.player.depend;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.Map;

/* loaded from: classes53.dex */
public final class XGroundCollectState extends BaseResponse {

    @SerializedName("collect_status")
    public final Map<String, Boolean> collectStatus;

    public final Map<String, Boolean> getCollectStatus() {
        return this.collectStatus;
    }
}
