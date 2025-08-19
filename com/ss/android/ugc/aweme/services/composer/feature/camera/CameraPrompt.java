package com.ss.android.ugc.aweme.services.composer.feature.camera;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class CameraPrompt implements Parcelable, Serializable {
    public static final Parcelable.Creator<CameraPrompt> CREATOR = new Creator();
    public Boolean disableFamiliarBegForStayPrompt;
    public Boolean disablePunishedStatus;
    public Boolean disableRecordPunishedPrompt;
    public String livePhotoRepoNamePrex;

    public static final class Creator implements Parcelable.Creator<CameraPrompt> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CameraPrompt createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Boolean boolValueOf3 = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() != 0) {
                boolValueOf3 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new CameraPrompt(boolValueOf, boolValueOf2, boolValueOf3, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CameraPrompt[] newArray(int i) {
            return new CameraPrompt[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.disableFamiliarBegForStayPrompt;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.disableRecordPunishedPrompt;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.disablePunishedStatus;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.livePhotoRepoNamePrex);
    }

    public final Boolean getDisableFamiliarBegForStayPrompt() {
        return this.disableFamiliarBegForStayPrompt;
    }

    public final Boolean getDisablePunishedStatus() {
        return this.disablePunishedStatus;
    }

    public final Boolean getDisableRecordPunishedPrompt() {
        return this.disableRecordPunishedPrompt;
    }

    public final String getLivePhotoRepoNamePrex() {
        return this.livePhotoRepoNamePrex;
    }

    public CameraPrompt() {
        this(null, null, null, null);
    }

    public final void setDisableFamiliarBegForStayPrompt(Boolean bool) {
        this.disableFamiliarBegForStayPrompt = bool;
    }

    public final void setDisablePunishedStatus(Boolean bool) {
        this.disablePunishedStatus = bool;
    }

    public final void setDisableRecordPunishedPrompt(Boolean bool) {
        this.disableRecordPunishedPrompt = bool;
    }

    public final void setLivePhotoRepoNamePrex(String str) {
        this.livePhotoRepoNamePrex = str;
    }

    public CameraPrompt(Boolean bool, Boolean bool2, Boolean bool3, String str) {
        this.disableFamiliarBegForStayPrompt = bool;
        this.disableRecordPunishedPrompt = bool2;
        this.disablePunishedStatus = bool3;
        this.livePhotoRepoNamePrex = str;
    }
}
