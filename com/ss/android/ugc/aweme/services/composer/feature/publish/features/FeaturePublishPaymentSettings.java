package com.ss.android.ugc.aweme.services.composer.feature.publish.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeaturePublishPaymentSettings implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeaturePublishPaymentSettings> CREATOR = new Creator();

    @SerializedName("enable")
    public EnableMode enable;

    public static final class Creator implements Parcelable.Creator<FeaturePublishPaymentSettings> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeaturePublishPaymentSettings createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FeaturePublishPaymentSettings(parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeaturePublishPaymentSettings[] newArray(int i) {
            return new FeaturePublishPaymentSettings[i];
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

    public FeaturePublishPaymentSettings() {
        this(null);
    }

    public final void setEnable(EnableMode enableMode) {
        this.enable = enableMode;
    }

    public FeaturePublishPaymentSettings(EnableMode enableMode) {
        this.enable = enableMode;
    }
}
