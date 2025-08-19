package com.ss.android.ugc.aweme.shortvideo.infini;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.pitaya.PublishPitayaResult;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPublishMobData;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadSpeedInfo;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniPublishMobData implements Parcelable, Serializable {
    public static final Parcelable.Creator<InfiniPublishMobData> CREATOR = new Parcelable.Creator<InfiniPublishMobData>() { // from class: X.0T5Q
        @Override // android.os.Parcelable.Creator
        public final InfiniPublishMobData[] newArray(int i) {
            return new InfiniPublishMobData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniPublishMobData createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            LinkedHashMap linkedHashMap;
            boolean z9;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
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
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            int i2 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (parcel.readInt() != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            UploadSpeedInfo uploadSpeedInfoCreateFromParcel = UploadSpeedInfo.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            int i3 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z8 = true;
            } else {
                z8 = false;
            }
            Boolean boolValueOf = null;
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i4 = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i4);
                for (int i5 = 0; i5 != i4; i5++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
            }
            if (parcel.readInt() != 0) {
                if (parcel.readInt() != 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolValueOf = Boolean.valueOf(z9);
            }
            return new InfiniPublishMobData(i, z, z2, z3, z4, i2, z5, z6, uploadSpeedInfoCreateFromParcel, string, z7, i3, z8, linkedHashMap, boolValueOf, (PublishPitayaResult) parcel.readParcelable(InfiniPublishMobData.class.getClassLoader()));
        }
    };
    public String awemeId;
    public boolean isBackgroundPublish;
    public boolean isEditAwemeAfterPublish;
    public boolean isEditAwemeAfterPublishFromBottomBar;
    public boolean isForegroundSuccess;
    public boolean isOpenForegroundPublish;
    public boolean isReeditDuringPublish;
    public boolean isRetryPublish;
    public boolean isUpgradeFromLegacy;
    public int mentionEditTextLength;
    public Boolean needTransferSingleImage2VideoForPublish;
    public PublishPitayaResult publishPitayaResult;
    public int publishStage;
    public Map<String, String> publishTrackJson;
    public int screenBrightness;
    public UploadSpeedInfo uploadSpeedInfo;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.mentionEditTextLength);
        dest.writeInt(this.isBackgroundPublish ? 1 : 0);
        dest.writeInt(this.isForegroundSuccess ? 1 : 0);
        dest.writeInt(this.isOpenForegroundPublish ? 1 : 0);
        dest.writeInt(this.isRetryPublish ? 1 : 0);
        dest.writeInt(this.screenBrightness);
        dest.writeInt(this.isEditAwemeAfterPublish ? 1 : 0);
        dest.writeInt(this.isEditAwemeAfterPublishFromBottomBar ? 1 : 0);
        this.uploadSpeedInfo.writeToParcel(dest, i);
        dest.writeString(this.awemeId);
        dest.writeInt(this.isUpgradeFromLegacy ? 1 : 0);
        dest.writeInt(this.publishStage);
        dest.writeInt(this.isReeditDuringPublish ? 1 : 0);
        Map<String, String> map = this.publishTrackJson;
        if (map == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                dest.writeString(entry.getKey());
                dest.writeString(entry.getValue());
            }
        }
        Boolean bool = this.needTransferSingleImage2VideoForPublish;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeParcelable(this.publishPitayaResult, i);
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final int getMentionEditTextLength() {
        return this.mentionEditTextLength;
    }

    public final Boolean getNeedTransferSingleImage2VideoForPublish() {
        return this.needTransferSingleImage2VideoForPublish;
    }

    public final PublishPitayaResult getPublishPitayaResult() {
        return this.publishPitayaResult;
    }

    public final int getPublishStage() {
        return this.publishStage;
    }

    public final Map<String, String> getPublishTrackJson() {
        return this.publishTrackJson;
    }

    public final int getScreenBrightness() {
        return this.screenBrightness;
    }

    public final UploadSpeedInfo getUploadSpeedInfo() {
        return this.uploadSpeedInfo;
    }

    public final boolean isBackgroundPublish() {
        return this.isBackgroundPublish;
    }

    public final boolean isEditAwemeAfterPublish() {
        return this.isEditAwemeAfterPublish;
    }

    public final boolean isEditAwemeAfterPublishFromBottomBar() {
        return this.isEditAwemeAfterPublishFromBottomBar;
    }

    public final boolean isForegroundSuccess() {
        return this.isForegroundSuccess;
    }

    public final boolean isOpenForegroundPublish() {
        return this.isOpenForegroundPublish;
    }

    public final boolean isReeditDuringPublish() {
        return this.isReeditDuringPublish;
    }

    public final boolean isRetryPublish() {
        return this.isRetryPublish;
    }

    public final boolean isUpgradeFromLegacy() {
        return this.isUpgradeFromLegacy;
    }

    public InfiniPublishMobData() {
        this(0, false, false, false, false, 0, false, false, new UploadSpeedInfo(-6L, "", -6L, -6L, -1), null, false, 0, false, null, null, null);
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setBackgroundPublish(boolean z) {
        this.isBackgroundPublish = z;
    }

    public final void setEditAwemeAfterPublish(boolean z) {
        this.isEditAwemeAfterPublish = z;
    }

    public final void setEditAwemeAfterPublishFromBottomBar(boolean z) {
        this.isEditAwemeAfterPublishFromBottomBar = z;
    }

    public final void setForegroundSuccess(boolean z) {
        this.isForegroundSuccess = z;
    }

    public final void setMentionEditTextLength(int i) {
        this.mentionEditTextLength = i;
    }

    public final void setNeedTransferSingleImage2VideoForPublish(Boolean bool) {
        this.needTransferSingleImage2VideoForPublish = bool;
    }

    public final void setOpenForegroundPublish(boolean z) {
        this.isOpenForegroundPublish = z;
    }

    public final void setPublishPitayaResult(PublishPitayaResult publishPitayaResult) {
        this.publishPitayaResult = publishPitayaResult;
    }

    public final void setPublishStage(int i) {
        this.publishStage = i;
    }

    public final void setPublishTrackJson(Map<String, String> map) {
        this.publishTrackJson = map;
    }

    public final void setReeditDuringPublish(boolean z) {
        this.isReeditDuringPublish = z;
    }

    public final void setRetryPublish(boolean z) {
        this.isRetryPublish = z;
    }

    public final void setScreenBrightness(int i) {
        this.screenBrightness = i;
    }

    public final void setUpgradeFromLegacy(boolean z) {
        this.isUpgradeFromLegacy = z;
    }

    public final void setUploadSpeedInfo(UploadSpeedInfo uploadSpeedInfo) {
        Intrinsics.checkNotNullParameter(uploadSpeedInfo, "<set-?>");
        this.uploadSpeedInfo = uploadSpeedInfo;
    }

    public InfiniPublishMobData(int i, boolean z, boolean z2, boolean z3, boolean z4, int i2, boolean z5, boolean z6, UploadSpeedInfo uploadSpeedInfo, String str, boolean z7, int i3, boolean z8, Map<String, String> map, Boolean bool, PublishPitayaResult publishPitayaResult) {
        Intrinsics.checkNotNullParameter(uploadSpeedInfo, "uploadSpeedInfo");
        this.mentionEditTextLength = i;
        this.isBackgroundPublish = z;
        this.isForegroundSuccess = z2;
        this.isOpenForegroundPublish = z3;
        this.isRetryPublish = z4;
        this.screenBrightness = i2;
        this.isEditAwemeAfterPublish = z5;
        this.isEditAwemeAfterPublishFromBottomBar = z6;
        this.uploadSpeedInfo = uploadSpeedInfo;
        this.awemeId = str;
        this.isUpgradeFromLegacy = z7;
        this.publishStage = i3;
        this.isReeditDuringPublish = z8;
        this.publishTrackJson = map;
        this.needTransferSingleImage2VideoForPublish = bool;
        this.publishPitayaResult = publishPitayaResult;
    }
}
