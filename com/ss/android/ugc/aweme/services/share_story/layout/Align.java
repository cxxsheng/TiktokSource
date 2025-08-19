package com.ss.android.ugc.aweme.services.share_story.layout;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class Align implements Parcelable, Serializable {
    public static final Parcelable.Creator<Align> CREATOR = new Creator();

    @SerializedName("attribute")
    public String attribute;

    @SerializedName("baselineID")
    public String baselineID;

    @SerializedName("offset")
    public Float offset;

    public static final class Creator implements Parcelable.Creator<Align> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Align createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new Align();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Align[] newArray(int i) {
            return new Align[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final String getAttribute() {
        return this.attribute;
    }

    public final String getBaselineID() {
        return this.baselineID;
    }

    public final Float getOffset() {
        return this.offset;
    }

    public final void setAttribute(String str) {
        this.attribute = str;
    }

    public final void setBaselineID(String str) {
        this.baselineID = str;
    }

    public final void setOffset(Float f) {
        this.offset = f;
    }
}
