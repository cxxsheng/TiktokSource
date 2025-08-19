package com.ss.android.ugc.aweme.im.sdk.chat.net;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes44.dex */
public final class InfoByBattleResponse extends BaseResponse {

    @SerializedName("data")
    public InfoByBattle data;

    public final InfoByBattle getData() {
        return this.data;
    }

    public final void setData(InfoByBattle infoByBattle) {
        this.data = infoByBattle;
    }
}
