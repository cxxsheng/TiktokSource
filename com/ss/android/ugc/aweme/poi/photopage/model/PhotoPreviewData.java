package com.ss.android.ugc.aweme.poi.photopage.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PhotoPreviewData {

    @SerializedName("bottom_container")
    public final PoiPhotoPreviewLynxData bottomContainer;

    @SerializedName("header_container")
    public final PoiPhotoPreviewLynxData headerContainer;
    public final List<PoiPreviewPhotoModel> photos;

    public final PhotoPreviewData copy(List<PoiPreviewPhotoModel> photos, PoiPhotoPreviewLynxData poiPhotoPreviewLynxData, PoiPhotoPreviewLynxData poiPhotoPreviewLynxData2) {
        Intrinsics.checkNotNullParameter(photos, "photos");
        return new PhotoPreviewData(photos, poiPhotoPreviewLynxData, poiPhotoPreviewLynxData2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PhotoPreviewData)) {
            return false;
        }
        PhotoPreviewData photoPreviewData = (PhotoPreviewData) obj;
        return Intrinsics.areEqual(this.photos, photoPreviewData.photos) && Intrinsics.areEqual(this.headerContainer, photoPreviewData.headerContainer) && Intrinsics.areEqual(this.bottomContainer, photoPreviewData.bottomContainer);
    }

    public int hashCode() {
        int iHashCode = this.photos.hashCode() * 31;
        PoiPhotoPreviewLynxData poiPhotoPreviewLynxData = this.headerContainer;
        int iHashCode2 = (iHashCode + (poiPhotoPreviewLynxData == null ? 0 : poiPhotoPreviewLynxData.hashCode())) * 31;
        PoiPhotoPreviewLynxData poiPhotoPreviewLynxData2 = this.bottomContainer;
        return iHashCode2 + (poiPhotoPreviewLynxData2 != null ? poiPhotoPreviewLynxData2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotoPreviewData(photos=");
        sb.append(this.photos);
        sb.append(", headerContainer=");
        sb.append(this.headerContainer);
        sb.append(", bottomContainer=");
        sb.append(this.bottomContainer);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PoiPhotoPreviewLynxData getBottomContainer() {
        return this.bottomContainer;
    }

    public final PoiPhotoPreviewLynxData getHeaderContainer() {
        return this.headerContainer;
    }

    public final List<PoiPreviewPhotoModel> getPhotos() {
        return this.photos;
    }

    public PhotoPreviewData() {
        this(new ArrayList(), null, null);
    }

    public PhotoPreviewData(List<PoiPreviewPhotoModel> photos, PoiPhotoPreviewLynxData poiPhotoPreviewLynxData, PoiPhotoPreviewLynxData poiPhotoPreviewLynxData2) {
        Intrinsics.checkNotNullParameter(photos, "photos");
        this.photos = photos;
        this.headerContainer = poiPhotoPreviewLynxData;
        this.bottomContainer = poiPhotoPreviewLynxData2;
    }
}
