package com.bytedance.aweme.feedback;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class Item extends Message<Item, Builder> {
    public static final ProtoAdapter<Item> ADAPTER = new ProtoAdapter_Item();
    public static final long serialVersionUID = 0;

    @SerializedName("body")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 3)
    public ByteString body;

    @SerializedName("mimeType")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    public String mimetype;

    @SerializedName("uri")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String uri;

    public static final class ProtoAdapter_Item extends ProtoAdapter<Item> {
        public ProtoAdapter_Item() {
            super(FieldEncoding.LENGTH_DELIMITED, Item.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(Item item) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, item.uri) + protoAdapter.encodedSizeWithTag(2, item.mimetype) + ProtoAdapter.BYTES.encodedSizeWithTag(3, item.body) + item.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public Item decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.body(ProtoAdapter.BYTES.decode(protoReader));
                            }
                        } else {
                            builder.mimeType(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.uri(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, Item item) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, item.uri);
            protoAdapter.encodeWithTag(protoWriter, 2, item.mimetype);
            ProtoAdapter.BYTES.encodeWithTag(protoWriter, 3, item.body);
            protoWriter.writeBytes(item.unknownFields());
        }
    }

    public Item() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.uri = this.uri;
        builder.mimeType = this.mimetype;
        builder.body = this.body;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<Item, Builder> {
        public ByteString body;
        public String mimeType;
        public String uri;

        @Override // com.squareup.wire.Message.Builder
        public Item build() {
            String str = this.uri;
            if (str != null && this.mimeType != null) {
                return new Item(this.uri, this.mimeType, this.body, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(str, "uri", this.mimeType, "mimeType");
        }

        public Builder body(ByteString byteString) {
            this.body = byteString;
            return this;
        }

        public Builder mimeType(String str) {
            this.mimeType = str;
            return this;
        }

        public Builder uri(String str) {
            this.uri = str;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((((unknownFields().hashCode() * 37) + this.uri.hashCode()) * 37) + this.mimetype.hashCode()) * 37;
            ByteString byteString = this.body;
            if (byteString != null) {
                iHashCode = byteString.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = iHashCode2 + iHashCode;
            this.hashCode = i2;
            return i2;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", uri=");
        sb.append(this.uri);
        sb.append(", mimeType=");
        sb.append(this.mimetype);
        if (this.body != null) {
            sb.append(", body=");
            sb.append(this.body);
        }
        sb.replace(0, 2, "Item{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Item)) {
            return false;
        }
        Item item = (Item) obj;
        if (unknownFields().equals(item.unknownFields()) && this.uri.equals(item.uri) && this.mimetype.equals(item.mimetype) && Internal.equals(this.body, item.body)) {
            return true;
        }
        return false;
    }

    public Item(String str, String str2, ByteString byteString) {
        this(str, str2, byteString, ByteString.EMPTY);
    }

    public Item(String str, String str2, ByteString byteString, ByteString byteString2) {
        super(ADAPTER, byteString2);
        this.uri = str;
        this.mimetype = str2;
        this.body = byteString;
    }
}
