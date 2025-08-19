package com.ss.android.ugc.aweme.poi.photopage.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiPreviewPhotoModel {

    @SerializedName("bottom_container_update")
    public final PoiPhotoPreviewLynxData bottomContainerUpdate;
    public boolean hasMob;

    @SerializedName("header_container_update")
    public final PoiPhotoPreviewLynxData headerContainerUpdate;

    @SerializedName("meida_type")
    public final int meidaType;

    @SerializedName("traker_data")
    public final JsonObject trakerData;
    public final UrlModel url;

    public final PoiPreviewPhotoModel copy(UrlModel urlModel, int i, PoiPhotoPreviewLynxData poiPhotoPreviewLynxData, PoiPhotoPreviewLynxData poiPhotoPreviewLynxData2, JsonObject jsonObject, boolean z) {
        return new PoiPreviewPhotoModel(urlModel, i, poiPhotoPreviewLynxData, poiPhotoPreviewLynxData2, jsonObject, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiPreviewPhotoModel)) {
            return false;
        }
        PoiPreviewPhotoModel poiPreviewPhotoModel = (PoiPreviewPhotoModel) obj;
        return Intrinsics.areEqual(this.url, poiPreviewPhotoModel.url) && this.meidaType == poiPreviewPhotoModel.meidaType && Intrinsics.areEqual(this.headerContainerUpdate, poiPreviewPhotoModel.headerContainerUpdate) && Intrinsics.areEqual(this.bottomContainerUpdate, poiPreviewPhotoModel.bottomContainerUpdate) && Intrinsics.areEqual(this.trakerData, poiPreviewPhotoModel.trakerData) && this.hasMob == poiPreviewPhotoModel.hasMob;
    }

    public int hashCode() {
        UrlModel urlModel = this.url;
        int iHashCode = (((urlModel == null ? 0 : urlModel.hashCode()) * 31) + this.meidaType) * 31;
        PoiPhotoPreviewLynxData poiPhotoPreviewLynxData = this.headerContainerUpdate;
        int iHashCode2 = (iHashCode + (poiPhotoPreviewLynxData == null ? 0 : poiPhotoPreviewLynxData.hashCode())) * 31;
        PoiPhotoPreviewLynxData poiPhotoPreviewLynxData2 = this.bottomContainerUpdate;
        int iHashCode3 = (iHashCode2 + (poiPhotoPreviewLynxData2 == null ? 0 : poiPhotoPreviewLynxData2.hashCode())) * 31;
        JsonObject jsonObject = this.trakerData;
        return ((iHashCode3 + (jsonObject != null ? jsonObject.hashCode() : 0)) * 31) + (this.hasMob ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiPreviewPhotoModel(url=");
        sb.append(this.url);
        sb.append(", meidaType=");
        sb.append(this.meidaType);
        sb.append(", headerContainerUpdate=");
        sb.append(this.headerContainerUpdate);
        sb.append(", bottomContainerUpdate=");
        sb.append(this.bottomContainerUpdate);
        sb.append(", trakerData=");
        sb.append(this.trakerData);
        sb.append(", hasMob=");
        sb.append(this.hasMob);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PoiPhotoPreviewLynxData getBottomContainerUpdate() {
        return this.bottomContainerUpdate;
    }

    public final boolean getHasMob() {
        return this.hasMob;
    }

    public final PoiPhotoPreviewLynxData getHeaderContainerUpdate() {
        return this.headerContainerUpdate;
    }

    public final int getMeidaType() {
        return this.meidaType;
    }

    public final JsonObject getTrakerData() {
        return this.trakerData;
    }

    public final UrlModel getUrl() {
        return this.url;
    }

    public PoiPreviewPhotoModel() {
        this(null, 0, null, null, null, false);
    }

    public final void setHasMob(boolean z) {
        this.hasMob = z;
    }

    public PoiPreviewPhotoModel(UrlModel urlModel, int i, PoiPhotoPreviewLynxData poiPhotoPreviewLynxData, PoiPhotoPreviewLynxData poiPhotoPreviewLynxData2, JsonObject jsonObject, boolean z) {
        this.url = urlModel;
        this.meidaType = i;
        this.headerContainerUpdate = poiPhotoPreviewLynxData;
        this.bottomContainerUpdate = poiPhotoPreviewLynxData2;
        this.trakerData = jsonObject;
        this.hasMob = z;
    }
}
