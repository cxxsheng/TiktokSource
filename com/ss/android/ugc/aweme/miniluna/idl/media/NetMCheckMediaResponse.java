package com.ss.android.ugc.aweme.miniluna.idl.media;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;
import java.util.List;

/* loaded from: classes13.dex */
public final class NetMCheckMediaResponse extends LunaBaseResponse {

    @SerializedName("media_status")
    public final List<NetMediaStatus> a;

    public final List<NetMediaStatus> LJJLIIIJLJLI() {
        return this.a;
    }
}
