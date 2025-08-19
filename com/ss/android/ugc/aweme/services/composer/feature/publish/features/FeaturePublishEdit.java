package com.ss.android.ugc.aweme.services.composer.feature.publish.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeaturePublishEdit implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeaturePublishEdit> CREATOR = new Creator();

    @SerializedName("content_hint")
    public String contentHint;

    @SerializedName("enable")
    public EnableMode enable;

    @SerializedName("enable_edit_title")
    public EnableMode enableEditTitle;

    @SerializedName("enable_expand")
    public EnableMode enableExpand;

    public static final class Creator implements Parcelable.Creator<FeaturePublishEdit> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeaturePublishEdit createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FeaturePublishEdit(parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString()), parcel.readInt() != 0 ? EnableMode.valueOf(parcel.readString()) : null, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeaturePublishEdit[] newArray(int i) {
            return new FeaturePublishEdit[i];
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
        EnableMode enableMode2 = this.enableEditTitle;
        if (enableMode2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enableMode2.name());
        }
        EnableMode enableMode3 = this.enableExpand;
        if (enableMode3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enableMode3.name());
        }
        dest.writeString(this.contentHint);
    }

    public final String getContentHint() {
        return this.contentHint;
    }

    public final EnableMode getEnable() {
        return this.enable;
    }

    public final EnableMode getEnableEditTitle() {
        return this.enableEditTitle;
    }

    public final EnableMode getEnableExpand() {
        return this.enableExpand;
    }

    public FeaturePublishEdit() {
        this(null, null, null, null);
    }

    public final void setContentHint(String str) {
        this.contentHint = str;
    }

    public final void setEnable(EnableMode enableMode) {
        this.enable = enableMode;
    }

    public final void setEnableEditTitle(EnableMode enableMode) {
        this.enableEditTitle = enableMode;
    }

    public final void setEnableExpand(EnableMode enableMode) {
        this.enableExpand = enableMode;
    }

    public FeaturePublishEdit(EnableMode enableMode, EnableMode enableMode2, EnableMode enableMode3, String str) {
        this.enable = enableMode;
        this.enableEditTitle = enableMode2;
        this.enableExpand = enableMode3;
        this.contentHint = str;
    }
}
