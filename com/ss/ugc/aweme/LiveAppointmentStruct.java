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
public final class LiveAppointmentStruct extends Message<LiveAppointmentStruct, Builder> {
    public static final ProtoAdapter<LiveAppointmentStruct> ADAPTER = new ProtoAdapter_LiveAppointmentStruct();
    public static final long serialVersionUID = 0;

    @SerializedName("button_style")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public long buttonStyle;

    @SerializedName("lynx_raw_data")
    @WireField(adapter = "com.ss.ugc.aweme.LynxRawDataStruct#ADAPTER", tag = 3)
    public LynxRawDataStruct lynxRawData;

    @SerializedName("position")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public int position;

    @SerializedName("show_button_seconds")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int showButtonSeconds;

    @SerializedName("template_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String templateUrl;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String type;

    @SerializedName("web_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String webUrl;

    public static final class ProtoAdapter_LiveAppointmentStruct extends ProtoAdapter<LiveAppointmentStruct> {
        public ProtoAdapter_LiveAppointmentStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, LiveAppointmentStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LiveAppointmentStruct liveAppointmentStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, liveAppointmentStruct.webUrl) + protoAdapter.encodedSizeWithTag(2, liveAppointmentStruct.type) + LynxRawDataStruct.ADAPTER.encodedSizeWithTag(3, liveAppointmentStruct.lynxRawData) + protoAdapter.encodedSizeWithTag(4, liveAppointmentStruct.templateUrl);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(5, Integer.valueOf(liveAppointmentStruct.showButtonSeconds)) + protoAdapter2.encodedSizeWithTag(6, Integer.valueOf(liveAppointmentStruct.position)) + ProtoAdapter.INT64.encodedSizeWithTag(7, Long.valueOf(liveAppointmentStruct.buttonStyle)) + liveAppointmentStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LiveAppointmentStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.web_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.lynx_raw_data(LynxRawDataStruct.ADAPTER.decode(protoReader));
                            break;
                        case 4:
                            builder.template_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.show_button_seconds(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.position(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.button_style(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, LiveAppointmentStruct liveAppointmentStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, liveAppointmentStruct.webUrl);
            protoAdapter.encodeWithTag(protoWriter, 2, liveAppointmentStruct.type);
            LynxRawDataStruct.ADAPTER.encodeWithTag(protoWriter, 3, liveAppointmentStruct.lynxRawData);
            protoAdapter.encodeWithTag(protoWriter, 4, liveAppointmentStruct.templateUrl);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 5, Integer.valueOf(liveAppointmentStruct.showButtonSeconds));
            protoAdapter2.encodeWithTag(protoWriter, 6, Integer.valueOf(liveAppointmentStruct.position));
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 7, Long.valueOf(liveAppointmentStruct.buttonStyle));
            protoWriter.writeBytes(liveAppointmentStruct.unknownFields());
        }
    }

    public LiveAppointmentStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LiveAppointmentStruct, Builder> {
        public long button_style;
        public LynxRawDataStruct lynx_raw_data;
        public int position;
        public int show_button_seconds;
        public String template_url;
        public String type;
        public String web_url;

        @Override // com.squareup.wire.Message.Builder
        public LiveAppointmentStruct build() {
            return new LiveAppointmentStruct(this.web_url, this.type, this.lynx_raw_data, this.template_url, Integer.valueOf(this.show_button_seconds), Integer.valueOf(this.position), Long.valueOf(this.button_style), buildUnknownFields());
        }

        public Builder lynx_raw_data(LynxRawDataStruct lynxRawDataStruct) {
            this.lynx_raw_data = lynxRawDataStruct;
            return this;
        }

        public Builder template_url(String str) {
            this.template_url = str;
            return this;
        }

        public Builder type(String str) {
            this.type = str;
            return this;
        }

        public Builder web_url(String str) {
            this.web_url = str;
            return this;
        }

        public Builder button_style(Long l) {
            if (l == null) {
                return this;
            }
            this.button_style = l.longValue();
            return this;
        }

        public Builder position(Integer num) {
            if (num == null) {
                return this;
            }
            this.position = num.intValue();
            return this;
        }

        public Builder show_button_seconds(Integer num) {
            if (num == null) {
                return this;
            }
            this.show_button_seconds = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.web_url = this.webUrl;
        builder.type = this.type;
        builder.lynx_raw_data = this.lynxRawData;
        builder.template_url = this.templateUrl;
        builder.show_button_seconds = this.showButtonSeconds;
        builder.position = this.position;
        builder.button_style = this.buttonStyle;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.webUrl, this.type, this.lynxRawData, this.templateUrl, Integer.valueOf(this.showButtonSeconds), Integer.valueOf(this.position), Long.valueOf(this.buttonStyle));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.webUrl != null) {
            sb.append(", web_url=");
            sb.append(this.webUrl);
        }
        if (this.type != null) {
            sb.append(", type=");
            sb.append(this.type);
        }
        if (this.lynxRawData != null) {
            sb.append(", lynx_raw_data=");
            sb.append(this.lynxRawData);
        }
        if (this.templateUrl != null) {
            sb.append(", template_url=");
            sb.append(this.templateUrl);
        }
        sb.append(", show_button_seconds=");
        sb.append(this.showButtonSeconds);
        sb.append(", position=");
        sb.append(this.position);
        sb.append(", button_style=");
        sb.append(this.buttonStyle);
        sb.replace(0, 2, "LiveAppointmentStruct{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LiveAppointmentStruct)) {
            return false;
        }
        LiveAppointmentStruct liveAppointmentStruct = (LiveAppointmentStruct) obj;
        if (unknownFields().equals(liveAppointmentStruct.unknownFields()) && Internal.equals(this.webUrl, liveAppointmentStruct.webUrl) && Internal.equals(this.type, liveAppointmentStruct.type) && Internal.equals(this.lynxRawData, liveAppointmentStruct.lynxRawData) && Internal.equals(this.templateUrl, liveAppointmentStruct.templateUrl) && Internal.equals(Integer.valueOf(this.showButtonSeconds), Integer.valueOf(liveAppointmentStruct.showButtonSeconds)) && Internal.equals(Integer.valueOf(this.position), Integer.valueOf(liveAppointmentStruct.position)) && Internal.equals(Long.valueOf(this.buttonStyle), Long.valueOf(liveAppointmentStruct.buttonStyle))) {
            return true;
        }
        return false;
    }

    public LiveAppointmentStruct(String str, String str2, LynxRawDataStruct lynxRawDataStruct, String str3, Integer num, Integer num2, Long l) {
        this(str, str2, lynxRawDataStruct, str3, num, num2, l, ByteString.EMPTY);
    }

    public LiveAppointmentStruct(String str, String str2, LynxRawDataStruct lynxRawDataStruct, String str3, Integer num, Integer num2, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.webUrl = str;
        this.type = str2;
        this.lynxRawData = lynxRawDataStruct;
        this.templateUrl = str3;
        this.showButtonSeconds = num.intValue();
        this.position = num2.intValue();
        this.buttonStyle = l.longValue();
    }
}
