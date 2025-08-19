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
public final class LoadDeletedConversationResponseBody extends Message<LoadDeletedConversationResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.LoadDeletedConversationResponseInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<LoadDeletedConversationResponseInfo> conversations;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean has_more;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long next_cursor;
    public static final ProtoAdapter<LoadDeletedConversationResponseBody> ADAPTER = new ProtoAdapter_LoadDeletedConversationResponseBody();
    public static final Long DEFAULT_NEXT_CURSOR = 0L;
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;

    public static final class ProtoAdapter_LoadDeletedConversationResponseBody extends ProtoAdapter<LoadDeletedConversationResponseBody> {
        public ProtoAdapter_LoadDeletedConversationResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, LoadDeletedConversationResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public LoadDeletedConversationResponseBody redact(LoadDeletedConversationResponseBody loadDeletedConversationResponseBody) {
            Builder builderNewBuilder = loadDeletedConversationResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.conversations, LoadDeletedConversationResponseInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LoadDeletedConversationResponseBody loadDeletedConversationResponseBody) {
            return LoadDeletedConversationResponseInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, loadDeletedConversationResponseBody.conversations) + ProtoAdapter.INT64.encodedSizeWithTag(2, loadDeletedConversationResponseBody.next_cursor) + ProtoAdapter.BOOL.encodedSizeWithTag(3, loadDeletedConversationResponseBody.has_more) + loadDeletedConversationResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LoadDeletedConversationResponseBody decode(ProtoReader protoReader) {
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
                                builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.next_cursor(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.conversations.add(LoadDeletedConversationResponseInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LoadDeletedConversationResponseBody loadDeletedConversationResponseBody) {
            LoadDeletedConversationResponseInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, loadDeletedConversationResponseBody.conversations);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, loadDeletedConversationResponseBody.next_cursor);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, loadDeletedConversationResponseBody.has_more);
            protoWriter.writeBytes(loadDeletedConversationResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<LoadDeletedConversationResponseBody, Builder> {
        public List<LoadDeletedConversationResponseInfo> conversations = Internal.newMutableList();
        public Boolean has_more;
        public Long next_cursor;

        @Override // com.squareup.wire.Message.Builder
        public LoadDeletedConversationResponseBody build() {
            return new LoadDeletedConversationResponseBody(this.conversations, this.next_cursor, this.has_more, buildUnknownFields());
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder next_cursor(Long l) {
            this.next_cursor = l;
            return this;
        }

        public Builder conversations(List<LoadDeletedConversationResponseInfo> list) {
            Internal.checkElementsNotNull(list);
            this.conversations = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversations = Internal.copyOf("conversations", this.conversations);
        builder.next_cursor = this.next_cursor;
        builder.has_more = this.has_more;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.conversations.hashCode()) * 37;
            Long l = this.next_cursor;
            int iHashCode3 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            Boolean bool = this.has_more;
            if (bool != null) {
                iHashCode3 = bool.hashCode();
            }
            int i3 = i2 + iHashCode3;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.conversations.isEmpty()) {
            sb.append(", conversations=");
            sb.append(this.conversations);
        }
        if (this.next_cursor != null) {
            sb.append(", next_cursor=");
            sb.append(this.next_cursor);
        }
        if (this.has_more != null) {
            sb.append(", has_more=");
            sb.append(this.has_more);
        }
        sb.replace(0, 2, "LoadDeletedConversationResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LoadDeletedConversationResponseBody)) {
            return false;
        }
        LoadDeletedConversationResponseBody loadDeletedConversationResponseBody = (LoadDeletedConversationResponseBody) obj;
        if (unknownFields().equals(loadDeletedConversationResponseBody.unknownFields()) && this.conversations.equals(loadDeletedConversationResponseBody.conversations) && Internal.equals(this.next_cursor, loadDeletedConversationResponseBody.next_cursor) && Internal.equals(this.has_more, loadDeletedConversationResponseBody.has_more)) {
            return true;
        }
        return false;
    }

    public LoadDeletedConversationResponseBody(List<LoadDeletedConversationResponseInfo> list, Long l, Boolean bool) {
        this(list, l, bool, ByteString.EMPTY);
    }

    public LoadDeletedConversationResponseBody(List<LoadDeletedConversationResponseInfo> list, Long l, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversations = Internal.immutableCopyOf("conversations", list);
        this.next_cursor = l;
        this.has_more = bool;
    }
}
