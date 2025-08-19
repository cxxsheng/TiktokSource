package com.ss.android.ugc.aweme.services.composer.feature.publish.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class PublishPermissionConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<PublishPermissionConfig> CREATOR = new Creator();

    @SerializedName("enable_social_style")
    public boolean enableOnlySocialPermission;

    public static final class Creator implements Parcelable.Creator<PublishPermissionConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PublishPermissionConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PublishPermissionConfig(parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PublishPermissionConfig[] newArray(int i) {
            return new PublishPermissionConfig[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.enableOnlySocialPermission ? 1 : 0);
    }

    public final boolean getEnableOnlySocialPermission() {
        return this.enableOnlySocialPermission;
    }

    public PublishPermissionConfig() {
        this(false);
    }

    public final void setEnableOnlySocialPermission(boolean z) {
        this.enableOnlySocialPermission = z;
    }

    public PublishPermissionConfig(boolean z) {
        this.enableOnlySocialPermission = z;
    }
}
