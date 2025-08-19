package com.ss.android.ugc.aweme.requestcombine.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.bean.PoiSameCityActiveResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class SameCityCombineModel extends BaseCombineMode {

    @SerializedName("body")
    public PoiSameCityActiveResponse sameCityModel;

    private Object[] getObjects() {
        return new Object[]{this.sameCityModel};
    }

    public final SameCityCombineModel copy(PoiSameCityActiveResponse sameCityModel) {
        Intrinsics.checkNotNullParameter(sameCityModel, "sameCityModel");
        return new SameCityCombineModel(sameCityModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SameCityCombineModel) {
            return CheckNpe.checkEqual(((SameCityCombineModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SameCityCombineModel:%s", getObjects());
    }

    public final PoiSameCityActiveResponse getSameCityModel() {
        return this.sameCityModel;
    }

    public final void setSameCityModel(PoiSameCityActiveResponse poiSameCityActiveResponse) {
        Intrinsics.checkNotNullParameter(poiSameCityActiveResponse, "<set-?>");
        this.sameCityModel = poiSameCityActiveResponse;
    }

    public SameCityCombineModel(PoiSameCityActiveResponse sameCityModel) {
        Intrinsics.checkNotNullParameter(sameCityModel, "sameCityModel");
        this.sameCityModel = sameCityModel;
    }
}
