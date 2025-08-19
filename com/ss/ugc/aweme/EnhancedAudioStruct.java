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
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class EnhancedAudioStruct extends Message<EnhancedAudioStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("bit_rate")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int bitRate;

    @SerializedName("loudness")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 2)
    public double loudness;

    @SerializedName("peak")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 3)
    public double peak;

    @SerializedName("play_addr")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 1)
    public UrlModel playAddr;
    public static final Parcelable.Creator<EnhancedAudioStruct> CREATOR = new C445510HSg(EnhancedAudioStruct.class);
    public static final ProtoAdapter<EnhancedAudioStruct> ADAPTER = new ProtoAdapter_EnhancedAudioStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.playAddr, i);
        parcel.writeDouble(this.loudness);
        parcel.writeDouble(this.peak);
        parcel.writeInt(this.bitRate);
    }

    public static final class ProtoAdapter_EnhancedAudioStruct extends ProtoAdapter<EnhancedAudioStruct> {
        public ProtoAdapter_EnhancedAudioStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, EnhancedAudioStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EnhancedAudioStruct enhancedAudioStruct) {
            int iEncodedSizeWithTag = UrlModel.ADAPTER.encodedSizeWithTag(1, enhancedAudioStruct.playAddr);
            ProtoAdapter<Double> protoAdapter = ProtoAdapter.DOUBLE;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, Double.valueOf(enhancedAudioStruct.loudness)) + protoAdapter.encodedSizeWithTag(3, Double.valueOf(enhancedAudioStruct.peak)) + ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(enhancedAudioStruct.bitRate)) + enhancedAudioStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EnhancedAudioStruct decode(ProtoReader protoReader) {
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
                                    builder.bit_rate(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.peak(ProtoAdapter.DOUBLE.decode(protoReader));
                            }
                        } else {
                            builder.loudness(ProtoAdapter.DOUBLE.decode(protoReader));
                        }
                    } else {
                        builder.play_addr(UrlModel.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, EnhancedAudioStruct enhancedAudioStruct) {
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 1, enhancedAudioStruct.playAddr);
            ProtoAdapter<Double> protoAdapter = ProtoAdapter.DOUBLE;
            protoAdapter.encodeWithTag(protoWriter, 2, Double.valueOf(enhancedAudioStruct.loudness));
            protoAdapter.encodeWithTag(protoWriter, 3, Double.valueOf(enhancedAudioStruct.peak));
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(enhancedAudioStruct.bitRate));
            protoWriter.writeBytes(enhancedAudioStruct.unknownFields());
        }
    }

    public EnhancedAudioStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<EnhancedAudioStruct, Builder> {
        public int bit_rate;
        public double loudness;
        public double peak;
        public UrlModel play_addr;

        @Override // com.squareup.wire.Message.Builder
        public EnhancedAudioStruct build() {
            return new EnhancedAudioStruct(this.play_addr, Double.valueOf(this.loudness), Double.valueOf(this.peak), Integer.valueOf(this.bit_rate), buildUnknownFields());
        }

        public Builder play_addr(UrlModel urlModel) {
            this.play_addr = urlModel;
            return this;
        }

        public Builder bit_rate(Integer num) {
            if (num == null) {
                return this;
            }
            this.bit_rate = num.intValue();
            return this;
        }

        public Builder loudness(Double d) {
            if (d == null) {
                return this;
            }
            this.loudness = d.doubleValue();
            return this;
        }

        public Builder peak(Double d) {
            if (d == null) {
                return this;
            }
            this.peak = d.doubleValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.play_addr = this.playAddr;
        builder.loudness = this.loudness;
        builder.peak = this.peak;
        builder.bit_rate = this.bitRate;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.playAddr, Double.valueOf(this.loudness), Double.valueOf(this.peak), Integer.valueOf(this.bitRate));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.playAddr != null) {
            sb.append(", play_addr=");
            sb.append(this.playAddr);
        }
        sb.append(", loudness=");
        sb.append(this.loudness);
        sb.append(", peak=");
        sb.append(this.peak);
        sb.append(", bit_rate=");
        sb.append(this.bitRate);
        sb.replace(0, 2, "EnhancedAudioStruct{");
        sb.append('}');
        return sb.toString();
    }

    public EnhancedAudioStruct(Parcel parcel) {
        super(parcel);
        this.playAddr = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.loudness = parcel.readDouble();
        this.peak = parcel.readDouble();
        this.bitRate = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EnhancedAudioStruct)) {
            return false;
        }
        EnhancedAudioStruct enhancedAudioStruct = (EnhancedAudioStruct) obj;
        if (unknownFields().equals(enhancedAudioStruct.unknownFields()) && Internal.equals(this.playAddr, enhancedAudioStruct.playAddr) && Internal.equals(Double.valueOf(this.loudness), Double.valueOf(enhancedAudioStruct.loudness)) && Internal.equals(Double.valueOf(this.peak), Double.valueOf(enhancedAudioStruct.peak)) && Internal.equals(Integer.valueOf(this.bitRate), Integer.valueOf(enhancedAudioStruct.bitRate))) {
            return true;
        }
        return false;
    }

    public EnhancedAudioStruct(UrlModel urlModel, Double d, Double d2, Integer num) {
        this(urlModel, d, d2, num, ByteString.EMPTY);
    }

    public EnhancedAudioStruct(UrlModel urlModel, Double d, Double d2, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.playAddr = urlModel;
        this.loudness = d.doubleValue();
        this.peak = d2.doubleValue();
        this.bitRate = num.intValue();
    }
}
