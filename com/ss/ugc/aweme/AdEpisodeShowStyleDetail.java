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
public final class AdEpisodeShowStyleDetail extends Message<AdEpisodeShowStyleDetail, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("ad_show_style")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int adShowStyle;

    @SerializedName("episode")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int episode;
    public static final Parcelable.Creator<AdEpisodeShowStyleDetail> CREATOR = new C445510HSg(AdEpisodeShowStyleDetail.class);
    public static final ProtoAdapter<AdEpisodeShowStyleDetail> ADAPTER = new ProtoAdapter_AdEpisodeShowStyleDetail();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.episode);
        parcel.writeInt(this.adShowStyle);
    }

    public static final class ProtoAdapter_AdEpisodeShowStyleDetail extends ProtoAdapter<AdEpisodeShowStyleDetail> {
        public ProtoAdapter_AdEpisodeShowStyleDetail() {
            super(FieldEncoding.LENGTH_DELIMITED, AdEpisodeShowStyleDetail.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AdEpisodeShowStyleDetail adEpisodeShowStyleDetail) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, Integer.valueOf(adEpisodeShowStyleDetail.episode)) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(adEpisodeShowStyleDetail.adShowStyle)) + adEpisodeShowStyleDetail.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AdEpisodeShowStyleDetail decode(ProtoReader protoReader) {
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
                            builder.ad_show_style(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.episode(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AdEpisodeShowStyleDetail adEpisodeShowStyleDetail) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(adEpisodeShowStyleDetail.episode));
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(adEpisodeShowStyleDetail.adShowStyle));
            protoWriter.writeBytes(adEpisodeShowStyleDetail.unknownFields());
        }
    }

    public AdEpisodeShowStyleDetail() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AdEpisodeShowStyleDetail, Builder> {
        public int ad_show_style;
        public int episode;

        @Override // com.squareup.wire.Message.Builder
        public AdEpisodeShowStyleDetail build() {
            return new AdEpisodeShowStyleDetail(Integer.valueOf(this.episode), Integer.valueOf(this.ad_show_style), buildUnknownFields());
        }

        public Builder ad_show_style(Integer num) {
            if (num == null) {
                return this;
            }
            this.ad_show_style = num.intValue();
            return this;
        }

        public Builder episode(Integer num) {
            if (num == null) {
                return this;
            }
            this.episode = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.episode = this.episode;
        builder.ad_show_style = this.adShowStyle;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.episode), Integer.valueOf(this.adShowStyle));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", episode=");
        sb.append(this.episode);
        sb.append(", ad_show_style=");
        sb.append(this.adShowStyle);
        sb.replace(0, 2, "AdEpisodeShowStyleDetail{");
        sb.append('}');
        return sb.toString();
    }

    public AdEpisodeShowStyleDetail(Parcel parcel) {
        super(parcel);
        this.episode = parcel.readInt();
        this.adShowStyle = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AdEpisodeShowStyleDetail)) {
            return false;
        }
        AdEpisodeShowStyleDetail adEpisodeShowStyleDetail = (AdEpisodeShowStyleDetail) obj;
        if (unknownFields().equals(adEpisodeShowStyleDetail.unknownFields()) && Internal.equals(Integer.valueOf(this.episode), Integer.valueOf(adEpisodeShowStyleDetail.episode)) && Internal.equals(Integer.valueOf(this.adShowStyle), Integer.valueOf(adEpisodeShowStyleDetail.adShowStyle))) {
            return true;
        }
        return false;
    }

    public AdEpisodeShowStyleDetail(Integer num, Integer num2) {
        this(num, num2, ByteString.EMPTY);
    }

    public AdEpisodeShowStyleDetail(Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.episode = num.intValue();
        this.adShowStyle = num2.intValue();
    }
}
