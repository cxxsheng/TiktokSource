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
public final class FeedCardSubscribeCancelConfig extends Message<FeedCardSubscribeCancelConfig, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String id;

    @SerializedName("notice")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String notice;
    public static final Parcelable.Creator<FeedCardSubscribeCancelConfig> CREATOR = new C445510HSg(FeedCardSubscribeCancelConfig.class);
    public static final ProtoAdapter<FeedCardSubscribeCancelConfig> ADAPTER = new ProtoAdapter_FeedCardSubscribeCancelConfig();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.id);
        parcel.writeString(this.notice);
    }

    public static final class ProtoAdapter_FeedCardSubscribeCancelConfig extends ProtoAdapter<FeedCardSubscribeCancelConfig> {
        public ProtoAdapter_FeedCardSubscribeCancelConfig() {
            super(FieldEncoding.LENGTH_DELIMITED, FeedCardSubscribeCancelConfig.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FeedCardSubscribeCancelConfig feedCardSubscribeCancelConfig) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, feedCardSubscribeCancelConfig.id) + protoAdapter.encodedSizeWithTag(2, feedCardSubscribeCancelConfig.notice) + feedCardSubscribeCancelConfig.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FeedCardSubscribeCancelConfig decode(ProtoReader protoReader) {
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
                            builder.notice(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FeedCardSubscribeCancelConfig feedCardSubscribeCancelConfig) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, feedCardSubscribeCancelConfig.id);
            protoAdapter.encodeWithTag(protoWriter, 2, feedCardSubscribeCancelConfig.notice);
            protoWriter.writeBytes(feedCardSubscribeCancelConfig.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<FeedCardSubscribeCancelConfig, Builder> {
        public String id;
        public String notice;

        @Override // com.squareup.wire.Message.Builder
        public FeedCardSubscribeCancelConfig build() {
            return new FeedCardSubscribeCancelConfig(this.id, this.notice, buildUnknownFields());
        }

        public Builder id(String str) {
            this.id = str;
            return this;
        }

        public Builder notice(String str) {
            this.notice = str;
            return this;
        }
    }

    public FeedCardSubscribeCancelConfig() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.id = this.id;
        builder.notice = this.notice;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.id, this.notice);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.id != null) {
            sb.append(", id=");
            sb.append(this.id);
        }
        if (this.notice != null) {
            sb.append(", notice=");
            sb.append(this.notice);
        }
        sb.replace(0, 2, "FeedCardSubscribeCancelConfig{");
        sb.append('}');
        return sb.toString();
    }

    public FeedCardSubscribeCancelConfig(Parcel parcel) {
        super(parcel);
        this.id = parcel.readString();
        this.notice = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeedCardSubscribeCancelConfig)) {
            return false;
        }
        FeedCardSubscribeCancelConfig feedCardSubscribeCancelConfig = (FeedCardSubscribeCancelConfig) obj;
        if (unknownFields().equals(feedCardSubscribeCancelConfig.unknownFields()) && Internal.equals(this.id, feedCardSubscribeCancelConfig.id) && Internal.equals(this.notice, feedCardSubscribeCancelConfig.notice)) {
            return true;
        }
        return false;
    }

    public FeedCardSubscribeCancelConfig(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public FeedCardSubscribeCancelConfig(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.notice = str2;
    }
}
