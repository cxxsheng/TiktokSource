package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class ContentChargeStruct extends Message<ContentChargeStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("disable_auto_open_pay_page")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public boolean disableAutoOpenPayPage;

    @SerializedName("expire_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public long expireTime;

    @SerializedName("has_paid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public boolean hasPaid;

    @SerializedName("has_right_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String hasRightText;

    @SerializedName("is_charge_content")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean isChargeContent;

    @SerializedName("is_delivery")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public boolean isDelivery;

    @SerializedName("is_device_over")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public boolean isDeviceOver;

    @SerializedName("is_subscribe_content")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public boolean isSubscribeContent;

    @SerializedName("mask_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public String maskText;

    @SerializedName("no_right_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public String noRightText;

    @SerializedName("preview_config")
    @WireField(adapter = "com.ss.ugc.aweme.PreviewConfig#ADAPTER", tag = 3)
    public PreviewConfig previewConfig;

    @SerializedName("subscribe_member_free_tag")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public long subscribeMemberFreeTag;

    @SerializedName("use_demotion")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public boolean useDemotion;
    public static final Parcelable.Creator<ContentChargeStruct> CREATOR = new C445510HSg(ContentChargeStruct.class);
    public static final ProtoAdapter<ContentChargeStruct> ADAPTER = new ProtoAdapter_ContentChargeStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.isChargeContent ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hasPaid ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.previewConfig, i);
        parcel.writeByte(this.isDeviceOver ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.useDemotion ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.expireTime);
        parcel.writeByte(this.isSubscribeContent ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isDelivery ? (byte) 1 : (byte) 0);
        parcel.writeString(this.hasRightText);
        parcel.writeByte(this.disableAutoOpenPayPage ? (byte) 1 : (byte) 0);
        parcel.writeString(this.noRightText);
        parcel.writeString(this.maskText);
        parcel.writeLong(this.subscribeMemberFreeTag);
    }

    public static final class ProtoAdapter_ContentChargeStruct extends ProtoAdapter<ContentChargeStruct> {
        public ProtoAdapter_ContentChargeStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ContentChargeStruct.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ContentChargeStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.is_charge_content(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 2:
                            builder.has_paid(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 3:
                            builder.preview_config(PreviewConfig.ADAPTER.decode(protoReader));
                            break;
                        case 4:
                            builder.is_device_over(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 5:
                            builder.use_demotion(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 6:
                            builder.expire_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.is_subscribe_content(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 8:
                            builder.is_delivery(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 9:
                            builder.has_right_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 10:
                            builder.disable_auto_open_pay_page(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 11:
                            builder.no_right_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 12:
                            builder.mask_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 13:
                            builder.subscribe_member_free_tag(ProtoAdapter.INT64.decode(protoReader));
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
        public int encodedSize(ContentChargeStruct contentChargeStruct) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Boolean.valueOf(contentChargeStruct.isChargeContent)) + protoAdapter.encodedSizeWithTag(2, Boolean.valueOf(contentChargeStruct.hasPaid)) + PreviewConfig.ADAPTER.encodedSizeWithTag(3, contentChargeStruct.previewConfig) + protoAdapter.encodedSizeWithTag(4, Boolean.valueOf(contentChargeStruct.isDeviceOver)) + protoAdapter.encodedSizeWithTag(5, Boolean.valueOf(contentChargeStruct.useDemotion));
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(6, Long.valueOf(contentChargeStruct.expireTime)) + protoAdapter.encodedSizeWithTag(7, Boolean.valueOf(contentChargeStruct.isSubscribeContent)) + protoAdapter.encodedSizeWithTag(8, Boolean.valueOf(contentChargeStruct.isDelivery));
            ProtoAdapter<String> protoAdapter3 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(9, contentChargeStruct.hasRightText) + protoAdapter.encodedSizeWithTag(10, Boolean.valueOf(contentChargeStruct.disableAutoOpenPayPage)) + protoAdapter3.encodedSizeWithTag(11, contentChargeStruct.noRightText) + protoAdapter3.encodedSizeWithTag(12, contentChargeStruct.maskText) + protoAdapter2.encodedSizeWithTag(13, Long.valueOf(contentChargeStruct.subscribeMemberFreeTag)) + contentChargeStruct.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ContentChargeStruct contentChargeStruct) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            protoAdapter.encodeWithTag(protoWriter, 1, Boolean.valueOf(contentChargeStruct.isChargeContent));
            protoAdapter.encodeWithTag(protoWriter, 2, Boolean.valueOf(contentChargeStruct.hasPaid));
            PreviewConfig.ADAPTER.encodeWithTag(protoWriter, 3, contentChargeStruct.previewConfig);
            protoAdapter.encodeWithTag(protoWriter, 4, Boolean.valueOf(contentChargeStruct.isDeviceOver));
            protoAdapter.encodeWithTag(protoWriter, 5, Boolean.valueOf(contentChargeStruct.useDemotion));
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 6, Long.valueOf(contentChargeStruct.expireTime));
            protoAdapter.encodeWithTag(protoWriter, 7, Boolean.valueOf(contentChargeStruct.isSubscribeContent));
            protoAdapter.encodeWithTag(protoWriter, 8, Boolean.valueOf(contentChargeStruct.isDelivery));
            ProtoAdapter<String> protoAdapter3 = ProtoAdapter.STRING;
            protoAdapter3.encodeWithTag(protoWriter, 9, contentChargeStruct.hasRightText);
            protoAdapter.encodeWithTag(protoWriter, 10, Boolean.valueOf(contentChargeStruct.disableAutoOpenPayPage));
            protoAdapter3.encodeWithTag(protoWriter, 11, contentChargeStruct.noRightText);
            protoAdapter3.encodeWithTag(protoWriter, 12, contentChargeStruct.maskText);
            protoAdapter2.encodeWithTag(protoWriter, 13, Long.valueOf(contentChargeStruct.subscribeMemberFreeTag));
            protoWriter.writeBytes(contentChargeStruct.unknownFields());
        }
    }

    public ContentChargeStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ContentChargeStruct, Builder> {
        public boolean disable_auto_open_pay_page;
        public long expire_time;
        public boolean has_paid;
        public String has_right_text;
        public boolean is_charge_content;
        public boolean is_delivery;
        public boolean is_device_over;
        public boolean is_subscribe_content;
        public String mask_text;
        public String no_right_text;
        public PreviewConfig preview_config;
        public long subscribe_member_free_tag;
        public boolean use_demotion;

        @Override // com.squareup.wire.Message.Builder
        public ContentChargeStruct build() {
            return new ContentChargeStruct(Boolean.valueOf(this.is_charge_content), Boolean.valueOf(this.has_paid), this.preview_config, Boolean.valueOf(this.is_device_over), Boolean.valueOf(this.use_demotion), Long.valueOf(this.expire_time), Boolean.valueOf(this.is_subscribe_content), Boolean.valueOf(this.is_delivery), this.has_right_text, Boolean.valueOf(this.disable_auto_open_pay_page), this.no_right_text, this.mask_text, Long.valueOf(this.subscribe_member_free_tag), buildUnknownFields());
        }

        public Builder has_right_text(String str) {
            this.has_right_text = str;
            return this;
        }

        public Builder mask_text(String str) {
            this.mask_text = str;
            return this;
        }

        public Builder no_right_text(String str) {
            this.no_right_text = str;
            return this;
        }

        public Builder preview_config(PreviewConfig previewConfig) {
            this.preview_config = previewConfig;
            return this;
        }

        public Builder disable_auto_open_pay_page(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.disable_auto_open_pay_page = bool.booleanValue();
            return this;
        }

        public Builder expire_time(Long l) {
            if (l == null) {
                return this;
            }
            this.expire_time = l.longValue();
            return this;
        }

        public Builder has_paid(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.has_paid = bool.booleanValue();
            return this;
        }

        public Builder is_charge_content(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_charge_content = bool.booleanValue();
            return this;
        }

        public Builder is_delivery(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_delivery = bool.booleanValue();
            return this;
        }

        public Builder is_device_over(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_device_over = bool.booleanValue();
            return this;
        }

        public Builder is_subscribe_content(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_subscribe_content = bool.booleanValue();
            return this;
        }

        public Builder subscribe_member_free_tag(Long l) {
            if (l == null) {
                return this;
            }
            this.subscribe_member_free_tag = l.longValue();
            return this;
        }

        public Builder use_demotion(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.use_demotion = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.is_charge_content = this.isChargeContent;
        builder.has_paid = this.hasPaid;
        builder.preview_config = this.previewConfig;
        builder.is_device_over = this.isDeviceOver;
        builder.use_demotion = this.useDemotion;
        builder.expire_time = this.expireTime;
        builder.is_subscribe_content = this.isSubscribeContent;
        builder.is_delivery = this.isDelivery;
        builder.has_right_text = this.hasRightText;
        builder.disable_auto_open_pay_page = this.disableAutoOpenPayPage;
        builder.no_right_text = this.noRightText;
        builder.mask_text = this.maskText;
        builder.subscribe_member_free_tag = this.subscribeMemberFreeTag;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.isChargeContent), Boolean.valueOf(this.hasPaid), this.previewConfig, Boolean.valueOf(this.isDeviceOver), Boolean.valueOf(this.useDemotion), Long.valueOf(this.expireTime), Boolean.valueOf(this.isSubscribeContent), Boolean.valueOf(this.isDelivery), this.hasRightText, Boolean.valueOf(this.disableAutoOpenPayPage), this.noRightText, this.maskText, Long.valueOf(this.subscribeMemberFreeTag));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", is_charge_content=");
        sb.append(this.isChargeContent);
        sb.append(", has_paid=");
        sb.append(this.hasPaid);
        if (this.previewConfig != null) {
            sb.append(", preview_config=");
            sb.append(this.previewConfig);
        }
        sb.append(", is_device_over=");
        sb.append(this.isDeviceOver);
        sb.append(", use_demotion=");
        sb.append(this.useDemotion);
        sb.append(", expire_time=");
        sb.append(this.expireTime);
        sb.append(", is_subscribe_content=");
        sb.append(this.isSubscribeContent);
        sb.append(", is_delivery=");
        sb.append(this.isDelivery);
        if (this.hasRightText != null) {
            sb.append(", has_right_text=");
            sb.append(this.hasRightText);
        }
        sb.append(", disable_auto_open_pay_page=");
        sb.append(this.disableAutoOpenPayPage);
        if (this.noRightText != null) {
            sb.append(", no_right_text=");
            sb.append(this.noRightText);
        }
        if (this.maskText != null) {
            sb.append(", mask_text=");
            sb.append(this.maskText);
        }
        sb.append(", subscribe_member_free_tag=");
        sb.append(this.subscribeMemberFreeTag);
        sb.replace(0, 2, "ContentChargeStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ContentChargeStruct(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isChargeContent = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.hasPaid = z2;
        this.previewConfig = (PreviewConfig) parcel.readParcelable(PreviewConfig.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.isDeviceOver = z3;
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.useDemotion = z4;
        this.expireTime = parcel.readLong();
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.isSubscribeContent = z5;
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.isDelivery = z6;
        this.hasRightText = parcel.readString();
        this.disableAutoOpenPayPage = parcel.readByte() != 0;
        this.noRightText = parcel.readString();
        this.maskText = parcel.readString();
        this.subscribeMemberFreeTag = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ContentChargeStruct)) {
            return false;
        }
        ContentChargeStruct contentChargeStruct = (ContentChargeStruct) obj;
        if (unknownFields().equals(contentChargeStruct.unknownFields()) && Internal.equals(Boolean.valueOf(this.isChargeContent), Boolean.valueOf(contentChargeStruct.isChargeContent)) && Internal.equals(Boolean.valueOf(this.hasPaid), Boolean.valueOf(contentChargeStruct.hasPaid)) && Internal.equals(this.previewConfig, contentChargeStruct.previewConfig) && Internal.equals(Boolean.valueOf(this.isDeviceOver), Boolean.valueOf(contentChargeStruct.isDeviceOver)) && Internal.equals(Boolean.valueOf(this.useDemotion), Boolean.valueOf(contentChargeStruct.useDemotion)) && Internal.equals(Long.valueOf(this.expireTime), Long.valueOf(contentChargeStruct.expireTime)) && Internal.equals(Boolean.valueOf(this.isSubscribeContent), Boolean.valueOf(contentChargeStruct.isSubscribeContent)) && Internal.equals(Boolean.valueOf(this.isDelivery), Boolean.valueOf(contentChargeStruct.isDelivery)) && Internal.equals(this.hasRightText, contentChargeStruct.hasRightText) && Internal.equals(Boolean.valueOf(this.disableAutoOpenPayPage), Boolean.valueOf(contentChargeStruct.disableAutoOpenPayPage)) && Internal.equals(this.noRightText, contentChargeStruct.noRightText) && Internal.equals(this.maskText, contentChargeStruct.maskText) && Internal.equals(Long.valueOf(this.subscribeMemberFreeTag), Long.valueOf(contentChargeStruct.subscribeMemberFreeTag))) {
            return true;
        }
        return false;
    }

    public ContentChargeStruct(Boolean bool, Boolean bool2, PreviewConfig previewConfig, Boolean bool3, Boolean bool4, Long l, Boolean bool5, Boolean bool6, String str, Boolean bool7, String str2, String str3, Long l2) {
        this(bool, bool2, previewConfig, bool3, bool4, l, bool5, bool6, str, bool7, str2, str3, l2, ByteString.EMPTY);
    }

    public ContentChargeStruct(Boolean bool, Boolean bool2, PreviewConfig previewConfig, Boolean bool3, Boolean bool4, Long l, Boolean bool5, Boolean bool6, String str, Boolean bool7, String str2, String str3, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.isChargeContent = bool.booleanValue();
        this.hasPaid = bool2.booleanValue();
        this.previewConfig = previewConfig;
        this.isDeviceOver = bool3.booleanValue();
        this.useDemotion = bool4.booleanValue();
        this.expireTime = l.longValue();
        this.isSubscribeContent = bool5.booleanValue();
        this.isDelivery = bool6.booleanValue();
        this.hasRightText = str;
        this.disableAutoOpenPayPage = bool7.booleanValue();
        this.noRightText = str2;
        this.maskText = str3;
        this.subscribeMemberFreeTag = l2.longValue();
    }
}
