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
public final class ConversationReadInfoRespBody extends Message<ConversationReadInfoRespBody, Builder> {
    public static final ProtoAdapter<ConversationReadInfoRespBody> ADAPTER = new ProtoAdapter_ConversationReadInfoRespBody();
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;
    public static final Long DEFAULT_NEXT_VERSION = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 2)
    public final Boolean has_more;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 3)
    public final Long next_version;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationReadInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ConversationReadInfo> read_info;

    public static final class ProtoAdapter_ConversationReadInfoRespBody extends ProtoAdapter<ConversationReadInfoRespBody> {
        public ProtoAdapter_ConversationReadInfoRespBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationReadInfoRespBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationReadInfoRespBody redact(ConversationReadInfoRespBody conversationReadInfoRespBody) {
            Builder builderNewBuilder = conversationReadInfoRespBody.newBuilder();
            Internal.redactElements(builderNewBuilder.read_info, ConversationReadInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationReadInfoRespBody conversationReadInfoRespBody) {
            return ConversationReadInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, conversationReadInfoRespBody.read_info) + ProtoAdapter.BOOL.encodedSizeWithTag(2, conversationReadInfoRespBody.has_more) + ProtoAdapter.INT64.encodedSizeWithTag(3, conversationReadInfoRespBody.next_version) + conversationReadInfoRespBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationReadInfoRespBody decode(ProtoReader protoReader) {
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
                                builder.next_version(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.read_info.add(ConversationReadInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ConversationReadInfoRespBody conversationReadInfoRespBody) {
            ConversationReadInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, conversationReadInfoRespBody.read_info);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, conversationReadInfoRespBody.has_more);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, conversationReadInfoRespBody.next_version);
            protoWriter.writeBytes(conversationReadInfoRespBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.read_info = Internal.copyOf("read_info", this.read_info);
        builder.has_more = this.has_more;
        builder.next_version = this.next_version;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<ConversationReadInfoRespBody, Builder> {
        public Boolean has_more;
        public Long next_version;
        public List<ConversationReadInfo> read_info = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ConversationReadInfoRespBody build() {
            Boolean bool = this.has_more;
            if (bool != null && this.next_version != null) {
                return new ConversationReadInfoRespBody(this.read_info, this.has_more, this.next_version, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(bool, "has_more", this.next_version, "next_version");
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder next_version(Long l) {
            this.next_version = l;
            return this;
        }

        public Builder read_info(List<ConversationReadInfo> list) {
            Internal.checkElementsNotNull(list);
            this.read_info = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((unknownFields().hashCode() * 37) + this.read_info.hashCode()) * 37) + this.has_more.hashCode()) * 37) + this.next_version.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.read_info.isEmpty()) {
            sb.append(", read_info=");
            sb.append(this.read_info);
        }
        sb.append(", has_more=");
        sb.append(this.has_more);
        sb.append(", next_version=");
        sb.append(this.next_version);
        sb.replace(0, 2, "ConversationReadInfoRespBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationReadInfoRespBody)) {
            return false;
        }
        ConversationReadInfoRespBody conversationReadInfoRespBody = (ConversationReadInfoRespBody) obj;
        if (unknownFields().equals(conversationReadInfoRespBody.unknownFields()) && this.read_info.equals(conversationReadInfoRespBody.read_info) && this.has_more.equals(conversationReadInfoRespBody.has_more) && this.next_version.equals(conversationReadInfoRespBody.next_version)) {
            return true;
        }
        return false;
    }

    public ConversationReadInfoRespBody(List<ConversationReadInfo> list, Boolean bool, Long l) {
        this(list, bool, l, ByteString.EMPTY);
    }

    public ConversationReadInfoRespBody(List<ConversationReadInfo> list, Boolean bool, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.read_info = Internal.immutableCopyOf("read_info", list);
        this.has_more = bool;
        this.next_version = l;
    }
}
