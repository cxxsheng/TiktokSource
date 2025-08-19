package com.ss.android.ugc.aweme.feed.model;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.util.List;

/* loaded from: classes33.dex */
public class Extra {
    public static final ProtoAdapter<Extra> ADAPTER = new ProtobufExtraStructV2Adapter();

    @SerializedName("fatal_item_ids")
    public List<String> fatalItemIds;

    @SerializedName("logid")
    public String logId;
    public long now;

    @SerializedName("search_request_id")
    public String searchRequestId;

    public final List<String> LIZ() {
        return this.fatalItemIds;
    }

    public final String LIZIZ() {
        return this.logId;
    }

    public final long LIZJ() {
        return this.now;
    }

    public final void LIZLLL(String str) {
        this.logId = str;
    }

    public final void LJ(long j) {
        this.now = j;
    }
}
