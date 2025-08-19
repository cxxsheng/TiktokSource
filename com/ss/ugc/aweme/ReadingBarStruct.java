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

/* loaded from: classes40.dex */
public final class ReadingBarStruct extends Message<ReadingBarStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("ab_param")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String abParam;

    @SerializedName("background_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public String backgroundColor;

    @SerializedName("disable_display")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public int disableDisplay;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String extra;

    @SerializedName("font_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public String fontColor;

    @SerializedName("icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 2)
    public UrlModel icon;

    @SerializedName("id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String id;

    @SerializedName("open_app_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String openAppSchema;

    @SerializedName("open_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 4)
    public String openUrl;

    @SerializedName("prefix")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public String prefix;

    @SerializedName("tag")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String tag;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 3)
    public String title;

    @SerializedName("web_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String webUrl;
    public static final Parcelable.Creator<ReadingBarStruct> CREATOR = new C445510HSg(ReadingBarStruct.class);
    public static final ProtoAdapter<ReadingBarStruct> ADAPTER = new ProtoAdapter_ReadingBarStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.id);
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.title);
        parcel.writeString(this.openUrl);
        parcel.writeString(this.webUrl);
        parcel.writeString(this.extra);
        parcel.writeString(this.openAppSchema);
        parcel.writeString(this.abParam);
        parcel.writeString(this.tag);
        parcel.writeString(this.prefix);
        parcel.writeString(this.fontColor);
        parcel.writeString(this.backgroundColor);
        parcel.writeInt(this.disableDisplay);
    }

    public static final class ProtoAdapter_ReadingBarStruct extends ProtoAdapter<ReadingBarStruct> {
        public ProtoAdapter_ReadingBarStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ReadingBarStruct.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ReadingBarStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.icon(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 3:
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.open_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.web_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.extra(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.open_app_schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.ab_param(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.tag(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 10:
                            builder.prefix(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 11:
                            builder.font_color(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 12:
                            builder.background_color(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 13:
                            builder.disable_display(ProtoAdapter.INT32.decode(protoReader));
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
        public int encodedSize(ReadingBarStruct readingBarStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, readingBarStruct.id) + UrlModel.ADAPTER.encodedSizeWithTag(2, readingBarStruct.icon) + protoAdapter.encodedSizeWithTag(3, readingBarStruct.title) + protoAdapter.encodedSizeWithTag(4, readingBarStruct.openUrl) + protoAdapter.encodedSizeWithTag(5, readingBarStruct.webUrl) + protoAdapter.encodedSizeWithTag(6, readingBarStruct.extra) + protoAdapter.encodedSizeWithTag(7, readingBarStruct.openAppSchema) + protoAdapter.encodedSizeWithTag(8, readingBarStruct.abParam) + protoAdapter.encodedSizeWithTag(9, readingBarStruct.tag) + protoAdapter.encodedSizeWithTag(10, readingBarStruct.prefix) + protoAdapter.encodedSizeWithTag(11, readingBarStruct.fontColor) + protoAdapter.encodedSizeWithTag(12, readingBarStruct.backgroundColor) + ProtoAdapter.INT32.encodedSizeWithTag(13, Integer.valueOf(readingBarStruct.disableDisplay)) + readingBarStruct.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ReadingBarStruct readingBarStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, readingBarStruct.id);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 2, readingBarStruct.icon);
            protoAdapter.encodeWithTag(protoWriter, 3, readingBarStruct.title);
            protoAdapter.encodeWithTag(protoWriter, 4, readingBarStruct.openUrl);
            protoAdapter.encodeWithTag(protoWriter, 5, readingBarStruct.webUrl);
            protoAdapter.encodeWithTag(protoWriter, 6, readingBarStruct.extra);
            protoAdapter.encodeWithTag(protoWriter, 7, readingBarStruct.openAppSchema);
            protoAdapter.encodeWithTag(protoWriter, 8, readingBarStruct.abParam);
            protoAdapter.encodeWithTag(protoWriter, 9, readingBarStruct.tag);
            protoAdapter.encodeWithTag(protoWriter, 10, readingBarStruct.prefix);
            protoAdapter.encodeWithTag(protoWriter, 11, readingBarStruct.fontColor);
            protoAdapter.encodeWithTag(protoWriter, 12, readingBarStruct.backgroundColor);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 13, Integer.valueOf(readingBarStruct.disableDisplay));
            protoWriter.writeBytes(readingBarStruct.unknownFields());
        }
    }

    public ReadingBarStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ReadingBarStruct, Builder> {
        public String ab_param;
        public String background_color;
        public int disable_display;
        public String extra;
        public String font_color;
        public UrlModel icon;
        public String id;
        public String open_app_schema;
        public String open_url;
        public String prefix;
        public String tag;
        public String title;
        public String web_url;

        @Override // com.squareup.wire.Message.Builder
        public ReadingBarStruct build() {
            return new ReadingBarStruct(this.id, this.icon, this.title, this.open_url, this.web_url, this.extra, this.open_app_schema, this.ab_param, this.tag, this.prefix, this.font_color, this.background_color, Integer.valueOf(this.disable_display), buildUnknownFields());
        }

        public Builder ab_param(String str) {
            this.ab_param = str;
            return this;
        }

        public Builder background_color(String str) {
            this.background_color = str;
            return this;
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder font_color(String str) {
            this.font_color = str;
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

        public Builder open_app_schema(String str) {
            this.open_app_schema = str;
            return this;
        }

        public Builder open_url(String str) {
            this.open_url = str;
            return this;
        }

        public Builder prefix(String str) {
            this.prefix = str;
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

        public Builder web_url(String str) {
            this.web_url = str;
            return this;
        }

        public Builder disable_display(Integer num) {
            if (num == null) {
                return this;
            }
            this.disable_display = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.id, this.icon, this.title, this.openUrl, this.webUrl, this.extra, this.openAppSchema, this.abParam, this.tag, this.prefix, this.fontColor, this.backgroundColor, Integer.valueOf(this.disableDisplay));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.id = this.id;
        builder.icon = this.icon;
        builder.title = this.title;
        builder.open_url = this.openUrl;
        builder.web_url = this.webUrl;
        builder.extra = this.extra;
        builder.open_app_schema = this.openAppSchema;
        builder.ab_param = this.abParam;
        builder.tag = this.tag;
        builder.prefix = this.prefix;
        builder.font_color = this.fontColor;
        builder.background_color = this.backgroundColor;
        builder.disable_display = this.disableDisplay;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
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
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        if (this.openAppSchema != null) {
            sb.append(", open_app_schema=");
            sb.append(this.openAppSchema);
        }
        if (this.abParam != null) {
            sb.append(", ab_param=");
            sb.append(this.abParam);
        }
        if (this.tag != null) {
            sb.append(", tag=");
            sb.append(this.tag);
        }
        if (this.prefix != null) {
            sb.append(", prefix=");
            sb.append(this.prefix);
        }
        if (this.fontColor != null) {
            sb.append(", font_color=");
            sb.append(this.fontColor);
        }
        if (this.backgroundColor != null) {
            sb.append(", background_color=");
            sb.append(this.backgroundColor);
        }
        sb.append(", disable_display=");
        sb.append(this.disableDisplay);
        sb.replace(0, 2, "ReadingBarStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ReadingBarStruct(Parcel parcel) {
        super(parcel);
        this.id = parcel.readString();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.title = parcel.readString();
        this.openUrl = parcel.readString();
        this.webUrl = parcel.readString();
        this.extra = parcel.readString();
        this.openAppSchema = parcel.readString();
        this.abParam = parcel.readString();
        this.tag = parcel.readString();
        this.prefix = parcel.readString();
        this.fontColor = parcel.readString();
        this.backgroundColor = parcel.readString();
        this.disableDisplay = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReadingBarStruct)) {
            return false;
        }
        ReadingBarStruct readingBarStruct = (ReadingBarStruct) obj;
        if (unknownFields().equals(readingBarStruct.unknownFields()) && Internal.equals(this.id, readingBarStruct.id) && Internal.equals(this.icon, readingBarStruct.icon) && Internal.equals(this.title, readingBarStruct.title) && Internal.equals(this.openUrl, readingBarStruct.openUrl) && Internal.equals(this.webUrl, readingBarStruct.webUrl) && Internal.equals(this.extra, readingBarStruct.extra) && Internal.equals(this.openAppSchema, readingBarStruct.openAppSchema) && Internal.equals(this.abParam, readingBarStruct.abParam) && Internal.equals(this.tag, readingBarStruct.tag) && Internal.equals(this.prefix, readingBarStruct.prefix) && Internal.equals(this.fontColor, readingBarStruct.fontColor) && Internal.equals(this.backgroundColor, readingBarStruct.backgroundColor) && Internal.equals(Integer.valueOf(this.disableDisplay), Integer.valueOf(readingBarStruct.disableDisplay))) {
            return true;
        }
        return false;
    }

    public ReadingBarStruct(String str, UrlModel urlModel, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Integer num) {
        this(str, urlModel, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, num, ByteString.EMPTY);
    }

    public ReadingBarStruct(String str, UrlModel urlModel, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.icon = urlModel;
        this.title = str2;
        this.openUrl = str3;
        this.webUrl = str4;
        this.extra = str5;
        this.openAppSchema = str6;
        this.abParam = str7;
        this.tag = str8;
        this.prefix = str9;
        this.fontColor = str10;
        this.backgroundColor = str11;
        this.disableDisplay = num.intValue();
    }
}
