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
public final class FeedCardSubscribePopupThumbnailConfig extends Message<FeedCardSubscribePopupThumbnailConfig, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("instruction")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String instruction;

    @SerializedName("picUrl")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String picurl;
    public static final Parcelable.Creator<FeedCardSubscribePopupThumbnailConfig> CREATOR = new C445510HSg(FeedCardSubscribePopupThumbnailConfig.class);
    public static final ProtoAdapter<FeedCardSubscribePopupThumbnailConfig> ADAPTER = new ProtoAdapter_FeedCardSubscribePopupThumbnailConfig();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.picurl);
        parcel.writeString(this.instruction);
    }

    public static final class ProtoAdapter_FeedCardSubscribePopupThumbnailConfig extends ProtoAdapter<FeedCardSubscribePopupThumbnailConfig> {
        public ProtoAdapter_FeedCardSubscribePopupThumbnailConfig() {
            super(FieldEncoding.LENGTH_DELIMITED, FeedCardSubscribePopupThumbnailConfig.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FeedCardSubscribePopupThumbnailConfig feedCardSubscribePopupThumbnailConfig) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, feedCardSubscribePopupThumbnailConfig.picurl) + protoAdapter.encodedSizeWithTag(2, feedCardSubscribePopupThumbnailConfig.instruction) + feedCardSubscribePopupThumbnailConfig.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FeedCardSubscribePopupThumbnailConfig decode(ProtoReader protoReader) {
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
                            builder.instruction(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.picUrl(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FeedCardSubscribePopupThumbnailConfig feedCardSubscribePopupThumbnailConfig) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, feedCardSubscribePopupThumbnailConfig.picurl);
            protoAdapter.encodeWithTag(protoWriter, 2, feedCardSubscribePopupThumbnailConfig.instruction);
            protoWriter.writeBytes(feedCardSubscribePopupThumbnailConfig.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<FeedCardSubscribePopupThumbnailConfig, Builder> {
        public String instruction;
        public String picUrl;

        @Override // com.squareup.wire.Message.Builder
        public FeedCardSubscribePopupThumbnailConfig build() {
            return new FeedCardSubscribePopupThumbnailConfig(this.picUrl, this.instruction, buildUnknownFields());
        }

        public Builder instruction(String str) {
            this.instruction = str;
            return this;
        }

        public Builder picUrl(String str) {
            this.picUrl = str;
            return this;
        }
    }

    public FeedCardSubscribePopupThumbnailConfig() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.picUrl = this.picurl;
        builder.instruction = this.instruction;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.picurl, this.instruction);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.picurl != null) {
            sb.append(", picUrl=");
            sb.append(this.picurl);
        }
        if (this.instruction != null) {
            sb.append(", instruction=");
            sb.append(this.instruction);
        }
        sb.replace(0, 2, "FeedCardSubscribePopupThumbnailConfig{");
        sb.append('}');
        return sb.toString();
    }

    public FeedCardSubscribePopupThumbnailConfig(Parcel parcel) {
        super(parcel);
        this.picurl = parcel.readString();
        this.instruction = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeedCardSubscribePopupThumbnailConfig)) {
            return false;
        }
        FeedCardSubscribePopupThumbnailConfig feedCardSubscribePopupThumbnailConfig = (FeedCardSubscribePopupThumbnailConfig) obj;
        if (unknownFields().equals(feedCardSubscribePopupThumbnailConfig.unknownFields()) && Internal.equals(this.picurl, feedCardSubscribePopupThumbnailConfig.picurl) && Internal.equals(this.instruction, feedCardSubscribePopupThumbnailConfig.instruction)) {
            return true;
        }
        return false;
    }

    public FeedCardSubscribePopupThumbnailConfig(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public FeedCardSubscribePopupThumbnailConfig(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.picurl = str;
        this.instruction = str2;
    }
}
