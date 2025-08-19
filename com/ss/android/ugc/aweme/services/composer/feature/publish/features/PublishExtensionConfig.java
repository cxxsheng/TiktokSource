package com.ss.android.ugc.aweme.services.composer.feature.publish.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class PublishExtensionConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<PublishExtensionConfig> CREATOR = new Creator();

    @SerializedName("enable_anchor_extension")
    public boolean enableAnchorExtension;

    @SerializedName("enable_anchor_extension_when_not_support")
    public boolean enableAnchorExtensionWhenNotSupport;

    @SerializedName("enable_poi_extension")
    public boolean enablePoiExtension;

    public static final class Creator implements Parcelable.Creator<PublishExtensionConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PublishExtensionConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PublishExtensionConfig(parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PublishExtensionConfig[] newArray(int i) {
            return new PublishExtensionConfig[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.enablePoiExtension ? 1 : 0);
        dest.writeInt(this.enableAnchorExtension ? 1 : 0);
        dest.writeInt(this.enableAnchorExtensionWhenNotSupport ? 1 : 0);
    }

    public final boolean getEnableAnchorExtension() {
        return this.enableAnchorExtension;
    }

    public final boolean getEnableAnchorExtensionWhenNotSupport() {
        return this.enableAnchorExtensionWhenNotSupport;
    }

    public final boolean getEnablePoiExtension() {
        return this.enablePoiExtension;
    }

    public PublishExtensionConfig() {
        this(true, false, false);
    }

    public final void setEnableAnchorExtension(boolean z) {
        this.enableAnchorExtension = z;
    }

    public final void setEnableAnchorExtensionWhenNotSupport(boolean z) {
        this.enableAnchorExtensionWhenNotSupport = z;
    }

    public final void setEnablePoiExtension(boolean z) {
        this.enablePoiExtension = z;
    }

    public PublishExtensionConfig(boolean z, boolean z2, boolean z3) {
        this.enablePoiExtension = z;
        this.enableAnchorExtension = z2;
        this.enableAnchorExtensionWhenNotSupport = z3;
    }
}
