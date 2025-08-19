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
public final class LunaColorKV extends Message<LunaColorKV, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("key")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String key;

    @SerializedName("value")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String value;
    public static final Parcelable.Creator<LunaColorKV> CREATOR = new C445510HSg(LunaColorKV.class);
    public static final ProtoAdapter<LunaColorKV> ADAPTER = new ProtoAdapter_LunaColorKV();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.key);
        parcel.writeString(this.value);
    }

    public static final class ProtoAdapter_LunaColorKV extends ProtoAdapter<LunaColorKV> {
        public ProtoAdapter_LunaColorKV() {
            super(FieldEncoding.LENGTH_DELIMITED, LunaColorKV.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LunaColorKV lunaColorKV) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, lunaColorKV.key) + protoAdapter.encodedSizeWithTag(2, lunaColorKV.value) + lunaColorKV.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LunaColorKV decode(ProtoReader protoReader) {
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
                            builder.value(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.key(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LunaColorKV lunaColorKV) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, lunaColorKV.key);
            protoAdapter.encodeWithTag(protoWriter, 2, lunaColorKV.value);
            protoWriter.writeBytes(lunaColorKV.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<LunaColorKV, Builder> {
        public String key;
        public String value;

        @Override // com.squareup.wire.Message.Builder
        public LunaColorKV build() {
            return new LunaColorKV(this.key, this.value, buildUnknownFields());
        }

        public Builder key(String str) {
            this.key = str;
            return this;
        }

        public Builder value(String str) {
            this.value = str;
            return this;
        }
    }

    public LunaColorKV() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.key = this.key;
        builder.value = this.value;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.key, this.value);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.key != null) {
            sb.append(", key=");
            sb.append(this.key);
        }
        if (this.value != null) {
            sb.append(", value=");
            sb.append(this.value);
        }
        sb.replace(0, 2, "LunaColorKV{");
        sb.append('}');
        return sb.toString();
    }

    public LunaColorKV(Parcel parcel) {
        super(parcel);
        this.key = parcel.readString();
        this.value = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LunaColorKV)) {
            return false;
        }
        LunaColorKV lunaColorKV = (LunaColorKV) obj;
        if (unknownFields().equals(lunaColorKV.unknownFields()) && Internal.equals(this.key, lunaColorKV.key) && Internal.equals(this.value, lunaColorKV.value)) {
            return true;
        }
        return false;
    }

    public LunaColorKV(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public LunaColorKV(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.key = str;
        this.value = str2;
    }
}
