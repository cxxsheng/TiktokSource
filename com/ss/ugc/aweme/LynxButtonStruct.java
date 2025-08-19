package com.ss.ugc.aweme;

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

/* loaded from: classes49.dex */
public final class LynxButtonStruct extends Message<LynxButtonStruct, Builder> {
    public static final ProtoAdapter<LynxButtonStruct> ADAPTER = new ProtoAdapter_LynxButtonStruct();
    public static final long serialVersionUID = 0;

    @SerializedName("button_background_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String buttonBackgroundColor;

    @SerializedName("image_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String imageUrl;

    @SerializedName("live_group_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String liveGroupId;

    @SerializedName("source")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String source;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String title;

    public static final class ProtoAdapter_LynxButtonStruct extends ProtoAdapter<LynxButtonStruct> {
        public ProtoAdapter_LynxButtonStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, LynxButtonStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LynxButtonStruct lynxButtonStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, lynxButtonStruct.buttonBackgroundColor) + protoAdapter.encodedSizeWithTag(2, lynxButtonStruct.source) + protoAdapter.encodedSizeWithTag(3, lynxButtonStruct.title) + protoAdapter.encodedSizeWithTag(4, lynxButtonStruct.imageUrl) + protoAdapter.encodedSizeWithTag(5, lynxButtonStruct.liveGroupId) + lynxButtonStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LynxButtonStruct decode(ProtoReader protoReader) {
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
                                        builder.live_group_id(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.image_url(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.title(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.source(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.button_background_color(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LynxButtonStruct lynxButtonStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, lynxButtonStruct.buttonBackgroundColor);
            protoAdapter.encodeWithTag(protoWriter, 2, lynxButtonStruct.source);
            protoAdapter.encodeWithTag(protoWriter, 3, lynxButtonStruct.title);
            protoAdapter.encodeWithTag(protoWriter, 4, lynxButtonStruct.imageUrl);
            protoAdapter.encodeWithTag(protoWriter, 5, lynxButtonStruct.liveGroupId);
            protoWriter.writeBytes(lynxButtonStruct.unknownFields());
        }
    }

    public LynxButtonStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LynxButtonStruct, Builder> {
        public String button_background_color;
        public String image_url;
        public String live_group_id;
        public String source;
        public String title;

        @Override // com.squareup.wire.Message.Builder
        public LynxButtonStruct build() {
            return new LynxButtonStruct(this.button_background_color, this.source, this.title, this.image_url, this.live_group_id, buildUnknownFields());
        }

        public Builder button_background_color(String str) {
            this.button_background_color = str;
            return this;
        }

        public Builder image_url(String str) {
            this.image_url = str;
            return this;
        }

        public Builder live_group_id(String str) {
            this.live_group_id = str;
            return this;
        }

        public Builder source(String str) {
            this.source = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.buttonBackgroundColor, this.source, this.title, this.imageUrl, this.liveGroupId);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.button_background_color = this.buttonBackgroundColor;
        builder.source = this.source;
        builder.title = this.title;
        builder.image_url = this.imageUrl;
        builder.live_group_id = this.liveGroupId;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.buttonBackgroundColor != null) {
            sb.append(", button_background_color=");
            sb.append(this.buttonBackgroundColor);
        }
        if (this.source != null) {
            sb.append(", source=");
            sb.append(this.source);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.imageUrl != null) {
            sb.append(", image_url=");
            sb.append(this.imageUrl);
        }
        if (this.liveGroupId != null) {
            sb.append(", live_group_id=");
            sb.append(this.liveGroupId);
        }
        sb.replace(0, 2, "LynxButtonStruct{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LynxButtonStruct)) {
            return false;
        }
        LynxButtonStruct lynxButtonStruct = (LynxButtonStruct) obj;
        if (unknownFields().equals(lynxButtonStruct.unknownFields()) && Internal.equals(this.buttonBackgroundColor, lynxButtonStruct.buttonBackgroundColor) && Internal.equals(this.source, lynxButtonStruct.source) && Internal.equals(this.title, lynxButtonStruct.title) && Internal.equals(this.imageUrl, lynxButtonStruct.imageUrl) && Internal.equals(this.liveGroupId, lynxButtonStruct.liveGroupId)) {
            return true;
        }
        return false;
    }

    public LynxButtonStruct(String str, String str2, String str3, String str4, String str5) {
        this(str, str2, str3, str4, str5, ByteString.EMPTY);
    }

    public LynxButtonStruct(String str, String str2, String str3, String str4, String str5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.buttonBackgroundColor = str;
        this.source = str2;
        this.title = str3;
        this.imageUrl = str4;
        this.liveGroupId = str5;
    }
}
