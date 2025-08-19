package com.ss.android.ugc.aweme.miniluna.idl.listenlater;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;

/* loaded from: classes36.dex */
public final class AddSongToListenLaterResponse extends LunaBaseResponse {

    @SerializedName("display_info")
    public AppendLaterListenDisplayInfo displayInfo;

    public final AppendLaterListenDisplayInfo getDisplayInfo() {
        return this.displayInfo;
    }

    public final void setDisplayInfo(AppendLaterListenDisplayInfo appendLaterListenDisplayInfo) {
        this.displayInfo = appendLaterListenDisplayInfo;
    }
}
