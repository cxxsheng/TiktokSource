package com.ss.android.ugc.aweme.search.utils;

import X.C1096560eX5;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.search.utils.SearchBarAnimViewInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SearchBarAnimViewInfo implements Parcelable, Serializable {
    public static final C1096560eX5 CREATOR = new Parcelable.Creator<SearchBarAnimViewInfo>() { // from class: X.0eX5
        @Override // android.os.Parcelable.Creator
        public final SearchBarAnimViewInfo[] newArray(int i) {
            return new SearchBarAnimViewInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SearchBarAnimViewInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SearchBarAnimViewInfo(parcel);
        }
    };
    public final int height;
    public final int leftMargin;
    public final String name;
    public final int rightMargin;
    public final float textSize;
    public final int width;
    public final int x;
    public final int y;

    public final Object[] LIZ() {
        return new Object[]{this.name, Integer.valueOf(this.x), Integer.valueOf(this.y), Integer.valueOf(this.width), Integer.valueOf(this.height), Float.valueOf(this.textSize), Integer.valueOf(this.leftMargin), Integer.valueOf(this.rightMargin)};
    }

    public final SearchBarAnimViewInfo copy(String name, int i, int i2, int i3, int i4, float f, int i5, int i6) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new SearchBarAnimViewInfo(name, i, i2, i3, i4, f, i5, i6);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SearchBarAnimViewInfo) {
            return CheckNpe.checkEqual(((SearchBarAnimViewInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SearchBarAnimViewInfo:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getLeftMargin() {
        return this.leftMargin;
    }

    public final String getName() {
        return this.name;
    }

    public final int getRightMargin() {
        return this.rightMargin;
    }

    public final float getTextSize() {
        return this.textSize;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int getX() {
        return this.x;
    }

    public final int getY() {
        return this.y;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchBarAnimViewInfo(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        Intrinsics.checkNotNull(string);
        this(string, parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readFloat(), parcel.readInt(), parcel.readInt());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.name);
        parcel.writeInt(this.x);
        parcel.writeInt(this.y);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeFloat(this.textSize);
        parcel.writeInt(this.leftMargin);
        parcel.writeInt(this.rightMargin);
    }

    public SearchBarAnimViewInfo(String name, int i, int i2, int i3, int i4, float f, int i5, int i6) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.x = i;
        this.y = i2;
        this.width = i3;
        this.height = i4;
        this.textSize = f;
        this.leftMargin = i5;
        this.rightMargin = i6;
    }
}
