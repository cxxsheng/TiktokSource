package com.ss.android.ugc.aweme.feed.model.ad;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* loaded from: classes44.dex */
public final class AwemeMarketInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<AwemeMarketInfo> CREATOR = new C445510HSg(AwemeMarketInfo.class);
    public boolean hasShow;
    public boolean isAd;
    public boolean isAdSSCard;
    public boolean isClueAd;
    public boolean isDownloadAd;
    public boolean isEcomM1;
    public boolean isEcomM2;
    public boolean isHardAd;
    public boolean isHighLevelCommerce;
    public boolean isImageModeOther;
    public boolean isLandingTypeOther;
    public boolean isLiveAd;
    public boolean isLocalAd;
    public boolean isLocalM1;
    public boolean isLocalM2;
    public boolean isM1;
    public boolean isM2;
    public boolean isM3;
    public boolean isOtherM2;
    public boolean isQianchuanAd;
    public boolean isRecECom;
    public boolean isRecLive;
    public boolean isRecLocal;
    public boolean isRecSSCard;
    public boolean isSoftAd;
    public boolean isSystemOriginOther;
    public boolean isWeakLevelCommerce;
    public boolean shouldLog;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.hasShow ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.shouldLog ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isAd ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isHardAd ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isSoftAd ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isM1 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isM2 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isM3 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isHighLevelCommerce ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isWeakLevelCommerce ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isRecECom ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isRecLocal ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isQianchuanAd ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isLocalAd ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isSystemOriginOther ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isAdSSCard ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isClueAd ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isDownloadAd ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isLandingTypeOther ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isLiveAd ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isImageModeOther ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEcomM1 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEcomM2 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isLocalM1 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isLocalM2 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isOtherM2 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isRecLive ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isRecSSCard ? (byte) 1 : (byte) 0);
    }

    public AwemeMarketInfo() {
    }

    public final boolean getHasShow() {
        return this.hasShow;
    }

    public final boolean getShouldLog() {
        return this.shouldLog;
    }

    public final boolean isAd() {
        return this.isAd;
    }

    public final boolean isAdSSCard() {
        return this.isAdSSCard;
    }

    public final boolean isClueAd() {
        return this.isClueAd;
    }

    public final boolean isDownloadAd() {
        return this.isDownloadAd;
    }

    public final boolean isEcomM1() {
        return this.isEcomM1;
    }

    public final boolean isEcomM2() {
        return this.isEcomM2;
    }

    public final boolean isHardAd() {
        return this.isHardAd;
    }

    public final boolean isHighLevelCommerce() {
        return this.isHighLevelCommerce;
    }

    public final boolean isImageModeOther() {
        return this.isImageModeOther;
    }

    public final boolean isLandingTypeOther() {
        return this.isLandingTypeOther;
    }

    public final boolean isLiveAd() {
        return this.isLiveAd;
    }

    public final boolean isLocalAd() {
        return this.isLocalAd;
    }

    public final boolean isLocalM1() {
        return this.isLocalM1;
    }

    public final boolean isLocalM2() {
        return this.isLocalM2;
    }

    public final boolean isM1() {
        return this.isM1;
    }

    public final boolean isM2() {
        return this.isM2;
    }

    public final boolean isM3() {
        return this.isM3;
    }

    public final boolean isOtherM2() {
        return this.isOtherM2;
    }

    public final boolean isQianchuanAd() {
        return this.isQianchuanAd;
    }

    public final boolean isRecECom() {
        return this.isRecECom;
    }

    public final boolean isRecLive() {
        return this.isRecLive;
    }

    public final boolean isRecLocal() {
        return this.isRecLocal;
    }

    public final boolean isRecSSCard() {
        return this.isRecSSCard;
    }

    public final boolean isSoftAd() {
        return this.isSoftAd;
    }

    public final boolean isSystemOriginOther() {
        return this.isSystemOriginOther;
    }

    public final boolean isWeakLevelCommerce() {
        return this.isWeakLevelCommerce;
    }

    public String toString() {
        return "is_ad: " + this.isAd + ", hard ad: " + this.isHardAd + ", soft ad: " + this.isSoftAd + ", m1: " + this.isM1 + ", m2: " + this.isM2 + ", m1: " + this.isM3 + ", isHighLevelCommerce: " + this.isHighLevelCommerce + "\nisHighLevelCommerce: " + this.isHighLevelCommerce + ", isRecECom: " + this.isRecECom + ", isRecLocal: " + this.isRecLocal + ", isQianchuanAd: " + this.isQianchuanAd + ", isLocalAd: " + this.isLocalAd + ", isSystemOriginOther: " + this.isSystemOriginOther + "\nisAdSSCard: " + this.isAdSSCard + ", isClueAd: " + this.isClueAd + ", isDownloadAd: " + this.isDownloadAd + ", isLandingTypeOther: " + this.isLandingTypeOther + "isLiveAd: " + this.isLiveAd + ", isImageModeOther: " + this.isImageModeOther + "\nis_ecom_m1: " + this.isEcomM1 + ", is_ecom_m2: " + this.isEcomM2 + ", is_local_m1: " + this.isLocalM1 + ", is_local_m2: " + this.isLocalM2 + ", is_other_m2: " + this.isOtherM2 + ", is_rec_live: " + this.isRecLive + ", is_rec_sscard: " + this.isRecSSCard + "\nshould log: " + this.shouldLog + ", has show: " + this.hasShow + ", ";
    }

    public final void setAd(boolean z) {
        this.isAd = z;
    }

    public final void setAdSSCard(boolean z) {
        this.isAdSSCard = z;
    }

    public final void setClueAd(boolean z) {
        this.isClueAd = z;
    }

    public final void setDownloadAd(boolean z) {
        this.isDownloadAd = z;
    }

    public final void setEcomM1(boolean z) {
        this.isEcomM1 = z;
    }

    public final void setEcomM2(boolean z) {
        this.isEcomM2 = z;
    }

    public final void setHardAd(boolean z) {
        this.isHardAd = z;
    }

    public final void setHasShow(boolean z) {
        this.hasShow = z;
    }

    public final void setHighLevelCommerce(boolean z) {
        this.isHighLevelCommerce = z;
    }

    public final void setImageModeOther(boolean z) {
        this.isImageModeOther = z;
    }

    public final void setLandingTypeOther(boolean z) {
        this.isLandingTypeOther = z;
    }

    public final void setLiveAd(boolean z) {
        this.isLiveAd = z;
    }

    public final void setLocalAd(boolean z) {
        this.isLocalAd = z;
    }

    public final void setLocalM1(boolean z) {
        this.isLocalM1 = z;
    }

    public final void setLocalM2(boolean z) {
        this.isLocalM2 = z;
    }

    public final void setM1(boolean z) {
        this.isM1 = z;
    }

    public final void setM2(boolean z) {
        this.isM2 = z;
    }

    public final void setM3(boolean z) {
        this.isM3 = z;
    }

    public final void setOtherM2(boolean z) {
        this.isOtherM2 = z;
    }

    public final void setQianchuanAd(boolean z) {
        this.isQianchuanAd = z;
    }

    public final void setRecECom(boolean z) {
        this.isRecECom = z;
    }

    public final void setRecLive(boolean z) {
        this.isRecLive = z;
    }

    public final void setRecLocal(boolean z) {
        this.isRecLocal = z;
    }

    public final void setRecSSCard(boolean z) {
        this.isRecSSCard = z;
    }

    public final void setShouldLog(boolean z) {
        this.shouldLog = z;
    }

    public final void setSoftAd(boolean z) {
        this.isSoftAd = z;
    }

    public final void setSystemOriginOther(boolean z) {
        this.isSystemOriginOther = z;
    }

    public final void setWeakLevelCommerce(boolean z) {
        this.isWeakLevelCommerce = z;
    }

    public AwemeMarketInfo(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        boolean z25;
        boolean z26;
        boolean z27;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasShow = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.shouldLog = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.isAd = z3;
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.isHardAd = z4;
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.isSoftAd = z5;
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.isM1 = z6;
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.isM2 = z7;
        if (parcel.readByte() != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.isM3 = z8;
        if (parcel.readByte() != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.isHighLevelCommerce = z9;
        if (parcel.readByte() != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.isWeakLevelCommerce = z10;
        if (parcel.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.isRecECom = z11;
        if (parcel.readByte() != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        this.isRecLocal = z12;
        if (parcel.readByte() != 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        this.isQianchuanAd = z13;
        if (parcel.readByte() != 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        this.isLocalAd = z14;
        if (parcel.readByte() != 0) {
            z15 = true;
        } else {
            z15 = false;
        }
        this.isSystemOriginOther = z15;
        if (parcel.readByte() != 0) {
            z16 = true;
        } else {
            z16 = false;
        }
        this.isAdSSCard = z16;
        if (parcel.readByte() != 0) {
            z17 = true;
        } else {
            z17 = false;
        }
        this.isClueAd = z17;
        if (parcel.readByte() != 0) {
            z18 = true;
        } else {
            z18 = false;
        }
        this.isDownloadAd = z18;
        if (parcel.readByte() != 0) {
            z19 = true;
        } else {
            z19 = false;
        }
        this.isLandingTypeOther = z19;
        if (parcel.readByte() != 0) {
            z20 = true;
        } else {
            z20 = false;
        }
        this.isLiveAd = z20;
        if (parcel.readByte() != 0) {
            z21 = true;
        } else {
            z21 = false;
        }
        this.isImageModeOther = z21;
        if (parcel.readByte() != 0) {
            z22 = true;
        } else {
            z22 = false;
        }
        this.isEcomM1 = z22;
        if (parcel.readByte() != 0) {
            z23 = true;
        } else {
            z23 = false;
        }
        this.isEcomM2 = z23;
        if (parcel.readByte() != 0) {
            z24 = true;
        } else {
            z24 = false;
        }
        this.isLocalM1 = z24;
        if (parcel.readByte() != 0) {
            z25 = true;
        } else {
            z25 = false;
        }
        this.isLocalM2 = z25;
        if (parcel.readByte() != 0) {
            z26 = true;
        } else {
            z26 = false;
        }
        this.isOtherM2 = z26;
        if (parcel.readByte() != 0) {
            z27 = true;
        } else {
            z27 = false;
        }
        this.isRecLive = z27;
        this.isRecSSCard = parcel.readByte() != 0;
    }
}
