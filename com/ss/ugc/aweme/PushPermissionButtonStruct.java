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
public final class PushPermissionButtonStruct extends Message<PushPermissionButtonStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("push_permission_button_copywriting")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String pushPermissionButtonCopywriting;

    @SerializedName("push_permission_button_enum")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int pushPermissionButtonEnum;

    @SerializedName("push_permission_status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean pushPermissionStatus;
    public static final Parcelable.Creator<PushPermissionButtonStruct> CREATOR = new C445510HSg(PushPermissionButtonStruct.class);
    public static final ProtoAdapter<PushPermissionButtonStruct> ADAPTER = new ProtoAdapter_PushPermissionButtonStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.pushPermissionStatus ? (byte) 1 : (byte) 0);
        parcel.writeString(this.pushPermissionButtonCopywriting);
        parcel.writeInt(this.pushPermissionButtonEnum);
    }

    public static final class ProtoAdapter_PushPermissionButtonStruct extends ProtoAdapter<PushPermissionButtonStruct> {
        public ProtoAdapter_PushPermissionButtonStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, PushPermissionButtonStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PushPermissionButtonStruct pushPermissionButtonStruct) {
            return ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(pushPermissionButtonStruct.pushPermissionStatus)) + ProtoAdapter.STRING.encodedSizeWithTag(2, pushPermissionButtonStruct.pushPermissionButtonCopywriting) + ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(pushPermissionButtonStruct.pushPermissionButtonEnum)) + pushPermissionButtonStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PushPermissionButtonStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.push_permission_button_enum(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.push_permission_button_copywriting(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.push_permission_status(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, PushPermissionButtonStruct pushPermissionButtonStruct) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(pushPermissionButtonStruct.pushPermissionStatus));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, pushPermissionButtonStruct.pushPermissionButtonCopywriting);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(pushPermissionButtonStruct.pushPermissionButtonEnum));
            protoWriter.writeBytes(pushPermissionButtonStruct.unknownFields());
        }
    }

    public PushPermissionButtonStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<PushPermissionButtonStruct, Builder> {
        public String push_permission_button_copywriting;
        public int push_permission_button_enum;
        public boolean push_permission_status;

        @Override // com.squareup.wire.Message.Builder
        public PushPermissionButtonStruct build() {
            return new PushPermissionButtonStruct(Boolean.valueOf(this.push_permission_status), this.push_permission_button_copywriting, Integer.valueOf(this.push_permission_button_enum), buildUnknownFields());
        }

        public Builder push_permission_button_copywriting(String str) {
            this.push_permission_button_copywriting = str;
            return this;
        }

        public Builder push_permission_button_enum(Integer num) {
            if (num == null) {
                return this;
            }
            this.push_permission_button_enum = num.intValue();
            return this;
        }

        public Builder push_permission_status(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.push_permission_status = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.push_permission_status = this.pushPermissionStatus;
        builder.push_permission_button_copywriting = this.pushPermissionButtonCopywriting;
        builder.push_permission_button_enum = this.pushPermissionButtonEnum;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.pushPermissionStatus), this.pushPermissionButtonCopywriting, Integer.valueOf(this.pushPermissionButtonEnum));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", push_permission_status=");
        sb.append(this.pushPermissionStatus);
        if (this.pushPermissionButtonCopywriting != null) {
            sb.append(", push_permission_button_copywriting=");
            sb.append(this.pushPermissionButtonCopywriting);
        }
        sb.append(", push_permission_button_enum=");
        sb.append(this.pushPermissionButtonEnum);
        sb.replace(0, 2, "PushPermissionButtonStruct{");
        sb.append('}');
        return sb.toString();
    }

    public PushPermissionButtonStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.pushPermissionStatus = z;
        this.pushPermissionButtonCopywriting = parcel.readString();
        this.pushPermissionButtonEnum = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PushPermissionButtonStruct)) {
            return false;
        }
        PushPermissionButtonStruct pushPermissionButtonStruct = (PushPermissionButtonStruct) obj;
        if (unknownFields().equals(pushPermissionButtonStruct.unknownFields()) && Internal.equals(Boolean.valueOf(this.pushPermissionStatus), Boolean.valueOf(pushPermissionButtonStruct.pushPermissionStatus)) && Internal.equals(this.pushPermissionButtonCopywriting, pushPermissionButtonStruct.pushPermissionButtonCopywriting) && Internal.equals(Integer.valueOf(this.pushPermissionButtonEnum), Integer.valueOf(pushPermissionButtonStruct.pushPermissionButtonEnum))) {
            return true;
        }
        return false;
    }

    public PushPermissionButtonStruct(Boolean bool, String str, Integer num) {
        this(bool, str, num, ByteString.EMPTY);
    }

    public PushPermissionButtonStruct(Boolean bool, String str, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.pushPermissionStatus = bool.booleanValue();
        this.pushPermissionButtonCopywriting = str;
        this.pushPermissionButtonEnum = num.intValue();
    }
}
