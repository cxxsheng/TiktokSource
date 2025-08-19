package com.ss.android.ugc.aweme.services.composer.feature.publish.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeaturePublishCheckPoint implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeaturePublishCheckPoint> CREATOR = new Creator();

    @SerializedName("enable")
    public EnableMode enable;

    public static final class Creator implements Parcelable.Creator<FeaturePublishCheckPoint> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeaturePublishCheckPoint createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FeaturePublishCheckPoint(parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeaturePublishCheckPoint[] newArray(int i) {
            return new FeaturePublishCheckPoint[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        EnableMode enableMode = this.enable;
        if (enableMode == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enableMode.name());
        }
    }

    public final EnableMode getEnable() {
        return this.enable;
    }

    public FeaturePublishCheckPoint() {
        this(null);
    }

    public final void setEnable(EnableMode enableMode) {
        this.enable = enableMode;
    }

    public FeaturePublishCheckPoint(EnableMode enableMode) {
        this.enable = enableMode;
    }
}
