package com.ss.android.ugc.aweme.editSticker.model;

import X.C1379810ltw;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class StickerMobParams implements Serializable, Parcelable {

    @SerializedName("contentSource")
    public String contentSource;

    @SerializedName("contentType")
    public String contentType;

    @SerializedName("creationId")
    public String creationId;

    @SerializedName("customCutoutModelType")
    public int customCutoutModelType;

    @SerializedName("customStickerEntrance")
    public String customStickerEntrance;

    @SerializedName("in_pixel_template")
    public boolean inPixelTemplate;

    @SerializedName("in_template_list_page")
    public boolean inTemplateListPage;

    @SerializedName("is_aigc_slot")
    public boolean isAigcSlot;

    @SerializedName("is_clear_template")
    public boolean isClearTemplate;

    @SerializedName("isCrop")
    public boolean isCrop;

    @SerializedName("isCutout")
    public boolean isCutout;

    @SerializedName("is_matting_image")
    public boolean isMattingImage;

    @SerializedName("isMultiContent")
    public int isMultiContent;

    @SerializedName("mv_source")
    public String mvSource;

    @SerializedName("mv_type")
    public String mvType;

    @SerializedName("panelPosition")
    public int panelPosition;

    @SerializedName("propId")
    public String propId;

    @SerializedName("selectFrom")
    public String selectFrom;

    @SerializedName("shootWay")
    public String shootWay;

    @SerializedName("stickerType")
    public String stickerType;

    @SerializedName("tabId")
    public String tabId;

    @SerializedName("tabName")
    public String tabName;
    public static final C1379810ltw Companion = new C1379810ltw();
    public static final Parcelable.Creator<StickerMobParams> CREATOR = new Parcelable.Creator<StickerMobParams>() { // from class: X.0Rt2
        @Override // android.os.Parcelable.Creator
        public final StickerMobParams[] newArray(int i) {
            return new StickerMobParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final StickerMobParams createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i = parcel.readInt();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            String string8 = parcel.readString();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (parcel.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (parcel.readInt() != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (parcel.readInt() != 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            return new StickerMobParams(string, string2, i, string3, string4, string5, string6, string7, z, z2, string8, i2, i3, string9, string10, z3, z4, z5, z6, z7, parcel.readString(), parcel.readString());
        }
    };

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.selectFrom);
        dest.writeString(this.stickerType);
        dest.writeInt(this.panelPosition);
        dest.writeString(this.tabName);
        dest.writeString(this.tabId);
        dest.writeString(this.creationId);
        dest.writeString(this.propId);
        dest.writeString(this.shootWay);
        dest.writeInt(this.isCutout ? 1 : 0);
        dest.writeInt(this.isCrop ? 1 : 0);
        dest.writeString(this.customStickerEntrance);
        dest.writeInt(this.customCutoutModelType);
        dest.writeInt(this.isMultiContent);
        dest.writeString(this.contentType);
        dest.writeString(this.contentSource);
        dest.writeInt(this.inPixelTemplate ? 1 : 0);
        dest.writeInt(this.inTemplateListPage ? 1 : 0);
        dest.writeInt(this.isClearTemplate ? 1 : 0);
        dest.writeInt(this.isAigcSlot ? 1 : 0);
        dest.writeInt(this.isMattingImage ? 1 : 0);
        dest.writeString(this.mvSource);
        dest.writeString(this.mvType);
    }

    public final String getContentSource() {
        return this.contentSource;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final int getCustomCutoutModelType() {
        return this.customCutoutModelType;
    }

    public final String getCustomStickerEntrance() {
        return this.customStickerEntrance;
    }

    public final boolean getInPixelTemplate() {
        return this.inPixelTemplate;
    }

    public final boolean getInTemplateListPage() {
        return this.inTemplateListPage;
    }

    public final String getMvSource() {
        return this.mvSource;
    }

    public final String getMvType() {
        return this.mvType;
    }

    public final int getPanelPosition() {
        return this.panelPosition;
    }

    public final String getPropId() {
        return this.propId;
    }

    public final String getSelectFrom() {
        return this.selectFrom;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public final String getStickerType() {
        return this.stickerType;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public final boolean isAigcSlot() {
        return this.isAigcSlot;
    }

    public final boolean isClearTemplate() {
        return this.isClearTemplate;
    }

    public final boolean isCrop() {
        return this.isCrop;
    }

    public final boolean isCutout() {
        return this.isCutout;
    }

    public final boolean isMattingImage() {
        return this.isMattingImage;
    }

    public final int isMultiContent() {
        return this.isMultiContent;
    }

    public final boolean isIMSticker() {
        return Intrinsics.areEqual("IM", this.tabName);
    }

    public StickerMobParams() {
        this("", "", -1, "", "", "", "", "", false, false, "", -1, 0, "", "", false, false, false, false, false, null, null);
    }

    public final void setAigcSlot(boolean z) {
        this.isAigcSlot = z;
    }

    public final void setClearTemplate(boolean z) {
        this.isClearTemplate = z;
    }

    public final void setCrop(boolean z) {
        this.isCrop = z;
    }

    public final void setCustomCutoutModelType(int i) {
        this.customCutoutModelType = i;
    }

    public final void setCutout(boolean z) {
        this.isCutout = z;
    }

    public final void setInPixelTemplate(boolean z) {
        this.inPixelTemplate = z;
    }

    public final void setInTemplateListPage(boolean z) {
        this.inTemplateListPage = z;
    }

    public final void setMattingImage(boolean z) {
        this.isMattingImage = z;
    }

    public final void setMultiContent(int i) {
        this.isMultiContent = i;
    }

    public final void setMvSource(String str) {
        this.mvSource = str;
    }

    public final void setMvType(String str) {
        this.mvType = str;
    }

    public final void setPanelPosition(int i) {
        this.panelPosition = i;
    }

    public final void setSelectFrom(String str) {
        this.selectFrom = str;
    }

    public final void setContentSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.contentSource = str;
    }

    public final void setContentType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.contentType = str;
    }

    public final void setCreationId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.creationId = str;
    }

    public final void setCustomStickerEntrance(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.customStickerEntrance = str;
    }

    public final void setPropId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.propId = str;
    }

    public final void setShootWay(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.shootWay = str;
    }

    public final void setStickerType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.stickerType = str;
    }

    public final void setTabId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tabId = str;
    }

    public final void setTabName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tabName = str;
    }

    public StickerMobParams(String str, String stickerType, int i, String tabName, String tabId, String creationId, String propId, String shootWay, boolean z, boolean z2, String customStickerEntrance, int i2, int i3, String contentType, String contentSource, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, String str2, String str3) {
        Intrinsics.checkNotNullParameter(stickerType, "stickerType");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(propId, "propId");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(customStickerEntrance, "customStickerEntrance");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(contentSource, "contentSource");
        this.selectFrom = str;
        this.stickerType = stickerType;
        this.panelPosition = i;
        this.tabName = tabName;
        this.tabId = tabId;
        this.creationId = creationId;
        this.propId = propId;
        this.shootWay = shootWay;
        this.isCutout = z;
        this.isCrop = z2;
        this.customStickerEntrance = customStickerEntrance;
        this.customCutoutModelType = i2;
        this.isMultiContent = i3;
        this.contentType = contentType;
        this.contentSource = contentSource;
        this.inPixelTemplate = z3;
        this.inTemplateListPage = z4;
        this.isClearTemplate = z5;
        this.isAigcSlot = z6;
        this.isMattingImage = z7;
        this.mvSource = str2;
        this.mvType = str3;
    }
}
