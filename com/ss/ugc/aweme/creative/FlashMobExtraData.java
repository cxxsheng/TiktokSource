package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class FlashMobExtraData implements Parcelable, Serializable {
    public static final Parcelable.Creator<FlashMobExtraData> CREATOR = new Parcelable.Creator<FlashMobExtraData>() { // from class: X.0Szz
        @Override // android.os.Parcelable.Creator
        public final FlashMobExtraData[] newArray(int i) {
            return new FlashMobExtraData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FlashMobExtraData createFromParcel(Parcel parcel) {
            Integer numValueOf;
            boolean z;
            Boolean boolValueOf;
            boolean z2;
            Boolean boolValueOf2;
            boolean z3;
            Boolean boolValueOf3;
            Integer numValueOf2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Boolean boolValueOf4 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            boolean z4 = true;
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
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolValueOf3 = Boolean.valueOf(z3);
            }
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                if (parcel.readInt() == 0) {
                    z4 = false;
                }
                boolValueOf4 = Boolean.valueOf(z4);
            }
            return new FlashMobExtraData(numValueOf, string, string2, boolValueOf, boolValueOf2, string3, boolValueOf3, numValueOf2, boolValueOf4);
        }
    };

    @SerializedName("auto_title")
    public Boolean autoTitle;

    @SerializedName("delete_manually_once")
    public Boolean deleteManuallyOnce;

    @SerializedName("flash_mob_id")
    public String flashMobId;

    @SerializedName("flash_mob_speak_id")
    public String flashMobSpeakId;

    @SerializedName("flash_mob_title")
    public String flashMobTitle;

    @SerializedName("is_follow_shoot")
    public Boolean isFollowShoot;

    @SerializedName("is_use_music")
    public Boolean isUseMusic;

    @SerializedName("mode")
    public Integer mode;

    @SerializedName("type")
    public Integer type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.mode;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.flashMobId);
        dest.writeString(this.flashMobTitle);
        Boolean bool = this.autoTitle;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.isFollowShoot;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.flashMobSpeakId);
        Boolean bool3 = this.isUseMusic;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Integer num2 = this.type;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Boolean bool4 = this.deleteManuallyOnce;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
    }

    public final Boolean getAutoTitle() {
        return this.autoTitle;
    }

    public final Boolean getDeleteManuallyOnce() {
        return this.deleteManuallyOnce;
    }

    public final String getFlashMobId() {
        return this.flashMobId;
    }

    public final String getFlashMobSpeakId() {
        return this.flashMobSpeakId;
    }

    public final String getFlashMobTitle() {
        return this.flashMobTitle;
    }

    public final Integer getMode() {
        return this.mode;
    }

    public final Integer getType() {
        return this.type;
    }

    public final Boolean isFollowShoot() {
        return this.isFollowShoot;
    }

    public final Boolean isUseMusic() {
        return this.isUseMusic;
    }

    public FlashMobExtraData() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public final void setAutoTitle(Boolean bool) {
        this.autoTitle = bool;
    }

    public final void setDeleteManuallyOnce(Boolean bool) {
        this.deleteManuallyOnce = bool;
    }

    public final void setFlashMobId(String str) {
        this.flashMobId = str;
    }

    public final void setFlashMobSpeakId(String str) {
        this.flashMobSpeakId = str;
    }

    public final void setFlashMobTitle(String str) {
        this.flashMobTitle = str;
    }

    public final void setFollowShoot(Boolean bool) {
        this.isFollowShoot = bool;
    }

    public final void setMode(Integer num) {
        this.mode = num;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public final void setUseMusic(Boolean bool) {
        this.isUseMusic = bool;
    }

    public FlashMobExtraData(Integer num, String str, String str2, Boolean bool, Boolean bool2, String str3, Boolean bool3, Integer num2, Boolean bool4) {
        this.mode = num;
        this.flashMobId = str;
        this.flashMobTitle = str2;
        this.autoTitle = bool;
        this.isFollowShoot = bool2;
        this.flashMobSpeakId = str3;
        this.isUseMusic = bool3;
        this.type = num2;
        this.deleteManuallyOnce = bool4;
    }
}
