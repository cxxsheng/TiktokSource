package com.bytedance.im.core.proto;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
public final class BatchUnmarkMessageRequestBody extends Message<BatchUnmarkMessageRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ActionType#ADAPTER", tag = 5)
    public final ActionType action_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 4)
    public final List<Long> server_message_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long tag;
    public static final ProtoAdapter<BatchUnmarkMessageRequestBody> ADAPTER = new ProtoAdapter_BatchUnmarkMessageRequestBody();
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final ActionType DEFAULT_ACTION_TYPE = ActionType.UNKNOWN_ACTION;
    public static final Long DEFAULT_TAG = 0L;

    public static final class ProtoAdapter_BatchUnmarkMessageRequestBody extends ProtoAdapter<BatchUnmarkMessageRequestBody> {
        public ProtoAdapter_BatchUnmarkMessageRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BatchUnmarkMessageRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BatchUnmarkMessageRequestBody redact(BatchUnmarkMessageRequestBody batchUnmarkMessageRequestBody) {
            Builder builderNewBuilder = batchUnmarkMessageRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BatchUnmarkMessageRequestBody batchUnmarkMessageRequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, batchUnmarkMessageRequestBody.conversation_id) + ProtoAdapter.INT32.encodedSizeWithTag(2, batchUnmarkMessageRequestBody.conversation_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, batchUnmarkMessageRequestBody.conversation_short_id) + protoAdapter.asRepeated().encodedSizeWithTag(4, batchUnmarkMessageRequestBody.server_message_ids) + ActionType.ADAPTER.encodedSizeWithTag(5, batchUnmarkMessageRequestBody.action_type) + protoAdapter.encodedSizeWithTag(6, batchUnmarkMessageRequestBody.tag) + batchUnmarkMessageRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BatchUnmarkMessageRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.conversation_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.server_message_ids.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            try {
                                builder.action_type(ActionType.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.bat14", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 6:
                            builder.tag(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, BatchUnmarkMessageRequestBody batchUnmarkMessageRequestBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, batchUnmarkMessageRequestBody.conversation_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, batchUnmarkMessageRequestBody.conversation_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 3, batchUnmarkMessageRequestBody.conversation_short_id);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 4, batchUnmarkMessageRequestBody.server_message_ids);
            ActionType.ADAPTER.encodeWithTag(protoWriter, 5, batchUnmarkMessageRequestBody.action_type);
            protoAdapter.encodeWithTag(protoWriter, 6, batchUnmarkMessageRequestBody.tag);
            protoWriter.writeBytes(batchUnmarkMessageRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BatchUnmarkMessageRequestBody, Builder> {
        public ActionType action_type;
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public List<Long> server_message_ids = Internal.newMutableList();
        public Long tag;

        @Override // com.squareup.wire.Message.Builder
        public BatchUnmarkMessageRequestBody build() {
            return new BatchUnmarkMessageRequestBody(this.conversation_id, this.conversation_type, this.conversation_short_id, this.server_message_ids, this.action_type, this.tag, buildUnknownFields());
        }

        public Builder action_type(ActionType actionType) {
            this.action_type = actionType;
            return this;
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

        public Builder tag(Long l) {
            this.tag = l;
            return this;
        }

        public Builder server_message_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.server_message_ids = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_type = this.conversation_type;
        builder.conversation_short_id = this.conversation_short_id;
        builder.server_message_ids = Internal.copyOf("server_message_ids", this.server_message_ids);
        builder.action_type = this.action_type;
        builder.tag = this.tag;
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
            String str = this.conversation_id;
            int iHashCode6 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode5 + iHashCode) * 37;
            Integer num = this.conversation_type;
            if (num != null) {
                iHashCode2 = num.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l = this.conversation_short_id;
            if (l != null) {
                iHashCode3 = l.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int iHashCode7 = (((i3 + iHashCode3) * 37) + this.server_message_ids.hashCode()) * 37;
            ActionType actionType = this.action_type;
            if (actionType != null) {
                iHashCode4 = actionType.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i4 = (iHashCode7 + iHashCode4) * 37;
            Long l2 = this.tag;
            if (l2 != null) {
                iHashCode6 = l2.hashCode();
            }
            int i5 = i4 + iHashCode6;
            this.hashCode = i5;
            return i5;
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
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        if (this.conversation_short_id != null) {
            sb.append(", conversation_short_id=");
            sb.append(this.conversation_short_id);
        }
        if (!this.server_message_ids.isEmpty()) {
            sb.append(", server_message_ids=");
            sb.append(this.server_message_ids);
        }
        if (this.action_type != null) {
            sb.append(", action_type=");
            sb.append(this.action_type);
        }
        if (this.tag != null) {
            sb.append(", tag=");
            sb.append(this.tag);
        }
        sb.replace(0, 2, "BatchUnmarkMessageRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BatchUnmarkMessageRequestBody)) {
            return false;
        }
        BatchUnmarkMessageRequestBody batchUnmarkMessageRequestBody = (BatchUnmarkMessageRequestBody) obj;
        if (unknownFields().equals(batchUnmarkMessageRequestBody.unknownFields()) && Internal.equals(this.conversation_id, batchUnmarkMessageRequestBody.conversation_id) && Internal.equals(this.conversation_type, batchUnmarkMessageRequestBody.conversation_type) && Internal.equals(this.conversation_short_id, batchUnmarkMessageRequestBody.conversation_short_id) && this.server_message_ids.equals(batchUnmarkMessageRequestBody.server_message_ids) && Internal.equals(this.action_type, batchUnmarkMessageRequestBody.action_type) && Internal.equals(this.tag, batchUnmarkMessageRequestBody.tag)) {
            return true;
        }
        return false;
    }

    public BatchUnmarkMessageRequestBody(String str, Integer num, Long l, List<Long> list, ActionType actionType, Long l2) {
        this(str, num, l, list, actionType, l2, ByteString.EMPTY);
    }

    public BatchUnmarkMessageRequestBody(String str, Integer num, Long l, List<Long> list, ActionType actionType, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_type = num;
        this.conversation_short_id = l;
        this.server_message_ids = Internal.immutableCopyOf("server_message_ids", list);
        this.action_type = actionType;
        this.tag = l2;
    }
}
