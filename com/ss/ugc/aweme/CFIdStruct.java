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
public final class CFIdStruct extends Message<CFIdStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String id;

    @SerializedName("offset")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int offset;

    @SerializedName("pic_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int picCount;
    public static final Parcelable.Creator<CFIdStruct> CREATOR = new C445510HSg(CFIdStruct.class);
    public static final ProtoAdapter<CFIdStruct> ADAPTER = new ProtoAdapter_CFIdStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.id);
        parcel.writeInt(this.offset);
        parcel.writeInt(this.picCount);
    }

    public static final class ProtoAdapter_CFIdStruct extends ProtoAdapter<CFIdStruct> {
        public ProtoAdapter_CFIdStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, CFIdStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CFIdStruct cFIdStruct) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, cFIdStruct.id);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(cFIdStruct.offset)) + protoAdapter.encodedSizeWithTag(3, Integer.valueOf(cFIdStruct.picCount)) + cFIdStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CFIdStruct decode(ProtoReader protoReader) {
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
                                builder.pic_count(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.offset(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CFIdStruct cFIdStruct) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, cFIdStruct.id);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(cFIdStruct.offset));
            protoAdapter.encodeWithTag(protoWriter, 3, Integer.valueOf(cFIdStruct.picCount));
            protoWriter.writeBytes(cFIdStruct.unknownFields());
        }
    }

    public CFIdStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<CFIdStruct, Builder> {
        public String id;
        public int offset;
        public int pic_count;

        @Override // com.squareup.wire.Message.Builder
        public CFIdStruct build() {
            return new CFIdStruct(this.id, Integer.valueOf(this.offset), Integer.valueOf(this.pic_count), buildUnknownFields());
        }

        public Builder id(String str) {
            this.id = str;
            return this;
        }

        public Builder offset(Integer num) {
            if (num == null) {
                return this;
            }
            this.offset = num.intValue();
            return this;
        }

        public Builder pic_count(Integer num) {
            if (num == null) {
                return this;
            }
            this.pic_count = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.id = this.id;
        builder.offset = this.offset;
        builder.pic_count = this.picCount;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.id, Integer.valueOf(this.offset), Integer.valueOf(this.picCount));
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
        sb.append(", offset=");
        sb.append(this.offset);
        sb.append(", pic_count=");
        sb.append(this.picCount);
        sb.replace(0, 2, "CFIdStruct{");
        sb.append('}');
        return sb.toString();
    }

    public CFIdStruct(Parcel parcel) {
        super(parcel);
        this.id = parcel.readString();
        this.offset = parcel.readInt();
        this.picCount = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CFIdStruct)) {
            return false;
        }
        CFIdStruct cFIdStruct = (CFIdStruct) obj;
        if (unknownFields().equals(cFIdStruct.unknownFields()) && Internal.equals(this.id, cFIdStruct.id) && Internal.equals(Integer.valueOf(this.offset), Integer.valueOf(cFIdStruct.offset)) && Internal.equals(Integer.valueOf(this.picCount), Integer.valueOf(cFIdStruct.picCount))) {
            return true;
        }
        return false;
    }

    public CFIdStruct(String str, Integer num, Integer num2) {
        this(str, num, num2, ByteString.EMPTY);
    }

    public CFIdStruct(String str, Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.offset = num.intValue();
        this.picCount = num2.intValue();
    }
}
