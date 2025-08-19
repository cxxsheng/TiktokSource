package com.ss.ugc.aweme.commerce;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.commerce.Mission;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class Mission implements Parcelable, Serializable {
    public static final Parcelable.Creator<Mission> CREATOR = new Parcelable.Creator<Mission>() { // from class: X.0Tgm
        @Override // android.os.Parcelable.Creator
        public final Mission[] newArray(int i) {
            return new Mission[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Mission createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new Mission(string, string2, string3, z, z2, z3, numValueOf);
        }
    };

    @SerializedName("exclude_custom_sticker_entrance")
    public boolean excludeCustomStickerEntrance;

    @SerializedName("id")
    public String id;

    @SerializedName("is_assign")
    public boolean isAssign;

    @SerializedName("mission_editable")
    public boolean missionEditable;

    @SerializedName("name")
    public String name;

    @SerializedName("national_task_type")
    public Integer nationalTaskType;

    @SerializedName("type")
    public String type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.type);
        dest.writeString(this.name);
        dest.writeInt(this.isAssign ? 1 : 0);
        dest.writeInt(this.excludeCustomStickerEntrance ? 1 : 0);
        dest.writeInt(this.missionEditable ? 1 : 0);
        Integer num = this.nationalTaskType;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
    }

    public final boolean getExcludeCustomStickerEntrance() {
        return this.excludeCustomStickerEntrance;
    }

    public final String getId() {
        return this.id;
    }

    public final boolean getMissionEditable() {
        return this.missionEditable;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getNationalTaskType() {
        return this.nationalTaskType;
    }

    public final String getType() {
        return this.type;
    }

    public final boolean isAssign() {
        return this.isAssign;
    }

    public Mission() {
        this(null, null, null, false, false, true, null);
    }

    public final void setAssign(boolean z) {
        this.isAssign = z;
    }

    public final void setExcludeCustomStickerEntrance(boolean z) {
        this.excludeCustomStickerEntrance = z;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setMissionEditable(boolean z) {
        this.missionEditable = z;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setNationalTaskType(Integer num) {
        this.nationalTaskType = num;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public Mission(String str, String str2, String str3, boolean z, boolean z2, boolean z3, Integer num) {
        this.id = str;
        this.type = str2;
        this.name = str3;
        this.isAssign = z;
        this.excludeCustomStickerEntrance = z2;
        this.missionEditable = z3;
        this.nationalTaskType = num;
    }
}
