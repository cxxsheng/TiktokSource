package com.ss.android.ugc.aweme.services.composer.feature.camera.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeatureCameraMusicTabs implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureCameraMusicTabs> CREATOR = new Creator();

    @SerializedName("enable_collection")
    public EnableMode enableCollection;

    @SerializedName("enable_recent_use")
    public EnableMode enableRecentUse;

    @SerializedName("enable_recommend")
    public EnableMode enableRecommend;

    public static final class Creator implements Parcelable.Creator<FeatureCameraMusicTabs> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraMusicTabs createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FeatureCameraMusicTabs(parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString()), parcel.readInt() != 0 ? EnableMode.valueOf(parcel.readString()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraMusicTabs[] newArray(int i) {
            return new FeatureCameraMusicTabs[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        EnableMode enableMode = this.enableRecommend;
        if (enableMode == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enableMode.name());
        }
        EnableMode enableMode2 = this.enableCollection;
        if (enableMode2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enableMode2.name());
        }
        EnableMode enableMode3 = this.enableRecentUse;
        if (enableMode3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enableMode3.name());
        }
    }

    public final EnableMode getEnableCollection() {
        return this.enableCollection;
    }

    public final EnableMode getEnableRecentUse() {
        return this.enableRecentUse;
    }

    public final EnableMode getEnableRecommend() {
        return this.enableRecommend;
    }

    public FeatureCameraMusicTabs() {
        this(null, null, null);
    }

    public final void setEnableCollection(EnableMode enableMode) {
        this.enableCollection = enableMode;
    }

    public final void setEnableRecentUse(EnableMode enableMode) {
        this.enableRecentUse = enableMode;
    }

    public final void setEnableRecommend(EnableMode enableMode) {
        this.enableRecommend = enableMode;
    }

    public FeatureCameraMusicTabs(EnableMode enableMode, EnableMode enableMode2, EnableMode enableMode3) {
        this.enableRecommend = enableMode;
        this.enableCollection = enableMode2;
        this.enableRecentUse = enableMode3;
    }
}
