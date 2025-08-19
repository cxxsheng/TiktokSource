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
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class BatchUpdateBlockConversationWhiteMemberListRequestBody extends Message<BatchUpdateBlockConversationWhiteMemberListRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long conv_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final Map<String, String> ext;

    @WireField(adapter = "com.bytedance.im.core.proto.updateBlockConversationWhiteMemberListAction#ADAPTER", label = WireField.Label.REQUIRED, tag = 4)
    public final updateBlockConversationWhiteMemberListAction update_action;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 3)
    public final List<Long> user_ids;
    public static final ProtoAdapter<BatchUpdateBlockConversationWhiteMemberListRequestBody> ADAPTER = new ProtoAdapter_BatchUpdateBlockConversationWhiteMemberListRequestBody();
    public static final Long DEFAULT_CONV_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final updateBlockConversationWhiteMemberListAction DEFAULT_UPDATE_ACTION = updateBlockConversationWhiteMemberListAction.Add;

    public static final class ProtoAdapter_BatchUpdateBlockConversationWhiteMemberListRequestBody extends ProtoAdapter<BatchUpdateBlockConversationWhiteMemberListRequestBody> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_BatchUpdateBlockConversationWhiteMemberListRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BatchUpdateBlockConversationWhiteMemberListRequestBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BatchUpdateBlockConversationWhiteMemberListRequestBody redact(BatchUpdateBlockConversationWhiteMemberListRequestBody batchUpdateBlockConversationWhiteMemberListRequestBody) {
            Builder builderNewBuilder = batchUpdateBlockConversationWhiteMemberListRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BatchUpdateBlockConversationWhiteMemberListRequestBody batchUpdateBlockConversationWhiteMemberListRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, batchUpdateBlockConversationWhiteMemberListRequestBody.conv_short_id) + ProtoAdapter.INT32.encodedSizeWithTag(2, batchUpdateBlockConversationWhiteMemberListRequestBody.conversation_type) + protoAdapter.asRepeated().encodedSizeWithTag(3, batchUpdateBlockConversationWhiteMemberListRequestBody.user_ids) + updateBlockConversationWhiteMemberListAction.ADAPTER.encodedSizeWithTag(4, batchUpdateBlockConversationWhiteMemberListRequestBody.update_action) + this.ext.encodedSizeWithTag(5, batchUpdateBlockConversationWhiteMemberListRequestBody.ext) + batchUpdateBlockConversationWhiteMemberListRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BatchUpdateBlockConversationWhiteMemberListRequestBody decode(ProtoReader protoReader) {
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
                                        builder.ext.putAll(this.ext.decode(protoReader));
                                    }
                                } else {
                                    try {
                                        builder.update_action(updateBlockConversationWhiteMemberListAction.ADAPTER.decode(protoReader));
                                    } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.bat8", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                        builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                    }
                                }
                            } else {
                                builder.user_ids.add(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.conv_short_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BatchUpdateBlockConversationWhiteMemberListRequestBody batchUpdateBlockConversationWhiteMemberListRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, batchUpdateBlockConversationWhiteMemberListRequestBody.conv_short_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, batchUpdateBlockConversationWhiteMemberListRequestBody.conversation_type);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, batchUpdateBlockConversationWhiteMemberListRequestBody.user_ids);
            updateBlockConversationWhiteMemberListAction.ADAPTER.encodeWithTag(protoWriter, 4, batchUpdateBlockConversationWhiteMemberListRequestBody.update_action);
            this.ext.encodeWithTag(protoWriter, 5, batchUpdateBlockConversationWhiteMemberListRequestBody.ext);
            protoWriter.writeBytes(batchUpdateBlockConversationWhiteMemberListRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BatchUpdateBlockConversationWhiteMemberListRequestBody, Builder> {
        public Long conv_short_id;
        public Integer conversation_type;
        public updateBlockConversationWhiteMemberListAction update_action;
        public List<Long> user_ids = Internal.newMutableList();
        public Map<String, String> ext = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public BatchUpdateBlockConversationWhiteMemberListRequestBody build() {
            Long l = this.conv_short_id;
            if (l != null && this.update_action != null) {
                return new BatchUpdateBlockConversationWhiteMemberListRequestBody(this.conv_short_id, this.conversation_type, this.user_ids, this.update_action, this.ext, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "conv_short_id", this.update_action, "update_action");
        }

        public Builder conv_short_id(Long l) {
            this.conv_short_id = l;
            return this;
        }

        public Builder conversation_type(Integer num) {
            this.conversation_type = num;
            return this;
        }

        public Builder update_action(updateBlockConversationWhiteMemberListAction updateblockconversationwhitememberlistaction) {
            this.update_action = updateblockconversationwhitememberlistaction;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }

        public Builder user_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.user_ids = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.conv_short_id.hashCode()) * 37;
            Integer num = this.conversation_type;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode3 = ((((((iHashCode2 + iHashCode) * 37) + this.user_ids.hashCode()) * 37) + this.update_action.hashCode()) * 37) + this.ext.hashCode();
            this.hashCode = iHashCode3;
            return iHashCode3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conv_short_id = this.conv_short_id;
        builder.conversation_type = this.conversation_type;
        builder.user_ids = Internal.copyOf("user_ids", this.user_ids);
        builder.update_action = this.update_action;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", conv_short_id=");
        sb.append(this.conv_short_id);
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        if (!this.user_ids.isEmpty()) {
            sb.append(", user_ids=");
            sb.append(this.user_ids);
        }
        sb.append(", update_action=");
        sb.append(this.update_action);
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        sb.replace(0, 2, "BatchUpdateBlockConversationWhiteMemberListRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BatchUpdateBlockConversationWhiteMemberListRequestBody)) {
            return false;
        }
        BatchUpdateBlockConversationWhiteMemberListRequestBody batchUpdateBlockConversationWhiteMemberListRequestBody = (BatchUpdateBlockConversationWhiteMemberListRequestBody) obj;
        if (unknownFields().equals(batchUpdateBlockConversationWhiteMemberListRequestBody.unknownFields()) && this.conv_short_id.equals(batchUpdateBlockConversationWhiteMemberListRequestBody.conv_short_id) && Internal.equals(this.conversation_type, batchUpdateBlockConversationWhiteMemberListRequestBody.conversation_type) && this.user_ids.equals(batchUpdateBlockConversationWhiteMemberListRequestBody.user_ids) && this.update_action.equals(batchUpdateBlockConversationWhiteMemberListRequestBody.update_action) && this.ext.equals(batchUpdateBlockConversationWhiteMemberListRequestBody.ext)) {
            return true;
        }
        return false;
    }

    public BatchUpdateBlockConversationWhiteMemberListRequestBody(Long l, Integer num, List<Long> list, updateBlockConversationWhiteMemberListAction updateblockconversationwhitememberlistaction, Map<String, String> map) {
        this(l, num, list, updateblockconversationwhitememberlistaction, map, ByteString.EMPTY);
    }

    public BatchUpdateBlockConversationWhiteMemberListRequestBody(Long l, Integer num, List<Long> list, updateBlockConversationWhiteMemberListAction updateblockconversationwhitememberlistaction, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conv_short_id = l;
        this.conversation_type = num;
        this.user_ids = Internal.immutableCopyOf("user_ids", list);
        this.update_action = updateblockconversationwhitememberlistaction;
        this.ext = Internal.immutableCopyOf("ext", map);
    }
}
