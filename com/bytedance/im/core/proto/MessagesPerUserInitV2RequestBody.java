package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class MessagesPerUserInitV2RequestBody extends Message<MessagesPerUserInitV2RequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 7)
    public final List<Long> biz_tag_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String conv_group_symbol;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer conv_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer init_sub_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer msg_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer new_user;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 8)
    public final List<Long> user_custom_tag_ids;
    public static final ProtoAdapter<MessagesPerUserInitV2RequestBody> ADAPTER = new ProtoAdapter_MessagesPerUserInitV2RequestBody();
    public static final Long DEFAULT_CURSOR = 0L;
    public static final Integer DEFAULT_NEW_USER = 0;
    public static final Integer DEFAULT_INIT_SUB_TYPE = 0;
    public static final Integer DEFAULT_CONV_LIMIT = 0;
    public static final Integer DEFAULT_MSG_LIMIT = 0;

    public static final class ProtoAdapter_MessagesPerUserInitV2RequestBody extends ProtoAdapter<MessagesPerUserInitV2RequestBody> {
        public ProtoAdapter_MessagesPerUserInitV2RequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, MessagesPerUserInitV2RequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MessagesPerUserInitV2RequestBody redact(MessagesPerUserInitV2RequestBody messagesPerUserInitV2RequestBody) {
            Builder builderNewBuilder = messagesPerUserInitV2RequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MessagesPerUserInitV2RequestBody messagesPerUserInitV2RequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, messagesPerUserInitV2RequestBody.cursor);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, messagesPerUserInitV2RequestBody.new_user) + protoAdapter2.encodedSizeWithTag(3, messagesPerUserInitV2RequestBody.init_sub_type) + protoAdapter2.encodedSizeWithTag(4, messagesPerUserInitV2RequestBody.conv_limit) + protoAdapter2.encodedSizeWithTag(5, messagesPerUserInitV2RequestBody.msg_limit) + ProtoAdapter.STRING.encodedSizeWithTag(6, messagesPerUserInitV2RequestBody.conv_group_symbol) + protoAdapter.asRepeated().encodedSizeWithTag(7, messagesPerUserInitV2RequestBody.biz_tag_ids) + protoAdapter.asRepeated().encodedSizeWithTag(8, messagesPerUserInitV2RequestBody.user_custom_tag_ids) + messagesPerUserInitV2RequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MessagesPerUserInitV2RequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.cursor(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.new_user(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.init_sub_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.conv_limit(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.msg_limit(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.conv_group_symbol(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.biz_tag_ids.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 8:
                            builder.user_custom_tag_ids.add(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, MessagesPerUserInitV2RequestBody messagesPerUserInitV2RequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, messagesPerUserInitV2RequestBody.cursor);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 2, messagesPerUserInitV2RequestBody.new_user);
            protoAdapter2.encodeWithTag(protoWriter, 3, messagesPerUserInitV2RequestBody.init_sub_type);
            protoAdapter2.encodeWithTag(protoWriter, 4, messagesPerUserInitV2RequestBody.conv_limit);
            protoAdapter2.encodeWithTag(protoWriter, 5, messagesPerUserInitV2RequestBody.msg_limit);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, messagesPerUserInitV2RequestBody.conv_group_symbol);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 7, messagesPerUserInitV2RequestBody.biz_tag_ids);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 8, messagesPerUserInitV2RequestBody.user_custom_tag_ids);
            protoWriter.writeBytes(messagesPerUserInitV2RequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MessagesPerUserInitV2RequestBody, Builder> {
        public String conv_group_symbol;
        public Integer conv_limit;
        public Long cursor;
        public Integer init_sub_type;
        public Integer msg_limit;
        public Integer new_user;
        public List<Long> biz_tag_ids = Internal.newMutableList();
        public List<Long> user_custom_tag_ids = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public MessagesPerUserInitV2RequestBody build() {
            return new MessagesPerUserInitV2RequestBody(this.cursor, this.new_user, this.init_sub_type, this.conv_limit, this.msg_limit, this.conv_group_symbol, this.biz_tag_ids, this.user_custom_tag_ids, buildUnknownFields());
        }

        public Builder conv_group_symbol(String str) {
            this.conv_group_symbol = str;
            return this;
        }

        public Builder conv_limit(Integer num) {
            this.conv_limit = num;
            return this;
        }

        public Builder cursor(Long l) {
            this.cursor = l;
            return this;
        }

        public Builder init_sub_type(Integer num) {
            this.init_sub_type = num;
            return this;
        }

        public Builder msg_limit(Integer num) {
            this.msg_limit = num;
            return this;
        }

        public Builder new_user(Integer num) {
            this.new_user = num;
            return this;
        }

        public Builder biz_tag_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.biz_tag_ids = list;
            return this;
        }

        public Builder user_custom_tag_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.user_custom_tag_ids = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cursor = this.cursor;
        builder.new_user = this.new_user;
        builder.init_sub_type = this.init_sub_type;
        builder.conv_limit = this.conv_limit;
        builder.msg_limit = this.msg_limit;
        builder.conv_group_symbol = this.conv_group_symbol;
        builder.biz_tag_ids = Internal.copyOf("biz_tag_ids", this.biz_tag_ids);
        builder.user_custom_tag_ids = Internal.copyOf("user_custom_tag_ids", this.user_custom_tag_ids);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode6 = unknownFields().hashCode() * 37;
            Long l = this.cursor;
            int iHashCode7 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode6 + iHashCode) * 37;
            Integer num = this.new_user;
            if (num != null) {
                iHashCode2 = num.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num2 = this.init_sub_type;
            if (num2 != null) {
                iHashCode3 = num2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Integer num3 = this.conv_limit;
            if (num3 != null) {
                iHashCode4 = num3.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Integer num4 = this.msg_limit;
            if (num4 != null) {
                iHashCode5 = num4.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            String str = this.conv_group_symbol;
            if (str != null) {
                iHashCode7 = str.hashCode();
            }
            int iHashCode8 = ((((i6 + iHashCode7) * 37) + this.biz_tag_ids.hashCode()) * 37) + this.user_custom_tag_ids.hashCode();
            this.hashCode = iHashCode8;
            return iHashCode8;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.cursor != null) {
            sb.append(", cursor=");
            sb.append(this.cursor);
        }
        if (this.new_user != null) {
            sb.append(", new_user=");
            sb.append(this.new_user);
        }
        if (this.init_sub_type != null) {
            sb.append(", init_sub_type=");
            sb.append(this.init_sub_type);
        }
        if (this.conv_limit != null) {
            sb.append(", conv_limit=");
            sb.append(this.conv_limit);
        }
        if (this.msg_limit != null) {
            sb.append(", msg_limit=");
            sb.append(this.msg_limit);
        }
        if (this.conv_group_symbol != null) {
            sb.append(", conv_group_symbol=");
            sb.append(this.conv_group_symbol);
        }
        if (!this.biz_tag_ids.isEmpty()) {
            sb.append(", biz_tag_ids=");
            sb.append(this.biz_tag_ids);
        }
        if (!this.user_custom_tag_ids.isEmpty()) {
            sb.append(", user_custom_tag_ids=");
            sb.append(this.user_custom_tag_ids);
        }
        sb.replace(0, 2, "MessagesPerUserInitV2RequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MessagesPerUserInitV2RequestBody)) {
            return false;
        }
        MessagesPerUserInitV2RequestBody messagesPerUserInitV2RequestBody = (MessagesPerUserInitV2RequestBody) obj;
        if (unknownFields().equals(messagesPerUserInitV2RequestBody.unknownFields()) && Internal.equals(this.cursor, messagesPerUserInitV2RequestBody.cursor) && Internal.equals(this.new_user, messagesPerUserInitV2RequestBody.new_user) && Internal.equals(this.init_sub_type, messagesPerUserInitV2RequestBody.init_sub_type) && Internal.equals(this.conv_limit, messagesPerUserInitV2RequestBody.conv_limit) && Internal.equals(this.msg_limit, messagesPerUserInitV2RequestBody.msg_limit) && Internal.equals(this.conv_group_symbol, messagesPerUserInitV2RequestBody.conv_group_symbol) && this.biz_tag_ids.equals(messagesPerUserInitV2RequestBody.biz_tag_ids) && this.user_custom_tag_ids.equals(messagesPerUserInitV2RequestBody.user_custom_tag_ids)) {
            return true;
        }
        return false;
    }

    public MessagesPerUserInitV2RequestBody(Long l, Integer num, Integer num2, Integer num3, Integer num4, String str, List<Long> list, List<Long> list2) {
        this(l, num, num2, num3, num4, str, list, list2, ByteString.EMPTY);
    }

    public MessagesPerUserInitV2RequestBody(Long l, Integer num, Integer num2, Integer num3, Integer num4, String str, List<Long> list, List<Long> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cursor = l;
        this.new_user = num;
        this.init_sub_type = num2;
        this.conv_limit = num3;
        this.msg_limit = num4;
        this.conv_group_symbol = str;
        this.biz_tag_ids = Internal.immutableCopyOf("biz_tag_ids", list);
        this.user_custom_tag_ids = Internal.immutableCopyOf("user_custom_tag_ids", list2);
    }
}
