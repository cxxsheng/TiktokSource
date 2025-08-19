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
public final class LifeAnchorShowExtra extends Message<LifeAnchorShowExtra, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("anchor_not_show_reason")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String anchorNotShowReason;

    @SerializedName("anchor_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int anchorType;

    @SerializedName("commerce_filter_reason")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String commerceFilterReason;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String extra;

    @SerializedName("has_anchor_info")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public boolean hasAnchorInfo;

    @SerializedName("should_show")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public boolean shouldShow;
    public static final Parcelable.Creator<LifeAnchorShowExtra> CREATOR = new C445510HSg(LifeAnchorShowExtra.class);
    public static final ProtoAdapter<LifeAnchorShowExtra> ADAPTER = new ProtoAdapter_LifeAnchorShowExtra();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.anchorType);
        parcel.writeByte(this.shouldShow ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hasAnchorInfo ? (byte) 1 : (byte) 0);
        parcel.writeString(this.anchorNotShowReason);
        parcel.writeString(this.commerceFilterReason);
        parcel.writeString(this.extra);
    }

    public static final class ProtoAdapter_LifeAnchorShowExtra extends ProtoAdapter<LifeAnchorShowExtra> {
        public ProtoAdapter_LifeAnchorShowExtra() {
            super(FieldEncoding.LENGTH_DELIMITED, LifeAnchorShowExtra.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LifeAnchorShowExtra lifeAnchorShowExtra) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(lifeAnchorShowExtra.anchorType));
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, Boolean.valueOf(lifeAnchorShowExtra.shouldShow)) + protoAdapter.encodedSizeWithTag(3, Boolean.valueOf(lifeAnchorShowExtra.hasAnchorInfo));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(4, lifeAnchorShowExtra.anchorNotShowReason) + protoAdapter2.encodedSizeWithTag(5, lifeAnchorShowExtra.commerceFilterReason) + protoAdapter2.encodedSizeWithTag(6, lifeAnchorShowExtra.extra) + lifeAnchorShowExtra.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LifeAnchorShowExtra decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.anchor_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.should_show(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 3:
                            builder.has_anchor_info(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 4:
                            builder.anchor_not_show_reason(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.commerce_filter_reason(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.extra(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LifeAnchorShowExtra lifeAnchorShowExtra) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(lifeAnchorShowExtra.anchorType));
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            protoAdapter.encodeWithTag(protoWriter, 2, Boolean.valueOf(lifeAnchorShowExtra.shouldShow));
            protoAdapter.encodeWithTag(protoWriter, 3, Boolean.valueOf(lifeAnchorShowExtra.hasAnchorInfo));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 4, lifeAnchorShowExtra.anchorNotShowReason);
            protoAdapter2.encodeWithTag(protoWriter, 5, lifeAnchorShowExtra.commerceFilterReason);
            protoAdapter2.encodeWithTag(protoWriter, 6, lifeAnchorShowExtra.extra);
            protoWriter.writeBytes(lifeAnchorShowExtra.unknownFields());
        }
    }

    public LifeAnchorShowExtra() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LifeAnchorShowExtra, Builder> {
        public String anchor_not_show_reason;
        public int anchor_type;
        public String commerce_filter_reason;
        public String extra;
        public boolean has_anchor_info;
        public boolean should_show;

        @Override // com.squareup.wire.Message.Builder
        public LifeAnchorShowExtra build() {
            return new LifeAnchorShowExtra(Integer.valueOf(this.anchor_type), Boolean.valueOf(this.should_show), Boolean.valueOf(this.has_anchor_info), this.anchor_not_show_reason, this.commerce_filter_reason, this.extra, buildUnknownFields());
        }

        public Builder anchor_not_show_reason(String str) {
            this.anchor_not_show_reason = str;
            return this;
        }

        public Builder commerce_filter_reason(String str) {
            this.commerce_filter_reason = str;
            return this;
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder anchor_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.anchor_type = num.intValue();
            return this;
        }

        public Builder has_anchor_info(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.has_anchor_info = bool.booleanValue();
            return this;
        }

        public Builder should_show(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.should_show = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.anchor_type = this.anchorType;
        builder.should_show = this.shouldShow;
        builder.has_anchor_info = this.hasAnchorInfo;
        builder.anchor_not_show_reason = this.anchorNotShowReason;
        builder.commerce_filter_reason = this.commerceFilterReason;
        builder.extra = this.extra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.anchorType), Boolean.valueOf(this.shouldShow), Boolean.valueOf(this.hasAnchorInfo), this.anchorNotShowReason, this.commerceFilterReason, this.extra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", anchor_type=");
        sb.append(this.anchorType);
        sb.append(", should_show=");
        sb.append(this.shouldShow);
        sb.append(", has_anchor_info=");
        sb.append(this.hasAnchorInfo);
        if (this.anchorNotShowReason != null) {
            sb.append(", anchor_not_show_reason=");
            sb.append(this.anchorNotShowReason);
        }
        if (this.commerceFilterReason != null) {
            sb.append(", commerce_filter_reason=");
            sb.append(this.commerceFilterReason);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.replace(0, 2, "LifeAnchorShowExtra{");
        sb.append('}');
        return sb.toString();
    }

    public LifeAnchorShowExtra(Parcel parcel) {
        boolean z;
        super(parcel);
        this.anchorType = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.shouldShow = z;
        this.hasAnchorInfo = parcel.readByte() != 0;
        this.anchorNotShowReason = parcel.readString();
        this.commerceFilterReason = parcel.readString();
        this.extra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LifeAnchorShowExtra)) {
            return false;
        }
        LifeAnchorShowExtra lifeAnchorShowExtra = (LifeAnchorShowExtra) obj;
        if (unknownFields().equals(lifeAnchorShowExtra.unknownFields()) && Internal.equals(Integer.valueOf(this.anchorType), Integer.valueOf(lifeAnchorShowExtra.anchorType)) && Internal.equals(Boolean.valueOf(this.shouldShow), Boolean.valueOf(lifeAnchorShowExtra.shouldShow)) && Internal.equals(Boolean.valueOf(this.hasAnchorInfo), Boolean.valueOf(lifeAnchorShowExtra.hasAnchorInfo)) && Internal.equals(this.anchorNotShowReason, lifeAnchorShowExtra.anchorNotShowReason) && Internal.equals(this.commerceFilterReason, lifeAnchorShowExtra.commerceFilterReason) && Internal.equals(this.extra, lifeAnchorShowExtra.extra)) {
            return true;
        }
        return false;
    }

    public LifeAnchorShowExtra(Integer num, Boolean bool, Boolean bool2, String str, String str2, String str3) {
        this(num, bool, bool2, str, str2, str3, ByteString.EMPTY);
    }

    public LifeAnchorShowExtra(Integer num, Boolean bool, Boolean bool2, String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.anchorType = num.intValue();
        this.shouldShow = bool.booleanValue();
        this.hasAnchorInfo = bool2.booleanValue();
        this.anchorNotShowReason = str;
        this.commerceFilterReason = str2;
        this.extra = str3;
    }
}
