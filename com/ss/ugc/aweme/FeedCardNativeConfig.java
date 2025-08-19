package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class FeedCardNativeConfig extends Message<FeedCardNativeConfig, Builder> {
    public static final long serialVersionUID = 0;
    public static final Parcelable.Creator<FeedCardNativeConfig> CREATOR = new C445510HSg(FeedCardNativeConfig.class);
    public static final ProtoAdapter<FeedCardNativeConfig> ADAPTER = new ProtoAdapter_FeedCardNativeConfig();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
    }

    public static final class ProtoAdapter_FeedCardNativeConfig extends ProtoAdapter<FeedCardNativeConfig> {
        public ProtoAdapter_FeedCardNativeConfig() {
            super(FieldEncoding.LENGTH_DELIMITED, FeedCardNativeConfig.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FeedCardNativeConfig feedCardNativeConfig) {
            return feedCardNativeConfig.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FeedCardNativeConfig decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FeedCardNativeConfig feedCardNativeConfig) {
            protoWriter.writeBytes(feedCardNativeConfig.unknownFields());
        }
    }

    public FeedCardNativeConfig() {
        this(ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FeedCardNativeConfig, Builder> {
        @Override // com.squareup.wire.Message.Builder
        public FeedCardNativeConfig build() {
            return new FeedCardNativeConfig(buildUnknownFields());
        }
    }

    public int hashCode() {
        return unknownFields().hashCode();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.replace(0, 2, "FeedCardNativeConfig{");
        sb.append('}');
        return sb.toString();
    }

    public FeedCardNativeConfig(ByteString byteString) {
        super(ADAPTER, byteString);
    }

    public FeedCardNativeConfig(Parcel parcel) {
        super(parcel);
        this(ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeedCardNativeConfig)) {
            return false;
        }
        return unknownFields().equals(((Message) obj).unknownFields());
    }
}
