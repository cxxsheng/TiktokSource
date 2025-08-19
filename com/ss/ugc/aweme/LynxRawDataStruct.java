package com.ss.ugc.aweme;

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

/* loaded from: classes49.dex */
public final class LynxRawDataStruct extends Message<LynxRawDataStruct, Builder> {
    public static final ProtoAdapter<LynxRawDataStruct> ADAPTER = new ProtoAdapter_LynxRawDataStruct();
    public static final long serialVersionUID = 0;

    @SerializedName("button_info")
    @WireField(adapter = "com.ss.ugc.aweme.LynxButtonStruct#ADAPTER", tag = 5)
    public LynxButtonStruct buttonInfo;

    @SerializedName("open_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String openUrl;

    @SerializedName("refer")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String refer;

    @SerializedName("template_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int templateType;

    @SerializedName("web_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String webTitle;

    @SerializedName("web_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String webUrl;

    public static final class ProtoAdapter_LynxRawDataStruct extends ProtoAdapter<LynxRawDataStruct> {
        public ProtoAdapter_LynxRawDataStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, LynxRawDataStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LynxRawDataStruct lynxRawDataStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, lynxRawDataStruct.refer) + protoAdapter.encodedSizeWithTag(2, lynxRawDataStruct.webTitle) + ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(lynxRawDataStruct.templateType)) + protoAdapter.encodedSizeWithTag(4, lynxRawDataStruct.openUrl) + LynxButtonStruct.ADAPTER.encodedSizeWithTag(5, lynxRawDataStruct.buttonInfo) + protoAdapter.encodedSizeWithTag(6, lynxRawDataStruct.webUrl) + lynxRawDataStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LynxRawDataStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.refer(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.web_title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.template_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.open_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.button_info(LynxButtonStruct.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.web_url(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, LynxRawDataStruct lynxRawDataStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, lynxRawDataStruct.refer);
            protoAdapter.encodeWithTag(protoWriter, 2, lynxRawDataStruct.webTitle);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(lynxRawDataStruct.templateType));
            protoAdapter.encodeWithTag(protoWriter, 4, lynxRawDataStruct.openUrl);
            LynxButtonStruct.ADAPTER.encodeWithTag(protoWriter, 5, lynxRawDataStruct.buttonInfo);
            protoAdapter.encodeWithTag(protoWriter, 6, lynxRawDataStruct.webUrl);
            protoWriter.writeBytes(lynxRawDataStruct.unknownFields());
        }
    }

    public LynxRawDataStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LynxRawDataStruct, Builder> {
        public LynxButtonStruct button_info;
        public String open_url;
        public String refer;
        public int template_type;
        public String web_title;
        public String web_url;

        @Override // com.squareup.wire.Message.Builder
        public LynxRawDataStruct build() {
            return new LynxRawDataStruct(this.refer, this.web_title, Integer.valueOf(this.template_type), this.open_url, this.button_info, this.web_url, buildUnknownFields());
        }

        public Builder button_info(LynxButtonStruct lynxButtonStruct) {
            this.button_info = lynxButtonStruct;
            return this;
        }

        public Builder open_url(String str) {
            this.open_url = str;
            return this;
        }

        public Builder refer(String str) {
            this.refer = str;
            return this;
        }

        public Builder web_title(String str) {
            this.web_title = str;
            return this;
        }

        public Builder web_url(String str) {
            this.web_url = str;
            return this;
        }

        public Builder template_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.template_type = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.refer, this.webTitle, Integer.valueOf(this.templateType), this.openUrl, this.buttonInfo, this.webUrl);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.refer = this.refer;
        builder.web_title = this.webTitle;
        builder.template_type = this.templateType;
        builder.open_url = this.openUrl;
        builder.button_info = this.buttonInfo;
        builder.web_url = this.webUrl;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.refer != null) {
            sb.append(", refer=");
            sb.append(this.refer);
        }
        if (this.webTitle != null) {
            sb.append(", web_title=");
            sb.append(this.webTitle);
        }
        sb.append(", template_type=");
        sb.append(this.templateType);
        if (this.openUrl != null) {
            sb.append(", open_url=");
            sb.append(this.openUrl);
        }
        if (this.buttonInfo != null) {
            sb.append(", button_info=");
            sb.append(this.buttonInfo);
        }
        if (this.webUrl != null) {
            sb.append(", web_url=");
            sb.append(this.webUrl);
        }
        sb.replace(0, 2, "LynxRawDataStruct{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LynxRawDataStruct)) {
            return false;
        }
        LynxRawDataStruct lynxRawDataStruct = (LynxRawDataStruct) obj;
        if (unknownFields().equals(lynxRawDataStruct.unknownFields()) && Internal.equals(this.refer, lynxRawDataStruct.refer) && Internal.equals(this.webTitle, lynxRawDataStruct.webTitle) && Internal.equals(Integer.valueOf(this.templateType), Integer.valueOf(lynxRawDataStruct.templateType)) && Internal.equals(this.openUrl, lynxRawDataStruct.openUrl) && Internal.equals(this.buttonInfo, lynxRawDataStruct.buttonInfo) && Internal.equals(this.webUrl, lynxRawDataStruct.webUrl)) {
            return true;
        }
        return false;
    }

    public LynxRawDataStruct(String str, String str2, Integer num, String str3, LynxButtonStruct lynxButtonStruct, String str4) {
        this(str, str2, num, str3, lynxButtonStruct, str4, ByteString.EMPTY);
    }

    public LynxRawDataStruct(String str, String str2, Integer num, String str3, LynxButtonStruct lynxButtonStruct, String str4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.refer = str;
        this.webTitle = str2;
        this.templateType = num.intValue();
        this.openUrl = str3;
        this.buttonInfo = lynxButtonStruct;
        this.webUrl = str4;
    }
}
