package com.ss.android.ugc.aweme.poi.nearby.viewmodel;

import X.C0DWW;
import X.C362710E3u;
import com.bytedance.jedi.arch.ext.list.DistinctBoolean;
import com.bytedance.jedi.arch.ext.list.IListState;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.bytedance.jedi.arch.ext.list.Payload;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.nearby.bean.PoiAroundHotAwemeResponse;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PoiAroundHotAwemeListState implements IListState<Aweme, C362710E3u> {
    public final String latitude;
    public final String longitude;
    public final String poiId;
    public final PoiAroundHotAwemeResponse response;
    public final ListState<Aweme, C362710E3u> substate;

    public final PoiAroundHotAwemeListState copy(String poiId, String str, String str2, PoiAroundHotAwemeResponse response, ListState<Aweme, C362710E3u> substate) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(substate, "substate");
        return new PoiAroundHotAwemeListState(poiId, str, str2, response, substate);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiAroundHotAwemeListState)) {
            return false;
        }
        PoiAroundHotAwemeListState poiAroundHotAwemeListState = (PoiAroundHotAwemeListState) obj;
        return Intrinsics.areEqual(this.poiId, poiAroundHotAwemeListState.poiId) && Intrinsics.areEqual(this.latitude, poiAroundHotAwemeListState.latitude) && Intrinsics.areEqual(this.longitude, poiAroundHotAwemeListState.longitude) && Intrinsics.areEqual(this.response, poiAroundHotAwemeListState.response) && Intrinsics.areEqual(this.substate, poiAroundHotAwemeListState.substate);
    }

    public int hashCode() {
        int iHashCode = this.poiId.hashCode() * 31;
        String str = this.latitude;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.longitude;
        return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.response.hashCode()) * 31) + this.substate.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiAroundHotAwemeListState(poiId=");
        sb.append(this.poiId);
        sb.append(", latitude=");
        sb.append(this.latitude);
        sb.append(", longitude=");
        sb.append(this.longitude);
        sb.append(", response=");
        sb.append(this.response);
        sb.append(", substate=");
        sb.append(this.substate);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLatitude() {
        return this.latitude;
    }

    public final String getLongitude() {
        return this.longitude;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final PoiAroundHotAwemeResponse getResponse() {
        return this.response;
    }

    @Override // com.bytedance.jedi.arch.NestedState
    public ListState<Aweme, C362710E3u> getSubstate() {
        return this.substate;
    }

    public PoiAroundHotAwemeListState() {
        PoiAroundHotAwemeResponse poiAroundHotAwemeResponse = new PoiAroundHotAwemeResponse(null, 1, null, null, 0, 0, 61, null);
        final boolean z = true;
        final char c = 1 == true ? 1 : 0;
        this("", "", "", poiAroundHotAwemeResponse, new ListState(new Payload(z, c) { // from class: X.0E3u
        }, CollectionsKt__CollectionsKt.emptyList(), C0DWW.LIZ, C0DWW.LIZ, new DistinctBoolean(false)));
    }

    @Override // com.bytedance.jedi.arch.NestedState
    public PoiAroundHotAwemeListState newSubstate(ListState<Aweme, C362710E3u> sub) {
        Intrinsics.checkNotNullParameter(sub, "sub");
        return copy(this.poiId, this.latitude, this.longitude, this.response, sub);
    }

    public PoiAroundHotAwemeListState(String poiId, String str, String str2, PoiAroundHotAwemeResponse response, ListState<Aweme, C362710E3u> substate) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(substate, "substate");
        this.poiId = poiId;
        this.latitude = str;
        this.longitude = str2;
        this.response = response;
        this.substate = substate;
    }
}
