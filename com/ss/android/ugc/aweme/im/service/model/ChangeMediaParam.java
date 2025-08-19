package com.ss.android.ugc.aweme.im.service.model;

import X.C0ULP;
import X.C1738900vF7;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes29.dex */
public abstract class ChangeMediaParam implements Parcelable {
    public static final Parcelable.Creator<ChangeMediaParam> CREATOR = new C445510HSg(ChangeMediaParam.class);
    public static final C1738900vF7 Companion = new Object() { // from class: X.0vF7
    };
    public String awemePoiId;
    public int changePictureMsgAwemeType;
    public long changePictureMsgId;
    public String contentSource;
    public String contentType;
    public int createType;
    public String effectExtraInfo;
    public String effectUGCId;
    public long followBatchId;
    public boolean isChangeView;
    public Boolean isFromGroup;
    public String isSocialCamera;
    public Double latitude;
    public Double longitude;
    public String poiAddress;
    public String poiName;
    public long sendStartTime;
    public String shootWay;
    public String stickerId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public abstract MediaType getMediaType();

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.shootWay);
        parcel.writeString(this.contentSource);
        parcel.writeString(this.isSocialCamera);
        parcel.writeString(this.contentType);
        parcel.writeByte(this.isChangeView ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.changePictureMsgId);
        parcel.writeInt(this.createType);
        parcel.writeInt(this.changePictureMsgAwemeType);
        parcel.writeString(this.stickerId);
        parcel.writeString(this.effectUGCId);
        parcel.writeString(this.effectExtraInfo);
        parcel.writeString(this.awemePoiId);
        parcel.writeString(this.poiName);
        parcel.writeString(this.poiAddress);
        if (this.latitude == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeDouble(this.latitude.doubleValue());
        }
        if (this.longitude == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeDouble(this.longitude.doubleValue());
        }
        parcel.writeLong(this.sendStartTime);
        if (this.isFromGroup == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isFromGroup.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeLong(this.followBatchId);
    }

    public final String getAwemePoiId() {
        return this.awemePoiId;
    }

    public final int getChangePictureMsgAwemeType() {
        return this.changePictureMsgAwemeType;
    }

    public final long getChangePictureMsgId() {
        return this.changePictureMsgId;
    }

    public final String getContentSource() {
        return this.contentSource;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final int getCreateType() {
        return this.createType;
    }

    public final String getEffectExtraInfo() {
        return this.effectExtraInfo;
    }

    public final String getEffectUGCId() {
        return this.effectUGCId;
    }

    public final long getFollowBatchId() {
        return this.followBatchId;
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    public final Double getLongitude() {
        return this.longitude;
    }

    public final String getPoiAddress() {
        return this.poiAddress;
    }

    public final String getPoiName() {
        return this.poiName;
    }

    public final long getSendStartTime() {
        return this.sendStartTime;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    public final Boolean isFromGroup() {
        return this.isFromGroup;
    }

    public final String isSocialCamera() {
        return this.isSocialCamera;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class MediaType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MediaType[] $VALUES;
        public static final MediaType PIC;
        public static final MediaType VIDEO;

        public static EnumEntries<MediaType> getEntries() {
            return $ENTRIES;
        }

        public static MediaType[] values() {
            return (MediaType[]) $VALUES.clone();
        }

        static {
            MediaType mediaType = new MediaType("VIDEO", 0);
            VIDEO = mediaType;
            MediaType mediaType2 = new MediaType("PIC", 1);
            PIC = mediaType2;
            MediaType[] mediaTypeArr = {mediaType, mediaType2};
            $VALUES = mediaTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(mediaTypeArr);
        }

        public static MediaType valueOf(String str) {
            return (MediaType) Enum.valueOf(MediaType.class, str);
        }

        public MediaType(String str, int i) {
        }
    }

    public ChangeMediaParam() {
        this.shootWay = "";
        this.contentSource = "";
        this.isSocialCamera = "";
        this.contentType = "";
        this.changePictureMsgAwemeType = -1;
        Double dValueOf = Double.valueOf(0.0d);
        this.latitude = dValueOf;
        this.longitude = dValueOf;
        this.isFromGroup = Boolean.FALSE;
    }

    public final int getGroupPFPMsgType() {
        if (this.createType == 3) {
            return 11105;
        }
        int i = C0ULP.LIZ[getMediaType().ordinal()];
        if (i != 1) {
            if (i == 2) {
                return 11104;
            }
            throw new NoWhenBranchMatchedException();
        }
        return 11602;
    }

    public final int getRequestMsgType() {
        if (this.createType == 3) {
            return 11102;
        }
        int i = C0ULP.LIZ[getMediaType().ordinal()];
        if (i != 1) {
            if (i == 2) {
                return 11100;
            }
            throw new NoWhenBranchMatchedException();
        }
        return 11600;
    }

    public final int getResponseMsgType() {
        if (this.createType == 3) {
            return 11103;
        }
        int i = C0ULP.LIZ[getMediaType().ordinal()];
        if (i != 1) {
            if (i == 2) {
                return 11101;
            }
            throw new NoWhenBranchMatchedException();
        }
        return 11601;
    }

    public final void setAwemePoiId(String str) {
        this.awemePoiId = str;
    }

    public final void setChangePictureMsgAwemeType(int i) {
        this.changePictureMsgAwemeType = i;
    }

    public final void setChangePictureMsgId(long j) {
        this.changePictureMsgId = j;
    }

    public final void setContentSource(String str) {
        this.contentSource = str;
    }

    public final void setContentType(String str) {
        this.contentType = str;
    }

    public final void setCreateType(int i) {
        this.createType = i;
    }

    public final void setEffectExtraInfo(String str) {
        this.effectExtraInfo = str;
    }

    public final void setEffectUGCId(String str) {
        this.effectUGCId = str;
    }

    public final void setFollowBatchId(long j) {
        this.followBatchId = j;
    }

    public final void setFromGroup(Boolean bool) {
        this.isFromGroup = bool;
    }

    public final void setLatitude(Double d) {
        this.latitude = d;
    }

    public final void setLongitude(Double d) {
        this.longitude = d;
    }

    public final void setPoiAddress(String str) {
        this.poiAddress = str;
    }

    public final void setPoiName(String str) {
        this.poiName = str;
    }

    public final void setSendStartTime(long j) {
        this.sendStartTime = j;
    }

    public final void setShootWay(String str) {
        this.shootWay = str;
    }

    public final void setSocialCamera(String str) {
        this.isSocialCamera = str;
    }

    public final void setStickerId(String str) {
        this.stickerId = str;
    }

    public ChangeMediaParam(Parcel parcel) {
        boolean z;
        this.shootWay = "";
        this.contentSource = "";
        this.isSocialCamera = "";
        this.contentType = "";
        this.changePictureMsgAwemeType = -1;
        Double dValueOf = Double.valueOf(0.0d);
        this.latitude = dValueOf;
        this.longitude = dValueOf;
        this.isFromGroup = Boolean.FALSE;
        this.shootWay = parcel.readString();
        this.contentSource = parcel.readString();
        this.isSocialCamera = parcel.readString();
        this.contentType = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isChangeView = z;
        this.changePictureMsgId = parcel.readLong();
        this.createType = parcel.readInt();
        this.changePictureMsgAwemeType = parcel.readInt();
        this.stickerId = parcel.readString();
        this.effectUGCId = parcel.readString();
        this.effectExtraInfo = parcel.readString();
        this.awemePoiId = parcel.readString();
        this.poiName = parcel.readString();
        this.poiAddress = parcel.readString();
        if (parcel.readByte() == 0) {
            this.latitude = null;
        } else {
            this.latitude = Double.valueOf(parcel.readDouble());
        }
        if (parcel.readByte() == 0) {
            this.longitude = null;
        } else {
            this.longitude = Double.valueOf(parcel.readDouble());
        }
        this.sendStartTime = parcel.readLong();
        if (parcel.readByte() == 0) {
            this.isFromGroup = null;
        } else {
            this.isFromGroup = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.followBatchId = parcel.readLong();
    }
}
