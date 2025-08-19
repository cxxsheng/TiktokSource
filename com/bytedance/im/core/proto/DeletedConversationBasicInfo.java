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
public final class DeletedConversationBasicInfo extends Message<DeletedConversationBasicInfo, Builder> {
    public static final ProtoAdapter<DeletedConversationBasicInfo> ADAPTER = new ProtoAdapter_DeletedConversationBasicInfo();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer conversation_type;

    public static final class ProtoAdapter_DeletedConversationBasicInfo extends ProtoAdapter<DeletedConversationBasicInfo> {
        public ProtoAdapter_DeletedConversationBasicInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, DeletedConversationBasicInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public DeletedConversationBasicInfo redact(DeletedConversationBasicInfo deletedConversationBasicInfo) {
            Builder builderNewBuilder = deletedConversationBasicInfo.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DeletedConversationBasicInfo deletedConversationBasicInfo) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, deletedConversationBasicInfo.conversation_id) + ProtoAdapter.INT64.encodedSizeWithTag(2, deletedConversationBasicInfo.conversation_short_id) + ProtoAdapter.INT32.encodedSizeWithTag(3, deletedConversationBasicInfo.conversation_type) + deletedConversationBasicInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DeletedConversationBasicInfo decode(ProtoReader protoReader) {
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
                                builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.conversation_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DeletedConversationBasicInfo deletedConversationBasicInfo) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, deletedConversationBasicInfo.conversation_id);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, deletedConversationBasicInfo.conversation_short_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, deletedConversationBasicInfo.conversation_type);
            protoWriter.writeBytes(deletedConversationBasicInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<DeletedConversationBasicInfo, Builder> {
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;

        @Override // com.squareup.wire.Message.Builder
        public DeletedConversationBasicInfo build() {
            return new DeletedConversationBasicInfo(this.conversation_id, this.conversation_short_id, this.conversation_type, buildUnknownFields());
        }

        public Builder conversation_id(String str) {
            this.conversation_id = str;
            return this;
        }

        public Builder conversation_short_id(Long l) {
            this.conversation_short_id = l;
            return this;
        }

        public Builder conversation_type(Integer num) {
            this.conversation_type = num;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_short_id = this.conversation_short_id;
        builder.conversation_type = this.conversation_type;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            String str = this.conversation_id;
            int iHashCode4 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            Long l = this.conversation_short_id;
            if (l != null) {
                iHashCode2 = l.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num = this.conversation_type;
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
        if (this.conversation_id != null) {
            sb.append(", conversation_id=");
            sb.append(this.conversation_id);
        }
        if (this.conversation_short_id != null) {
            sb.append(", conversation_short_id=");
            sb.append(this.conversation_short_id);
        }
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        sb.replace(0, 2, "DeletedConversationBasicInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DeletedConversationBasicInfo)) {
            return false;
        }
        DeletedConversationBasicInfo deletedConversationBasicInfo = (DeletedConversationBasicInfo) obj;
        if (unknownFields().equals(deletedConversationBasicInfo.unknownFields()) && Internal.equals(this.conversation_id, deletedConversationBasicInfo.conversation_id) && Internal.equals(this.conversation_short_id, deletedConversationBasicInfo.conversation_short_id) && Internal.equals(this.conversation_type, deletedConversationBasicInfo.conversation_type)) {
            return true;
        }
        return false;
    }

    public DeletedConversationBasicInfo(String str, Long l, Integer num) {
        this(str, l, num, ByteString.EMPTY);
    }

    public DeletedConversationBasicInfo(String str, Long l, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_short_id = l;
        this.conversation_type = num;
    }
}
