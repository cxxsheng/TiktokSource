package com.ss.android.ugc.aweme.discover.model;

import X.C709902j8;
import X.InterfaceC1331780keT;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import java.util.List;

/* loaded from: classes38.dex */
public class SearchPoi implements InterfaceC1331780keT {
    public String logPb;
    public LogPbBean logPbBean;
    public ChannelLogData mChannelLogData;

    @SerializedName("simple_poi_info")
    public SimplePoiInfoStruct poi;

    @SerializedName("position_info")
    public List<SearchPoiPosition> position;
    public String requestId;

    public final SimplePoiInfoStruct LIZ() {
        return this.poi;
    }

    @Override // X.InterfaceC1331780keT
    public final String getRequestId() {
        return this.requestId;
    }

    public final int hashCode() {
        SimplePoiInfoStruct simplePoiInfoStruct = this.poi;
        if (simplePoiInfoStruct != null) {
            return simplePoiInfoStruct.hashCode();
        }
        return 0;
    }

    public final void LIZIZ(String str) {
        this.logPb = str;
    }

    @Override // X.InterfaceC1331780keT
    public final void setRequestId(String str) {
        this.requestId = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchPoi)) {
            return false;
        }
        return C709902j8.LIZ(this.poi, ((SearchPoi) obj).poi);
    }
}
