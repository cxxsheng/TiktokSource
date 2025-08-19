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
public final class FeedCardEventTrackInfo extends Message<FeedCardEventTrackInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("business_info")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String businessInfo;

    @SerializedName("trans_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String transType;
    public static final Parcelable.Creator<FeedCardEventTrackInfo> CREATOR = new C445510HSg(FeedCardEventTrackInfo.class);
    public static final ProtoAdapter<FeedCardEventTrackInfo> ADAPTER = new ProtoAdapter_FeedCardEventTrackInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.transType);
        parcel.writeString(this.businessInfo);
    }

    public static final class ProtoAdapter_FeedCardEventTrackInfo extends ProtoAdapter<FeedCardEventTrackInfo> {
        public ProtoAdapter_FeedCardEventTrackInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, FeedCardEventTrackInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FeedCardEventTrackInfo feedCardEventTrackInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, feedCardEventTrackInfo.transType) + protoAdapter.encodedSizeWithTag(2, feedCardEventTrackInfo.businessInfo) + feedCardEventTrackInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FeedCardEventTrackInfo decode(ProtoReader protoReader) {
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
                            builder.business_info(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.trans_type(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FeedCardEventTrackInfo feedCardEventTrackInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, feedCardEventTrackInfo.transType);
            protoAdapter.encodeWithTag(protoWriter, 2, feedCardEventTrackInfo.businessInfo);
            protoWriter.writeBytes(feedCardEventTrackInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<FeedCardEventTrackInfo, Builder> {
        public String business_info;
        public String trans_type;

        @Override // com.squareup.wire.Message.Builder
        public FeedCardEventTrackInfo build() {
            return new FeedCardEventTrackInfo(this.trans_type, this.business_info, buildUnknownFields());
        }

        public Builder business_info(String str) {
            this.business_info = str;
            return this;
        }

        public Builder trans_type(String str) {
            this.trans_type = str;
            return this;
        }
    }

    public FeedCardEventTrackInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.trans_type = this.transType;
        builder.business_info = this.businessInfo;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.transType, this.businessInfo);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.transType != null) {
            sb.append(", trans_type=");
            sb.append(this.transType);
        }
        if (this.businessInfo != null) {
            sb.append(", business_info=");
            sb.append(this.businessInfo);
        }
        sb.replace(0, 2, "FeedCardEventTrackInfo{");
        sb.append('}');
        return sb.toString();
    }

    public FeedCardEventTrackInfo(Parcel parcel) {
        super(parcel);
        this.transType = parcel.readString();
        this.businessInfo = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeedCardEventTrackInfo)) {
            return false;
        }
        FeedCardEventTrackInfo feedCardEventTrackInfo = (FeedCardEventTrackInfo) obj;
        if (unknownFields().equals(feedCardEventTrackInfo.unknownFields()) && Internal.equals(this.transType, feedCardEventTrackInfo.transType) && Internal.equals(this.businessInfo, feedCardEventTrackInfo.businessInfo)) {
            return true;
        }
        return false;
    }

    public FeedCardEventTrackInfo(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public FeedCardEventTrackInfo(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.transType = str;
        this.businessInfo = str2;
    }
}
