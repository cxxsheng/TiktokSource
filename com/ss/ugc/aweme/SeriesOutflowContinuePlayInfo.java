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
public final class SeriesOutflowContinuePlayInfo extends Message<SeriesOutflowContinuePlayInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("next_item_episode")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long nextItemEpisode;
    public static final Parcelable.Creator<SeriesOutflowContinuePlayInfo> CREATOR = new C445510HSg(SeriesOutflowContinuePlayInfo.class);
    public static final ProtoAdapter<SeriesOutflowContinuePlayInfo> ADAPTER = new ProtoAdapter_SeriesOutflowContinuePlayInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.nextItemEpisode);
    }

    public static final class ProtoAdapter_SeriesOutflowContinuePlayInfo extends ProtoAdapter<SeriesOutflowContinuePlayInfo> {
        public ProtoAdapter_SeriesOutflowContinuePlayInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, SeriesOutflowContinuePlayInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SeriesOutflowContinuePlayInfo seriesOutflowContinuePlayInfo) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(seriesOutflowContinuePlayInfo.nextItemEpisode)) + seriesOutflowContinuePlayInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SeriesOutflowContinuePlayInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.next_item_episode(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SeriesOutflowContinuePlayInfo seriesOutflowContinuePlayInfo) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(seriesOutflowContinuePlayInfo.nextItemEpisode));
            protoWriter.writeBytes(seriesOutflowContinuePlayInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SeriesOutflowContinuePlayInfo, Builder> {
        public long next_item_episode;

        @Override // com.squareup.wire.Message.Builder
        public SeriesOutflowContinuePlayInfo build() {
            return new SeriesOutflowContinuePlayInfo(Long.valueOf(this.next_item_episode), buildUnknownFields());
        }

        public Builder next_item_episode(Long l) {
            if (l == null) {
                return this;
            }
            this.next_item_episode = l.longValue();
            return this;
        }
    }

    public SeriesOutflowContinuePlayInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.nextItemEpisode));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.next_item_episode = this.nextItemEpisode;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", next_item_episode=");
        sb.append(this.nextItemEpisode);
        sb.replace(0, 2, "SeriesOutflowContinuePlayInfo{");
        sb.append('}');
        return sb.toString();
    }

    public SeriesOutflowContinuePlayInfo(Long l) {
        this(l, ByteString.EMPTY);
    }

    public SeriesOutflowContinuePlayInfo(Parcel parcel) {
        super(parcel);
        this.nextItemEpisode = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SeriesOutflowContinuePlayInfo)) {
            return false;
        }
        SeriesOutflowContinuePlayInfo seriesOutflowContinuePlayInfo = (SeriesOutflowContinuePlayInfo) obj;
        if (unknownFields().equals(seriesOutflowContinuePlayInfo.unknownFields()) && Internal.equals(Long.valueOf(this.nextItemEpisode), Long.valueOf(seriesOutflowContinuePlayInfo.nextItemEpisode))) {
            return true;
        }
        return false;
    }

    public SeriesOutflowContinuePlayInfo(Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.nextItemEpisode = l.longValue();
    }
}
