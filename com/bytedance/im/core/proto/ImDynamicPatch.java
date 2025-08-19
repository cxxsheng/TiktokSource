package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class ImDynamicPatch extends Message<ImDynamicPatch, Builder> {
    public static final ProtoAdapter<ImDynamicPatch> ADAPTER = new ProtoAdapter_ImDynamicPatch();
    public static final Integer DEFAULT_DEFAULT_HEIGHT = 0;
    public static final Integer DEFAULT_DEFAULT_WIDTH = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String card_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String card_key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String card_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer default_height;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer default_width;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String raw_data;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String scene_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String schema;

    public static final class ProtoAdapter_ImDynamicPatch extends ProtoAdapter<ImDynamicPatch> {
        public ProtoAdapter_ImDynamicPatch() {
            super(FieldEncoding.LENGTH_DELIMITED, ImDynamicPatch.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ImDynamicPatch redact(ImDynamicPatch imDynamicPatch) {
            Builder builderNewBuilder = imDynamicPatch.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ImDynamicPatch imDynamicPatch) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, imDynamicPatch.id) + protoAdapter.encodedSizeWithTag(2, imDynamicPatch.raw_data) + protoAdapter.encodedSizeWithTag(3, imDynamicPatch.schema);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, imDynamicPatch.default_height) + protoAdapter2.encodedSizeWithTag(5, imDynamicPatch.default_width) + protoAdapter.encodedSizeWithTag(6, imDynamicPatch.card_type) + protoAdapter.encodedSizeWithTag(7, imDynamicPatch.card_key) + protoAdapter.encodedSizeWithTag(8, imDynamicPatch.scene_type) + protoAdapter.encodedSizeWithTag(9, imDynamicPatch.card_id) + imDynamicPatch.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ImDynamicPatch decode(ProtoReader protoReader) {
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
                            builder.raw_data(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.default_height(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.default_width(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.card_type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.card_key(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.scene_type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.card_id(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ImDynamicPatch imDynamicPatch) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, imDynamicPatch.id);
            protoAdapter.encodeWithTag(protoWriter, 2, imDynamicPatch.raw_data);
            protoAdapter.encodeWithTag(protoWriter, 3, imDynamicPatch.schema);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 4, imDynamicPatch.default_height);
            protoAdapter2.encodeWithTag(protoWriter, 5, imDynamicPatch.default_width);
            protoAdapter.encodeWithTag(protoWriter, 6, imDynamicPatch.card_type);
            protoAdapter.encodeWithTag(protoWriter, 7, imDynamicPatch.card_key);
            protoAdapter.encodeWithTag(protoWriter, 8, imDynamicPatch.scene_type);
            protoAdapter.encodeWithTag(protoWriter, 9, imDynamicPatch.card_id);
            protoWriter.writeBytes(imDynamicPatch.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ImDynamicPatch, Builder> {
        public String card_id;
        public String card_key;
        public String card_type;
        public Integer default_height;
        public Integer default_width;
        public String id;
        public String raw_data;
        public String scene_type;
        public String schema;

        @Override // com.squareup.wire.Message.Builder
        public ImDynamicPatch build() {
            return new ImDynamicPatch(this.id, this.raw_data, this.schema, this.default_height, this.default_width, this.card_type, this.card_key, this.scene_type, this.card_id, buildUnknownFields());
        }

        public Builder card_id(String str) {
            this.card_id = str;
            return this;
        }

        public Builder card_key(String str) {
            this.card_key = str;
            return this;
        }

        public Builder card_type(String str) {
            this.card_type = str;
            return this;
        }

        public Builder default_height(Integer num) {
            this.default_height = num;
            return this;
        }

        public Builder default_width(Integer num) {
            this.default_width = num;
            return this;
        }

        public Builder id(String str) {
            this.id = str;
            return this;
        }

        public Builder raw_data(String str) {
            this.raw_data = str;
            return this;
        }

        public Builder scene_type(String str) {
            this.scene_type = str;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.id = this.id;
        builder.raw_data = this.raw_data;
        builder.schema = this.schema;
        builder.default_height = this.default_height;
        builder.default_width = this.default_width;
        builder.card_type = this.card_type;
        builder.card_key = this.card_key;
        builder.scene_type = this.scene_type;
        builder.card_id = this.card_id;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int iHashCode8;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode9 = unknownFields().hashCode() * 37;
            String str = this.id;
            int iHashCode10 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode9 + iHashCode) * 37;
            String str2 = this.raw_data;
            if (str2 != null) {
                iHashCode2 = str2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            String str3 = this.schema;
            if (str3 != null) {
                iHashCode3 = str3.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Integer num = this.default_height;
            if (num != null) {
                iHashCode4 = num.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Integer num2 = this.default_width;
            if (num2 != null) {
                iHashCode5 = num2.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            String str4 = this.card_type;
            if (str4 != null) {
                iHashCode6 = str4.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            String str5 = this.card_key;
            if (str5 != null) {
                iHashCode7 = str5.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            String str6 = this.scene_type;
            if (str6 != null) {
                iHashCode8 = str6.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int i9 = (i8 + iHashCode8) * 37;
            String str7 = this.card_id;
            if (str7 != null) {
                iHashCode10 = str7.hashCode();
            }
            int i10 = i9 + iHashCode10;
            this.hashCode = i10;
            return i10;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.id != null) {
            sb.append(", id=");
            sb.append(this.id);
        }
        if (this.raw_data != null) {
            sb.append(", raw_data=");
            sb.append(this.raw_data);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        if (this.default_height != null) {
            sb.append(", default_height=");
            sb.append(this.default_height);
        }
        if (this.default_width != null) {
            sb.append(", default_width=");
            sb.append(this.default_width);
        }
        if (this.card_type != null) {
            sb.append(", card_type=");
            sb.append(this.card_type);
        }
        if (this.card_key != null) {
            sb.append(", card_key=");
            sb.append(this.card_key);
        }
        if (this.scene_type != null) {
            sb.append(", scene_type=");
            sb.append(this.scene_type);
        }
        if (this.card_id != null) {
            sb.append(", card_id=");
            sb.append(this.card_id);
        }
        sb.replace(0, 2, "ImDynamicPatch{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImDynamicPatch)) {
            return false;
        }
        ImDynamicPatch imDynamicPatch = (ImDynamicPatch) obj;
        if (unknownFields().equals(imDynamicPatch.unknownFields()) && Internal.equals(this.id, imDynamicPatch.id) && Internal.equals(this.raw_data, imDynamicPatch.raw_data) && Internal.equals(this.schema, imDynamicPatch.schema) && Internal.equals(this.default_height, imDynamicPatch.default_height) && Internal.equals(this.default_width, imDynamicPatch.default_width) && Internal.equals(this.card_type, imDynamicPatch.card_type) && Internal.equals(this.card_key, imDynamicPatch.card_key) && Internal.equals(this.scene_type, imDynamicPatch.scene_type) && Internal.equals(this.card_id, imDynamicPatch.card_id)) {
            return true;
        }
        return false;
    }

    public ImDynamicPatch(String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, String str6, String str7) {
        this(str, str2, str3, num, num2, str4, str5, str6, str7, ByteString.EMPTY);
    }

    public ImDynamicPatch(String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, String str6, String str7, ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.raw_data = str2;
        this.schema = str3;
        this.default_height = num;
        this.default_width = num2;
        this.card_type = str4;
        this.card_key = str5;
        this.scene_type = str6;
        this.card_id = str7;
    }
}
