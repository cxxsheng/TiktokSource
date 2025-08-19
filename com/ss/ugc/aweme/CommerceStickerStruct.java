package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.view.MotionEventCompat;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class CommerceStickerStruct extends Message<CommerceStickerStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("ad_owner_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String adOwnerId;

    @SerializedName("ad_owner_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String adOwnerName;

    @SerializedName("challenge_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = MotionEventCompat.AXIS_LTRIGGER)
    public String challengeId;

    @SerializedName("detail_desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String detailDesc;

    @SerializedName("detail_letters")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String detailLetters;

    @SerializedName("detail_open_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String detailOpenUrl;

    @SerializedName("detail_web_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String detailWebUrl;

    @SerializedName("detail_web_url_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String detailWebUrlTitle;

    @SerializedName("expire_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 19)
    public long expireTime;

    @SerializedName("id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String id;

    @SerializedName("music_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public String musicId;

    @SerializedName("publish_icon_url")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 11)
    public UrlModel publishIconUrl;

    @SerializedName("publish_letters")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public String publishLetters;

    @SerializedName("publish_open_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public String publishOpenUrl;

    @SerializedName("publish_web_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public String publishWebUrl;

    @SerializedName("publish_web_url_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public String publishWebUrlTitle;

    @SerializedName("screen_desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String screenDesc;

    @SerializedName("screen_icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 18)
    public UrlModel screenIcon;

    @SerializedName("screen_switch")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public boolean screenSwitch;

    @SerializedName("unlock_info")
    @WireField(adapter = "com.ss.ugc.aweme.CommerceStickerUnlockStruct#ADAPTER", tag = 20)
    public CommerceStickerUnlockStruct unlockInfo;
    public static final Parcelable.Creator<CommerceStickerStruct> CREATOR = new C445510HSg(CommerceStickerStruct.class);
    public static final ProtoAdapter<CommerceStickerStruct> ADAPTER = new ProtoAdapter_CommerceStickerStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.id);
        parcel.writeString(this.adOwnerId);
        parcel.writeString(this.adOwnerName);
        parcel.writeString(this.detailDesc);
        parcel.writeString(this.detailLetters);
        parcel.writeString(this.detailOpenUrl);
        parcel.writeString(this.detailWebUrl);
        parcel.writeString(this.detailWebUrlTitle);
        parcel.writeString(this.screenDesc);
        parcel.writeByte(this.screenSwitch ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.publishIconUrl, i);
        parcel.writeString(this.publishLetters);
        parcel.writeString(this.publishOpenUrl);
        parcel.writeString(this.publishWebUrl);
        parcel.writeString(this.publishWebUrlTitle);
        parcel.writeString(this.musicId);
        parcel.writeString(this.challengeId);
        parcel.writeParcelable(this.screenIcon, i);
        parcel.writeLong(this.expireTime);
        parcel.writeParcelable(this.unlockInfo, i);
    }

    public static final class ProtoAdapter_CommerceStickerStruct extends ProtoAdapter<CommerceStickerStruct> {
        public ProtoAdapter_CommerceStickerStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, CommerceStickerStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CommerceStickerStruct commerceStickerStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, commerceStickerStruct.id) + protoAdapter.encodedSizeWithTag(2, commerceStickerStruct.adOwnerId) + protoAdapter.encodedSizeWithTag(3, commerceStickerStruct.adOwnerName) + protoAdapter.encodedSizeWithTag(4, commerceStickerStruct.detailDesc) + protoAdapter.encodedSizeWithTag(5, commerceStickerStruct.detailLetters) + protoAdapter.encodedSizeWithTag(6, commerceStickerStruct.detailOpenUrl) + protoAdapter.encodedSizeWithTag(7, commerceStickerStruct.detailWebUrl) + protoAdapter.encodedSizeWithTag(8, commerceStickerStruct.detailWebUrlTitle) + protoAdapter.encodedSizeWithTag(9, commerceStickerStruct.screenDesc) + ProtoAdapter.BOOL.encodedSizeWithTag(10, Boolean.valueOf(commerceStickerStruct.screenSwitch));
            ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(11, commerceStickerStruct.publishIconUrl) + protoAdapter.encodedSizeWithTag(12, commerceStickerStruct.publishLetters) + protoAdapter.encodedSizeWithTag(13, commerceStickerStruct.publishOpenUrl) + protoAdapter.encodedSizeWithTag(14, commerceStickerStruct.publishWebUrl) + protoAdapter.encodedSizeWithTag(15, commerceStickerStruct.publishWebUrlTitle) + protoAdapter.encodedSizeWithTag(16, commerceStickerStruct.musicId) + protoAdapter.encodedSizeWithTag(17, commerceStickerStruct.challengeId) + protoAdapter2.encodedSizeWithTag(18, commerceStickerStruct.screenIcon) + ProtoAdapter.INT64.encodedSizeWithTag(19, Long.valueOf(commerceStickerStruct.expireTime)) + CommerceStickerUnlockStruct.ADAPTER.encodedSizeWithTag(20, commerceStickerStruct.unlockInfo) + commerceStickerStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CommerceStickerStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.ad_owner_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.ad_owner_name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.detail_desc(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.detail_letters(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.detail_open_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.detail_web_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.detail_web_url_title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.screen_desc(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 10:
                            builder.screen_switch(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 11:
                            builder.publish_icon_url(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 12:
                            builder.publish_letters(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 13:
                            builder.publish_open_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 14:
                            builder.publish_web_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 15:
                            builder.publish_web_url_title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 16:
                            builder.music_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                            builder.challenge_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 18:
                            builder.screen_icon(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 19:
                            builder.expire_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 20:
                            builder.unlock_info(CommerceStickerUnlockStruct.ADAPTER.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CommerceStickerStruct commerceStickerStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, commerceStickerStruct.id);
            protoAdapter.encodeWithTag(protoWriter, 2, commerceStickerStruct.adOwnerId);
            protoAdapter.encodeWithTag(protoWriter, 3, commerceStickerStruct.adOwnerName);
            protoAdapter.encodeWithTag(protoWriter, 4, commerceStickerStruct.detailDesc);
            protoAdapter.encodeWithTag(protoWriter, 5, commerceStickerStruct.detailLetters);
            protoAdapter.encodeWithTag(protoWriter, 6, commerceStickerStruct.detailOpenUrl);
            protoAdapter.encodeWithTag(protoWriter, 7, commerceStickerStruct.detailWebUrl);
            protoAdapter.encodeWithTag(protoWriter, 8, commerceStickerStruct.detailWebUrlTitle);
            protoAdapter.encodeWithTag(protoWriter, 9, commerceStickerStruct.screenDesc);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 10, Boolean.valueOf(commerceStickerStruct.screenSwitch));
            ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
            protoAdapter2.encodeWithTag(protoWriter, 11, commerceStickerStruct.publishIconUrl);
            protoAdapter.encodeWithTag(protoWriter, 12, commerceStickerStruct.publishLetters);
            protoAdapter.encodeWithTag(protoWriter, 13, commerceStickerStruct.publishOpenUrl);
            protoAdapter.encodeWithTag(protoWriter, 14, commerceStickerStruct.publishWebUrl);
            protoAdapter.encodeWithTag(protoWriter, 15, commerceStickerStruct.publishWebUrlTitle);
            protoAdapter.encodeWithTag(protoWriter, 16, commerceStickerStruct.musicId);
            protoAdapter.encodeWithTag(protoWriter, 17, commerceStickerStruct.challengeId);
            protoAdapter2.encodeWithTag(protoWriter, 18, commerceStickerStruct.screenIcon);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 19, Long.valueOf(commerceStickerStruct.expireTime));
            CommerceStickerUnlockStruct.ADAPTER.encodeWithTag(protoWriter, 20, commerceStickerStruct.unlockInfo);
            protoWriter.writeBytes(commerceStickerStruct.unknownFields());
        }
    }

    public CommerceStickerStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<CommerceStickerStruct, Builder> {
        public String ad_owner_id;
        public String ad_owner_name;
        public String challenge_id;
        public String detail_desc;
        public String detail_letters;
        public String detail_open_url;
        public String detail_web_url;
        public String detail_web_url_title;
        public long expire_time;
        public String id;
        public String music_id;
        public UrlModel publish_icon_url;
        public String publish_letters;
        public String publish_open_url;
        public String publish_web_url;
        public String publish_web_url_title;
        public String screen_desc;
        public UrlModel screen_icon;
        public boolean screen_switch;
        public CommerceStickerUnlockStruct unlock_info;

        @Override // com.squareup.wire.Message.Builder
        public CommerceStickerStruct build() {
            return new CommerceStickerStruct(this, buildUnknownFields());
        }

        public Builder ad_owner_id(String str) {
            this.ad_owner_id = str;
            return this;
        }

        public Builder ad_owner_name(String str) {
            this.ad_owner_name = str;
            return this;
        }

        public Builder challenge_id(String str) {
            this.challenge_id = str;
            return this;
        }

        public Builder detail_desc(String str) {
            this.detail_desc = str;
            return this;
        }

        public Builder detail_letters(String str) {
            this.detail_letters = str;
            return this;
        }

        public Builder detail_open_url(String str) {
            this.detail_open_url = str;
            return this;
        }

        public Builder detail_web_url(String str) {
            this.detail_web_url = str;
            return this;
        }

        public Builder detail_web_url_title(String str) {
            this.detail_web_url_title = str;
            return this;
        }

        public Builder id(String str) {
            this.id = str;
            return this;
        }

        public Builder music_id(String str) {
            this.music_id = str;
            return this;
        }

        public Builder publish_icon_url(UrlModel urlModel) {
            this.publish_icon_url = urlModel;
            return this;
        }

        public Builder publish_letters(String str) {
            this.publish_letters = str;
            return this;
        }

        public Builder publish_open_url(String str) {
            this.publish_open_url = str;
            return this;
        }

        public Builder publish_web_url(String str) {
            this.publish_web_url = str;
            return this;
        }

        public Builder publish_web_url_title(String str) {
            this.publish_web_url_title = str;
            return this;
        }

        public Builder screen_desc(String str) {
            this.screen_desc = str;
            return this;
        }

        public Builder screen_icon(UrlModel urlModel) {
            this.screen_icon = urlModel;
            return this;
        }

        public Builder unlock_info(CommerceStickerUnlockStruct commerceStickerUnlockStruct) {
            this.unlock_info = commerceStickerUnlockStruct;
            return this;
        }

        public Builder expire_time(Long l) {
            if (l == null) {
                return this;
            }
            this.expire_time = l.longValue();
            return this;
        }

        public Builder screen_switch(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.screen_switch = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.id = this.id;
        builder.ad_owner_id = this.adOwnerId;
        builder.ad_owner_name = this.adOwnerName;
        builder.detail_desc = this.detailDesc;
        builder.detail_letters = this.detailLetters;
        builder.detail_open_url = this.detailOpenUrl;
        builder.detail_web_url = this.detailWebUrl;
        builder.detail_web_url_title = this.detailWebUrlTitle;
        builder.screen_desc = this.screenDesc;
        builder.screen_switch = this.screenSwitch;
        builder.publish_icon_url = this.publishIconUrl;
        builder.publish_letters = this.publishLetters;
        builder.publish_open_url = this.publishOpenUrl;
        builder.publish_web_url = this.publishWebUrl;
        builder.publish_web_url_title = this.publishWebUrlTitle;
        builder.music_id = this.musicId;
        builder.challenge_id = this.challengeId;
        builder.screen_icon = this.screenIcon;
        builder.expire_time = this.expireTime;
        builder.unlock_info = this.unlockInfo;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.id, this.adOwnerId, this.adOwnerName, this.detailDesc, this.detailLetters, this.detailOpenUrl, this.detailWebUrl, this.detailWebUrlTitle, this.screenDesc, Boolean.valueOf(this.screenSwitch), this.publishIconUrl, this.publishLetters, this.publishOpenUrl, this.publishWebUrl, this.publishWebUrlTitle, this.musicId, this.challengeId, this.screenIcon, Long.valueOf(this.expireTime), this.unlockInfo);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.id != null) {
            sb.append(", id=");
            sb.append(this.id);
        }
        if (this.adOwnerId != null) {
            sb.append(", ad_owner_id=");
            sb.append(this.adOwnerId);
        }
        if (this.adOwnerName != null) {
            sb.append(", ad_owner_name=");
            sb.append(this.adOwnerName);
        }
        if (this.detailDesc != null) {
            sb.append(", detail_desc=");
            sb.append(this.detailDesc);
        }
        if (this.detailLetters != null) {
            sb.append(", detail_letters=");
            sb.append(this.detailLetters);
        }
        if (this.detailOpenUrl != null) {
            sb.append(", detail_open_url=");
            sb.append(this.detailOpenUrl);
        }
        if (this.detailWebUrl != null) {
            sb.append(", detail_web_url=");
            sb.append(this.detailWebUrl);
        }
        if (this.detailWebUrlTitle != null) {
            sb.append(", detail_web_url_title=");
            sb.append(this.detailWebUrlTitle);
        }
        if (this.screenDesc != null) {
            sb.append(", screen_desc=");
            sb.append(this.screenDesc);
        }
        sb.append(", screen_switch=");
        sb.append(this.screenSwitch);
        if (this.publishIconUrl != null) {
            sb.append(", publish_icon_url=");
            sb.append(this.publishIconUrl);
        }
        if (this.publishLetters != null) {
            sb.append(", publish_letters=");
            sb.append(this.publishLetters);
        }
        if (this.publishOpenUrl != null) {
            sb.append(", publish_open_url=");
            sb.append(this.publishOpenUrl);
        }
        if (this.publishWebUrl != null) {
            sb.append(", publish_web_url=");
            sb.append(this.publishWebUrl);
        }
        if (this.publishWebUrlTitle != null) {
            sb.append(", publish_web_url_title=");
            sb.append(this.publishWebUrlTitle);
        }
        if (this.musicId != null) {
            sb.append(", music_id=");
            sb.append(this.musicId);
        }
        if (this.challengeId != null) {
            sb.append(", challenge_id=");
            sb.append(this.challengeId);
        }
        if (this.screenIcon != null) {
            sb.append(", screen_icon=");
            sb.append(this.screenIcon);
        }
        sb.append(", expire_time=");
        sb.append(this.expireTime);
        if (this.unlockInfo != null) {
            sb.append(", unlock_info=");
            sb.append(this.unlockInfo);
        }
        sb.replace(0, 2, "CommerceStickerStruct{");
        sb.append('}');
        return sb.toString();
    }

    public CommerceStickerStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        this.id = parcel.readString();
        this.adOwnerId = parcel.readString();
        this.adOwnerName = parcel.readString();
        this.detailDesc = parcel.readString();
        this.detailLetters = parcel.readString();
        this.detailOpenUrl = parcel.readString();
        this.detailWebUrl = parcel.readString();
        this.detailWebUrlTitle = parcel.readString();
        this.screenDesc = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.screenSwitch = z;
        this.publishIconUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.publishLetters = parcel.readString();
        this.publishOpenUrl = parcel.readString();
        this.publishWebUrl = parcel.readString();
        this.publishWebUrlTitle = parcel.readString();
        this.musicId = parcel.readString();
        this.challengeId = parcel.readString();
        this.screenIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.expireTime = parcel.readLong();
        this.unlockInfo = (CommerceStickerUnlockStruct) parcel.readParcelable(CommerceStickerUnlockStruct.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CommerceStickerStruct)) {
            return false;
        }
        CommerceStickerStruct commerceStickerStruct = (CommerceStickerStruct) obj;
        if (unknownFields().equals(commerceStickerStruct.unknownFields()) && Internal.equals(this.id, commerceStickerStruct.id) && Internal.equals(this.adOwnerId, commerceStickerStruct.adOwnerId) && Internal.equals(this.adOwnerName, commerceStickerStruct.adOwnerName) && Internal.equals(this.detailDesc, commerceStickerStruct.detailDesc) && Internal.equals(this.detailLetters, commerceStickerStruct.detailLetters) && Internal.equals(this.detailOpenUrl, commerceStickerStruct.detailOpenUrl) && Internal.equals(this.detailWebUrl, commerceStickerStruct.detailWebUrl) && Internal.equals(this.detailWebUrlTitle, commerceStickerStruct.detailWebUrlTitle) && Internal.equals(this.screenDesc, commerceStickerStruct.screenDesc) && Internal.equals(Boolean.valueOf(this.screenSwitch), Boolean.valueOf(commerceStickerStruct.screenSwitch)) && Internal.equals(this.publishIconUrl, commerceStickerStruct.publishIconUrl) && Internal.equals(this.publishLetters, commerceStickerStruct.publishLetters) && Internal.equals(this.publishOpenUrl, commerceStickerStruct.publishOpenUrl) && Internal.equals(this.publishWebUrl, commerceStickerStruct.publishWebUrl) && Internal.equals(this.publishWebUrlTitle, commerceStickerStruct.publishWebUrlTitle) && Internal.equals(this.musicId, commerceStickerStruct.musicId) && Internal.equals(this.challengeId, commerceStickerStruct.challengeId) && Internal.equals(this.screenIcon, commerceStickerStruct.screenIcon) && Internal.equals(Long.valueOf(this.expireTime), Long.valueOf(commerceStickerStruct.expireTime)) && Internal.equals(this.unlockInfo, commerceStickerStruct.unlockInfo)) {
            return true;
        }
        return false;
    }

    public CommerceStickerStruct(Builder builder, ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = builder.id;
        this.adOwnerId = builder.ad_owner_id;
        this.adOwnerName = builder.ad_owner_name;
        this.detailDesc = builder.detail_desc;
        this.detailLetters = builder.detail_letters;
        this.detailOpenUrl = builder.detail_open_url;
        this.detailWebUrl = builder.detail_web_url;
        this.detailWebUrlTitle = builder.detail_web_url_title;
        this.screenDesc = builder.screen_desc;
        this.screenSwitch = builder.screen_switch;
        this.publishIconUrl = builder.publish_icon_url;
        this.publishLetters = builder.publish_letters;
        this.publishOpenUrl = builder.publish_open_url;
        this.publishWebUrl = builder.publish_web_url;
        this.publishWebUrlTitle = builder.publish_web_url_title;
        this.musicId = builder.music_id;
        this.challengeId = builder.challenge_id;
        this.screenIcon = builder.screen_icon;
        this.expireTime = builder.expire_time;
        this.unlockInfo = builder.unlock_info;
    }
}
