package com.ss.ugc.aweme.creation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.TextConfig;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class TextConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<TextConfig> CREATOR = new Parcelable.Creator<TextConfig>() { // from class: X.0Glh
        @Override // android.os.Parcelable.Creator
        public final TextConfig[] newArray(int i) {
            return new TextConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TextConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TextConfig(parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("template_id")
    public String templateId;

    @SerializedName("text")
    public String text;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.templateId);
        dest.writeString(this.text);
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public final String getText() {
        return this.text;
    }

    public TextConfig() {
        this(null, null);
    }

    public final void setTemplateId(String str) {
        this.templateId = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public TextConfig(String str, String str2) {
        this.templateId = str;
        this.text = str2;
    }
}
