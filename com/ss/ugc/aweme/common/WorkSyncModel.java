package com.ss.ugc.aweme.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.common.WorkSyncModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class WorkSyncModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<WorkSyncModel> CREATOR = new Parcelable.Creator<WorkSyncModel>() { // from class: X.0TKT
        @Override // android.os.Parcelable.Creator
        public final WorkSyncModel[] newArray(int i) {
            return new WorkSyncModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final WorkSyncModel createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            return new WorkSyncModel(boolValueOf, parcel.readString());
        }
    };

    @SerializedName("beauty_me_open_id")
    public String beautyMeOpenId;

    @SerializedName("is_sync_to_beauty_me")
    public Boolean isSyncToBeautyMe;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.isSyncToBeautyMe;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
        dest.writeString(this.beautyMeOpenId);
    }

    public final String getBeautyMeOpenId() {
        return this.beautyMeOpenId;
    }

    public final Boolean isSyncToBeautyMe() {
        return this.isSyncToBeautyMe;
    }

    public WorkSyncModel() {
        this(null, null);
    }

    public final void setBeautyMeOpenId(String str) {
        this.beautyMeOpenId = str;
    }

    public final void setSyncToBeautyMe(Boolean bool) {
        this.isSyncToBeautyMe = bool;
    }

    public WorkSyncModel(Boolean bool, String str) {
        this.isSyncToBeautyMe = bool;
        this.beautyMeOpenId = str;
    }
}
