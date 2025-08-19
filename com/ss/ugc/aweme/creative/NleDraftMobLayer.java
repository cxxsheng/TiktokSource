package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.NleDraftMobLayer;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class NleDraftMobLayer implements Parcelable, Serializable {
    public static final Parcelable.Creator<NleDraftMobLayer> CREATOR = new Parcelable.Creator<NleDraftMobLayer>() { // from class: X.1Dlg
        @Override // android.os.Parcelable.Creator
        public final NleDraftMobLayer[] newArray(int i) {
            return new NleDraftMobLayer[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NleDraftMobLayer createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NleDraftMobLayer(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("cover_template_id")
    public String coverTemplateId;

    @SerializedName("font_id")
    public String fontId;

    @SerializedName("font_name")
    public String fontName;

    @SerializedName("layer_id")
    public String layerId;

    @SerializedName("layer_type")
    public String layerType;

    @SerializedName("text_Templateid")
    public String textTemplateid;

    @SerializedName("title_id")
    public String titleId;

    @SerializedName("title_source")
    public String titleSource;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.layerId);
        dest.writeString(this.layerType);
        dest.writeString(this.fontId);
        dest.writeString(this.fontName);
        dest.writeString(this.titleSource);
        dest.writeString(this.coverTemplateId);
        dest.writeString(this.textTemplateid);
        dest.writeString(this.titleId);
    }

    public final String getCoverTemplateId() {
        return this.coverTemplateId;
    }

    public final String getFontId() {
        return this.fontId;
    }

    public final String getFontName() {
        return this.fontName;
    }

    public final String getLayerId() {
        return this.layerId;
    }

    public final String getLayerType() {
        return this.layerType;
    }

    public final String getTextTemplateid() {
        return this.textTemplateid;
    }

    public final String getTitleId() {
        return this.titleId;
    }

    public final String getTitleSource() {
        return this.titleSource;
    }

    public NleDraftMobLayer() {
        this(null, null, null, null, null, null, null, null);
    }

    public final void setCoverTemplateId(String str) {
        this.coverTemplateId = str;
    }

    public final void setFontId(String str) {
        this.fontId = str;
    }

    public final void setFontName(String str) {
        this.fontName = str;
    }

    public final void setLayerId(String str) {
        this.layerId = str;
    }

    public final void setLayerType(String str) {
        this.layerType = str;
    }

    public final void setTextTemplateid(String str) {
        this.textTemplateid = str;
    }

    public final void setTitleId(String str) {
        this.titleId = str;
    }

    public final void setTitleSource(String str) {
        this.titleSource = str;
    }

    public NleDraftMobLayer(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.layerId = str;
        this.layerType = str2;
        this.fontId = str3;
        this.fontName = str4;
        this.titleSource = str5;
        this.coverTemplateId = str6;
        this.textTemplateid = str7;
        this.titleId = str8;
    }
}
