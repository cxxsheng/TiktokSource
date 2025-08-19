package com.ss.android.ugc.aweme.discover.model;

import X.C410370FwG;
import X.InterfaceC1183860gnt;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes15.dex */
public class SearchLiveList extends SearchApiResult implements InterfaceC1183860gnt {
    public transient boolean a;

    @SerializedName("cursor")
    public long cursor;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("data")
    public List<SearchLiveStruct> liveList;

    public final List<SearchLiveStruct> LJJLL() {
        return this.liveList;
    }

    public final long getCursor() {
        return this.cursor;
    }

    @Override // X.InterfaceC1183860gnt
    public final boolean hasMore() {
        return this.hasMore;
    }

    @Override // X.InterfaceC1183860gnt
    public final int getListCount() {
        List<SearchLiveStruct> list = this.liveList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final void LJJLJLI() {
        if (!C410370FwG.LIZ(this.liveList)) {
            Iterator<SearchLiveStruct> it = this.liveList.iterator();
            while (it.hasNext()) {
                it.next().setDataSource(0);
            }
        }
    }

    public final void LJJZ(List<SearchLiveStruct> list) {
        this.liveList = list;
    }

    public final void setCursor(long j) {
        this.cursor = j;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }
}
