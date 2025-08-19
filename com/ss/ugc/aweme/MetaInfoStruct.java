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
public final class MetaInfoStruct extends Message<MetaInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("req_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long reqTime;

    @SerializedName("sec_uid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String secUid;

    @SerializedName("source")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long source;
    public static final Parcelable.Creator<MetaInfoStruct> CREATOR = new C445510HSg(MetaInfoStruct.class);
    public static final ProtoAdapter<MetaInfoStruct> ADAPTER = new ProtoAdapter_MetaInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.secUid);
        parcel.writeLong(this.reqTime);
        parcel.writeLong(this.source);
    }

    public static final class ProtoAdapter_MetaInfoStruct extends ProtoAdapter<MetaInfoStruct> {
        public ProtoAdapter_MetaInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, MetaInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MetaInfoStruct metaInfoStruct) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, metaInfoStruct.secUid);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, Long.valueOf(metaInfoStruct.reqTime)) + protoAdapter.encodedSizeWithTag(3, Long.valueOf(metaInfoStruct.source)) + metaInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MetaInfoStruct decode(ProtoReader protoReader) {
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
                                builder.source(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.req_time(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.sec_uid(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MetaInfoStruct metaInfoStruct) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, metaInfoStruct.secUid);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, Long.valueOf(metaInfoStruct.reqTime));
            protoAdapter.encodeWithTag(protoWriter, 3, Long.valueOf(metaInfoStruct.source));
            protoWriter.writeBytes(metaInfoStruct.unknownFields());
        }
    }

    public MetaInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<MetaInfoStruct, Builder> {
        public long req_time;
        public String sec_uid;
        public long source;

        @Override // com.squareup.wire.Message.Builder
        public MetaInfoStruct build() {
            return new MetaInfoStruct(this.sec_uid, Long.valueOf(this.req_time), Long.valueOf(this.source), buildUnknownFields());
        }

        public Builder sec_uid(String str) {
            this.sec_uid = str;
            return this;
        }

        public Builder req_time(Long l) {
            if (l == null) {
                return this;
            }
            this.req_time = l.longValue();
            return this;
        }

        public Builder source(Long l) {
            if (l == null) {
                return this;
            }
            this.source = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.sec_uid = this.secUid;
        builder.req_time = this.reqTime;
        builder.source = this.source;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.secUid, Long.valueOf(this.reqTime), Long.valueOf(this.source));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.secUid != null) {
            sb.append(", sec_uid=");
            sb.append(this.secUid);
        }
        sb.append(", req_time=");
        sb.append(this.reqTime);
        sb.append(", source=");
        sb.append(this.source);
        sb.replace(0, 2, "MetaInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public MetaInfoStruct(Parcel parcel) {
        super(parcel);
        this.secUid = parcel.readString();
        this.reqTime = parcel.readLong();
        this.source = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MetaInfoStruct)) {
            return false;
        }
        MetaInfoStruct metaInfoStruct = (MetaInfoStruct) obj;
        if (unknownFields().equals(metaInfoStruct.unknownFields()) && Internal.equals(this.secUid, metaInfoStruct.secUid) && Internal.equals(Long.valueOf(this.reqTime), Long.valueOf(metaInfoStruct.reqTime)) && Internal.equals(Long.valueOf(this.source), Long.valueOf(metaInfoStruct.source))) {
            return true;
        }
        return false;
    }

    public MetaInfoStruct(String str, Long l, Long l2) {
        this(str, l, l2, ByteString.EMPTY);
    }

    public MetaInfoStruct(String str, Long l, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.secUid = str;
        this.reqTime = l.longValue();
        this.source = l2.longValue();
    }
}
