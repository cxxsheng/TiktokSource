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
public final class SeriesPlayDetailInfo extends Message<SeriesPlayDetailInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("item_title_prefix")
    @WireField(adapter = "com.ss.ugc.aweme.SeriesItemTitlePrefix#ADAPTER", tag = 2)
    public SeriesItemTitlePrefix itemTitlePrefix;

    @SerializedName("outflow_continue_play_info")
    @WireField(adapter = "com.ss.ugc.aweme.SeriesOutflowContinuePlayInfo#ADAPTER", tag = 1)
    public SeriesOutflowContinuePlayInfo outflowContinuePlayInfo;

    @SerializedName("series_aweme_index")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long seriesAwemeIndex;
    public static final Parcelable.Creator<SeriesPlayDetailInfo> CREATOR = new C445510HSg(SeriesPlayDetailInfo.class);
    public static final ProtoAdapter<SeriesPlayDetailInfo> ADAPTER = new ProtoAdapter_SeriesPlayDetailInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.outflowContinuePlayInfo, i);
        parcel.writeParcelable(this.itemTitlePrefix, i);
        parcel.writeLong(this.seriesAwemeIndex);
    }

    public static final class ProtoAdapter_SeriesPlayDetailInfo extends ProtoAdapter<SeriesPlayDetailInfo> {
        public ProtoAdapter_SeriesPlayDetailInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, SeriesPlayDetailInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SeriesPlayDetailInfo seriesPlayDetailInfo) {
            return SeriesOutflowContinuePlayInfo.ADAPTER.encodedSizeWithTag(1, seriesPlayDetailInfo.outflowContinuePlayInfo) + SeriesItemTitlePrefix.ADAPTER.encodedSizeWithTag(2, seriesPlayDetailInfo.itemTitlePrefix) + ProtoAdapter.INT64.encodedSizeWithTag(3, Long.valueOf(seriesPlayDetailInfo.seriesAwemeIndex)) + seriesPlayDetailInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SeriesPlayDetailInfo decode(ProtoReader protoReader) {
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
                                builder.series_aweme_index(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.item_title_prefix(SeriesItemTitlePrefix.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.outflow_continue_play_info(SeriesOutflowContinuePlayInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SeriesPlayDetailInfo seriesPlayDetailInfo) {
            SeriesOutflowContinuePlayInfo.ADAPTER.encodeWithTag(protoWriter, 1, seriesPlayDetailInfo.outflowContinuePlayInfo);
            SeriesItemTitlePrefix.ADAPTER.encodeWithTag(protoWriter, 2, seriesPlayDetailInfo.itemTitlePrefix);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, Long.valueOf(seriesPlayDetailInfo.seriesAwemeIndex));
            protoWriter.writeBytes(seriesPlayDetailInfo.unknownFields());
        }
    }

    public SeriesPlayDetailInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<SeriesPlayDetailInfo, Builder> {
        public SeriesItemTitlePrefix item_title_prefix;
        public SeriesOutflowContinuePlayInfo outflow_continue_play_info;
        public long series_aweme_index;

        @Override // com.squareup.wire.Message.Builder
        public SeriesPlayDetailInfo build() {
            return new SeriesPlayDetailInfo(this.outflow_continue_play_info, this.item_title_prefix, Long.valueOf(this.series_aweme_index), buildUnknownFields());
        }

        public Builder item_title_prefix(SeriesItemTitlePrefix seriesItemTitlePrefix) {
            this.item_title_prefix = seriesItemTitlePrefix;
            return this;
        }

        public Builder outflow_continue_play_info(SeriesOutflowContinuePlayInfo seriesOutflowContinuePlayInfo) {
            this.outflow_continue_play_info = seriesOutflowContinuePlayInfo;
            return this;
        }

        public Builder series_aweme_index(Long l) {
            if (l == null) {
                return this;
            }
            this.series_aweme_index = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.outflow_continue_play_info = this.outflowContinuePlayInfo;
        builder.item_title_prefix = this.itemTitlePrefix;
        builder.series_aweme_index = this.seriesAwemeIndex;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.outflowContinuePlayInfo, this.itemTitlePrefix, Long.valueOf(this.seriesAwemeIndex));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.outflowContinuePlayInfo != null) {
            sb.append(", outflow_continue_play_info=");
            sb.append(this.outflowContinuePlayInfo);
        }
        if (this.itemTitlePrefix != null) {
            sb.append(", item_title_prefix=");
            sb.append(this.itemTitlePrefix);
        }
        sb.append(", series_aweme_index=");
        sb.append(this.seriesAwemeIndex);
        sb.replace(0, 2, "SeriesPlayDetailInfo{");
        sb.append('}');
        return sb.toString();
    }

    public SeriesPlayDetailInfo(Parcel parcel) {
        super(parcel);
        this.outflowContinuePlayInfo = (SeriesOutflowContinuePlayInfo) parcel.readParcelable(SeriesOutflowContinuePlayInfo.class.getClassLoader());
        this.itemTitlePrefix = (SeriesItemTitlePrefix) parcel.readParcelable(SeriesItemTitlePrefix.class.getClassLoader());
        this.seriesAwemeIndex = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SeriesPlayDetailInfo)) {
            return false;
        }
        SeriesPlayDetailInfo seriesPlayDetailInfo = (SeriesPlayDetailInfo) obj;
        if (unknownFields().equals(seriesPlayDetailInfo.unknownFields()) && Internal.equals(this.outflowContinuePlayInfo, seriesPlayDetailInfo.outflowContinuePlayInfo) && Internal.equals(this.itemTitlePrefix, seriesPlayDetailInfo.itemTitlePrefix) && Internal.equals(Long.valueOf(this.seriesAwemeIndex), Long.valueOf(seriesPlayDetailInfo.seriesAwemeIndex))) {
            return true;
        }
        return false;
    }

    public SeriesPlayDetailInfo(SeriesOutflowContinuePlayInfo seriesOutflowContinuePlayInfo, SeriesItemTitlePrefix seriesItemTitlePrefix, Long l) {
        this(seriesOutflowContinuePlayInfo, seriesItemTitlePrefix, l, ByteString.EMPTY);
    }

    public SeriesPlayDetailInfo(SeriesOutflowContinuePlayInfo seriesOutflowContinuePlayInfo, SeriesItemTitlePrefix seriesItemTitlePrefix, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.outflowContinuePlayInfo = seriesOutflowContinuePlayInfo;
        this.itemTitlePrefix = seriesItemTitlePrefix;
        this.seriesAwemeIndex = l.longValue();
    }
}
