package com.ss.android.ugc.aweme.discover.model.suggest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class RichSugInfo implements Serializable {

    @SerializedName("avg_cost_display")
    public final String infoCost;

    @SerializedName("user_poi_distance_display")
    public final String infoDistance;

    @SerializedName("poi_location_detail")
    public final String infoLocation;

    @SerializedName("poi_type")
    public final String infoType;

    @SerializedName("poi_id")
    public final String poiId;

    public final Object[] LIZ() {
        return new Object[]{this.infoDistance, this.infoType, this.infoLocation, this.infoCost, this.poiId};
    }

    public final RichSugInfo copy(String infoDistance, String infoType, String infoLocation, String infoCost, String poiId) {
        Intrinsics.checkNotNullParameter(infoDistance, "infoDistance");
        Intrinsics.checkNotNullParameter(infoType, "infoType");
        Intrinsics.checkNotNullParameter(infoLocation, "infoLocation");
        Intrinsics.checkNotNullParameter(infoCost, "infoCost");
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        return new RichSugInfo(infoDistance, infoType, infoLocation, infoCost, poiId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RichSugInfo) {
            return CheckNpe.checkEqual(((RichSugInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RichSugInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public final String getInfoCost() {
        return this.infoCost;
    }

    public final String getInfoDistance() {
        return this.infoDistance;
    }

    public final String getInfoLocation() {
        return this.infoLocation;
    }

    public final String getInfoType() {
        return this.infoType;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public RichSugInfo() {
        this("", "", "", "", "xxx");
    }

    public RichSugInfo(String infoDistance, String infoType, String infoLocation, String infoCost, String poiId) {
        Intrinsics.checkNotNullParameter(infoDistance, "infoDistance");
        Intrinsics.checkNotNullParameter(infoType, "infoType");
        Intrinsics.checkNotNullParameter(infoLocation, "infoLocation");
        Intrinsics.checkNotNullParameter(infoCost, "infoCost");
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        this.infoDistance = infoDistance;
        this.infoType = infoType;
        this.infoLocation = infoLocation;
        this.infoCost = infoCost;
        this.poiId = poiId;
    }
}
