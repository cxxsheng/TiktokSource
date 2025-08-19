package com.ss.android.ugc.aweme.services.composer.performance.editor;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class PerformanceEditor implements Parcelable, Serializable {
    public static final Parcelable.Creator<PerformanceEditor> CREATOR = new Creator();

    @SerializedName("enable")
    public Boolean enablePrepareResource;

    public static final class Creator implements Parcelable.Creator<PerformanceEditor> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PerformanceEditor createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new PerformanceEditor(boolValueOf);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PerformanceEditor[] newArray(int i) {
            return new PerformanceEditor[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.enablePrepareResource;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final Boolean getEnablePrepareResource() {
        return this.enablePrepareResource;
    }

    public PerformanceEditor() {
        this(null);
    }

    public final void setEnablePrepareResource(Boolean bool) {
        this.enablePrepareResource = bool;
    }

    public PerformanceEditor(Boolean bool) {
        this.enablePrepareResource = bool;
    }
}
