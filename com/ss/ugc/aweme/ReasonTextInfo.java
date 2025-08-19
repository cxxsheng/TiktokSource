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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ReasonTextInfo extends Message<ReasonTextInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String content;
    public static final Parcelable.Creator<ReasonTextInfo> CREATOR = new C445510HSg(ReasonTextInfo.class);
    public static final ProtoAdapter<ReasonTextInfo> ADAPTER = new ProtoAdapter_ReasonTextInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.content);
    }

    public static final class ProtoAdapter_ReasonTextInfo extends ProtoAdapter<ReasonTextInfo> {
        public ProtoAdapter_ReasonTextInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ReasonTextInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ReasonTextInfo reasonTextInfo) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, reasonTextInfo.content) + reasonTextInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ReasonTextInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.content(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ReasonTextInfo reasonTextInfo) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, reasonTextInfo.content);
            protoWriter.writeBytes(reasonTextInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ReasonTextInfo, Builder> {
        public String content;

        @Override // com.squareup.wire.Message.Builder
        public ReasonTextInfo build() {
            return new ReasonTextInfo(this.content, buildUnknownFields());
        }

        public Builder content(String str) {
            this.content = str;
            return this;
        }
    }

    public ReasonTextInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.content);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.content = this.content;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.content != null) {
            sb.append(", content=");
            sb.append(this.content);
        }
        sb.replace(0, 2, "ReasonTextInfo{");
        sb.append('}');
        return sb.toString();
    }

    public ReasonTextInfo(String str) {
        this(str, ByteString.EMPTY);
    }

    public ReasonTextInfo(Parcel parcel) {
        super(parcel);
        this.content = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReasonTextInfo)) {
            return false;
        }
        ReasonTextInfo reasonTextInfo = (ReasonTextInfo) obj;
        if (unknownFields().equals(reasonTextInfo.unknownFields()) && Internal.equals(this.content, reasonTextInfo.content)) {
            return true;
        }
        return false;
    }

    public ReasonTextInfo(String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.content = str;
    }
}
