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
public final class BtnTextInfo extends Message<BtnTextInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String content;
    public static final Parcelable.Creator<BtnTextInfo> CREATOR = new C445510HSg(BtnTextInfo.class);
    public static final ProtoAdapter<BtnTextInfo> ADAPTER = new ProtoAdapter_BtnTextInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.content);
    }

    public static final class ProtoAdapter_BtnTextInfo extends ProtoAdapter<BtnTextInfo> {
        public ProtoAdapter_BtnTextInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, BtnTextInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BtnTextInfo btnTextInfo) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, btnTextInfo.content) + btnTextInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BtnTextInfo decode(ProtoReader protoReader) {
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
        public void encode(ProtoWriter protoWriter, BtnTextInfo btnTextInfo) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, btnTextInfo.content);
            protoWriter.writeBytes(btnTextInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BtnTextInfo, Builder> {
        public String content;

        @Override // com.squareup.wire.Message.Builder
        public BtnTextInfo build() {
            return new BtnTextInfo(this.content, buildUnknownFields());
        }

        public Builder content(String str) {
            this.content = str;
            return this;
        }
    }

    public BtnTextInfo() {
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
        sb.replace(0, 2, "BtnTextInfo{");
        sb.append('}');
        return sb.toString();
    }

    public BtnTextInfo(String str) {
        this(str, ByteString.EMPTY);
    }

    public BtnTextInfo(Parcel parcel) {
        super(parcel);
        this.content = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BtnTextInfo)) {
            return false;
        }
        BtnTextInfo btnTextInfo = (BtnTextInfo) obj;
        if (unknownFields().equals(btnTextInfo.unknownFields()) && Internal.equals(this.content, btnTextInfo.content)) {
            return true;
        }
        return false;
    }

    public BtnTextInfo(String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.content = str;
    }
}
