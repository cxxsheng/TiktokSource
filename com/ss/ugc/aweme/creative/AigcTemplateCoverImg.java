package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.AigcTemplateCoverImg;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class AigcTemplateCoverImg implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcTemplateCoverImg> CREATOR = new Parcelable.Creator<AigcTemplateCoverImg>() { // from class: X.0GSB
        @Override // android.os.Parcelable.Creator
        public final AigcTemplateCoverImg[] newArray(int i) {
            return new AigcTemplateCoverImg[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcTemplateCoverImg createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AigcTemplateCoverImg(parcel.readString());
        }
    };

    @SerializedName("aigc_result_img")
    public String aigcResultImg;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.aigcResultImg);
    }

    public final String getAigcResultImg() {
        return this.aigcResultImg;
    }

    public AigcTemplateCoverImg() {
        this(null);
    }

    public final void setAigcResultImg(String str) {
        this.aigcResultImg = str;
    }

    public AigcTemplateCoverImg(String str) {
        this.aigcResultImg = str;
    }
}
