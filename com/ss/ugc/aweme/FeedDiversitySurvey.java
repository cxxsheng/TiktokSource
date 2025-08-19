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
public final class FeedDiversitySurvey extends Message<FeedDiversitySurvey, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("lynx_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String lynxSchema;

    @SerializedName("raw_data")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    public String rawData;

    @SerializedName("style_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int styleType;
    public static final Parcelable.Creator<FeedDiversitySurvey> CREATOR = new C445510HSg(FeedDiversitySurvey.class);
    public static final ProtoAdapter<FeedDiversitySurvey> ADAPTER = new ProtoAdapter_FeedDiversitySurvey();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.lynxSchema);
        parcel.writeString(this.rawData);
        parcel.writeInt(this.styleType);
    }

    public static final class ProtoAdapter_FeedDiversitySurvey extends ProtoAdapter<FeedDiversitySurvey> {
        public ProtoAdapter_FeedDiversitySurvey() {
            super(FieldEncoding.LENGTH_DELIMITED, FeedDiversitySurvey.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FeedDiversitySurvey feedDiversitySurvey) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, feedDiversitySurvey.lynxSchema) + protoAdapter.encodedSizeWithTag(2, feedDiversitySurvey.rawData) + ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(feedDiversitySurvey.styleType)) + feedDiversitySurvey.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FeedDiversitySurvey decode(ProtoReader protoReader) {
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
                                builder.style_type(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.raw_data(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.lynx_schema(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FeedDiversitySurvey feedDiversitySurvey) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, feedDiversitySurvey.lynxSchema);
            protoAdapter.encodeWithTag(protoWriter, 2, feedDiversitySurvey.rawData);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(feedDiversitySurvey.styleType));
            protoWriter.writeBytes(feedDiversitySurvey.unknownFields());
        }
    }

    public FeedDiversitySurvey() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FeedDiversitySurvey, Builder> {
        public String lynx_schema;
        public String raw_data;
        public int style_type;

        @Override // com.squareup.wire.Message.Builder
        public FeedDiversitySurvey build() {
            return new FeedDiversitySurvey(this.lynx_schema, this.raw_data, Integer.valueOf(this.style_type), buildUnknownFields());
        }

        public Builder lynx_schema(String str) {
            this.lynx_schema = str;
            return this;
        }

        public Builder raw_data(String str) {
            this.raw_data = str;
            return this;
        }

        public Builder style_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.style_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.lynx_schema = this.lynxSchema;
        builder.raw_data = this.rawData;
        builder.style_type = this.styleType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.lynxSchema, this.rawData, Integer.valueOf(this.styleType));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.lynxSchema != null) {
            sb.append(", lynx_schema=");
            sb.append(this.lynxSchema);
        }
        if (this.rawData != null) {
            sb.append(", raw_data=");
            sb.append(this.rawData);
        }
        sb.append(", style_type=");
        sb.append(this.styleType);
        sb.replace(0, 2, "FeedDiversitySurvey{");
        sb.append('}');
        return sb.toString();
    }

    public FeedDiversitySurvey(Parcel parcel) {
        super(parcel);
        this.lynxSchema = parcel.readString();
        this.rawData = parcel.readString();
        this.styleType = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeedDiversitySurvey)) {
            return false;
        }
        FeedDiversitySurvey feedDiversitySurvey = (FeedDiversitySurvey) obj;
        if (unknownFields().equals(feedDiversitySurvey.unknownFields()) && Internal.equals(this.lynxSchema, feedDiversitySurvey.lynxSchema) && Internal.equals(this.rawData, feedDiversitySurvey.rawData) && Internal.equals(Integer.valueOf(this.styleType), Integer.valueOf(feedDiversitySurvey.styleType))) {
            return true;
        }
        return false;
    }

    public FeedDiversitySurvey(String str, String str2, Integer num) {
        this(str, str2, num, ByteString.EMPTY);
    }

    public FeedDiversitySurvey(String str, String str2, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.lynxSchema = str;
        this.rawData = str2;
        this.styleType = num.intValue();
    }
}
