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
public final class RestoreDeletedConversationInfo extends Message<RestoreDeletedConversationInfo, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.DeletedConversationBasicInfo#ADAPTER", tag = 1)
    public final DeletedConversationBasicInfo conversation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean has_more;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 3)
    public final List<Long> message_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long min_index;
    public static final ProtoAdapter<RestoreDeletedConversationInfo> ADAPTER = new ProtoAdapter_RestoreDeletedConversationInfo();
    public static final Long DEFAULT_MIN_INDEX = 0L;
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;

    public static final class ProtoAdapter_RestoreDeletedConversationInfo extends ProtoAdapter<RestoreDeletedConversationInfo> {
        public ProtoAdapter_RestoreDeletedConversationInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, RestoreDeletedConversationInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public RestoreDeletedConversationInfo redact(RestoreDeletedConversationInfo restoreDeletedConversationInfo) {
            Builder builderNewBuilder = restoreDeletedConversationInfo.newBuilder();
            DeletedConversationBasicInfo deletedConversationBasicInfo = builderNewBuilder.conversation;
            if (deletedConversationBasicInfo != null) {
                builderNewBuilder.conversation = DeletedConversationBasicInfo.ADAPTER.redact(deletedConversationBasicInfo);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RestoreDeletedConversationInfo restoreDeletedConversationInfo) {
            int iEncodedSizeWithTag = DeletedConversationBasicInfo.ADAPTER.encodedSizeWithTag(1, restoreDeletedConversationInfo.conversation);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, restoreDeletedConversationInfo.min_index) + protoAdapter.asRepeated().encodedSizeWithTag(3, restoreDeletedConversationInfo.message_ids) + ProtoAdapter.BOOL.encodedSizeWithTag(4, restoreDeletedConversationInfo.has_more) + restoreDeletedConversationInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RestoreDeletedConversationInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, RestoreDeletedConversationInfo restoreDeletedConversationInfo) {
            DeletedConversationBasicInfo.ADAPTER.encodeWithTag(protoWriter, 1, restoreDeletedConversationInfo.conversation);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, restoreDeletedConversationInfo.min_index);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, restoreDeletedConversationInfo.message_ids);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, restoreDeletedConversationInfo.has_more);
            protoWriter.writeBytes(restoreDeletedConversationInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<RestoreDeletedConversationInfo, Builder> {
        public DeletedConversationBasicInfo conversation;
        public Boolean has_more;
        public List<Long> message_ids = Internal.newMutableList();
        public Long min_index;

        @Override // com.squareup.wire.Message.Builder
        public RestoreDeletedConversationInfo build() {
            return new RestoreDeletedConversationInfo(this.conversation, this.min_index, this.message_ids, this.has_more, buildUnknownFields());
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

        public Builder message_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.message_ids = list;
            return this;
        }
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
            Long l = this.min_index;
            if (l != null) {
                iHashCode2 = l.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int iHashCode5 = (((i2 + iHashCode2) * 37) + this.message_ids.hashCode()) * 37;
            Boolean bool = this.has_more;
            if (bool != null) {
                iHashCode4 = bool.hashCode();
            }
            int i3 = iHashCode5 + iHashCode4;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation = this.conversation;
        builder.min_index = this.min_index;
        builder.message_ids = Internal.copyOf("message_ids", this.message_ids);
        builder.has_more = this.has_more;
        builder.addUnknownFields(unknownFields());
        return builder;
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
        sb.replace(0, 2, "RestoreDeletedConversationInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RestoreDeletedConversationInfo)) {
            return false;
        }
        RestoreDeletedConversationInfo restoreDeletedConversationInfo = (RestoreDeletedConversationInfo) obj;
        if (unknownFields().equals(restoreDeletedConversationInfo.unknownFields()) && Internal.equals(this.conversation, restoreDeletedConversationInfo.conversation) && Internal.equals(this.min_index, restoreDeletedConversationInfo.min_index) && this.message_ids.equals(restoreDeletedConversationInfo.message_ids) && Internal.equals(this.has_more, restoreDeletedConversationInfo.has_more)) {
            return true;
        }
        return false;
    }

    public RestoreDeletedConversationInfo(DeletedConversationBasicInfo deletedConversationBasicInfo, Long l, List<Long> list, Boolean bool) {
        this(deletedConversationBasicInfo, l, list, bool, ByteString.EMPTY);
    }

    public RestoreDeletedConversationInfo(DeletedConversationBasicInfo deletedConversationBasicInfo, Long l, List<Long> list, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation = deletedConversationBasicInfo;
        this.min_index = l;
        this.message_ids = Internal.immutableCopyOf("message_ids", list);
        this.has_more = bool;
    }
}
