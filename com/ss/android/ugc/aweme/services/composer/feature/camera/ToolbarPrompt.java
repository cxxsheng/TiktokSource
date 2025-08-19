package com.ss.android.ugc.aweme.services.composer.feature.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class ToolbarPrompt implements Parcelable, Serializable {
    public static final Parcelable.Creator<ToolbarPrompt> CREATOR = new Creator();

    @SerializedName("guide_text")
    public String guideText;

    @SerializedName("type")
    public String type;

    public static final class Creator implements Parcelable.Creator<ToolbarPrompt> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ToolbarPrompt createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ToolbarPrompt(parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ToolbarPrompt[] newArray(int i) {
            return new ToolbarPrompt[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.type);
        dest.writeString(this.guideText);
    }

    public final String getGuideText() {
        return this.guideText;
    }

    public final String getType() {
        return this.type;
    }

    public ToolbarPrompt() {
        this(null, null);
    }

    public final void setGuideText(String str) {
        this.guideText = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public ToolbarPrompt(String str, String str2) {
        this.type = str;
        this.guideText = str2;
    }
}
