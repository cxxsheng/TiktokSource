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
public final class RestoreDeletedConversationResponseInfo extends Message<RestoreDeletedConversationResponseInfo, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.DeletedConversationBasicInfo#ADAPTER", tag = 1)
    public final DeletedConversationBasicInfo conversation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean has_more;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 3)
    public final List<Long> message_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long min_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long next_cursor;
    public static final ProtoAdapter<RestoreDeletedConversationResponseInfo> ADAPTER = new ProtoAdapter_RestoreDeletedConversationResponseInfo();
    public static final Long DEFAULT_MIN_INDEX = 0L;
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;
    public static final Long DEFAULT_NEXT_CURSOR = 0L;

    public static final class ProtoAdapter_RestoreDeletedConversationResponseInfo extends ProtoAdapter<RestoreDeletedConversationResponseInfo> {
        public ProtoAdapter_RestoreDeletedConversationResponseInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, RestoreDeletedConversationResponseInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public RestoreDeletedConversationResponseInfo redact(RestoreDeletedConversationResponseInfo restoreDeletedConversationResponseInfo) {
            Builder builderNewBuilder = restoreDeletedConversationResponseInfo.newBuilder();
            DeletedConversationBasicInfo deletedConversationBasicInfo = builderNewBuilder.conversation;
            if (deletedConversationBasicInfo != null) {
                builderNewBuilder.conversation = DeletedConversationBasicInfo.ADAPTER.redact(deletedConversationBasicInfo);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RestoreDeletedConversationResponseInfo restoreDeletedConversationResponseInfo) {
            int iEncodedSizeWithTag = DeletedConversationBasicInfo.ADAPTER.encodedSizeWithTag(1, restoreDeletedConversationResponseInfo.conversation);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, restoreDeletedConversationResponseInfo.min_index) + protoAdapter.asRepeated().encodedSizeWithTag(3, restoreDeletedConversationResponseInfo.message_ids) + ProtoAdapter.BOOL.encodedSizeWithTag(4, restoreDeletedConversationResponseInfo.has_more) + protoAdapter.encodedSizeWithTag(5, restoreDeletedConversationResponseInfo.next_cursor) + restoreDeletedConversationResponseInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RestoreDeletedConversationResponseInfo decode(ProtoReader protoReader) {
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
                                        builder.next_cursor(ProtoAdapter.INT64.decode(protoReader));
                                    }
                                } else {
                                    builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                                }
                            } else {
                                builder.message_ids.add(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.min_index(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, RestoreDeletedConversationResponseInfo restoreDeletedConversationResponseInfo) {
            DeletedConversationBasicInfo.ADAPTER.encodeWithTag(protoWriter, 1, restoreDeletedConversationResponseInfo.conversation);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, restoreDeletedConversationResponseInfo.min_index);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, restoreDeletedConversationResponseInfo.message_ids);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, restoreDeletedConversationResponseInfo.has_more);
            protoAdapter.encodeWithTag(protoWriter, 5, restoreDeletedConversationResponseInfo.next_cursor);
            protoWriter.writeBytes(restoreDeletedConversationResponseInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<RestoreDeletedConversationResponseInfo, Builder> {
        public DeletedConversationBasicInfo conversation;
        public Boolean has_more;
        public List<Long> message_ids = Internal.newMutableList();
        public Long min_index;
        public Long next_cursor;

        @Override // com.squareup.wire.Message.Builder
        public RestoreDeletedConversationResponseInfo build() {
            return new RestoreDeletedConversationResponseInfo(this.conversation, this.min_index, this.message_ids, this.has_more, this.next_cursor, buildUnknownFields());
        }

        public Builder conversation(DeletedConversationBasicInfo deletedConversationBasicInfo) {
            this.conversation = deletedConversationBasicInfo;
            return this;
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder min_index(Long l) {
            this.min_index = l;
            return this;
        }

        public Builder next_cursor(Long l) {
            this.next_cursor = l;
            return this;
        }

        public Builder message_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.message_ids = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation = this.conversation;
        builder.min_index = this.min_index;
        builder.message_ids = Internal.copyOf("message_ids", this.message_ids);
        builder.has_more = this.has_more;
        builder.next_cursor = this.next_cursor;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode4 = unknownFields().hashCode() * 37;
            DeletedConversationBasicInfo deletedConversationBasicInfo = this.conversation;
            int iHashCode5 = 0;
            if (deletedConversationBasicInfo != null) {
                iHashCode = deletedConversationBasicInfo.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
            Long l = this.min_index;
            if (l != null) {
                iHashCode2 = l.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int iHashCode6 = (((i2 + iHashCode2) * 37) + this.message_ids.hashCode()) * 37;
            Boolean bool = this.has_more;
            if (bool != null) {
                iHashCode3 = bool.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i3 = (iHashCode6 + iHashCode3) * 37;
            Long l2 = this.next_cursor;
            if (l2 != null) {
                iHashCode5 = l2.hashCode();
            }
            int i4 = i3 + iHashCode5;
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
        if (this.min_index != null) {
            sb.append(", min_index=");
            sb.append(this.min_index);
        }
        if (!this.message_ids.isEmpty()) {
            sb.append(", message_ids=");
            sb.append(this.message_ids);
        }
        if (this.has_more != null) {
            sb.append(", has_more=");
            sb.append(this.has_more);
        }
        if (this.next_cursor != null) {
            sb.append(", next_cursor=");
            sb.append(this.next_cursor);
        }
        sb.replace(0, 2, "RestoreDeletedConversationResponseInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RestoreDeletedConversationResponseInfo)) {
            return false;
        }
        RestoreDeletedConversationResponseInfo restoreDeletedConversationResponseInfo = (RestoreDeletedConversationResponseInfo) obj;
        if (unknownFields().equals(restoreDeletedConversationResponseInfo.unknownFields()) && Internal.equals(this.conversation, restoreDeletedConversationResponseInfo.conversation) && Internal.equals(this.min_index, restoreDeletedConversationResponseInfo.min_index) && this.message_ids.equals(restoreDeletedConversationResponseInfo.message_ids) && Internal.equals(this.has_more, restoreDeletedConversationResponseInfo.has_more) && Internal.equals(this.next_cursor, restoreDeletedConversationResponseInfo.next_cursor)) {
            return true;
        }
        return false;
    }

    public RestoreDeletedConversationResponseInfo(DeletedConversationBasicInfo deletedConversationBasicInfo, Long l, List<Long> list, Boolean bool, Long l2) {
        this(deletedConversationBasicInfo, l, list, bool, l2, ByteString.EMPTY);
    }

    public RestoreDeletedConversationResponseInfo(DeletedConversationBasicInfo deletedConversationBasicInfo, Long l, List<Long> list, Boolean bool, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation = deletedConversationBasicInfo;
        this.min_index = l;
        this.message_ids = Internal.immutableCopyOf("message_ids", list);
        this.has_more = bool;
        this.next_cursor = l2;
    }
}
