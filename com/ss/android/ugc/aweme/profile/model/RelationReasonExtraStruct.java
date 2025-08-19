package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* loaded from: classes33.dex */
public final class RelationReasonExtraStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<RelationReasonExtraStruct> CREATOR = new C445510HSg(RelationReasonExtraStruct.class);
    public static final Companion Companion = new Companion();

    @SerializedName("click_display_type")
    public final int clickType;

    @SerializedName("common_user_count")
    public final int commonUserCount;

    @SerializedName("common_users")
    public final List<UserLiteStruct> commonUsers;

    @SerializedName("relation_desc")
    public final int relationDesc;

    @SerializedName("relation_reason")
    public final String relationReason;

    @SerializedName("toast_text")
    public final String toastText;

    @JvmStatic
    public static final boolean canResponse(RelationReasonExtraStruct relationReasonExtraStruct) {
        Companion.getClass();
        return Companion.LIZ(relationReasonExtraStruct);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.relationReason);
        parcel.writeInt(this.relationDesc);
        parcel.writeTypedList(this.commonUsers);
        parcel.writeInt(this.commonUserCount);
        parcel.writeInt(this.clickType);
        parcel.writeString(this.toastText);
    }

    public final int getClickType() {
        return this.clickType;
    }

    public final int getCommonUserCount() {
        return this.commonUserCount;
    }

    public final List<UserLiteStruct> getCommonUsers() {
        return this.commonUsers;
    }

    public final int getRelationDesc() {
        return this.relationDesc;
    }

    public final String getRelationReason() {
        return this.relationReason;
    }

    public final String getToastText() {
        return this.toastText;
    }

    public RelationReasonExtraStruct() {
        this.relationDesc = -1;
        this.commonUserCount = -1;
        this.clickType = -1;
    }

    public static final class Companion {
        @JvmStatic
        public static boolean LIZ(RelationReasonExtraStruct relationReasonExtraStruct) {
            if (relationReasonExtraStruct != null) {
                if (relationReasonExtraStruct.getClickType() == 1 || relationReasonExtraStruct.getClickType() == 2) {
                    return true;
                }
                return false;
            }
            return false;
        }
    }

    public RelationReasonExtraStruct(Parcel parcel) {
        this.relationDesc = -1;
        this.commonUserCount = -1;
        this.clickType = -1;
        this.relationReason = parcel.readString();
        this.relationDesc = parcel.readInt();
        this.commonUsers = parcel.createTypedArrayList(UserLiteStruct.CREATOR);
        this.commonUserCount = parcel.readInt();
        this.clickType = parcel.readInt();
        this.toastText = parcel.readString();
    }
}
