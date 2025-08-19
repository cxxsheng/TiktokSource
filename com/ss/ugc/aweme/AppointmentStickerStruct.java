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
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class AppointmentStickerStruct extends Message<AppointmentStickerStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("appointment_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String appointmentId;

    @SerializedName("appointment_status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int appointmentStatus;

    @SerializedName("appointment_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public long appointmentType;

    @SerializedName("button_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String buttonText;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String extra;

    @SerializedName("icon_img")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 6)
    public UrlModel iconImg;

    @SerializedName("online_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public long onlineTime;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String title;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int type;
    public static final Parcelable.Creator<AppointmentStickerStruct> CREATOR = new C445510HSg(AppointmentStickerStruct.class);
    public static final ProtoAdapter<AppointmentStickerStruct> ADAPTER = new ProtoAdapter_AppointmentStickerStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.appointmentId);
        parcel.writeString(this.title);
        parcel.writeInt(this.type);
        parcel.writeLong(this.onlineTime);
        parcel.writeInt(this.appointmentStatus);
        parcel.writeParcelable(this.iconImg, i);
        parcel.writeString(this.buttonText);
        parcel.writeLong(this.appointmentType);
        parcel.writeString(this.extra);
    }

    public static final class ProtoAdapter_AppointmentStickerStruct extends ProtoAdapter<AppointmentStickerStruct> {
        public ProtoAdapter_AppointmentStickerStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, AppointmentStickerStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AppointmentStickerStruct appointmentStickerStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, appointmentStickerStruct.appointmentId) + protoAdapter.encodedSizeWithTag(2, appointmentStickerStruct.title);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, Integer.valueOf(appointmentStickerStruct.type));
            ProtoAdapter<Long> protoAdapter3 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(4, Long.valueOf(appointmentStickerStruct.onlineTime)) + protoAdapter2.encodedSizeWithTag(5, Integer.valueOf(appointmentStickerStruct.appointmentStatus)) + UrlModel.ADAPTER.encodedSizeWithTag(6, appointmentStickerStruct.iconImg) + protoAdapter.encodedSizeWithTag(7, appointmentStickerStruct.buttonText) + protoAdapter3.encodedSizeWithTag(8, Long.valueOf(appointmentStickerStruct.appointmentType)) + protoAdapter.encodedSizeWithTag(9, appointmentStickerStruct.extra) + appointmentStickerStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AppointmentStickerStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.appointment_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.online_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.appointment_status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.icon_img(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 7:
                            builder.button_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.appointment_type(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 9:
                            builder.extra(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, AppointmentStickerStruct appointmentStickerStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, appointmentStickerStruct.appointmentId);
            protoAdapter.encodeWithTag(protoWriter, 2, appointmentStickerStruct.title);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 3, Integer.valueOf(appointmentStickerStruct.type));
            ProtoAdapter<Long> protoAdapter3 = ProtoAdapter.INT64;
            protoAdapter3.encodeWithTag(protoWriter, 4, Long.valueOf(appointmentStickerStruct.onlineTime));
            protoAdapter2.encodeWithTag(protoWriter, 5, Integer.valueOf(appointmentStickerStruct.appointmentStatus));
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 6, appointmentStickerStruct.iconImg);
            protoAdapter.encodeWithTag(protoWriter, 7, appointmentStickerStruct.buttonText);
            protoAdapter3.encodeWithTag(protoWriter, 8, Long.valueOf(appointmentStickerStruct.appointmentType));
            protoAdapter.encodeWithTag(protoWriter, 9, appointmentStickerStruct.extra);
            protoWriter.writeBytes(appointmentStickerStruct.unknownFields());
        }
    }

    public AppointmentStickerStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AppointmentStickerStruct, Builder> {
        public String appointment_id;
        public int appointment_status;
        public long appointment_type;
        public String button_text;
        public String extra;
        public UrlModel icon_img;
        public long online_time;
        public String title;
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public AppointmentStickerStruct build() {
            return new AppointmentStickerStruct(this.appointment_id, this.title, Integer.valueOf(this.type), Long.valueOf(this.online_time), Integer.valueOf(this.appointment_status), this.icon_img, this.button_text, Long.valueOf(this.appointment_type), this.extra, buildUnknownFields());
        }

        public Builder appointment_id(String str) {
            this.appointment_id = str;
            return this;
        }

        public Builder button_text(String str) {
            this.button_text = str;
            return this;
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder icon_img(UrlModel urlModel) {
            this.icon_img = urlModel;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder appointment_status(Integer num) {
            if (num == null) {
                return this;
            }
            this.appointment_status = num.intValue();
            return this;
        }

        public Builder appointment_type(Long l) {
            if (l == null) {
                return this;
            }
            this.appointment_type = l.longValue();
            return this;
        }

        public Builder online_time(Long l) {
            if (l == null) {
                return this;
            }
            this.online_time = l.longValue();
            return this;
        }

        public Builder type(Integer num) {
            if (num == null) {
                return this;
            }
            this.type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.appointment_id = this.appointmentId;
        builder.title = this.title;
        builder.type = this.type;
        builder.online_time = this.onlineTime;
        builder.appointment_status = this.appointmentStatus;
        builder.icon_img = this.iconImg;
        builder.button_text = this.buttonText;
        builder.appointment_type = this.appointmentType;
        builder.extra = this.extra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.appointmentId, this.title, Integer.valueOf(this.type), Long.valueOf(this.onlineTime), Integer.valueOf(this.appointmentStatus), this.iconImg, this.buttonText, Long.valueOf(this.appointmentType), this.extra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.appointmentId != null) {
            sb.append(", appointment_id=");
            sb.append(this.appointmentId);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", online_time=");
        sb.append(this.onlineTime);
        sb.append(", appointment_status=");
        sb.append(this.appointmentStatus);
        if (this.iconImg != null) {
            sb.append(", icon_img=");
            sb.append(this.iconImg);
        }
        if (this.buttonText != null) {
            sb.append(", button_text=");
            sb.append(this.buttonText);
        }
        sb.append(", appointment_type=");
        sb.append(this.appointmentType);
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.replace(0, 2, "AppointmentStickerStruct{");
        sb.append('}');
        return sb.toString();
    }

    public AppointmentStickerStruct(Parcel parcel) {
        super(parcel);
        this.appointmentId = parcel.readString();
        this.title = parcel.readString();
        this.type = parcel.readInt();
        this.onlineTime = parcel.readLong();
        this.appointmentStatus = parcel.readInt();
        this.iconImg = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.buttonText = parcel.readString();
        this.appointmentType = parcel.readLong();
        this.extra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AppointmentStickerStruct)) {
            return false;
        }
        AppointmentStickerStruct appointmentStickerStruct = (AppointmentStickerStruct) obj;
        if (unknownFields().equals(appointmentStickerStruct.unknownFields()) && Internal.equals(this.appointmentId, appointmentStickerStruct.appointmentId) && Internal.equals(this.title, appointmentStickerStruct.title) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(appointmentStickerStruct.type)) && Internal.equals(Long.valueOf(this.onlineTime), Long.valueOf(appointmentStickerStruct.onlineTime)) && Internal.equals(Integer.valueOf(this.appointmentStatus), Integer.valueOf(appointmentStickerStruct.appointmentStatus)) && Internal.equals(this.iconImg, appointmentStickerStruct.iconImg) && Internal.equals(this.buttonText, appointmentStickerStruct.buttonText) && Internal.equals(Long.valueOf(this.appointmentType), Long.valueOf(appointmentStickerStruct.appointmentType)) && Internal.equals(this.extra, appointmentStickerStruct.extra)) {
            return true;
        }
        return false;
    }

    public AppointmentStickerStruct(String str, String str2, Integer num, Long l, Integer num2, UrlModel urlModel, String str3, Long l2, String str4) {
        this(str, str2, num, l, num2, urlModel, str3, l2, str4, ByteString.EMPTY);
    }

    public AppointmentStickerStruct(String str, String str2, Integer num, Long l, Integer num2, UrlModel urlModel, String str3, Long l2, String str4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.appointmentId = str;
        this.title = str2;
        this.type = num.intValue();
        this.onlineTime = l.longValue();
        this.appointmentStatus = num2.intValue();
        this.iconImg = urlModel;
        this.buttonText = str3;
        this.appointmentType = l2.longValue();
        this.extra = str4;
    }
}
