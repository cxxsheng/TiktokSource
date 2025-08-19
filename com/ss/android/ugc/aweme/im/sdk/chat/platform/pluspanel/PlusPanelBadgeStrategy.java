package com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.resource.StraExitConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes29.dex */
public final class PlusPanelBadgeStrategy implements Serializable, Parcelable {
    public static final Parcelable.Creator<PlusPanelBadgeStrategy> CREATOR = new C445510HSg(PlusPanelBadgeStrategy.class);

    @SerializedName("background")
    public final String backGround;

    @SerializedName("exit_settings")
    public List<StraExitConfig> exitConfig;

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
        parcel.writeTypedList(this.exitConfig);
    }

    public PlusPanelBadgeStrategy() {
    }

    public final String getBackGround() {
        return this.backGround;
    }

    public final List<StraExitConfig> getExitConfig() {
        return this.exitConfig;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getTitle() {
        return this.title;
    }

    public PlusPanelBadgeStrategy(Parcel parcel) {
        this.key = parcel.readString();
        this.title = parcel.readString();
        this.backGround = parcel.readString();
        this.exitConfig = parcel.createTypedArrayList(StraExitConfig.CREATOR);
    }
}
