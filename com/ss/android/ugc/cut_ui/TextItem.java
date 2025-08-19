package com.ss.android.ugc.cut_ui;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.cut_ui.TextItem;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class TextItem implements Parcelable {
    public static final Parcelable.Creator<TextItem> CREATOR = new Parcelable.Creator<TextItem>() { // from class: X.0eWf
        @Override // android.os.Parcelable.Creator
        public final TextItem[] newArray(int i) {
            return new TextItem[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TextItem createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            long j = parcel.readLong();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new TextItem(j, z, parcel.readString(), parcel.readDouble(), parcel.readLong(), parcel.readString());
        }
    };
    public final long duration;
    public final String materialId;
    public final boolean mutable;
    public final double rotation;
    public final long targetStartTime;
    public String text;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.duration), Boolean.valueOf(this.mutable), this.materialId, Double.valueOf(this.rotation), Long.valueOf(this.targetStartTime), this.text};
    }

    public final TextItem copy(long j, boolean z, String materialId, double d, long j2, String text) {
        Intrinsics.checkNotNullParameter(materialId, "materialId");
        Intrinsics.checkNotNullParameter(text, "text");
        return new TextItem(j, z, materialId, d, j2, text);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TextItem) {
            return CheckNpe.checkEqual(((TextItem) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TextItem:%s,%s,%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeLong(this.duration);
        out.writeInt(this.mutable ? 1 : 0);
        out.writeString(this.materialId);
        out.writeDouble(this.rotation);
        out.writeLong(this.targetStartTime);
        out.writeString(this.text);
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getMaterialId() {
        return this.materialId;
    }

    public final boolean getMutable() {
        return this.mutable;
    }

    public final double getRotation() {
        return this.rotation;
    }

    public final long getTargetStartTime() {
        return this.targetStartTime;
    }

    public final String getText() {
        return this.text;
    }

    public TextItem() {
        this(0L, false, "", 0.0d, 0L, "");
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text = str;
    }

    public TextItem(long j, boolean z, String materialId, double d, long j2, String text) {
        Intrinsics.checkNotNullParameter(materialId, "materialId");
        Intrinsics.checkNotNullParameter(text, "text");
        this.duration = j;
        this.mutable = z;
        this.materialId = materialId;
        this.rotation = d;
        this.targetStartTime = j2;
        this.text = text;
    }
}
