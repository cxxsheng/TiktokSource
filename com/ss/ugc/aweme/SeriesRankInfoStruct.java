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

/* loaded from: classes49.dex */
public final class SeriesRankInfoStruct extends Message<SeriesRankInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("rank")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int rank;

    @SerializedName("rank_card_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String rankCardText;

    @SerializedName("rank_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String rankSchema;

    @SerializedName("rank_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String rankType;
    public static final Parcelable.Creator<SeriesRankInfoStruct> CREATOR = new C445510HSg(SeriesRankInfoStruct.class);
    public static final ProtoAdapter<SeriesRankInfoStruct> ADAPTER = new ProtoAdapter_SeriesRankInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.rankCardText);
        parcel.writeInt(this.rank);
        parcel.writeString(this.rankType);
        parcel.writeString(this.rankSchema);
    }

    public static final class ProtoAdapter_SeriesRankInfoStruct extends ProtoAdapter<SeriesRankInfoStruct> {
        public ProtoAdapter_SeriesRankInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, SeriesRankInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SeriesRankInfoStruct seriesRankInfoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, seriesRankInfoStruct.rankCardText) + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(seriesRankInfoStruct.rank)) + protoAdapter.encodedSizeWithTag(3, seriesRankInfoStruct.rankType) + protoAdapter.encodedSizeWithTag(4, seriesRankInfoStruct.rankSchema) + seriesRankInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SeriesRankInfoStruct decode(ProtoReader protoReader) {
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
                                    builder.rank_schema(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.rank_type(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.rank(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.rank_card_text(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SeriesRankInfoStruct seriesRankInfoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, seriesRankInfoStruct.rankCardText);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(seriesRankInfoStruct.rank));
            protoAdapter.encodeWithTag(protoWriter, 3, seriesRankInfoStruct.rankType);
            protoAdapter.encodeWithTag(protoWriter, 4, seriesRankInfoStruct.rankSchema);
            protoWriter.writeBytes(seriesRankInfoStruct.unknownFields());
        }
    }

    public SeriesRankInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<SeriesRankInfoStruct, Builder> {
        public int rank;
        public String rank_card_text;
        public String rank_schema;
        public String rank_type;

        @Override // com.squareup.wire.Message.Builder
        public SeriesRankInfoStruct build() {
            return new SeriesRankInfoStruct(this.rank_card_text, Integer.valueOf(this.rank), this.rank_type, this.rank_schema, buildUnknownFields());
        }

        public Builder rank_card_text(String str) {
            this.rank_card_text = str;
            return this;
        }

        public Builder rank_schema(String str) {
            this.rank_schema = str;
            return this;
        }

        public Builder rank_type(String str) {
            this.rank_type = str;
            return this;
        }

        public Builder rank(Integer num) {
            if (num == null) {
                return this;
            }
            this.rank = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.rank_card_text = this.rankCardText;
        builder.rank = this.rank;
        builder.rank_type = this.rankType;
        builder.rank_schema = this.rankSchema;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.rankCardText, Integer.valueOf(this.rank), this.rankType, this.rankSchema);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.rankCardText != null) {
            sb.append(", rank_card_text=");
            sb.append(this.rankCardText);
        }
        sb.append(", rank=");
        sb.append(this.rank);
        if (this.rankType != null) {
            sb.append(", rank_type=");
            sb.append(this.rankType);
        }
        if (this.rankSchema != null) {
            sb.append(", rank_schema=");
            sb.append(this.rankSchema);
        }
        sb.replace(0, 2, "SeriesRankInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public SeriesRankInfoStruct(Parcel parcel) {
        super(parcel);
        this.rankCardText = parcel.readString();
        this.rank = parcel.readInt();
        this.rankType = parcel.readString();
        this.rankSchema = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SeriesRankInfoStruct)) {
            return false;
        }
        SeriesRankInfoStruct seriesRankInfoStruct = (SeriesRankInfoStruct) obj;
        if (unknownFields().equals(seriesRankInfoStruct.unknownFields()) && Internal.equals(this.rankCardText, seriesRankInfoStruct.rankCardText) && Internal.equals(Integer.valueOf(this.rank), Integer.valueOf(seriesRankInfoStruct.rank)) && Internal.equals(this.rankType, seriesRankInfoStruct.rankType) && Internal.equals(this.rankSchema, seriesRankInfoStruct.rankSchema)) {
            return true;
        }
        return false;
    }

    public SeriesRankInfoStruct(String str, Integer num, String str2, String str3) {
        this(str, num, str2, str3, ByteString.EMPTY);
    }

    public SeriesRankInfoStruct(String str, Integer num, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.rankCardText = str;
        this.rank = num.intValue();
        this.rankType = str2;
        this.rankSchema = str3;
    }
}
