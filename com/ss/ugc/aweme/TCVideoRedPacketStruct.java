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
public final class TCVideoRedPacketStruct extends Message<TCVideoRedPacketStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("coupon_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String couponId;

    @SerializedName("first_show_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String firstShowTime;

    @SerializedName("is_visible")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public boolean isVisible;

    @SerializedName("scope")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public int scope;

    @SerializedName("video_red_packet_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String videoRedPacketId;

    @SerializedName("video_red_packet_order_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String videoRedPacketOrderId;

    @SerializedName("video_red_packet_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public int videoRedPacketType;

    @SerializedName("video_red_packet_uri")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String videoRedPacketUri;

    @SerializedName("video_red_packet_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String videoRedPacketUrl;
    public static final Parcelable.Creator<TCVideoRedPacketStruct> CREATOR = new C445510HSg(TCVideoRedPacketStruct.class);
    public static final ProtoAdapter<TCVideoRedPacketStruct> ADAPTER = new ProtoAdapter_TCVideoRedPacketStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.videoRedPacketUri);
        parcel.writeString(this.videoRedPacketUrl);
        parcel.writeString(this.videoRedPacketId);
        parcel.writeString(this.videoRedPacketOrderId);
        parcel.writeString(this.firstShowTime);
        parcel.writeInt(this.videoRedPacketType);
        parcel.writeString(this.couponId);
        parcel.writeInt(this.scope);
        parcel.writeByte(this.isVisible ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_TCVideoRedPacketStruct extends ProtoAdapter<TCVideoRedPacketStruct> {
        public ProtoAdapter_TCVideoRedPacketStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, TCVideoRedPacketStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(TCVideoRedPacketStruct tCVideoRedPacketStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, tCVideoRedPacketStruct.videoRedPacketUri) + protoAdapter.encodedSizeWithTag(2, tCVideoRedPacketStruct.videoRedPacketUrl) + protoAdapter.encodedSizeWithTag(3, tCVideoRedPacketStruct.videoRedPacketId) + protoAdapter.encodedSizeWithTag(4, tCVideoRedPacketStruct.videoRedPacketOrderId) + protoAdapter.encodedSizeWithTag(5, tCVideoRedPacketStruct.firstShowTime);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(6, Integer.valueOf(tCVideoRedPacketStruct.videoRedPacketType)) + protoAdapter.encodedSizeWithTag(7, tCVideoRedPacketStruct.couponId) + protoAdapter2.encodedSizeWithTag(8, Integer.valueOf(tCVideoRedPacketStruct.scope)) + ProtoAdapter.BOOL.encodedSizeWithTag(9, Boolean.valueOf(tCVideoRedPacketStruct.isVisible)) + tCVideoRedPacketStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public TCVideoRedPacketStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.video_red_packet_uri(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.video_red_packet_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.video_red_packet_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.video_red_packet_order_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.first_show_time(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.video_red_packet_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.coupon_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.scope(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 9:
                            builder.is_visible(ProtoAdapter.BOOL.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, TCVideoRedPacketStruct tCVideoRedPacketStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, tCVideoRedPacketStruct.videoRedPacketUri);
            protoAdapter.encodeWithTag(protoWriter, 2, tCVideoRedPacketStruct.videoRedPacketUrl);
            protoAdapter.encodeWithTag(protoWriter, 3, tCVideoRedPacketStruct.videoRedPacketId);
            protoAdapter.encodeWithTag(protoWriter, 4, tCVideoRedPacketStruct.videoRedPacketOrderId);
            protoAdapter.encodeWithTag(protoWriter, 5, tCVideoRedPacketStruct.firstShowTime);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 6, Integer.valueOf(tCVideoRedPacketStruct.videoRedPacketType));
            protoAdapter.encodeWithTag(protoWriter, 7, tCVideoRedPacketStruct.couponId);
            protoAdapter2.encodeWithTag(protoWriter, 8, Integer.valueOf(tCVideoRedPacketStruct.scope));
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 9, Boolean.valueOf(tCVideoRedPacketStruct.isVisible));
            protoWriter.writeBytes(tCVideoRedPacketStruct.unknownFields());
        }
    }

    public TCVideoRedPacketStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<TCVideoRedPacketStruct, Builder> {
        public String coupon_id;
        public String first_show_time;
        public boolean is_visible;
        public int scope;
        public String video_red_packet_id;
        public String video_red_packet_order_id;
        public int video_red_packet_type;
        public String video_red_packet_uri;
        public String video_red_packet_url;

        @Override // com.squareup.wire.Message.Builder
        public TCVideoRedPacketStruct build() {
            return new TCVideoRedPacketStruct(this.video_red_packet_uri, this.video_red_packet_url, this.video_red_packet_id, this.video_red_packet_order_id, this.first_show_time, Integer.valueOf(this.video_red_packet_type), this.coupon_id, Integer.valueOf(this.scope), Boolean.valueOf(this.is_visible), buildUnknownFields());
        }

        public Builder coupon_id(String str) {
            this.coupon_id = str;
            return this;
        }

        public Builder first_show_time(String str) {
            this.first_show_time = str;
            return this;
        }

        public Builder video_red_packet_id(String str) {
            this.video_red_packet_id = str;
            return this;
        }

        public Builder video_red_packet_order_id(String str) {
            this.video_red_packet_order_id = str;
            return this;
        }

        public Builder video_red_packet_uri(String str) {
            this.video_red_packet_uri = str;
            return this;
        }

        public Builder video_red_packet_url(String str) {
            this.video_red_packet_url = str;
            return this;
        }

        public Builder is_visible(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_visible = bool.booleanValue();
            return this;
        }

        public Builder scope(Integer num) {
            if (num == null) {
                return this;
            }
            this.scope = num.intValue();
            return this;
        }

        public Builder video_red_packet_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.video_red_packet_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.video_red_packet_uri = this.videoRedPacketUri;
        builder.video_red_packet_url = this.videoRedPacketUrl;
        builder.video_red_packet_id = this.videoRedPacketId;
        builder.video_red_packet_order_id = this.videoRedPacketOrderId;
        builder.first_show_time = this.firstShowTime;
        builder.video_red_packet_type = this.videoRedPacketType;
        builder.coupon_id = this.couponId;
        builder.scope = this.scope;
        builder.is_visible = this.isVisible;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.videoRedPacketUri, this.videoRedPacketUrl, this.videoRedPacketId, this.videoRedPacketOrderId, this.firstShowTime, Integer.valueOf(this.videoRedPacketType), this.couponId, Integer.valueOf(this.scope), Boolean.valueOf(this.isVisible));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.videoRedPacketUri != null) {
            sb.append(", video_red_packet_uri=");
            sb.append(this.videoRedPacketUri);
        }
        if (this.videoRedPacketUrl != null) {
            sb.append(", video_red_packet_url=");
            sb.append(this.videoRedPacketUrl);
        }
        if (this.videoRedPacketId != null) {
            sb.append(", video_red_packet_id=");
            sb.append(this.videoRedPacketId);
        }
        if (this.videoRedPacketOrderId != null) {
            sb.append(", video_red_packet_order_id=");
            sb.append(this.videoRedPacketOrderId);
        }
        if (this.firstShowTime != null) {
            sb.append(", first_show_time=");
            sb.append(this.firstShowTime);
        }
        sb.append(", video_red_packet_type=");
        sb.append(this.videoRedPacketType);
        if (this.couponId != null) {
            sb.append(", coupon_id=");
            sb.append(this.couponId);
        }
        sb.append(", scope=");
        sb.append(this.scope);
        sb.append(", is_visible=");
        sb.append(this.isVisible);
        sb.replace(0, 2, "TCVideoRedPacketStruct{");
        sb.append('}');
        return sb.toString();
    }

    public TCVideoRedPacketStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        this.videoRedPacketUri = parcel.readString();
        this.videoRedPacketUrl = parcel.readString();
        this.videoRedPacketId = parcel.readString();
        this.videoRedPacketOrderId = parcel.readString();
        this.firstShowTime = parcel.readString();
        this.videoRedPacketType = parcel.readInt();
        this.couponId = parcel.readString();
        this.scope = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isVisible = z;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TCVideoRedPacketStruct)) {
            return false;
        }
        TCVideoRedPacketStruct tCVideoRedPacketStruct = (TCVideoRedPacketStruct) obj;
        if (unknownFields().equals(tCVideoRedPacketStruct.unknownFields()) && Internal.equals(this.videoRedPacketUri, tCVideoRedPacketStruct.videoRedPacketUri) && Internal.equals(this.videoRedPacketUrl, tCVideoRedPacketStruct.videoRedPacketUrl) && Internal.equals(this.videoRedPacketId, tCVideoRedPacketStruct.videoRedPacketId) && Internal.equals(this.videoRedPacketOrderId, tCVideoRedPacketStruct.videoRedPacketOrderId) && Internal.equals(this.firstShowTime, tCVideoRedPacketStruct.firstShowTime) && Internal.equals(Integer.valueOf(this.videoRedPacketType), Integer.valueOf(tCVideoRedPacketStruct.videoRedPacketType)) && Internal.equals(this.couponId, tCVideoRedPacketStruct.couponId) && Internal.equals(Integer.valueOf(this.scope), Integer.valueOf(tCVideoRedPacketStruct.scope)) && Internal.equals(Boolean.valueOf(this.isVisible), Boolean.valueOf(tCVideoRedPacketStruct.isVisible))) {
            return true;
        }
        return false;
    }

    public TCVideoRedPacketStruct(String str, String str2, String str3, String str4, String str5, Integer num, String str6, Integer num2, Boolean bool) {
        this(str, str2, str3, str4, str5, num, str6, num2, bool, ByteString.EMPTY);
    }

    public TCVideoRedPacketStruct(String str, String str2, String str3, String str4, String str5, Integer num, String str6, Integer num2, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.videoRedPacketUri = str;
        this.videoRedPacketUrl = str2;
        this.videoRedPacketId = str3;
        this.videoRedPacketOrderId = str4;
        this.firstShowTime = str5;
        this.videoRedPacketType = num.intValue();
        this.couponId = str6;
        this.scope = num2.intValue();
        this.isVisible = bool.booleanValue();
    }
}
