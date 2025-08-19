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
public final class SeriesHighlight extends Message<SeriesHighlight, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("auth_token")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String authToken;

    @SerializedName("parent_item_create_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long parentItemCreateTime;

    @SerializedName("parent_item_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String parentItemId;

    @SerializedName("start_time_msec")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long startTimeMsec;
    public static final Parcelable.Creator<SeriesHighlight> CREATOR = new C445510HSg(SeriesHighlight.class);
    public static final ProtoAdapter<SeriesHighlight> ADAPTER = new ProtoAdapter_SeriesHighlight();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.parentItemId);
        parcel.writeLong(this.parentItemCreateTime);
        parcel.writeLong(this.startTimeMsec);
        parcel.writeString(this.authToken);
    }

    public static final class ProtoAdapter_SeriesHighlight extends ProtoAdapter<SeriesHighlight> {
        public ProtoAdapter_SeriesHighlight() {
            super(FieldEncoding.LENGTH_DELIMITED, SeriesHighlight.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SeriesHighlight seriesHighlight) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, seriesHighlight.parentItemId);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, Long.valueOf(seriesHighlight.parentItemCreateTime)) + protoAdapter2.encodedSizeWithTag(3, Long.valueOf(seriesHighlight.startTimeMsec)) + protoAdapter.encodedSizeWithTag(4, seriesHighlight.authToken) + seriesHighlight.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SeriesHighlight decode(ProtoReader protoReader) {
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
                                    builder.auth_token(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.start_time_msec(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.parent_item_create_time(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.parent_item_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SeriesHighlight seriesHighlight) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, seriesHighlight.parentItemId);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 2, Long.valueOf(seriesHighlight.parentItemCreateTime));
            protoAdapter2.encodeWithTag(protoWriter, 3, Long.valueOf(seriesHighlight.startTimeMsec));
            protoAdapter.encodeWithTag(protoWriter, 4, seriesHighlight.authToken);
            protoWriter.writeBytes(seriesHighlight.unknownFields());
        }
    }

    public SeriesHighlight() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<SeriesHighlight, Builder> {
        public String auth_token;
        public long parent_item_create_time;
        public String parent_item_id;
        public long start_time_msec;

        @Override // com.squareup.wire.Message.Builder
        public SeriesHighlight build() {
            return new SeriesHighlight(this.parent_item_id, Long.valueOf(this.parent_item_create_time), Long.valueOf(this.start_time_msec), this.auth_token, buildUnknownFields());
        }

        public Builder auth_token(String str) {
            this.auth_token = str;
            return this;
        }

        public Builder parent_item_id(String str) {
            this.parent_item_id = str;
            return this;
        }

        public Builder parent_item_create_time(Long l) {
            if (l == null) {
                return this;
            }
            this.parent_item_create_time = l.longValue();
            return this;
        }

        public Builder start_time_msec(Long l) {
            if (l == null) {
                return this;
            }
            this.start_time_msec = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.parent_item_id = this.parentItemId;
        builder.parent_item_create_time = this.parentItemCreateTime;
        builder.start_time_msec = this.startTimeMsec;
        builder.auth_token = this.authToken;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.parentItemId, Long.valueOf(this.parentItemCreateTime), Long.valueOf(this.startTimeMsec), this.authToken);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.parentItemId != null) {
            sb.append(", parent_item_id=");
            sb.append(this.parentItemId);
        }
        sb.append(", parent_item_create_time=");
        sb.append(this.parentItemCreateTime);
        sb.append(", start_time_msec=");
        sb.append(this.startTimeMsec);
        if (this.authToken != null) {
            sb.append(", auth_token=");
            sb.append(this.authToken);
        }
        sb.replace(0, 2, "SeriesHighlight{");
        sb.append('}');
        return sb.toString();
    }

    public SeriesHighlight(Parcel parcel) {
        super(parcel);
        this.parentItemId = parcel.readString();
        this.parentItemCreateTime = parcel.readLong();
        this.startTimeMsec = parcel.readLong();
        this.authToken = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SeriesHighlight)) {
            return false;
        }
        SeriesHighlight seriesHighlight = (SeriesHighlight) obj;
        if (unknownFields().equals(seriesHighlight.unknownFields()) && Internal.equals(this.parentItemId, seriesHighlight.parentItemId) && Internal.equals(Long.valueOf(this.parentItemCreateTime), Long.valueOf(seriesHighlight.parentItemCreateTime)) && Internal.equals(Long.valueOf(this.startTimeMsec), Long.valueOf(seriesHighlight.startTimeMsec)) && Internal.equals(this.authToken, seriesHighlight.authToken)) {
            return true;
        }
        return false;
    }

    public SeriesHighlight(String str, Long l, Long l2, String str2) {
        this(str, l, l2, str2, ByteString.EMPTY);
    }

    public SeriesHighlight(String str, Long l, Long l2, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.parentItemId = str;
        this.parentItemCreateTime = l.longValue();
        this.startTimeMsec = l2.longValue();
        this.authToken = str2;
    }
}
