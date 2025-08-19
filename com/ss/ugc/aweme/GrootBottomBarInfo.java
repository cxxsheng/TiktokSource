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

/* loaded from: classes37.dex */
public final class GrootBottomBarInfo extends Message<GrootBottomBarInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(MiPushMessage.KEY_DESC)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 3)
    public String description;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 4)
    public String schema;

    @SerializedName("species_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public long speciesId;

    @SerializedName("species_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 5)
    public String speciesName;
    public static final Parcelable.Creator<GrootBottomBarInfo> CREATOR = new C445510HSg(GrootBottomBarInfo.class);
    public static final ProtoAdapter<GrootBottomBarInfo> ADAPTER = new ProtoAdapter_GrootBottomBarInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.speciesId);
        parcel.writeString(this.description);
        parcel.writeString(this.schema);
        parcel.writeString(this.speciesName);
    }

    public static final class ProtoAdapter_GrootBottomBarInfo extends ProtoAdapter<GrootBottomBarInfo> {
        public ProtoAdapter_GrootBottomBarInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, GrootBottomBarInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GrootBottomBarInfo grootBottomBarInfo) {
            int iEncodedSizeWithTag = ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(grootBottomBarInfo.speciesId));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, grootBottomBarInfo.description) + protoAdapter.encodedSizeWithTag(4, grootBottomBarInfo.schema) + protoAdapter.encodedSizeWithTag(5, grootBottomBarInfo.speciesName) + grootBottomBarInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GrootBottomBarInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 3) {
                            if (iNextTag != 4) {
                                if (iNextTag != 5) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.species_name(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.schema(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.description(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.species_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GrootBottomBarInfo grootBottomBarInfo) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(grootBottomBarInfo.speciesId));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 3, grootBottomBarInfo.description);
            protoAdapter.encodeWithTag(protoWriter, 4, grootBottomBarInfo.schema);
            protoAdapter.encodeWithTag(protoWriter, 5, grootBottomBarInfo.speciesName);
            protoWriter.writeBytes(grootBottomBarInfo.unknownFields());
        }
    }

    public GrootBottomBarInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<GrootBottomBarInfo, Builder> {
        public String description;
        public String schema;
        public long species_id;
        public String species_name;

        @Override // com.squareup.wire.Message.Builder
        public GrootBottomBarInfo build() {
            return new GrootBottomBarInfo(Long.valueOf(this.species_id), this.description, this.schema, this.species_name, buildUnknownFields());
        }

        public Builder description(String str) {
            this.description = str;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder species_name(String str) {
            this.species_name = str;
            return this;
        }

        public Builder species_id(Long l) {
            if (l == null) {
                return this;
            }
            this.species_id = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.species_id = this.speciesId;
        builder.description = this.description;
        builder.schema = this.schema;
        builder.species_name = this.speciesName;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.speciesId), this.description, this.schema, this.speciesName);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", species_id=");
        sb.append(this.speciesId);
        if (this.description != null) {
            sb.append(", description=");
            sb.append(this.description);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        if (this.speciesName != null) {
            sb.append(", species_name=");
            sb.append(this.speciesName);
        }
        sb.replace(0, 2, "GrootBottomBarInfo{");
        sb.append('}');
        return sb.toString();
    }

    public GrootBottomBarInfo(Parcel parcel) {
        super(parcel);
        this.speciesId = parcel.readLong();
        this.description = parcel.readString();
        this.schema = parcel.readString();
        this.speciesName = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GrootBottomBarInfo)) {
            return false;
        }
        GrootBottomBarInfo grootBottomBarInfo = (GrootBottomBarInfo) obj;
        if (unknownFields().equals(grootBottomBarInfo.unknownFields()) && Internal.equals(Long.valueOf(this.speciesId), Long.valueOf(grootBottomBarInfo.speciesId)) && Internal.equals(this.description, grootBottomBarInfo.description) && Internal.equals(this.schema, grootBottomBarInfo.schema) && Internal.equals(this.speciesName, grootBottomBarInfo.speciesName)) {
            return true;
        }
        return false;
    }

    public GrootBottomBarInfo(Long l, String str, String str2, String str3) {
        this(l, str, str2, str3, ByteString.EMPTY);
    }

    public GrootBottomBarInfo(Long l, String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.speciesId = l.longValue();
        this.description = str;
        this.schema = str2;
        this.speciesName = str3;
    }
}
