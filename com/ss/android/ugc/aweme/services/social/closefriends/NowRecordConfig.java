package com.ss.android.ugc.aweme.services.social.closefriends;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class NowRecordConfig implements Parcelable {
    public static final Parcelable.Creator<NowRecordConfig> CREATOR = new Creator();

    @SerializedName("camera_mode")
    public int cameraMode = -1;

    @SerializedName("enter_from")
    public String enterFrom;

    @SerializedName("is_main_camera_mode_in_now_tab")
    public boolean isMainCameraModeInNowTab;

    public static final class Creator implements Parcelable.Creator<NowRecordConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NowRecordConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new NowRecordConfig();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NowRecordConfig[] newArray(int i) {
            return new NowRecordConfig[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final int getCameraMode() {
        return this.cameraMode;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final boolean isMainCameraModeInNowTab() {
        return this.isMainCameraModeInNowTab;
    }

    public final void setCameraMode(int i) {
        this.cameraMode = i;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setMainCameraModeInNowTab(boolean z) {
        this.isMainCameraModeInNowTab = z;
    }
}
