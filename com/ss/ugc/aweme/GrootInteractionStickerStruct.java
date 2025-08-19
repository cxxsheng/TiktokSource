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
public final class GrootInteractionStickerStruct extends Message<GrootInteractionStickerStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("groot_h5")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String grootH5;

    @SerializedName("index")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 2)
    public int index;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 1)
    public int type;

    @SerializedName("user_groot_info")
    @WireField(adapter = "com.ss.ugc.aweme.GrootInfoStruct#ADAPTER", tag = 3)
    public GrootInfoStruct userGrootInfo;
    public static final Parcelable.Creator<GrootInteractionStickerStruct> CREATOR = new C445510HSg(GrootInteractionStickerStruct.class);
    public static final ProtoAdapter<GrootInteractionStickerStruct> ADAPTER = new ProtoAdapter_GrootInteractionStickerStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.type);
        parcel.writeInt(this.index);
        parcel.writeParcelable(this.userGrootInfo, i);
        parcel.writeString(this.grootH5);
    }

    public static final class ProtoAdapter_GrootInteractionStickerStruct extends ProtoAdapter<GrootInteractionStickerStruct> {
        public ProtoAdapter_GrootInteractionStickerStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, GrootInteractionStickerStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GrootInteractionStickerStruct grootInteractionStickerStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, Integer.valueOf(grootInteractionStickerStruct.type)) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(grootInteractionStickerStruct.index)) + GrootInfoStruct.ADAPTER.encodedSizeWithTag(3, grootInteractionStickerStruct.userGrootInfo) + ProtoAdapter.STRING.encodedSizeWithTag(4, grootInteractionStickerStruct.grootH5) + grootInteractionStickerStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GrootInteractionStickerStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.groot_h5(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.user_groot_info(GrootInfoStruct.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.index(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GrootInteractionStickerStruct grootInteractionStickerStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(grootInteractionStickerStruct.type));
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(grootInteractionStickerStruct.index));
            GrootInfoStruct.ADAPTER.encodeWithTag(protoWriter, 3, grootInteractionStickerStruct.userGrootInfo);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, grootInteractionStickerStruct.grootH5);
            protoWriter.writeBytes(grootInteractionStickerStruct.unknownFields());
        }
    }

    public GrootInteractionStickerStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<GrootInteractionStickerStruct, Builder> {
        public String groot_h5;
        public int index;
        public int type;
        public GrootInfoStruct user_groot_info;

        @Override // com.squareup.wire.Message.Builder
        public GrootInteractionStickerStruct build() {
            return new GrootInteractionStickerStruct(Integer.valueOf(this.type), Integer.valueOf(this.index), this.user_groot_info, this.groot_h5, buildUnknownFields());
        }

        public Builder groot_h5(String str) {
            this.groot_h5 = str;
            return this;
        }

        public Builder user_groot_info(GrootInfoStruct grootInfoStruct) {
            this.user_groot_info = grootInfoStruct;
            return this;
        }

        public Builder index(Integer num) {
            if (num == null) {
                return this;
            }
            this.index = num.intValue();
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
        builder.type = this.type;
        builder.index = this.index;
        builder.user_groot_info = this.userGrootInfo;
        builder.groot_h5 = this.grootH5;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.type), Integer.valueOf(this.index), this.userGrootInfo, this.grootH5);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", index=");
        sb.append(this.index);
        if (this.userGrootInfo != null) {
            sb.append(", user_groot_info=");
            sb.append(this.userGrootInfo);
        }
        if (this.grootH5 != null) {
            sb.append(", groot_h5=");
            sb.append(this.grootH5);
        }
        sb.replace(0, 2, "GrootInteractionStickerStruct{");
        sb.append('}');
        return sb.toString();
    }

    public GrootInteractionStickerStruct(Parcel parcel) {
        super(parcel);
        this.type = parcel.readInt();
        this.index = parcel.readInt();
        this.userGrootInfo = (GrootInfoStruct) parcel.readParcelable(GrootInfoStruct.class.getClassLoader());
        this.grootH5 = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GrootInteractionStickerStruct)) {
            return false;
        }
        GrootInteractionStickerStruct grootInteractionStickerStruct = (GrootInteractionStickerStruct) obj;
        if (unknownFields().equals(grootInteractionStickerStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(grootInteractionStickerStruct.type)) && Internal.equals(Integer.valueOf(this.index), Integer.valueOf(grootInteractionStickerStruct.index)) && Internal.equals(this.userGrootInfo, grootInteractionStickerStruct.userGrootInfo) && Internal.equals(this.grootH5, grootInteractionStickerStruct.grootH5)) {
            return true;
        }
        return false;
    }

    public GrootInteractionStickerStruct(Integer num, Integer num2, GrootInfoStruct grootInfoStruct, String str) {
        this(num, num2, grootInfoStruct, str, ByteString.EMPTY);
    }

    public GrootInteractionStickerStruct(Integer num, Integer num2, GrootInfoStruct grootInfoStruct, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = num.intValue();
        this.index = num2.intValue();
        this.userGrootInfo = grootInfoStruct;
        this.grootH5 = str;
    }
}
