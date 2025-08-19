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
public final class DouplusToastStruct extends Message<DouplusToastStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int id;

    @SerializedName("toast")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String toast;
    public static final Parcelable.Creator<DouplusToastStruct> CREATOR = new C445510HSg(DouplusToastStruct.class);
    public static final ProtoAdapter<DouplusToastStruct> ADAPTER = new ProtoAdapter_DouplusToastStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.id);
        parcel.writeString(this.toast);
    }

    public static final class ProtoAdapter_DouplusToastStruct extends ProtoAdapter<DouplusToastStruct> {
        public ProtoAdapter_DouplusToastStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, DouplusToastStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DouplusToastStruct douplusToastStruct) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(douplusToastStruct.id)) + ProtoAdapter.STRING.encodedSizeWithTag(2, douplusToastStruct.toast) + douplusToastStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DouplusToastStruct decode(ProtoReader protoReader) {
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
                            builder.toast(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.id(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DouplusToastStruct douplusToastStruct) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(douplusToastStruct.id));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, douplusToastStruct.toast);
            protoWriter.writeBytes(douplusToastStruct.unknownFields());
        }
    }

    public DouplusToastStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<DouplusToastStruct, Builder> {
        public int id;
        public String toast;

        @Override // com.squareup.wire.Message.Builder
        public DouplusToastStruct build() {
            return new DouplusToastStruct(Integer.valueOf(this.id), this.toast, buildUnknownFields());
        }

        public Builder toast(String str) {
            this.toast = str;
            return this;
        }

        public Builder id(Integer num) {
            if (num == null) {
                return this;
            }
            this.id = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.id = this.id;
        builder.toast = this.toast;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.id), this.toast);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", id=");
        sb.append(this.id);
        if (this.toast != null) {
            sb.append(", toast=");
            sb.append(this.toast);
        }
        sb.replace(0, 2, "DouplusToastStruct{");
        sb.append('}');
        return sb.toString();
    }

    public DouplusToastStruct(Parcel parcel) {
        super(parcel);
        this.id = parcel.readInt();
        this.toast = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DouplusToastStruct)) {
            return false;
        }
        DouplusToastStruct douplusToastStruct = (DouplusToastStruct) obj;
        if (unknownFields().equals(douplusToastStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.id), Integer.valueOf(douplusToastStruct.id)) && Internal.equals(this.toast, douplusToastStruct.toast)) {
            return true;
        }
        return false;
    }

    public DouplusToastStruct(Integer num, String str) {
        this(num, str, ByteString.EMPTY);
    }

    public DouplusToastStruct(Integer num, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = num.intValue();
        this.toast = str;
    }
}
