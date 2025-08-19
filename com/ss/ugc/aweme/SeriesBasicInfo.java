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
public final class SeriesBasicInfo extends Message<SeriesBasicInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("series_author_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String seriesAuthorId;

    @SerializedName("series_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String seriesId;
    public static final Parcelable.Creator<SeriesBasicInfo> CREATOR = new C445510HSg(SeriesBasicInfo.class);
    public static final ProtoAdapter<SeriesBasicInfo> ADAPTER = new ProtoAdapter_SeriesBasicInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.seriesId);
        parcel.writeString(this.seriesAuthorId);
    }

    public static final class ProtoAdapter_SeriesBasicInfo extends ProtoAdapter<SeriesBasicInfo> {
        public ProtoAdapter_SeriesBasicInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, SeriesBasicInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SeriesBasicInfo seriesBasicInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, seriesBasicInfo.seriesId) + protoAdapter.encodedSizeWithTag(2, seriesBasicInfo.seriesAuthorId) + seriesBasicInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SeriesBasicInfo decode(ProtoReader protoReader) {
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
                            builder.series_author_id(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.series_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SeriesBasicInfo seriesBasicInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, seriesBasicInfo.seriesId);
            protoAdapter.encodeWithTag(protoWriter, 2, seriesBasicInfo.seriesAuthorId);
            protoWriter.writeBytes(seriesBasicInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SeriesBasicInfo, Builder> {
        public String series_author_id;
        public String series_id;

        @Override // com.squareup.wire.Message.Builder
        public SeriesBasicInfo build() {
            return new SeriesBasicInfo(this.series_id, this.series_author_id, buildUnknownFields());
        }

        public Builder series_author_id(String str) {
            this.series_author_id = str;
            return this;
        }

        public Builder series_id(String str) {
            this.series_id = str;
            return this;
        }
    }

    public SeriesBasicInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.series_id = this.seriesId;
        builder.series_author_id = this.seriesAuthorId;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.seriesId, this.seriesAuthorId);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.seriesId != null) {
            sb.append(", series_id=");
            sb.append(this.seriesId);
        }
        if (this.seriesAuthorId != null) {
            sb.append(", series_author_id=");
            sb.append(this.seriesAuthorId);
        }
        sb.replace(0, 2, "SeriesBasicInfo{");
        sb.append('}');
        return sb.toString();
    }

    public SeriesBasicInfo(Parcel parcel) {
        super(parcel);
        this.seriesId = parcel.readString();
        this.seriesAuthorId = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SeriesBasicInfo)) {
            return false;
        }
        SeriesBasicInfo seriesBasicInfo = (SeriesBasicInfo) obj;
        if (unknownFields().equals(seriesBasicInfo.unknownFields()) && Internal.equals(this.seriesId, seriesBasicInfo.seriesId) && Internal.equals(this.seriesAuthorId, seriesBasicInfo.seriesAuthorId)) {
            return true;
        }
        return false;
    }

    public SeriesBasicInfo(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public SeriesBasicInfo(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.seriesId = str;
        this.seriesAuthorId = str2;
    }
}
