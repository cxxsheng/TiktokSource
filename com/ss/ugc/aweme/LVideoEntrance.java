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
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class LVideoEntrance extends Message<LVideoEntrance, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String extra;

    @SerializedName("icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 4)
    public UrlModel icon;

    @SerializedName("jump_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public long jumpType;

    @SerializedName("link")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String link;

    @SerializedName("tag")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String tag;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String title;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 1)
    public int type;
    public static final Parcelable.Creator<LVideoEntrance> CREATOR = new C445510HSg(LVideoEntrance.class);
    public static final ProtoAdapter<LVideoEntrance> ADAPTER = new ProtoAdapter_LVideoEntrance();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.type);
        parcel.writeString(this.title);
        parcel.writeString(this.tag);
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.link);
        parcel.writeString(this.extra);
        parcel.writeLong(this.jumpType);
    }

    public static final class ProtoAdapter_LVideoEntrance extends ProtoAdapter<LVideoEntrance> {
        public ProtoAdapter_LVideoEntrance() {
            super(FieldEncoding.LENGTH_DELIMITED, LVideoEntrance.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LVideoEntrance lVideoEntrance) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(lVideoEntrance.type));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, lVideoEntrance.title) + protoAdapter.encodedSizeWithTag(3, lVideoEntrance.tag) + UrlModel.ADAPTER.encodedSizeWithTag(4, lVideoEntrance.icon) + protoAdapter.encodedSizeWithTag(5, lVideoEntrance.link) + protoAdapter.encodedSizeWithTag(6, lVideoEntrance.extra) + ProtoAdapter.INT64.encodedSizeWithTag(7, Long.valueOf(lVideoEntrance.jumpType)) + lVideoEntrance.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LVideoEntrance decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.tag(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.icon(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.link(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.extra(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.jump_type(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, LVideoEntrance lVideoEntrance) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(lVideoEntrance.type));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, lVideoEntrance.title);
            protoAdapter.encodeWithTag(protoWriter, 3, lVideoEntrance.tag);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 4, lVideoEntrance.icon);
            protoAdapter.encodeWithTag(protoWriter, 5, lVideoEntrance.link);
            protoAdapter.encodeWithTag(protoWriter, 6, lVideoEntrance.extra);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 7, Long.valueOf(lVideoEntrance.jumpType));
            protoWriter.writeBytes(lVideoEntrance.unknownFields());
        }
    }

    public LVideoEntrance() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LVideoEntrance, Builder> {
        public String extra;
        public UrlModel icon;
        public long jump_type;
        public String link;
        public String tag;
        public String title;
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public LVideoEntrance build() {
            return new LVideoEntrance(Integer.valueOf(this.type), this.title, this.tag, this.icon, this.link, this.extra, Long.valueOf(this.jump_type), buildUnknownFields());
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder icon(UrlModel urlModel) {
            this.icon = urlModel;
            return this;
        }

        public Builder link(String str) {
            this.link = str;
            return this;
        }

        public Builder tag(String str) {
            this.tag = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder jump_type(Long l) {
            if (l == null) {
                return this;
            }
            this.jump_type = l.longValue();
            return this;
        }

        public Builder type(Integer num) {
            if (num == null) {
                return this;
            }
            this.type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.type = this.type;
        builder.title = this.title;
        builder.tag = this.tag;
        builder.icon = this.icon;
        builder.link = this.link;
        builder.extra = this.extra;
        builder.jump_type = this.jumpType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.type), this.title, this.tag, this.icon, this.link, this.extra, Long.valueOf(this.jumpType));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", type=");
        sb.append(this.type);
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.tag != null) {
            sb.append(", tag=");
            sb.append(this.tag);
        }
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        if (this.link != null) {
            sb.append(", link=");
            sb.append(this.link);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.append(", jump_type=");
        sb.append(this.jumpType);
        sb.replace(0, 2, "LVideoEntrance{");
        sb.append('}');
        return sb.toString();
    }

    public LVideoEntrance(Parcel parcel) {
        super(parcel);
        this.type = parcel.readInt();
        this.title = parcel.readString();
        this.tag = parcel.readString();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.link = parcel.readString();
        this.extra = parcel.readString();
        this.jumpType = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LVideoEntrance)) {
            return false;
        }
        LVideoEntrance lVideoEntrance = (LVideoEntrance) obj;
        if (unknownFields().equals(lVideoEntrance.unknownFields()) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(lVideoEntrance.type)) && Internal.equals(this.title, lVideoEntrance.title) && Internal.equals(this.tag, lVideoEntrance.tag) && Internal.equals(this.icon, lVideoEntrance.icon) && Internal.equals(this.link, lVideoEntrance.link) && Internal.equals(this.extra, lVideoEntrance.extra) && Internal.equals(Long.valueOf(this.jumpType), Long.valueOf(lVideoEntrance.jumpType))) {
            return true;
        }
        return false;
    }

    public LVideoEntrance(Integer num, String str, String str2, UrlModel urlModel, String str3, String str4, Long l) {
        this(num, str, str2, urlModel, str3, str4, l, ByteString.EMPTY);
    }

    public LVideoEntrance(Integer num, String str, String str2, UrlModel urlModel, String str3, String str4, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = num.intValue();
        this.title = str;
        this.tag = str2;
        this.icon = urlModel;
        this.link = str3;
        this.extra = str4;
        this.jumpType = l.longValue();
    }
}
