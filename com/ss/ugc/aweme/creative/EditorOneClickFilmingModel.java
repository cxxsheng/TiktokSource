package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.EditorOneClickFilmingModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class EditorOneClickFilmingModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<EditorOneClickFilmingModel> CREATOR = new Parcelable.Creator<EditorOneClickFilmingModel>() { // from class: X.0Fl5
        @Override // android.os.Parcelable.Creator
        public final EditorOneClickFilmingModel[] newArray(int i) {
            return new EditorOneClickFilmingModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditorOneClickFilmingModel createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            Integer numValueOf = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() != 0) {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new EditorOneClickFilmingModel(string, boolValueOf, string2, string3, numValueOf, parcel.readString());
        }
    };

    @SerializedName("has_applied_template")
    public Boolean hasAppliedTemplate;

    @SerializedName("segment_info")
    public String segmentInfo;

    @SerializedName("template_id")
    public String templateId;

    @SerializedName("template_json")
    public String templateJson;

    @SerializedName("template_rec_id")
    public String templateRecId;

    @SerializedName("template_type")
    public Integer templateType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.templateJson);
        Boolean bool = this.hasAppliedTemplate;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.templateRecId);
        dest.writeString(this.templateId);
        Integer num = this.templateType;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.segmentInfo);
    }

    public final Boolean getHasAppliedTemplate() {
        return this.hasAppliedTemplate;
    }

    public final String getSegmentInfo() {
        return this.segmentInfo;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public final String getTemplateJson() {
        return this.templateJson;
    }

    public final String getTemplateRecId() {
        return this.templateRecId;
    }

    public final Integer getTemplateType() {
        return this.templateType;
    }

    public EditorOneClickFilmingModel() {
        this(null, null, null, null, null, null);
    }

    public final void setHasAppliedTemplate(Boolean bool) {
        this.hasAppliedTemplate = bool;
    }

    public final void setSegmentInfo(String str) {
        this.segmentInfo = str;
    }

    public final void setTemplateId(String str) {
        this.templateId = str;
    }

    public final void setTemplateJson(String str) {
        this.templateJson = str;
    }

    public final void setTemplateRecId(String str) {
        this.templateRecId = str;
    }

    public final void setTemplateType(Integer num) {
        this.templateType = num;
    }

    public EditorOneClickFilmingModel(String str, Boolean bool, String str2, String str3, Integer num, String str4) {
        this.templateJson = str;
        this.hasAppliedTemplate = bool;
        this.templateRecId = str2;
        this.templateId = str3;
        this.templateType = num;
        this.segmentInfo = str4;
    }
}
