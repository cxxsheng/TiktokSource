package com.ss.ugc.aweme.pixelplastic;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.pixelplastic.ItemCrop;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ItemCrop implements Parcelable, Serializable {
    public static final Parcelable.Creator<ItemCrop> CREATOR = new Parcelable.Creator<ItemCrop>() { // from class: X.0QWo
        @Override // android.os.Parcelable.Creator
        public final ItemCrop[] newArray(int i) {
            return new ItemCrop[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ItemCrop createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ItemCrop(parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat());
        }
    };
    public final float lowerRightX;
    public final float lowerRightY;
    public final float upperLeftX;
    public final float upperLeftY;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.upperLeftX), Float.valueOf(this.upperLeftY), Float.valueOf(this.lowerRightX), Float.valueOf(this.lowerRightY)};
    }

    public final ItemCrop copy(float f, float f2, float f3, float f4) {
        return new ItemCrop(f, f2, f3, f4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ItemCrop) {
            return CheckNpe.checkEqual(((ItemCrop) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ItemCrop:%s,%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeFloat(this.upperLeftX);
        dest.writeFloat(this.upperLeftY);
        dest.writeFloat(this.lowerRightX);
        dest.writeFloat(this.lowerRightY);
    }

    public final float getLowerRightX() {
        return this.lowerRightX;
    }

    public final float getLowerRightY() {
        return this.lowerRightY;
    }

    public final float getUpperLeftX() {
        return this.upperLeftX;
    }

    public final float getUpperLeftY() {
        return this.upperLeftY;
    }

    public ItemCrop() {
        this(0.0f, 0.0f, 1.0f, 1.0f);
    }

    public ItemCrop(float f, float f2, float f3, float f4) {
        this.upperLeftX = f;
        this.upperLeftY = f2;
        this.lowerRightX = f3;
        this.lowerRightY = f4;
    }
}
