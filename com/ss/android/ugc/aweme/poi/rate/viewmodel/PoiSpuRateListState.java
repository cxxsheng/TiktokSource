package com.ss.android.ugc.aweme.poi.rate.viewmodel;

import X.C0DWW;
import X.C20778616Cn;
import X.C20799516Ko;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.DistinctBoolean;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.ss.android.ugc.aweme.poi.rate.api.PoiRateAwemeResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiSpuRateListState implements State {
    public final ListState<C20778616Cn, C20799516Ko> listState;
    public final String poiId;
    public final PoiRateAwemeResponse poiRateAwemeResponse;
    public final int rateAwemeType;
    public final String spuId;

    private Object[] getObjects() {
        return new Object[]{this.poiId, this.spuId, Integer.valueOf(this.rateAwemeType), this.poiRateAwemeResponse, this.listState};
    }

    public final PoiSpuRateListState copy(String poiId, String spuId, int i, PoiRateAwemeResponse poiRateAwemeResponse, ListState<C20778616Cn, C20799516Ko> listState) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        Intrinsics.checkNotNullParameter(spuId, "spuId");
        Intrinsics.checkNotNullParameter(poiRateAwemeResponse, "poiRateAwemeResponse");
        Intrinsics.checkNotNullParameter(listState, "listState");
        return new PoiSpuRateListState(poiId, spuId, i, poiRateAwemeResponse, listState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PoiSpuRateListState) {
            return CheckNpe.checkEqual(((PoiSpuRateListState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PoiSpuRateListState:%s,%s,%s,%s,%s", getObjects());
    }

    public final ListState<C20778616Cn, C20799516Ko> getListState() {
        return this.listState;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final PoiRateAwemeResponse getPoiRateAwemeResponse() {
        return this.poiRateAwemeResponse;
    }

    public final int getRateAwemeType() {
        return this.rateAwemeType;
    }

    public final String getSpuId() {
        return this.spuId;
    }

    public PoiSpuRateListState() {
        this("", "", 1, new PoiRateAwemeResponse(new ArrayList(), "0.0", 0L, 1, 0, 1), new ListState(new C20799516Ko(0), CollectionsKt__CollectionsKt.emptyList(), C0DWW.LIZ, C0DWW.LIZ, new DistinctBoolean(false)));
    }

    public PoiSpuRateListState(String poiId, String spuId, int i, PoiRateAwemeResponse poiRateAwemeResponse, ListState<C20778616Cn, C20799516Ko> listState) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        Intrinsics.checkNotNullParameter(spuId, "spuId");
        Intrinsics.checkNotNullParameter(poiRateAwemeResponse, "poiRateAwemeResponse");
        Intrinsics.checkNotNullParameter(listState, "listState");
        this.poiId = poiId;
        this.spuId = spuId;
        this.rateAwemeType = i;
        this.poiRateAwemeResponse = poiRateAwemeResponse;
        this.listState = listState;
    }
}
