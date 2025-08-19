package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class SearchInsertCellJsbParams implements Serializable {

    @SerializedName("cell_info")
    public SearchAggregateCommodity cellInfo;

    @SerializedName("rank")
    public int rank = -1;

    public final SearchAggregateCommodity getCellInfo() {
        return this.cellInfo;
    }

    public final int getRank() {
        return this.rank;
    }

    public final void setCellInfo(SearchAggregateCommodity searchAggregateCommodity) {
        this.cellInfo = searchAggregateCommodity;
    }

    public final void setRank(int i) {
        this.rank = i;
    }
}
