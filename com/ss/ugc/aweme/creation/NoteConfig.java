package com.ss.ugc.aweme.creation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.NoteConfig;
import com.ss.ugc.aweme.creation.PicTemplateType;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class NoteConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<NoteConfig> CREATOR = new Parcelable.Creator<NoteConfig>() { // from class: X.0Glg
        @Override // android.os.Parcelable.Creator
        public final NoteConfig[] newArray(int i) {
            return new NoteConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NoteConfig createFromParcel(Parcel parcel) {
            PicTemplateType picTemplateTypeValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                picTemplateTypeValueOf = null;
            } else {
                picTemplateTypeValueOf = PicTemplateType.valueOf(parcel.readString());
            }
            return new NoteConfig(string, picTemplateTypeValueOf);
        }
    };

    @SerializedName("template_id")
    public String templateId;

    @SerializedName("template_type")
    public PicTemplateType templateType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.templateId);
        PicTemplateType picTemplateType = this.templateType;
        if (picTemplateType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(picTemplateType.name());
        }
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public final PicTemplateType getTemplateType() {
        return this.templateType;
    }

    public NoteConfig() {
        this(null, null);
    }

    public final void setTemplateId(String str) {
        this.templateId = str;
    }

    public final void setTemplateType(PicTemplateType picTemplateType) {
        this.templateType = picTemplateType;
    }

    public NoteConfig(String str, PicTemplateType picTemplateType) {
        this.templateId = str;
        this.templateType = picTemplateType;
    }
}
