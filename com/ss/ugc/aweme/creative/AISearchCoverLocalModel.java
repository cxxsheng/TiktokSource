package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.AISearchCoverLocalModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class AISearchCoverLocalModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<AISearchCoverLocalModel> CREATOR = new Parcelable.Creator<AISearchCoverLocalModel>() { // from class: X.0FtQ
        @Override // android.os.Parcelable.Creator
        public final AISearchCoverLocalModel[] newArray(int i) {
            return new AISearchCoverLocalModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AISearchCoverLocalModel createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Integer numValueOf2 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            return new AISearchCoverLocalModel(numValueOf, numValueOf2, parcel.readString());
        }
    };

    @SerializedName("height")
    public Integer height;

    @SerializedName("res_path")
    public String resPath;

    @SerializedName("width")
    public Integer width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.width;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.height;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.resPath);
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getResPath() {
        return this.resPath;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public AISearchCoverLocalModel() {
        this(null, null, null);
    }

    public final void setHeight(Integer num) {
        this.height = num;
    }

    public final void setResPath(String str) {
        this.resPath = str;
    }

    public final void setWidth(Integer num) {
        this.width = num;
    }

    public AISearchCoverLocalModel(Integer num, Integer num2, String str) {
        this.width = num;
        this.height = num2;
        this.resPath = str;
    }
}
