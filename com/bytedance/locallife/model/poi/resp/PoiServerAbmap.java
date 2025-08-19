package com.bytedance.locallife.model.poi.resp;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes32.dex */
public final class PoiServerAbmap implements Serializable {

    @SerializedName("header_photo_style")
    public int headerPhotoStyle;

    @SerializedName("jump_album_middle_page_mode")
    public int jumpAlbumPageMode;

    @SerializedName("name_opt")
    public int nameOpt;

    @SerializedName("poi_detail_no_margin")
    public int noMargin;

    @SerializedName("poi_detail_head_opt_v2")
    public int poiDetailHeadOptV2;

    @SerializedName("show_album_middle_page_arrow")
    public int showPillArrow;

    @SerializedName("small_image")
    public int smallImage;

    @SerializedName("ui_efficient_opt")
    public int uiEfficientOpt;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.poiDetailHeadOptV2), Integer.valueOf(this.headerPhotoStyle), Integer.valueOf(this.noMargin), Integer.valueOf(this.smallImage), Integer.valueOf(this.uiEfficientOpt), Integer.valueOf(this.showPillArrow), Integer.valueOf(this.jumpAlbumPageMode), Integer.valueOf(this.nameOpt)};
    }

    public final PoiServerAbmap copy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        return new PoiServerAbmap(i, i2, i3, i4, i5, i6, i7, i8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PoiServerAbmap) {
            return CheckNpe.checkEqual(((PoiServerAbmap) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PoiServerAbmap:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final int getHeaderPhotoStyle() {
        return this.headerPhotoStyle;
    }

    public final int getJumpAlbumPageMode() {
        return this.jumpAlbumPageMode;
    }

    public final int getNameOpt() {
        return this.nameOpt;
    }

    public final int getNoMargin() {
        return this.noMargin;
    }

    public final int getPoiDetailHeadOptV2() {
        return this.poiDetailHeadOptV2;
    }

    public final int getShowPillArrow() {
        return this.showPillArrow;
    }

    public final int getSmallImage() {
        return this.smallImage;
    }

    public final int getUiEfficientOpt() {
        return this.uiEfficientOpt;
    }

    public PoiServerAbmap() {
        this(0, 0, 0, 0, 0, 0, 0, 0);
    }

    public final void setHeaderPhotoStyle(int i) {
        this.headerPhotoStyle = i;
    }

    public final void setJumpAlbumPageMode(int i) {
        this.jumpAlbumPageMode = i;
    }

    public final void setNameOpt(int i) {
        this.nameOpt = i;
    }

    public final void setNoMargin(int i) {
        this.noMargin = i;
    }

    public final void setPoiDetailHeadOptV2(int i) {
        this.poiDetailHeadOptV2 = i;
    }

    public final void setShowPillArrow(int i) {
        this.showPillArrow = i;
    }

    public final void setSmallImage(int i) {
        this.smallImage = i;
    }

    public final void setUiEfficientOpt(int i) {
        this.uiEfficientOpt = i;
    }

    public PoiServerAbmap(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.poiDetailHeadOptV2 = i;
        this.headerPhotoStyle = i2;
        this.noMargin = i3;
        this.smallImage = i4;
        this.uiEfficientOpt = i5;
        this.showPillArrow = i6;
        this.jumpAlbumPageMode = i7;
        this.nameOpt = i8;
    }
}
