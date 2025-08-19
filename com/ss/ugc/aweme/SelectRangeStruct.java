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
public final class SelectRangeStruct extends Message<SelectRangeStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("n")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int n;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String type;
    public static final Parcelable.Creator<SelectRangeStruct> CREATOR = new C445510HSg(SelectRangeStruct.class);
    public static final ProtoAdapter<SelectRangeStruct> ADAPTER = new ProtoAdapter_SelectRangeStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.type);
        parcel.writeInt(this.n);
    }

    public static final class ProtoAdapter_SelectRangeStruct extends ProtoAdapter<SelectRangeStruct> {
        public ProtoAdapter_SelectRangeStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, SelectRangeStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SelectRangeStruct selectRangeStruct) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, selectRangeStruct.type) + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(selectRangeStruct.n)) + selectRangeStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SelectRangeStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.n(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.type(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SelectRangeStruct selectRangeStruct) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, selectRangeStruct.type);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(selectRangeStruct.n));
            protoWriter.writeBytes(selectRangeStruct.unknownFields());
        }
    }

    public SelectRangeStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<SelectRangeStruct, Builder> {
        public int n;
        public String type;

        @Override // com.squareup.wire.Message.Builder
        public SelectRangeStruct build() {
            return new SelectRangeStruct(this.type, Integer.valueOf(this.n), buildUnknownFields());
        }

        public Builder type(String str) {
            this.type = str;
            return this;
        }

        public Builder n(Integer num) {
            if (num == null) {
                return this;
            }
            this.n = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.type = this.type;
        builder.n = this.n;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.type, Integer.valueOf(this.n));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.type != null) {
            sb.append(", type=");
            sb.append(this.type);
        }
        sb.append(", n=");
        sb.append(this.n);
        sb.replace(0, 2, "SelectRangeStruct{");
        sb.append('}');
        return sb.toString();
    }

    public SelectRangeStruct(Parcel parcel) {
        super(parcel);
        this.type = parcel.readString();
        this.n = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SelectRangeStruct)) {
            return false;
        }
        SelectRangeStruct selectRangeStruct = (SelectRangeStruct) obj;
        if (unknownFields().equals(selectRangeStruct.unknownFields()) && Internal.equals(this.type, selectRangeStruct.type) && Internal.equals(Integer.valueOf(this.n), Integer.valueOf(selectRangeStruct.n))) {
            return true;
        }
        return false;
    }

    public SelectRangeStruct(String str, Integer num) {
        this(str, num, ByteString.EMPTY);
    }

    public SelectRangeStruct(String str, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = str;
        this.n = num.intValue();
    }
}
