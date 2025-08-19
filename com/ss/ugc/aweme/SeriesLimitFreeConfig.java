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
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class SeriesLimitFreeConfig extends Message<SeriesLimitFreeConfig, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("continue_play_free_num")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int continuePlayFreeNum;

    @SerializedName("episodes")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 5)
    public List<Long> episodes;

    @SerializedName("total_free_percent")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int totalFreePercent;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int type;

    @SerializedName("version")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long version;
    public static final Parcelable.Creator<SeriesLimitFreeConfig> CREATOR = new C445510HSg(SeriesLimitFreeConfig.class);
    public static final ProtoAdapter<SeriesLimitFreeConfig> ADAPTER = new ProtoAdapter_SeriesLimitFreeConfig();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.type);
        parcel.writeInt(this.continuePlayFreeNum);
        parcel.writeLong(this.version);
        parcel.writeInt(this.totalFreePercent);
        parcel.writeList(this.episodes);
    }

    public static final class ProtoAdapter_SeriesLimitFreeConfig extends ProtoAdapter<SeriesLimitFreeConfig> {
        public ProtoAdapter_SeriesLimitFreeConfig() {
            super(FieldEncoding.LENGTH_DELIMITED, SeriesLimitFreeConfig.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SeriesLimitFreeConfig decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.episodes.add(ProtoAdapter.INT64.decode(protoReader));
                                    }
                                } else {
                                    builder.total_free_percent(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.version(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.continue_play_free_num(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SeriesLimitFreeConfig seriesLimitFreeConfig) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Integer.valueOf(seriesLimitFreeConfig.type)) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(seriesLimitFreeConfig.continuePlayFreeNum));
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, Long.valueOf(seriesLimitFreeConfig.version)) + protoAdapter.encodedSizeWithTag(4, Integer.valueOf(seriesLimitFreeConfig.totalFreePercent)) + protoAdapter2.asRepeated().encodedSizeWithTag(5, seriesLimitFreeConfig.episodes) + seriesLimitFreeConfig.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SeriesLimitFreeConfig seriesLimitFreeConfig) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(seriesLimitFreeConfig.type));
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(seriesLimitFreeConfig.continuePlayFreeNum));
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 3, Long.valueOf(seriesLimitFreeConfig.version));
            protoAdapter.encodeWithTag(protoWriter, 4, Integer.valueOf(seriesLimitFreeConfig.totalFreePercent));
            protoAdapter2.asRepeated().encodeWithTag(protoWriter, 5, seriesLimitFreeConfig.episodes);
            protoWriter.writeBytes(seriesLimitFreeConfig.unknownFields());
        }
    }

    public SeriesLimitFreeConfig() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<SeriesLimitFreeConfig, Builder> {
        public int continue_play_free_num;
        public List<Long> episodes = Internal.newMutableList();
        public int total_free_percent;
        public int type;
        public long version;

        @Override // com.squareup.wire.Message.Builder
        public SeriesLimitFreeConfig build() {
            return new SeriesLimitFreeConfig(Integer.valueOf(this.type), Integer.valueOf(this.continue_play_free_num), Long.valueOf(this.version), Integer.valueOf(this.total_free_percent), this.episodes, buildUnknownFields());
        }

        public Builder episodes(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.episodes = list;
            return this;
        }

        public Builder continue_play_free_num(Integer num) {
            if (num == null) {
                return this;
            }
            this.continue_play_free_num = num.intValue();
            return this;
        }

        public Builder total_free_percent(Integer num) {
            if (num == null) {
                return this;
            }
            this.total_free_percent = num.intValue();
            return this;
        }

        public Builder type(Integer num) {
            if (num == null) {
                return this;
            }
            this.type = num.intValue();
            return this;
        }

        public Builder version(Long l) {
            if (l == null) {
                return this;
            }
            this.version = l.longValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.type), Integer.valueOf(this.continuePlayFreeNum), Long.valueOf(this.version), Integer.valueOf(this.totalFreePercent), this.episodes);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.type = this.type;
        builder.continue_play_free_num = this.continuePlayFreeNum;
        builder.version = this.version;
        builder.total_free_percent = this.totalFreePercent;
        builder.episodes = Internal.copyOf("episodes", this.episodes);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", continue_play_free_num=");
        sb.append(this.continuePlayFreeNum);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", total_free_percent=");
        sb.append(this.totalFreePercent);
        List<Long> list = this.episodes;
        if (list != null && !list.isEmpty()) {
            sb.append(", episodes=");
            sb.append(this.episodes);
        }
        sb.replace(0, 2, "SeriesLimitFreeConfig{");
        sb.append('}');
        return sb.toString();
    }

    public SeriesLimitFreeConfig(Parcel parcel) {
        super(parcel);
        this.type = parcel.readInt();
        this.continuePlayFreeNum = parcel.readInt();
        this.version = parcel.readLong();
        this.totalFreePercent = parcel.readInt();
        this.episodes = parcel.readArrayList(SeriesLimitFreeConfig.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SeriesLimitFreeConfig)) {
            return false;
        }
        SeriesLimitFreeConfig seriesLimitFreeConfig = (SeriesLimitFreeConfig) obj;
        if (unknownFields().equals(seriesLimitFreeConfig.unknownFields()) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(seriesLimitFreeConfig.type)) && Internal.equals(Integer.valueOf(this.continuePlayFreeNum), Integer.valueOf(seriesLimitFreeConfig.continuePlayFreeNum)) && Internal.equals(Long.valueOf(this.version), Long.valueOf(seriesLimitFreeConfig.version)) && Internal.equals(Integer.valueOf(this.totalFreePercent), Integer.valueOf(seriesLimitFreeConfig.totalFreePercent)) && Internal.equals(this.episodes, seriesLimitFreeConfig.episodes)) {
            return true;
        }
        return false;
    }

    public SeriesLimitFreeConfig(Integer num, Integer num2, Long l, Integer num3, List<Long> list) {
        this(num, num2, l, num3, list, ByteString.EMPTY);
    }

    public SeriesLimitFreeConfig(Integer num, Integer num2, Long l, Integer num3, List<Long> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = num.intValue();
        this.continuePlayFreeNum = num2.intValue();
        this.version = l.longValue();
        this.totalFreePercent = num3.intValue();
        this.episodes = Internal.immutableCopyOf("episodes", list);
    }
}
