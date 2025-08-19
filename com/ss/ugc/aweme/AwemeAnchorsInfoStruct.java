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
public final class AwemeAnchorsInfoStruct extends Message<AwemeAnchorsInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 99)
    public String extra;

    @SerializedName("icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 3)
    public UrlModel icon;

    @SerializedName("id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String id;

    @SerializedName("log_extra")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 100)
    public String logExtra;

    @SerializedName("mp_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String mpUrl;

    @SerializedName("open_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String openUrl;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String title;

    @SerializedName("title_tag")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String titleTag;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int type;

    @SerializedName("web_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String webUrl;
    public static final Parcelable.Creator<AwemeAnchorsInfoStruct> CREATOR = new C445510HSg(AwemeAnchorsInfoStruct.class);
    public static final ProtoAdapter<AwemeAnchorsInfoStruct> ADAPTER = new ProtoAdapter_AwemeAnchorsInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.type);
        parcel.writeString(this.id);
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.title);
        parcel.writeString(this.openUrl);
        parcel.writeString(this.webUrl);
        parcel.writeString(this.mpUrl);
        parcel.writeString(this.titleTag);
        parcel.writeString(this.extra);
        parcel.writeString(this.logExtra);
    }

    public static final class ProtoAdapter_AwemeAnchorsInfoStruct extends ProtoAdapter<AwemeAnchorsInfoStruct> {
        public ProtoAdapter_AwemeAnchorsInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, AwemeAnchorsInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AwemeAnchorsInfoStruct awemeAnchorsInfoStruct) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(awemeAnchorsInfoStruct.type));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, awemeAnchorsInfoStruct.id) + UrlModel.ADAPTER.encodedSizeWithTag(3, awemeAnchorsInfoStruct.icon) + protoAdapter.encodedSizeWithTag(4, awemeAnchorsInfoStruct.title) + protoAdapter.encodedSizeWithTag(5, awemeAnchorsInfoStruct.openUrl) + protoAdapter.encodedSizeWithTag(6, awemeAnchorsInfoStruct.webUrl) + protoAdapter.encodedSizeWithTag(7, awemeAnchorsInfoStruct.mpUrl) + protoAdapter.encodedSizeWithTag(8, awemeAnchorsInfoStruct.titleTag) + protoAdapter.encodedSizeWithTag(99, awemeAnchorsInfoStruct.extra) + protoAdapter.encodedSizeWithTag(100, awemeAnchorsInfoStruct.logExtra) + awemeAnchorsInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AwemeAnchorsInfoStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 99) {
                        if (iNextTag != 100) {
                            switch (iNextTag) {
                                case 1:
                                    builder.type(ProtoAdapter.INT32.decode(protoReader));
                                    break;
                                case 2:
                                    builder.id(ProtoAdapter.STRING.decode(protoReader));
                                    break;
                                case 3:
                                    builder.icon(UrlModel.ADAPTER.decode(protoReader));
                                    break;
                                case 4:
                                    builder.title(ProtoAdapter.STRING.decode(protoReader));
                                    break;
                                case 5:
                                    builder.open_url(ProtoAdapter.STRING.decode(protoReader));
                                    break;
                                case 6:
                                    builder.web_url(ProtoAdapter.STRING.decode(protoReader));
                                    break;
                                case 7:
                                    builder.mp_url(ProtoAdapter.STRING.decode(protoReader));
                                    break;
                                case 8:
                                    builder.title_tag(ProtoAdapter.STRING.decode(protoReader));
                                    break;
                                default:
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    break;
                            }
                        } else {
                            builder.log_extra(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.extra(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AwemeAnchorsInfoStruct awemeAnchorsInfoStruct) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(awemeAnchorsInfoStruct.type));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, awemeAnchorsInfoStruct.id);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 3, awemeAnchorsInfoStruct.icon);
            protoAdapter.encodeWithTag(protoWriter, 4, awemeAnchorsInfoStruct.title);
            protoAdapter.encodeWithTag(protoWriter, 5, awemeAnchorsInfoStruct.openUrl);
            protoAdapter.encodeWithTag(protoWriter, 6, awemeAnchorsInfoStruct.webUrl);
            protoAdapter.encodeWithTag(protoWriter, 7, awemeAnchorsInfoStruct.mpUrl);
            protoAdapter.encodeWithTag(protoWriter, 8, awemeAnchorsInfoStruct.titleTag);
            protoAdapter.encodeWithTag(protoWriter, 99, awemeAnchorsInfoStruct.extra);
            protoAdapter.encodeWithTag(protoWriter, 100, awemeAnchorsInfoStruct.logExtra);
            protoWriter.writeBytes(awemeAnchorsInfoStruct.unknownFields());
        }
    }

    public AwemeAnchorsInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AwemeAnchorsInfoStruct, Builder> {
        public String extra;
        public UrlModel icon;
        public String id;
        public String log_extra;
        public String mp_url;
        public String open_url;
        public String title;
        public String title_tag;
        public int type;
        public String web_url;

        @Override // com.squareup.wire.Message.Builder
        public AwemeAnchorsInfoStruct build() {
            return new AwemeAnchorsInfoStruct(Integer.valueOf(this.type), this.id, this.icon, this.title, this.open_url, this.web_url, this.mp_url, this.title_tag, this.extra, this.log_extra, buildUnknownFields());
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder icon(UrlModel urlModel) {
            this.icon = urlModel;
            return this;
        }

        public Builder id(String str) {
            this.id = str;
            return this;
        }

        public Builder log_extra(String str) {
            this.log_extra = str;
            return this;
        }

        public Builder mp_url(String str) {
            this.mp_url = str;
            return this;
        }

        public Builder open_url(String str) {
            this.open_url = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder title_tag(String str) {
            this.title_tag = str;
            return this;
        }

        public Builder web_url(String str) {
            this.web_url = str;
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
        builder.id = this.id;
        builder.icon = this.icon;
        builder.title = this.title;
        builder.open_url = this.openUrl;
        builder.web_url = this.webUrl;
        builder.mp_url = this.mpUrl;
        builder.title_tag = this.titleTag;
        builder.extra = this.extra;
        builder.log_extra = this.logExtra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.type), this.id, this.icon, this.title, this.openUrl, this.webUrl, this.mpUrl, this.titleTag, this.extra, this.logExtra);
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
        if (this.id != null) {
            sb.append(", id=");
            sb.append(this.id);
        }
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.openUrl != null) {
            sb.append(", open_url=");
            sb.append(this.openUrl);
        }
        if (this.webUrl != null) {
            sb.append(", web_url=");
            sb.append(this.webUrl);
        }
        if (this.mpUrl != null) {
            sb.append(", mp_url=");
            sb.append(this.mpUrl);
        }
        if (this.titleTag != null) {
            sb.append(", title_tag=");
            sb.append(this.titleTag);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        if (this.logExtra != null) {
            sb.append(", log_extra=");
            sb.append(this.logExtra);
        }
        sb.replace(0, 2, "AwemeAnchorsInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public AwemeAnchorsInfoStruct(Parcel parcel) {
        super(parcel);
        this.type = parcel.readInt();
        this.id = parcel.readString();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.title = parcel.readString();
        this.openUrl = parcel.readString();
        this.webUrl = parcel.readString();
        this.mpUrl = parcel.readString();
        this.titleTag = parcel.readString();
        this.extra = parcel.readString();
        this.logExtra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AwemeAnchorsInfoStruct)) {
            return false;
        }
        AwemeAnchorsInfoStruct awemeAnchorsInfoStruct = (AwemeAnchorsInfoStruct) obj;
        if (unknownFields().equals(awemeAnchorsInfoStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(awemeAnchorsInfoStruct.type)) && Internal.equals(this.id, awemeAnchorsInfoStruct.id) && Internal.equals(this.icon, awemeAnchorsInfoStruct.icon) && Internal.equals(this.title, awemeAnchorsInfoStruct.title) && Internal.equals(this.openUrl, awemeAnchorsInfoStruct.openUrl) && Internal.equals(this.webUrl, awemeAnchorsInfoStruct.webUrl) && Internal.equals(this.mpUrl, awemeAnchorsInfoStruct.mpUrl) && Internal.equals(this.titleTag, awemeAnchorsInfoStruct.titleTag) && Internal.equals(this.extra, awemeAnchorsInfoStruct.extra) && Internal.equals(this.logExtra, awemeAnchorsInfoStruct.logExtra)) {
            return true;
        }
        return false;
    }

    public AwemeAnchorsInfoStruct(Integer num, String str, UrlModel urlModel, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this(num, str, urlModel, str2, str3, str4, str5, str6, str7, str8, ByteString.EMPTY);
    }

    public AwemeAnchorsInfoStruct(Integer num, String str, UrlModel urlModel, String str2, String str3, String str4, String str5, String str6, String str7, String str8, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = num.intValue();
        this.id = str;
        this.icon = urlModel;
        this.title = str2;
        this.openUrl = str3;
        this.webUrl = str4;
        this.mpUrl = str5;
        this.titleTag = str6;
        this.extra = str7;
        this.logExtra = str8;
    }
}
