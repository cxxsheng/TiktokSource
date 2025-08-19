package com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes12.dex */
public final class PlusPanelBadge implements Serializable, Parcelable {
    public static final Parcelable.Creator<PlusPanelBadge> CREATOR = new C445510HSg(PlusPanelBadge.class);

    @SerializedName("background")
    public final String backGround;

    @SerializedName("exit_settings")
    public final List<PlusPanelBadgeExitSetting> exitSettings;

    @SerializedName("key")
    public final String key;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.key);
        parcel.writeString(this.title);
        parcel.writeString(this.backGround);
        parcel.writeTypedList(this.exitSettings);
    }

    public PlusPanelBadge() {
    }

    public final String getBackGround() {
        return this.backGround;
    }

    public final List<PlusPanelBadgeExitSetting> getExitSettings() {
        return this.exitSettings;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getTitle() {
        return this.title;
    }

    public PlusPanelBadge(Parcel parcel) {
        this.key = parcel.readString();
        this.title = parcel.readString();
        this.backGround = parcel.readString();
        this.exitSettings = parcel.createTypedArrayList(PlusPanelBadgeExitSetting.CREATOR);
    }
}
