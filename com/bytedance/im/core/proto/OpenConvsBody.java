package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class OpenConvsBody extends Message<OpenConvsBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String parent_con_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long parent_con_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer parent_conv_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer parent_inbox_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sub_con_short_id;
    public static final ProtoAdapter<OpenConvsBody> ADAPTER = new ProtoAdapter_OpenConvsBody();
    public static final Long DEFAULT_PARENT_CON_SHORT_ID = 0L;
    public static final Long DEFAULT_SUB_CON_SHORT_ID = 0L;
    public static final Integer DEFAULT_PARENT_CONV_TYPE = 0;
    public static final Integer DEFAULT_PARENT_INBOX_TYPE = 0;

    public static final class ProtoAdapter_OpenConvsBody extends ProtoAdapter<OpenConvsBody> {
        public ProtoAdapter_OpenConvsBody() {
            super(FieldEncoding.LENGTH_DELIMITED, OpenConvsBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public OpenConvsBody redact(OpenConvsBody openConvsBody) {
            Builder builderNewBuilder = openConvsBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(OpenConvsBody openConvsBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, openConvsBody.parent_con_short_id) + protoAdapter.encodedSizeWithTag(2, openConvsBody.sub_con_short_id);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, openConvsBody.parent_conv_type) + ProtoAdapter.STRING.encodedSizeWithTag(4, openConvsBody.parent_con_id) + protoAdapter2.encodedSizeWithTag(5, openConvsBody.parent_inbox_type) + openConvsBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public OpenConvsBody decode(ProtoReader protoReader) {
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
                                        builder.parent_inbox_type(ProtoAdapter.INT32.decode(protoReader));
                                    }
                                } else {
                                    builder.parent_con_id(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.parent_conv_type(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.sub_con_short_id(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.parent_con_short_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, OpenConvsBody openConvsBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, openConvsBody.parent_con_short_id);
            protoAdapter.encodeWithTag(protoWriter, 2, openConvsBody.sub_con_short_id);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 3, openConvsBody.parent_conv_type);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, openConvsBody.parent_con_id);
            protoAdapter2.encodeWithTag(protoWriter, 5, openConvsBody.parent_inbox_type);
            protoWriter.writeBytes(openConvsBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<OpenConvsBody, Builder> {
        public String parent_con_id;
        public Long parent_con_short_id;
        public Integer parent_conv_type;
        public Integer parent_inbox_type;
        public Long sub_con_short_id;

        @Override // com.squareup.wire.Message.Builder
        public OpenConvsBody build() {
            return new OpenConvsBody(this.parent_con_short_id, this.sub_con_short_id, this.parent_conv_type, this.parent_con_id, this.parent_inbox_type, buildUnknownFields());
        }

        public Builder parent_con_id(String str) {
            this.parent_con_id = str;
            return this;
        }

        public Builder parent_con_short_id(Long l) {
            this.parent_con_short_id = l;
            return this;
        }

        public Builder parent_conv_type(Integer num) {
            this.parent_conv_type = num;
            return this;
        }

        public Builder parent_inbox_type(Integer num) {
            this.parent_inbox_type = num;
            return this;
        }

        public Builder sub_con_short_id(Long l) {
            this.sub_con_short_id = l;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.parent_con_short_id = this.parent_con_short_id;
        builder.sub_con_short_id = this.sub_con_short_id;
        builder.parent_conv_type = this.parent_conv_type;
        builder.parent_con_id = this.parent_con_id;
        builder.parent_inbox_type = this.parent_inbox_type;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode5 = unknownFields().hashCode() * 37;
            Long l = this.parent_con_short_id;
            int iHashCode6 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode5 + iHashCode) * 37;
            Long l2 = this.sub_con_short_id;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num = this.parent_conv_type;
            if (num != null) {
                iHashCode3 = num.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str = this.parent_con_id;
            if (str != null) {
                iHashCode4 = str.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Integer num2 = this.parent_inbox_type;
            if (num2 != null) {
                iHashCode6 = num2.hashCode();
            }
            int i6 = i5 + iHashCode6;
            this.hashCode = i6;
            return i6;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.parent_con_short_id != null) {
            sb.append(", parent_con_short_id=");
            sb.append(this.parent_con_short_id);
        }
        if (this.sub_con_short_id != null) {
            sb.append(", sub_con_short_id=");
            sb.append(this.sub_con_short_id);
        }
        if (this.parent_conv_type != null) {
            sb.append(", parent_conv_type=");
            sb.append(this.parent_conv_type);
        }
        if (this.parent_con_id != null) {
            sb.append(", parent_con_id=");
            sb.append(this.parent_con_id);
        }
        if (this.parent_inbox_type != null) {
            sb.append(", parent_inbox_type=");
            sb.append(this.parent_inbox_type);
        }
        sb.replace(0, 2, "OpenConvsBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OpenConvsBody)) {
            return false;
        }
        OpenConvsBody openConvsBody = (OpenConvsBody) obj;
        if (unknownFields().equals(openConvsBody.unknownFields()) && Internal.equals(this.parent_con_short_id, openConvsBody.parent_con_short_id) && Internal.equals(this.sub_con_short_id, openConvsBody.sub_con_short_id) && Internal.equals(this.parent_conv_type, openConvsBody.parent_conv_type) && Internal.equals(this.parent_con_id, openConvsBody.parent_con_id) && Internal.equals(this.parent_inbox_type, openConvsBody.parent_inbox_type)) {
            return true;
        }
        return false;
    }

    public OpenConvsBody(Long l, Long l2, Integer num, String str, Integer num2) {
        this(l, l2, num, str, num2, ByteString.EMPTY);
    }

    public OpenConvsBody(Long l, Long l2, Integer num, String str, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.parent_con_short_id = l;
        this.sub_con_short_id = l2;
        this.parent_conv_type = num;
        this.parent_con_id = str;
        this.parent_inbox_type = num2;
    }
}
