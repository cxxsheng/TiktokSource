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

/* loaded from: classes37.dex */
public final class RapidRedPacketStruct extends Message<RapidRedPacketStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("alert_red_packet_second")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int alertRedPacketSecond;

    @SerializedName("pop_up_source")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String popUpSource;

    @SerializedName("red_packet_guide")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public boolean redPacketGuide;

    @SerializedName("top_red_packet")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean topRedPacket;

    @SerializedName("video_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public int videoType;

    @SerializedName("welfare_guide")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public boolean welfareGuide;

    @SerializedName("welfare_guide_info")
    @WireField(adapter = "com.ss.ugc.aweme.RapidPopWindowStruct#ADAPTER", tag = 5)
    public RapidPopWindowStruct welfareGuideInfo;
    public static final Parcelable.Creator<RapidRedPacketStruct> CREATOR = new C445510HSg(RapidRedPacketStruct.class);
    public static final ProtoAdapter<RapidRedPacketStruct> ADAPTER = new ProtoAdapter_RapidRedPacketStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.topRedPacket ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.alertRedPacketSecond);
        parcel.writeByte(this.redPacketGuide ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.welfareGuide ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.welfareGuideInfo, i);
        parcel.writeInt(this.videoType);
        parcel.writeString(this.popUpSource);
    }

    public static final class ProtoAdapter_RapidRedPacketStruct extends ProtoAdapter<RapidRedPacketStruct> {
        public ProtoAdapter_RapidRedPacketStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, RapidRedPacketStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RapidRedPacketStruct rapidRedPacketStruct) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Boolean.valueOf(rapidRedPacketStruct.topRedPacket));
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, Integer.valueOf(rapidRedPacketStruct.alertRedPacketSecond)) + protoAdapter.encodedSizeWithTag(3, Boolean.valueOf(rapidRedPacketStruct.redPacketGuide)) + protoAdapter.encodedSizeWithTag(4, Boolean.valueOf(rapidRedPacketStruct.welfareGuide)) + RapidPopWindowStruct.ADAPTER.encodedSizeWithTag(5, rapidRedPacketStruct.welfareGuideInfo) + protoAdapter2.encodedSizeWithTag(6, Integer.valueOf(rapidRedPacketStruct.videoType)) + ProtoAdapter.STRING.encodedSizeWithTag(7, rapidRedPacketStruct.popUpSource) + rapidRedPacketStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RapidRedPacketStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.top_red_packet(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 2:
                            builder.alert_red_packet_second(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.red_packet_guide(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 4:
                            builder.welfare_guide(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 5:
                            builder.welfare_guide_info(RapidPopWindowStruct.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.video_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.pop_up_source(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, RapidRedPacketStruct rapidRedPacketStruct) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            protoAdapter.encodeWithTag(protoWriter, 1, Boolean.valueOf(rapidRedPacketStruct.topRedPacket));
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 2, Integer.valueOf(rapidRedPacketStruct.alertRedPacketSecond));
            protoAdapter.encodeWithTag(protoWriter, 3, Boolean.valueOf(rapidRedPacketStruct.redPacketGuide));
            protoAdapter.encodeWithTag(protoWriter, 4, Boolean.valueOf(rapidRedPacketStruct.welfareGuide));
            RapidPopWindowStruct.ADAPTER.encodeWithTag(protoWriter, 5, rapidRedPacketStruct.welfareGuideInfo);
            protoAdapter2.encodeWithTag(protoWriter, 6, Integer.valueOf(rapidRedPacketStruct.videoType));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, rapidRedPacketStruct.popUpSource);
            protoWriter.writeBytes(rapidRedPacketStruct.unknownFields());
        }
    }

    public RapidRedPacketStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<RapidRedPacketStruct, Builder> {
        public int alert_red_packet_second;
        public String pop_up_source;
        public boolean red_packet_guide;
        public boolean top_red_packet;
        public int video_type;
        public boolean welfare_guide;
        public RapidPopWindowStruct welfare_guide_info;

        @Override // com.squareup.wire.Message.Builder
        public RapidRedPacketStruct build() {
            return new RapidRedPacketStruct(Boolean.valueOf(this.top_red_packet), Integer.valueOf(this.alert_red_packet_second), Boolean.valueOf(this.red_packet_guide), Boolean.valueOf(this.welfare_guide), this.welfare_guide_info, Integer.valueOf(this.video_type), this.pop_up_source, buildUnknownFields());
        }

        public Builder pop_up_source(String str) {
            this.pop_up_source = str;
            return this;
        }

        public Builder welfare_guide_info(RapidPopWindowStruct rapidPopWindowStruct) {
            this.welfare_guide_info = rapidPopWindowStruct;
            return this;
        }

        public Builder alert_red_packet_second(Integer num) {
            if (num == null) {
                return this;
            }
            this.alert_red_packet_second = num.intValue();
            return this;
        }

        public Builder red_packet_guide(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.red_packet_guide = bool.booleanValue();
            return this;
        }

        public Builder top_red_packet(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.top_red_packet = bool.booleanValue();
            return this;
        }

        public Builder video_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.video_type = num.intValue();
            return this;
        }

        public Builder welfare_guide(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.welfare_guide = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.top_red_packet = this.topRedPacket;
        builder.alert_red_packet_second = this.alertRedPacketSecond;
        builder.red_packet_guide = this.redPacketGuide;
        builder.welfare_guide = this.welfareGuide;
        builder.welfare_guide_info = this.welfareGuideInfo;
        builder.video_type = this.videoType;
        builder.pop_up_source = this.popUpSource;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.topRedPacket), Integer.valueOf(this.alertRedPacketSecond), Boolean.valueOf(this.redPacketGuide), Boolean.valueOf(this.welfareGuide), this.welfareGuideInfo, Integer.valueOf(this.videoType), this.popUpSource);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", top_red_packet=");
        sb.append(this.topRedPacket);
        sb.append(", alert_red_packet_second=");
        sb.append(this.alertRedPacketSecond);
        sb.append(", red_packet_guide=");
        sb.append(this.redPacketGuide);
        sb.append(", welfare_guide=");
        sb.append(this.welfareGuide);
        if (this.welfareGuideInfo != null) {
            sb.append(", welfare_guide_info=");
            sb.append(this.welfareGuideInfo);
        }
        sb.append(", video_type=");
        sb.append(this.videoType);
        if (this.popUpSource != null) {
            sb.append(", pop_up_source=");
            sb.append(this.popUpSource);
        }
        sb.replace(0, 2, "RapidRedPacketStruct{");
        sb.append('}');
        return sb.toString();
    }

    public RapidRedPacketStruct(Parcel parcel) {
        boolean z;
        boolean z2;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.topRedPacket = z;
        this.alertRedPacketSecond = parcel.readInt();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.redPacketGuide = z2;
        this.welfareGuide = parcel.readByte() != 0;
        this.welfareGuideInfo = (RapidPopWindowStruct) parcel.readParcelable(RapidPopWindowStruct.class.getClassLoader());
        this.videoType = parcel.readInt();
        this.popUpSource = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RapidRedPacketStruct)) {
            return false;
        }
        RapidRedPacketStruct rapidRedPacketStruct = (RapidRedPacketStruct) obj;
        if (unknownFields().equals(rapidRedPacketStruct.unknownFields()) && Internal.equals(Boolean.valueOf(this.topRedPacket), Boolean.valueOf(rapidRedPacketStruct.topRedPacket)) && Internal.equals(Integer.valueOf(this.alertRedPacketSecond), Integer.valueOf(rapidRedPacketStruct.alertRedPacketSecond)) && Internal.equals(Boolean.valueOf(this.redPacketGuide), Boolean.valueOf(rapidRedPacketStruct.redPacketGuide)) && Internal.equals(Boolean.valueOf(this.welfareGuide), Boolean.valueOf(rapidRedPacketStruct.welfareGuide)) && Internal.equals(this.welfareGuideInfo, rapidRedPacketStruct.welfareGuideInfo) && Internal.equals(Integer.valueOf(this.videoType), Integer.valueOf(rapidRedPacketStruct.videoType)) && Internal.equals(this.popUpSource, rapidRedPacketStruct.popUpSource)) {
            return true;
        }
        return false;
    }

    public RapidRedPacketStruct(Boolean bool, Integer num, Boolean bool2, Boolean bool3, RapidPopWindowStruct rapidPopWindowStruct, Integer num2, String str) {
        this(bool, num, bool2, bool3, rapidPopWindowStruct, num2, str, ByteString.EMPTY);
    }

    public RapidRedPacketStruct(Boolean bool, Integer num, Boolean bool2, Boolean bool3, RapidPopWindowStruct rapidPopWindowStruct, Integer num2, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.topRedPacket = bool.booleanValue();
        this.alertRedPacketSecond = num.intValue();
        this.redPacketGuide = bool2.booleanValue();
        this.welfareGuide = bool3.booleanValue();
        this.welfareGuideInfo = rapidPopWindowStruct;
        this.videoType = num2.intValue();
        this.popUpSource = str;
    }
}
