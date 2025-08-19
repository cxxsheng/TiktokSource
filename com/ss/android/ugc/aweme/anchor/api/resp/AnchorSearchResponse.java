package com.ss.android.ugc.aweme.anchor.api.resp;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorCell;
import java.util.List;

/* loaded from: classes33.dex */
public final class AnchorSearchResponse extends ListResponse<AnchorCell> {

    @SerializedName("cells")
    public List<AnchorCell> a;

    @SerializedName("enable_load_more")
    public boolean b;

    public final List<AnchorCell> getCells() {
        return this.a;
    }

    public final List<AnchorCell> getData() {
        return this.a;
    }

    public final boolean isHasMore() {
        return this.b;
    }
}
