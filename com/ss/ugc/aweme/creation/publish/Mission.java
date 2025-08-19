package com.ss.ugc.aweme.creation.publish;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.base.User;
import com.ss.ugc.aweme.creation.publish.Mission;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class Mission implements Parcelable, Serializable {
    public static final Parcelable.Creator<Mission> CREATOR = new Parcelable.Creator<Mission>() { // from class: X.0Fgv
        @Override // android.os.Parcelable.Creator
        public final Mission[] newArray(int i) {
            return new Mission[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Mission createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(Mission.class.getClassLoader()));
            }
            return new Mission(string, string2, string3, arrayListCreateStringArrayList, arrayList, parcel.readString());
        }
    };

    @SerializedName("challenge_names")
    public List<String> challengeNames;

    @SerializedName("mentioned_users")
    public List<User> mentionedUsers;

    @SerializedName("mission_extra_json")
    public String missionExtraJson;

    @SerializedName("mission_id")
    public String missionId;

    @SerializedName("mission_name")
    public String missionName;

    @SerializedName("mission_type")
    public String missionType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.missionId);
        dest.writeString(this.missionType);
        dest.writeString(this.missionName);
        dest.writeStringList(this.challengeNames);
        List<User> list = this.mentionedUsers;
        dest.writeInt(list.size());
        Iterator<User> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        dest.writeString(this.missionExtraJson);
    }

    public final List<String> getChallengeNames() {
        return this.challengeNames;
    }

    public final List<User> getMentionedUsers() {
        return this.mentionedUsers;
    }

    public final String getMissionExtraJson() {
        return this.missionExtraJson;
    }

    public final String getMissionId() {
        return this.missionId;
    }

    public final String getMissionName() {
        return this.missionName;
    }

    public final String getMissionType() {
        return this.missionType;
    }

    public Mission() {
        this(null, null, null, new ArrayList(), new ArrayList(), null);
    }

    public final void setMissionExtraJson(String str) {
        this.missionExtraJson = str;
    }

    public final void setMissionId(String str) {
        this.missionId = str;
    }

    public final void setMissionName(String str) {
        this.missionName = str;
    }

    public final void setMissionType(String str) {
        this.missionType = str;
    }

    public final void setChallengeNames(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.challengeNames = list;
    }

    public final void setMentionedUsers(List<User> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mentionedUsers = list;
    }

    public Mission(String str, String str2, String str3, List<String> challengeNames, List<User> mentionedUsers, String str4) {
        Intrinsics.checkNotNullParameter(challengeNames, "challengeNames");
        Intrinsics.checkNotNullParameter(mentionedUsers, "mentionedUsers");
        this.missionId = str;
        this.missionType = str2;
        this.missionName = str3;
        this.challengeNames = challengeNames;
        this.mentionedUsers = mentionedUsers;
        this.missionExtraJson = str4;
    }
}
