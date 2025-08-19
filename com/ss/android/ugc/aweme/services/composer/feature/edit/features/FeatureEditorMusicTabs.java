package com.ss.android.ugc.aweme.services.composer.feature.edit.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeatureEditorMusicTabs implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureEditorMusicTabs> CREATOR = new Creator();

    @SerializedName("enable_collection")
    public EnableMode enableCollection;

    @SerializedName("enable_recent_use")
    public EnableMode enableRecentUse;

    public static final class Creator implements Parcelable.Creator<FeatureEditorMusicTabs> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorMusicTabs createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FeatureEditorMusicTabs(parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString()), parcel.readInt() != 0 ? EnableMode.valueOf(parcel.readString()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorMusicTabs[] newArray(int i) {
            return new FeatureEditorMusicTabs[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        EnableMode enableMode = this.enableCollection;
        if (enableMode == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enableMode.name());
        }
        EnableMode enableMode2 = this.enableRecentUse;
        if (enableMode2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enableMode2.name());
        }
    }

    public final EnableMode getEnableCollection() {
        return this.enableCollection;
    }

    public final EnableMode getEnableRecentUse() {
        return this.enableRecentUse;
    }

    public FeatureEditorMusicTabs() {
        this(null, null);
    }

    public final void setEnableCollection(EnableMode enableMode) {
        this.enableCollection = enableMode;
    }

    public final void setEnableRecentUse(EnableMode enableMode) {
        this.enableRecentUse = enableMode;
    }

    public FeatureEditorMusicTabs(EnableMode enableMode, EnableMode enableMode2) {
        this.enableCollection = enableMode;
        this.enableRecentUse = enableMode2;
    }
}
