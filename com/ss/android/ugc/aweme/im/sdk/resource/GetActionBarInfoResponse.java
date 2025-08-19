package com.ss.android.ugc.aweme.im.sdk.resource;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes29.dex */
public final class GetActionBarInfoResponse extends BaseResponse {

    @SerializedName("action_bar_config")
    public final ActionbarConf a;

    @SerializedName("last_update_time")
    public Long b;

    public final ActionbarConf LJJLIIIJLJLI() {
        return this.a;
    }

    public final Long getLastUpdateTime() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        Integer numValueOf;
        List<ActionbarButtonConf> listLIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("config btnConf size ");
        ActionbarConf actionbarConf = this.a;
        if (actionbarConf != null && (listLIZJ = actionbarConf.LIZJ()) != null) {
            numValueOf = Integer.valueOf(listLIZJ.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(' ');
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }

    public final void setLastUpdateTime(Long l) {
        this.b = l;
    }
}
