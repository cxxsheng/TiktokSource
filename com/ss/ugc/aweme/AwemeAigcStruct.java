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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes40.dex */
public final class AwemeAigcStruct extends Message<AwemeAigcStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("aigc_sticker_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String aigcStickerId;

    @SerializedName("aigc_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int aigcType;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String extra;

    @SerializedName("is_sticker_aigc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int isStickerAigc;

    @SerializedName("original_sticker_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String originalStickerId;

    @SerializedName("source")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String source;
    public static final Parcelable.Creator<AwemeAigcStruct> CREATOR = new C445510HSg(AwemeAigcStruct.class);
    public static final ProtoAdapter<AwemeAigcStruct> ADAPTER = new ProtoAdapter_AwemeAigcStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.isStickerAigc);
        parcel.writeString(this.originalStickerId);
        parcel.writeString(this.aigcStickerId);
        parcel.writeInt(this.aigcType);
        parcel.writeString(this.source);
        parcel.writeString(this.extra);
    }

    public static final class ProtoAdapter_AwemeAigcStruct extends ProtoAdapter<AwemeAigcStruct> {
        public ProtoAdapter_AwemeAigcStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, AwemeAigcStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AwemeAigcStruct awemeAigcStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Integer.valueOf(awemeAigcStruct.isStickerAigc));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, awemeAigcStruct.originalStickerId) + protoAdapter2.encodedSizeWithTag(3, awemeAigcStruct.aigcStickerId) + protoAdapter.encodedSizeWithTag(4, Integer.valueOf(awemeAigcStruct.aigcType)) + protoAdapter2.encodedSizeWithTag(5, awemeAigcStruct.source) + protoAdapter2.encodedSizeWithTag(6, awemeAigcStruct.extra) + awemeAigcStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AwemeAigcStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.is_sticker_aigc(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.original_sticker_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.aigc_sticker_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.aigc_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.source(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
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
        public void encode(ProtoWriter protoWriter, AwemeAigcStruct awemeAigcStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(awemeAigcStruct.isStickerAigc));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 2, awemeAigcStruct.originalStickerId);
            protoAdapter2.encodeWithTag(protoWriter, 3, awemeAigcStruct.aigcStickerId);
            protoAdapter.encodeWithTag(protoWriter, 4, Integer.valueOf(awemeAigcStruct.aigcType));
            protoAdapter2.encodeWithTag(protoWriter, 5, awemeAigcStruct.source);
            protoAdapter2.encodeWithTag(protoWriter, 6, awemeAigcStruct.extra);
            protoWriter.writeBytes(awemeAigcStruct.unknownFields());
        }
    }

    public AwemeAigcStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AwemeAigcStruct, Builder> {
        public String aigc_sticker_id;
        public int aigc_type;
        public String extra;
        public int is_sticker_aigc;
        public String original_sticker_id;
        public String source;

        @Override // com.squareup.wire.Message.Builder
        public AwemeAigcStruct build() {
            return new AwemeAigcStruct(Integer.valueOf(this.is_sticker_aigc), this.original_sticker_id, this.aigc_sticker_id, Integer.valueOf(this.aigc_type), this.source, this.extra, buildUnknownFields());
        }

        public Builder aigc_sticker_id(String str) {
            this.aigc_sticker_id = str;
            return this;
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder original_sticker_id(String str) {
            this.original_sticker_id = str;
            return this;
        }

        public Builder source(String str) {
            this.source = str;
            return this;
        }

        public Builder aigc_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.aigc_type = num.intValue();
            return this;
        }

        public Builder is_sticker_aigc(Integer num) {
            if (num == null) {
                return this;
            }
            this.is_sticker_aigc = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.isStickerAigc), this.originalStickerId, this.aigcStickerId, Integer.valueOf(this.aigcType), this.source, this.extra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.is_sticker_aigc = this.isStickerAigc;
        builder.original_sticker_id = this.originalStickerId;
        builder.aigc_sticker_id = this.aigcStickerId;
        builder.aigc_type = this.aigcType;
        builder.source = this.source;
        builder.extra = this.extra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", is_sticker_aigc=");
        sb.append(this.isStickerAigc);
        if (this.originalStickerId != null) {
            sb.append(", original_sticker_id=");
            sb.append(this.originalStickerId);
        }
        if (this.aigcStickerId != null) {
            sb.append(", aigc_sticker_id=");
            sb.append(this.aigcStickerId);
        }
        sb.append(", aigc_type=");
        sb.append(this.aigcType);
        if (this.source != null) {
            sb.append(", source=");
            sb.append(this.source);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.replace(0, 2, "AwemeAigcStruct{");
        sb.append('}');
        return sb.toString();
    }

    public AwemeAigcStruct(Parcel parcel) {
        super(parcel);
        this.isStickerAigc = parcel.readInt();
        this.originalStickerId = parcel.readString();
        this.aigcStickerId = parcel.readString();
        this.aigcType = parcel.readInt();
        this.source = parcel.readString();
        this.extra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AwemeAigcStruct)) {
            return false;
        }
        AwemeAigcStruct awemeAigcStruct = (AwemeAigcStruct) obj;
        if (unknownFields().equals(awemeAigcStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.isStickerAigc), Integer.valueOf(awemeAigcStruct.isStickerAigc)) && Internal.equals(this.originalStickerId, awemeAigcStruct.originalStickerId) && Internal.equals(this.aigcStickerId, awemeAigcStruct.aigcStickerId) && Internal.equals(Integer.valueOf(this.aigcType), Integer.valueOf(awemeAigcStruct.aigcType)) && Internal.equals(this.source, awemeAigcStruct.source) && Internal.equals(this.extra, awemeAigcStruct.extra)) {
            return true;
        }
        return false;
    }

    public AwemeAigcStruct(Integer num, String str, String str2, Integer num2, String str3, String str4) {
        this(num, str, str2, num2, str3, str4, ByteString.EMPTY);
    }

    public AwemeAigcStruct(Integer num, String str, String str2, Integer num2, String str3, String str4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.isStickerAigc = num.intValue();
        this.originalStickerId = str;
        this.aigcStickerId = str2;
        this.aigcType = num2.intValue();
        this.source = str3;
        this.extra = str4;
    }
}
