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
public final class LabelTextInfo extends Message<LabelTextInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String content;

    @SerializedName("style")
    @WireField(adapter = "com.ss.ugc.aweme.LabelTextStyle#ADAPTER", tag = 2)
    public LabelTextStyle style;
    public static final Parcelable.Creator<LabelTextInfo> CREATOR = new C445510HSg(LabelTextInfo.class);
    public static final ProtoAdapter<LabelTextInfo> ADAPTER = new ProtoAdapter_LabelTextInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.content);
        parcel.writeParcelable(this.style, i);
    }

    public static final class ProtoAdapter_LabelTextInfo extends ProtoAdapter<LabelTextInfo> {
        public ProtoAdapter_LabelTextInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, LabelTextInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LabelTextInfo labelTextInfo) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, labelTextInfo.content) + LabelTextStyle.ADAPTER.encodedSizeWithTag(2, labelTextInfo.style) + labelTextInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LabelTextInfo decode(ProtoReader protoReader) {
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
                            builder.style(LabelTextStyle.ADAPTER.decode(protoReader));
                        }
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
        public void encode(ProtoWriter protoWriter, LabelTextInfo labelTextInfo) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, labelTextInfo.content);
            LabelTextStyle.ADAPTER.encodeWithTag(protoWriter, 2, labelTextInfo.style);
            protoWriter.writeBytes(labelTextInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<LabelTextInfo, Builder> {
        public String content;
        public LabelTextStyle style;

        @Override // com.squareup.wire.Message.Builder
        public LabelTextInfo build() {
            return new LabelTextInfo(this.content, this.style, buildUnknownFields());
        }

        public Builder content(String str) {
            this.content = str;
            return this;
        }

        public Builder style(LabelTextStyle labelTextStyle) {
            this.style = labelTextStyle;
            return this;
        }
    }

    public LabelTextInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.content = this.content;
        builder.style = this.style;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.content, this.style);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.content != null) {
            sb.append(", content=");
            sb.append(this.content);
        }
        if (this.style != null) {
            sb.append(", style=");
            sb.append(this.style);
        }
        sb.replace(0, 2, "LabelTextInfo{");
        sb.append('}');
        return sb.toString();
    }

    public LabelTextInfo(Parcel parcel) {
        super(parcel);
        this.content = parcel.readString();
        this.style = (LabelTextStyle) parcel.readParcelable(LabelTextStyle.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LabelTextInfo)) {
            return false;
        }
        LabelTextInfo labelTextInfo = (LabelTextInfo) obj;
        if (unknownFields().equals(labelTextInfo.unknownFields()) && Internal.equals(this.content, labelTextInfo.content) && Internal.equals(this.style, labelTextInfo.style)) {
            return true;
        }
        return false;
    }

    public LabelTextInfo(String str, LabelTextStyle labelTextStyle) {
        this(str, labelTextStyle, ByteString.EMPTY);
    }

    public LabelTextInfo(String str, LabelTextStyle labelTextStyle, ByteString byteString) {
        super(ADAPTER, byteString);
        this.content = str;
        this.style = labelTextStyle;
    }
}
