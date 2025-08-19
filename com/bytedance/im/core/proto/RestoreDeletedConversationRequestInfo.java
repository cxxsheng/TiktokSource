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
public final class RestoreDeletedConversationRequestInfo extends Message<RestoreDeletedConversationRequestInfo, Builder> {
    public static final ProtoAdapter<RestoreDeletedConversationRequestInfo> ADAPTER = new ProtoAdapter_RestoreDeletedConversationRequestInfo();
    public static final Long DEFAULT_CURSOR = 0L;
    public static final Integer DEFAULT_LIMIT = 30;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.DeletedConversationBasicInfo#ADAPTER", tag = 1)
    public final DeletedConversationBasicInfo conversation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer limit;

    public static final class ProtoAdapter_RestoreDeletedConversationRequestInfo extends ProtoAdapter<RestoreDeletedConversationRequestInfo> {
        public ProtoAdapter_RestoreDeletedConversationRequestInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, RestoreDeletedConversationRequestInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public RestoreDeletedConversationRequestInfo redact(RestoreDeletedConversationRequestInfo restoreDeletedConversationRequestInfo) {
            Builder builderNewBuilder = restoreDeletedConversationRequestInfo.newBuilder();
            DeletedConversationBasicInfo deletedConversationBasicInfo = builderNewBuilder.conversation;
            if (deletedConversationBasicInfo != null) {
                builderNewBuilder.conversation = DeletedConversationBasicInfo.ADAPTER.redact(deletedConversationBasicInfo);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RestoreDeletedConversationRequestInfo restoreDeletedConversationRequestInfo) {
            return DeletedConversationBasicInfo.ADAPTER.encodedSizeWithTag(1, restoreDeletedConversationRequestInfo.conversation) + ProtoAdapter.INT64.encodedSizeWithTag(2, restoreDeletedConversationRequestInfo.cursor) + ProtoAdapter.INT32.encodedSizeWithTag(3, restoreDeletedConversationRequestInfo.limit) + restoreDeletedConversationRequestInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RestoreDeletedConversationRequestInfo decode(ProtoReader protoReader) {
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
                                builder.limit(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.cursor(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.conversation(DeletedConversationBasicInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, RestoreDeletedConversationRequestInfo restoreDeletedConversationRequestInfo) {
            DeletedConversationBasicInfo.ADAPTER.encodeWithTag(protoWriter, 1, restoreDeletedConversationRequestInfo.conversation);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, restoreDeletedConversationRequestInfo.cursor);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, restoreDeletedConversationRequestInfo.limit);
            protoWriter.writeBytes(restoreDeletedConversationRequestInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<RestoreDeletedConversationRequestInfo, Builder> {
        public DeletedConversationBasicInfo conversation;
        public Long cursor;
        public Integer limit;

        @Override // com.squareup.wire.Message.Builder
        public RestoreDeletedConversationRequestInfo build() {
            return new RestoreDeletedConversationRequestInfo(this.conversation, this.cursor, this.limit, buildUnknownFields());
        }

        public Builder conversation(DeletedConversationBasicInfo deletedConversationBasicInfo) {
            this.conversation = deletedConversationBasicInfo;
            return this;
        }

        public Builder cursor(Long l) {
            this.cursor = l;
            return this;
        }

        public Builder limit(Integer num) {
            this.limit = num;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation = this.conversation;
        builder.cursor = this.cursor;
        builder.limit = this.limit;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            DeletedConversationBasicInfo deletedConversationBasicInfo = this.conversation;
            int iHashCode4 = 0;
            if (deletedConversationBasicInfo != null) {
                iHashCode = deletedConversationBasicInfo.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            Long l = this.cursor;
            if (l != null) {
                iHashCode2 = l.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num = this.limit;
            if (num != null) {
                iHashCode4 = num.hashCode();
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
        if (this.conversation != null) {
            sb.append(", conversation=");
            sb.append(this.conversation);
        }
        if (this.cursor != null) {
            sb.append(", cursor=");
            sb.append(this.cursor);
        }
        if (this.limit != null) {
            sb.append(", limit=");
            sb.append(this.limit);
        }
        sb.replace(0, 2, "RestoreDeletedConversationRequestInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RestoreDeletedConversationRequestInfo)) {
            return false;
        }
        RestoreDeletedConversationRequestInfo restoreDeletedConversationRequestInfo = (RestoreDeletedConversationRequestInfo) obj;
        if (unknownFields().equals(restoreDeletedConversationRequestInfo.unknownFields()) && Internal.equals(this.conversation, restoreDeletedConversationRequestInfo.conversation) && Internal.equals(this.cursor, restoreDeletedConversationRequestInfo.cursor) && Internal.equals(this.limit, restoreDeletedConversationRequestInfo.limit)) {
            return true;
        }
        return false;
    }

    public RestoreDeletedConversationRequestInfo(DeletedConversationBasicInfo deletedConversationBasicInfo, Long l, Integer num) {
        this(deletedConversationBasicInfo, l, num, ByteString.EMPTY);
    }

    public RestoreDeletedConversationRequestInfo(DeletedConversationBasicInfo deletedConversationBasicInfo, Long l, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation = deletedConversationBasicInfo;
        this.cursor = l;
        this.limit = num;
    }
}
