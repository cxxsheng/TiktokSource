package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.PublishVideoSyncModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class PublishVideoSyncModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<PublishVideoSyncModel> CREATOR = new Parcelable.Creator<PublishVideoSyncModel>() { // from class: X.0FgJ
        @Override // android.os.Parcelable.Creator
        public final PublishVideoSyncModel[] newArray(int i) {
            return new PublishVideoSyncModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PublishVideoSyncModel createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(PublishVideoSyncModel.class.getClassLoader()));
            }
            String string = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            return new PublishVideoSyncModel(z, arrayList, string, arrayListCreateStringArrayList, z2, parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("enable_new_video_sync")
    public boolean enableNewVideoSync;

    @SerializedName("limit_app_groups")
    public List<PublishVideoSyncAppModel> limitAppGroups;

    @SerializedName("old_version_keys_need_remove")
    public List<String> oldVersionKeysNeedRemove;

    @SerializedName("remember_choice")
    public boolean rememberChoice;

    @SerializedName("sync_auth_text")
    public String syncAuthText;

    @SerializedName("sync_auth_title")
    public String syncAuthTitle;

    @SerializedName("sync_hint_text")
    public String syncHintText;

    @SerializedName("tip_message")
    public String tipMessage;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.enableNewVideoSync ? 1 : 0);
        List<PublishVideoSyncAppModel> list = this.limitAppGroups;
        dest.writeInt(list.size());
        Iterator<PublishVideoSyncAppModel> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        dest.writeString(this.tipMessage);
        dest.writeStringList(this.oldVersionKeysNeedRemove);
        dest.writeInt(this.rememberChoice ? 1 : 0);
        dest.writeString(this.syncHintText);
        dest.writeString(this.syncAuthText);
        dest.writeString(this.syncAuthTitle);
    }

    public final boolean getEnableNewVideoSync() {
        return this.enableNewVideoSync;
    }

    public final List<PublishVideoSyncAppModel> getLimitAppGroups() {
        return this.limitAppGroups;
    }

    public final List<String> getOldVersionKeysNeedRemove() {
        return this.oldVersionKeysNeedRemove;
    }

    public final boolean getRememberChoice() {
        return this.rememberChoice;
    }

    public final String getSyncAuthText() {
        return this.syncAuthText;
    }

    public final String getSyncAuthTitle() {
        return this.syncAuthTitle;
    }

    public final String getSyncHintText() {
        return this.syncHintText;
    }

    public final String getTipMessage() {
        return this.tipMessage;
    }

    public PublishVideoSyncModel() {
        this(false, new ArrayList(), null, new ArrayList(), false, null, null, null);
    }

    public final void setEnableNewVideoSync(boolean z) {
        this.enableNewVideoSync = z;
    }

    public final void setRememberChoice(boolean z) {
        this.rememberChoice = z;
    }

    public final void setSyncAuthText(String str) {
        this.syncAuthText = str;
    }

    public final void setSyncAuthTitle(String str) {
        this.syncAuthTitle = str;
    }

    public final void setSyncHintText(String str) {
        this.syncHintText = str;
    }

    public final void setTipMessage(String str) {
        this.tipMessage = str;
    }

    public final void setLimitAppGroups(List<PublishVideoSyncAppModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.limitAppGroups = list;
    }

    public final void setOldVersionKeysNeedRemove(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.oldVersionKeysNeedRemove = list;
    }

    public PublishVideoSyncModel(boolean z, List<PublishVideoSyncAppModel> limitAppGroups, String str, List<String> oldVersionKeysNeedRemove, boolean z2, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(limitAppGroups, "limitAppGroups");
        Intrinsics.checkNotNullParameter(oldVersionKeysNeedRemove, "oldVersionKeysNeedRemove");
        this.enableNewVideoSync = z;
        this.limitAppGroups = limitAppGroups;
        this.tipMessage = str;
        this.oldVersionKeysNeedRemove = oldVersionKeysNeedRemove;
        this.rememberChoice = z2;
        this.syncHintText = str2;
        this.syncAuthText = str3;
        this.syncAuthTitle = str4;
    }
}
