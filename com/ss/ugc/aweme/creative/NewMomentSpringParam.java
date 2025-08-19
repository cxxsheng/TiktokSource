package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.NewMomentSpringParam;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class NewMomentSpringParam implements Parcelable, Serializable {
    public static final Parcelable.Creator<NewMomentSpringParam> CREATOR = new Parcelable.Creator<NewMomentSpringParam>() { // from class: X.0wAr
        @Override // android.os.Parcelable.Creator
        public final NewMomentSpringParam[] newArray(int i) {
            return new NewMomentSpringParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NewMomentSpringParam createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new NewMomentSpringParam(z, parcel.readInt(), parcel.readInt());
        }
    };

    @SerializedName("is_new_moment_spring")
    public boolean isNewMomentSpring;

    @SerializedName("is_red_pocket")
    public int isRedPocket;

    @SerializedName("is_red_pocket_publish")
    public int isRedPocketPublish;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isNewMomentSpring ? 1 : 0);
        dest.writeInt(this.isRedPocket);
        dest.writeInt(this.isRedPocketPublish);
    }

    public final boolean isNewMomentSpring() {
        return this.isNewMomentSpring;
    }

    public final int isRedPocket() {
        return this.isRedPocket;
    }

    public final int isRedPocketPublish() {
        return this.isRedPocketPublish;
    }

    public NewMomentSpringParam() {
        this(false, 0, 0);
    }

    public final void setNewMomentSpring(boolean z) {
        this.isNewMomentSpring = z;
    }

    public final void setRedPocket(int i) {
        this.isRedPocket = i;
    }

    public final void setRedPocketPublish(int i) {
        this.isRedPocketPublish = i;
    }

    public NewMomentSpringParam(boolean z, int i, int i2) {
        this.isNewMomentSpring = z;
        this.isRedPocket = i;
        this.isRedPocketPublish = i2;
    }
}
