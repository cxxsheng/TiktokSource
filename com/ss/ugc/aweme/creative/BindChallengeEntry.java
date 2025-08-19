package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.BindChallengeEntry;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class BindChallengeEntry implements Parcelable, Serializable {
    public static final Parcelable.Creator<BindChallengeEntry> CREATOR = new Parcelable.Creator<BindChallengeEntry>() { // from class: X.0TQ1
        @Override // android.os.Parcelable.Creator
        public final BindChallengeEntry[] newArray(int i) {
            return new BindChallengeEntry[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BindChallengeEntry createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new BindChallengeEntry(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("challengeName")
    public String challengename;

    @SerializedName("itemID")
    public String itemid;

    @SerializedName("moduleKey")
    public String modulekey;

    @SerializedName("orderIndex")
    public String orderindex;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.itemid);
        dest.writeString(this.modulekey);
        dest.writeString(this.orderindex);
        dest.writeString(this.challengename);
    }

    public final String getChallengename() {
        return this.challengename;
    }

    public final String getItemid() {
        return this.itemid;
    }

    public final String getModulekey() {
        return this.modulekey;
    }

    public final String getOrderindex() {
        return this.orderindex;
    }

    public BindChallengeEntry() {
        this(null, null, null, null);
    }

    public final void setChallengename(String str) {
        this.challengename = str;
    }

    public final void setItemid(String str) {
        this.itemid = str;
    }

    public final void setModulekey(String str) {
        this.modulekey = str;
    }

    public final void setOrderindex(String str) {
        this.orderindex = str;
    }

    public BindChallengeEntry(String str, String str2, String str3, String str4) {
        this.itemid = str;
        this.modulekey = str2;
        this.orderindex = str3;
        this.challengename = str4;
    }
}
