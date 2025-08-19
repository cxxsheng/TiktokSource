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
public final class AnchorTextInfo extends Message<AnchorTextInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("back_ground")
    @WireField(adapter = "com.ss.ugc.aweme.AnchorTextBackGround#ADAPTER", tag = 3)
    public AnchorTextBackGround backGround;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String content;

    @SerializedName("feed_change")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public boolean feedChange;

    @SerializedName("pre_separator")
    @WireField(adapter = "com.ss.ugc.aweme.AnchorPreSeparator#ADAPTER", tag = 4)
    public AnchorPreSeparator preSeparator;

    @SerializedName("text_style")
    @WireField(adapter = "com.ss.ugc.aweme.AnchorTextStyle#ADAPTER", tag = 2)
    public AnchorTextStyle textStyle;
    public static final Parcelable.Creator<AnchorTextInfo> CREATOR = new C445510HSg(AnchorTextInfo.class);
    public static final ProtoAdapter<AnchorTextInfo> ADAPTER = new ProtoAdapter_AnchorTextInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.content);
        parcel.writeParcelable(this.textStyle, i);
        parcel.writeParcelable(this.backGround, i);
        parcel.writeParcelable(this.preSeparator, i);
        parcel.writeByte(this.feedChange ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_AnchorTextInfo extends ProtoAdapter<AnchorTextInfo> {
        public ProtoAdapter_AnchorTextInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, AnchorTextInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AnchorTextInfo anchorTextInfo) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, anchorTextInfo.content) + AnchorTextStyle.ADAPTER.encodedSizeWithTag(2, anchorTextInfo.textStyle) + AnchorTextBackGround.ADAPTER.encodedSizeWithTag(3, anchorTextInfo.backGround) + AnchorPreSeparator.ADAPTER.encodedSizeWithTag(4, anchorTextInfo.preSeparator) + ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(anchorTextInfo.feedChange)) + anchorTextInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AnchorTextInfo decode(ProtoReader protoReader) {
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
                                        builder.feed_change(ProtoAdapter.BOOL.decode(protoReader));
                                    }
                                } else {
                                    builder.pre_separator(AnchorPreSeparator.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.back_ground(AnchorTextBackGround.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.text_style(AnchorTextStyle.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, AnchorTextInfo anchorTextInfo) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, anchorTextInfo.content);
            AnchorTextStyle.ADAPTER.encodeWithTag(protoWriter, 2, anchorTextInfo.textStyle);
            AnchorTextBackGround.ADAPTER.encodeWithTag(protoWriter, 3, anchorTextInfo.backGround);
            AnchorPreSeparator.ADAPTER.encodeWithTag(protoWriter, 4, anchorTextInfo.preSeparator);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(anchorTextInfo.feedChange));
            protoWriter.writeBytes(anchorTextInfo.unknownFields());
        }
    }

    public AnchorTextInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AnchorTextInfo, Builder> {
        public AnchorTextBackGround back_ground;
        public String content;
        public boolean feed_change;
        public AnchorPreSeparator pre_separator;
        public AnchorTextStyle text_style;

        @Override // com.squareup.wire.Message.Builder
        public AnchorTextInfo build() {
            return new AnchorTextInfo(this.content, this.text_style, this.back_ground, this.pre_separator, Boolean.valueOf(this.feed_change), buildUnknownFields());
        }

        public Builder back_ground(AnchorTextBackGround anchorTextBackGround) {
            this.back_ground = anchorTextBackGround;
            return this;
        }

        public Builder content(String str) {
            this.content = str;
            return this;
        }

        public Builder pre_separator(AnchorPreSeparator anchorPreSeparator) {
            this.pre_separator = anchorPreSeparator;
            return this;
        }

        public Builder text_style(AnchorTextStyle anchorTextStyle) {
            this.text_style = anchorTextStyle;
            return this;
        }

        public Builder feed_change(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.feed_change = bool.booleanValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.content, this.textStyle, this.backGround, this.preSeparator, Boolean.valueOf(this.feedChange));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.content = this.content;
        builder.text_style = this.textStyle;
        builder.back_ground = this.backGround;
        builder.pre_separator = this.preSeparator;
        builder.feed_change = this.feedChange;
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
        if (this.textStyle != null) {
            sb.append(", text_style=");
            sb.append(this.textStyle);
        }
        if (this.backGround != null) {
            sb.append(", back_ground=");
            sb.append(this.backGround);
        }
        if (this.preSeparator != null) {
            sb.append(", pre_separator=");
            sb.append(this.preSeparator);
        }
        sb.append(", feed_change=");
        sb.append(this.feedChange);
        sb.replace(0, 2, "AnchorTextInfo{");
        sb.append('}');
        return sb.toString();
    }

    public AnchorTextInfo(Parcel parcel) {
        boolean z;
        super(parcel);
        this.content = parcel.readString();
        this.textStyle = (AnchorTextStyle) parcel.readParcelable(AnchorTextStyle.class.getClassLoader());
        this.backGround = (AnchorTextBackGround) parcel.readParcelable(AnchorTextBackGround.class.getClassLoader());
        this.preSeparator = (AnchorPreSeparator) parcel.readParcelable(AnchorPreSeparator.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.feedChange = z;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AnchorTextInfo)) {
            return false;
        }
        AnchorTextInfo anchorTextInfo = (AnchorTextInfo) obj;
        if (unknownFields().equals(anchorTextInfo.unknownFields()) && Internal.equals(this.content, anchorTextInfo.content) && Internal.equals(this.textStyle, anchorTextInfo.textStyle) && Internal.equals(this.backGround, anchorTextInfo.backGround) && Internal.equals(this.preSeparator, anchorTextInfo.preSeparator) && Internal.equals(Boolean.valueOf(this.feedChange), Boolean.valueOf(anchorTextInfo.feedChange))) {
            return true;
        }
        return false;
    }

    public AnchorTextInfo(String str, AnchorTextStyle anchorTextStyle, AnchorTextBackGround anchorTextBackGround, AnchorPreSeparator anchorPreSeparator, Boolean bool) {
        this(str, anchorTextStyle, anchorTextBackGround, anchorPreSeparator, bool, ByteString.EMPTY);
    }

    public AnchorTextInfo(String str, AnchorTextStyle anchorTextStyle, AnchorTextBackGround anchorTextBackGround, AnchorPreSeparator anchorPreSeparator, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.content = str;
        this.textStyle = anchorTextStyle;
        this.backGround = anchorTextBackGround;
        this.preSeparator = anchorPreSeparator;
        this.feedChange = bool.booleanValue();
    }
}
