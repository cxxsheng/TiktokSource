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
public final class GetCmdMessageRespBody extends Message<GetCmdMessageRespBody, Builder> {
    public static final ProtoAdapter<GetCmdMessageRespBody> ADAPTER = new ProtoAdapter_GetCmdMessageRespBody();
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;
    public static final Long DEFAULT_NEXT_CMD_INDEX = 0L;
    public static final Long DEFAULT_NEXT_USER_MESSAGE_CURSOR = 0L;
    public static final Long DEFAULT_READCONV_VERSION = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 2)
    public final Boolean has_more;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageBody#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<MessageBody> messages;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long next_cmd_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long next_user_message_cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long readconv_version;

    public static final class ProtoAdapter_GetCmdMessageRespBody extends ProtoAdapter<GetCmdMessageRespBody> {
        public ProtoAdapter_GetCmdMessageRespBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetCmdMessageRespBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetCmdMessageRespBody redact(GetCmdMessageRespBody getCmdMessageRespBody) {
            Builder builderNewBuilder = getCmdMessageRespBody.newBuilder();
            Internal.redactElements(builderNewBuilder.messages, MessageBody.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetCmdMessageRespBody getCmdMessageRespBody) {
            int iEncodedSizeWithTag = MessageBody.ADAPTER.asRepeated().encodedSizeWithTag(1, getCmdMessageRespBody.messages) + ProtoAdapter.BOOL.encodedSizeWithTag(2, getCmdMessageRespBody.has_more);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, getCmdMessageRespBody.next_cmd_index) + protoAdapter.encodedSizeWithTag(4, getCmdMessageRespBody.next_user_message_cursor) + protoAdapter.encodedSizeWithTag(5, getCmdMessageRespBody.readconv_version) + getCmdMessageRespBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetCmdMessageRespBody decode(ProtoReader protoReader) {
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
                                        builder.readconv_version(ProtoAdapter.INT64.decode(protoReader));
                                    }
                                } else {
                                    builder.next_user_message_cursor(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.next_cmd_index(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.messages.add(MessageBody.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetCmdMessageRespBody getCmdMessageRespBody) {
            MessageBody.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, getCmdMessageRespBody.messages);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, getCmdMessageRespBody.has_more);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 3, getCmdMessageRespBody.next_cmd_index);
            protoAdapter.encodeWithTag(protoWriter, 4, getCmdMessageRespBody.next_user_message_cursor);
            protoAdapter.encodeWithTag(protoWriter, 5, getCmdMessageRespBody.readconv_version);
            protoWriter.writeBytes(getCmdMessageRespBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetCmdMessageRespBody, Builder> {
        public Boolean has_more;
        public List<MessageBody> messages = Internal.newMutableList();
        public Long next_cmd_index;
        public Long next_user_message_cursor;
        public Long readconv_version;

        @Override // com.squareup.wire.Message.Builder
        public GetCmdMessageRespBody build() {
            Boolean bool = this.has_more;
            if (bool != null) {
                return new GetCmdMessageRespBody(this.messages, this.has_more, this.next_cmd_index, this.next_user_message_cursor, this.readconv_version, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(bool, "has_more");
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder next_cmd_index(Long l) {
            this.next_cmd_index = l;
            return this;
        }

        public Builder next_user_message_cursor(Long l) {
            this.next_user_message_cursor = l;
            return this;
        }

        public Builder readconv_version(Long l) {
            this.readconv_version = l;
            return this;
        }

        public Builder messages(List<MessageBody> list) {
            Internal.checkElementsNotNull(list);
            this.messages = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.messages = Internal.copyOf("messages", this.messages);
        builder.has_more = this.has_more;
        builder.next_cmd_index = this.next_cmd_index;
        builder.next_user_message_cursor = this.next_user_message_cursor;
        builder.readconv_version = this.readconv_version;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = ((((unknownFields().hashCode() * 37) + this.messages.hashCode()) * 37) + this.has_more.hashCode()) * 37;
            Long l = this.next_cmd_index;
            int iHashCode4 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            Long l2 = this.next_user_message_cursor;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l3 = this.readconv_version;
            if (l3 != null) {
                iHashCode4 = l3.hashCode();
            }
            int i4 = i3 + iHashCode4;
            this.hashCode = i4;
            return i4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.messages.isEmpty()) {
            sb.append(", messages=");
            sb.append(this.messages);
        }
        sb.append(", has_more=");
        sb.append(this.has_more);
        if (this.next_cmd_index != null) {
            sb.append(", next_cmd_index=");
            sb.append(this.next_cmd_index);
        }
        if (this.next_user_message_cursor != null) {
            sb.append(", next_user_message_cursor=");
            sb.append(this.next_user_message_cursor);
        }
        if (this.readconv_version != null) {
            sb.append(", readconv_version=");
            sb.append(this.readconv_version);
        }
        sb.replace(0, 2, "GetCmdMessageRespBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetCmdMessageRespBody)) {
            return false;
        }
        GetCmdMessageRespBody getCmdMessageRespBody = (GetCmdMessageRespBody) obj;
        if (unknownFields().equals(getCmdMessageRespBody.unknownFields()) && this.messages.equals(getCmdMessageRespBody.messages) && this.has_more.equals(getCmdMessageRespBody.has_more) && Internal.equals(this.next_cmd_index, getCmdMessageRespBody.next_cmd_index) && Internal.equals(this.next_user_message_cursor, getCmdMessageRespBody.next_user_message_cursor) && Internal.equals(this.readconv_version, getCmdMessageRespBody.readconv_version)) {
            return true;
        }
        return false;
    }

    public GetCmdMessageRespBody(List<MessageBody> list, Boolean bool, Long l, Long l2, Long l3) {
        this(list, bool, l, l2, l3, ByteString.EMPTY);
    }

    public GetCmdMessageRespBody(List<MessageBody> list, Boolean bool, Long l, Long l2, Long l3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.messages = Internal.immutableCopyOf("messages", list);
        this.has_more = bool;
        this.next_cmd_index = l;
        this.next_user_message_cursor = l2;
        this.readconv_version = l3;
    }
}
