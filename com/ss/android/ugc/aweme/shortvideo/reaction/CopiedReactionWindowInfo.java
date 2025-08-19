package com.ss.android.ugc.aweme.shortvideo.reaction;

import X.C0TG0;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.reaction.CopiedReactionWindowInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CopiedReactionWindowInfo implements Parcelable, Serializable {
    public static final C0TG0 CREATOR = new Parcelable.Creator<CopiedReactionWindowInfo>() { // from class: X.0TG0
        @Override // android.os.Parcelable.Creator
        public final CopiedReactionWindowInfo[] newArray(int i) {
            return new CopiedReactionWindowInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CopiedReactionWindowInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CopiedReactionWindowInfo(parcel);
        }
    };

    @SerializedName("react_angle")
    public final float angle;

    @SerializedName("react_height")
    public final int height;

    @SerializedName("react_type")
    public final int type;

    @SerializedName("react_width")
    public final int width;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.width), Integer.valueOf(this.height), Float.valueOf(this.angle), Integer.valueOf(this.type)};
    }

    public final CopiedReactionWindowInfo copy(int i, int i2, float f, int i3) {
        return new CopiedReactionWindowInfo(i, i2, f, i3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CopiedReactionWindowInfo) {
            return CheckNpe.checkEqual(((CopiedReactionWindowInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CopiedReactionWindowInfo:%s,%s,%s,%s", LIZ());
    }

    public final float getAngle() {
        return this.angle;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getType() {
        return this.type;
    }

    public final int getWidth() {
        return this.width;
    }

    public CopiedReactionWindowInfo() {
        this(0, 0, 0.0f, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CopiedReactionWindowInfo(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readFloat(), parcel.readInt());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeFloat(this.angle);
        parcel.writeInt(this.type);
    }

    public CopiedReactionWindowInfo(int i, int i2, float f, int i3) {
        this.width = i;
        this.height = i2;
        this.angle = f;
        this.type = i3;
    }
}
