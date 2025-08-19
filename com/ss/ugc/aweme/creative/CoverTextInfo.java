package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.common.LocationInfoEntry;
import com.ss.ugc.aweme.common.StyleInfoEntry;
import com.ss.ugc.aweme.creative.CoverTextAttrInfo;
import com.ss.ugc.aweme.creative.CoverTextInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class CoverTextInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<CoverTextInfo> CREATOR = new Parcelable.Creator<CoverTextInfo>() { // from class: X.0TQn
        @Override // android.os.Parcelable.Creator
        public final CoverTextInfo[] newArray(int i) {
            return new CoverTextInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CoverTextInfo createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new CoverTextInfo(z, parcel.createStringArrayList(), parcel.readString(), parcel.readInt(), (CoverTextAttrInfo) parcel.readParcelable(CoverTextInfo.class.getClassLoader()), (StyleInfoEntry) parcel.readParcelable(CoverTextInfo.class.getClassLoader()), (LocationInfoEntry) parcel.readParcelable(CoverTextInfo.class.getClassLoader()), parcel.readString());
        }
    };

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public List<String> content;

    @SerializedName("cover_text_attr")
    public CoverTextAttrInfo coverTextAttr;

    @SerializedName("effect_id")
    public String effectId;

    @SerializedName("is_cover_text")
    public int isCoverText;

    @SerializedName("is_effect_text")
    public boolean isEffectText;

    @SerializedName("location_info")
    public LocationInfoEntry locationInfo;

    @SerializedName("style_info")
    public StyleInfoEntry styleInfo;

    @SerializedName("text_image_path")
    public String textImagePath;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isEffectText ? 1 : 0);
        dest.writeStringList(this.content);
        dest.writeString(this.effectId);
        dest.writeInt(this.isCoverText);
        dest.writeParcelable(this.coverTextAttr, i);
        dest.writeParcelable(this.styleInfo, i);
        dest.writeParcelable(this.locationInfo, i);
        dest.writeString(this.textImagePath);
    }

    public final List<String> getContent() {
        return this.content;
    }

    public final CoverTextAttrInfo getCoverTextAttr() {
        return this.coverTextAttr;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final LocationInfoEntry getLocationInfo() {
        return this.locationInfo;
    }

    public final StyleInfoEntry getStyleInfo() {
        return this.styleInfo;
    }

    public final String getTextImagePath() {
        return this.textImagePath;
    }

    public final int isCoverText() {
        return this.isCoverText;
    }

    public final boolean isEffectText() {
        return this.isEffectText;
    }

    public CoverTextInfo() {
        this(false, new ArrayList(), null, 0, null, null, null, null);
    }

    public final void setCoverText(int i) {
        this.isCoverText = i;
    }

    public final void setCoverTextAttr(CoverTextAttrInfo coverTextAttrInfo) {
        this.coverTextAttr = coverTextAttrInfo;
    }

    public final void setEffectId(String str) {
        this.effectId = str;
    }

    public final void setEffectText(boolean z) {
        this.isEffectText = z;
    }

    public final void setLocationInfo(LocationInfoEntry locationInfoEntry) {
        this.locationInfo = locationInfoEntry;
    }

    public final void setStyleInfo(StyleInfoEntry styleInfoEntry) {
        this.styleInfo = styleInfoEntry;
    }

    public final void setTextImagePath(String str) {
        this.textImagePath = str;
    }

    public final void setContent(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.content = list;
    }

    public CoverTextInfo(boolean z, List<String> content, String str, int i, CoverTextAttrInfo coverTextAttrInfo, StyleInfoEntry styleInfoEntry, LocationInfoEntry locationInfoEntry, String str2) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.isEffectText = z;
        this.content = content;
        this.effectId = str;
        this.isCoverText = i;
        this.coverTextAttr = coverTextAttrInfo;
        this.styleInfo = styleInfoEntry;
        this.locationInfo = locationInfoEntry;
        this.textImagePath = str2;
    }
}
