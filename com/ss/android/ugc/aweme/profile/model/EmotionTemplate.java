package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class EmotionTemplate implements Serializable, Parcelable {
    public static final Parcelable.Creator<EmotionTemplate> CREATOR = new C445510HSg(EmotionTemplate.class);

    @SerializedName("display")
    public EmotionDisplay display;

    @SerializedName("emotion_template_id")
    public String emotionTemplateId;

    @SerializedName("template_type")
    public Integer templateType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.emotionTemplateId);
        if (this.templateType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.templateType.intValue());
        }
        parcel.writeParcelable(this.display, i);
    }

    public EmotionTemplate() {
    }

    public final EmotionDisplay getDisplay() {
        return this.display;
    }

    public final String getEmotionTemplateId() {
        return this.emotionTemplateId;
    }

    public final Integer getTemplateType() {
        return this.templateType;
    }

    public final void setDisplay(EmotionDisplay emotionDisplay) {
        this.display = emotionDisplay;
    }

    public final void setEmotionTemplateId(String str) {
        this.emotionTemplateId = str;
    }

    public final void setTemplateType(Integer num) {
        this.templateType = num;
    }

    public EmotionTemplate(Parcel parcel) {
        Integer numValueOf;
        this.emotionTemplateId = parcel.readString();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.templateType = numValueOf;
        this.display = (EmotionDisplay) parcel.readParcelable(EmotionDisplay.class.getClassLoader());
    }
}
