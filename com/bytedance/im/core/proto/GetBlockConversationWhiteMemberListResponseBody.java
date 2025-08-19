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
public final class GetBlockConversationWhiteMemberListResponseBody extends Message<GetBlockConversationWhiteMemberListResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 2)
    public final Boolean has_more;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long next_cursor;

    @WireField(adapter = "com.bytedance.im.core.proto.Participant#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<Participant> white_member_list;
    public static final ProtoAdapter<GetBlockConversationWhiteMemberListResponseBody> ADAPTER = new ProtoAdapter_GetBlockConversationWhiteMemberListResponseBody();
    public static final Long DEFAULT_NEXT_CURSOR = 0L;
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;

    public static final class ProtoAdapter_GetBlockConversationWhiteMemberListResponseBody extends ProtoAdapter<GetBlockConversationWhiteMemberListResponseBody> {
        public ProtoAdapter_GetBlockConversationWhiteMemberListResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetBlockConversationWhiteMemberListResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetBlockConversationWhiteMemberListResponseBody redact(GetBlockConversationWhiteMemberListResponseBody getBlockConversationWhiteMemberListResponseBody) {
            Builder builderNewBuilder = getBlockConversationWhiteMemberListResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.white_member_list, Participant.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetBlockConversationWhiteMemberListResponseBody getBlockConversationWhiteMemberListResponseBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, getBlockConversationWhiteMemberListResponseBody.next_cursor) + ProtoAdapter.BOOL.encodedSizeWithTag(2, getBlockConversationWhiteMemberListResponseBody.has_more) + Participant.ADAPTER.asRepeated().encodedSizeWithTag(3, getBlockConversationWhiteMemberListResponseBody.white_member_list) + getBlockConversationWhiteMemberListResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetBlockConversationWhiteMemberListResponseBody decode(ProtoReader protoReader) {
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
                                builder.white_member_list.add(Participant.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.next_cursor(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetBlockConversationWhiteMemberListResponseBody getBlockConversationWhiteMemberListResponseBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, getBlockConversationWhiteMemberListResponseBody.next_cursor);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, getBlockConversationWhiteMemberListResponseBody.has_more);
            Participant.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, getBlockConversationWhiteMemberListResponseBody.white_member_list);
            protoWriter.writeBytes(getBlockConversationWhiteMemberListResponseBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.next_cursor = this.next_cursor;
        builder.has_more = this.has_more;
        builder.white_member_list = Internal.copyOf("white_member_list", this.white_member_list);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<GetBlockConversationWhiteMemberListResponseBody, Builder> {
        public Boolean has_more;
        public Long next_cursor;
        public List<Participant> white_member_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetBlockConversationWhiteMemberListResponseBody build() {
            Long l = this.next_cursor;
            if (l != null && this.has_more != null) {
                return new GetBlockConversationWhiteMemberListResponseBody(this.next_cursor, this.has_more, this.white_member_list, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "next_cursor", this.has_more, "has_more");
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder next_cursor(Long l) {
            this.next_cursor = l;
            return this;
        }

        public Builder white_member_list(List<Participant> list) {
            Internal.checkElementsNotNull(list);
            this.white_member_list = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((unknownFields().hashCode() * 37) + this.next_cursor.hashCode()) * 37) + this.has_more.hashCode()) * 37) + this.white_member_list.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", next_cursor=");
        sb.append(this.next_cursor);
        sb.append(", has_more=");
        sb.append(this.has_more);
        if (!this.white_member_list.isEmpty()) {
            sb.append(", white_member_list=");
            sb.append(this.white_member_list);
        }
        sb.replace(0, 2, "GetBlockConversationWhiteMemberListResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetBlockConversationWhiteMemberListResponseBody)) {
            return false;
        }
        GetBlockConversationWhiteMemberListResponseBody getBlockConversationWhiteMemberListResponseBody = (GetBlockConversationWhiteMemberListResponseBody) obj;
        if (unknownFields().equals(getBlockConversationWhiteMemberListResponseBody.unknownFields()) && this.next_cursor.equals(getBlockConversationWhiteMemberListResponseBody.next_cursor) && this.has_more.equals(getBlockConversationWhiteMemberListResponseBody.has_more) && this.white_member_list.equals(getBlockConversationWhiteMemberListResponseBody.white_member_list)) {
            return true;
        }
        return false;
    }

    public GetBlockConversationWhiteMemberListResponseBody(Long l, Boolean bool, List<Participant> list) {
        this(l, bool, list, ByteString.EMPTY);
    }

    public GetBlockConversationWhiteMemberListResponseBody(Long l, Boolean bool, List<Participant> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.next_cursor = l;
        this.has_more = bool;
        this.white_member_list = Internal.immutableCopyOf("white_member_list", list);
    }
}
