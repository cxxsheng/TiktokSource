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
public final class PreviewerMessagesInConversationRequestBody extends Message<PreviewerMessagesInConversationRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long anchor_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conversation_type;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageDirection#ADAPTER", tag = 4)
    public final MessageDirection direction;

    @WireField(adapter = "com.bytedance.im.core.proto.IndexSkipRange#ADAPTER", label = WireField.Label.REPEATED, tag = 8)
    public final List<IndexSkipRange> index_skip_ranges;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long max_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long sub_conversation_short_id;
    public static final ProtoAdapter<PreviewerMessagesInConversationRequestBody> ADAPTER = new ProtoAdapter_PreviewerMessagesInConversationRequestBody();
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final MessageDirection DEFAULT_DIRECTION = MessageDirection.OLDER;
    public static final Long DEFAULT_ANCHOR_INDEX = 0L;
    public static final Integer DEFAULT_LIMIT = 50;
    public static final Long DEFAULT_MAX_INDEX = 0L;
    public static final Long DEFAULT_SUB_CONVERSATION_SHORT_ID = 0L;

    public static final class ProtoAdapter_PreviewerMessagesInConversationRequestBody extends ProtoAdapter<PreviewerMessagesInConversationRequestBody> {
        public ProtoAdapter_PreviewerMessagesInConversationRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, PreviewerMessagesInConversationRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public PreviewerMessagesInConversationRequestBody redact(PreviewerMessagesInConversationRequestBody previewerMessagesInConversationRequestBody) {
            Builder builderNewBuilder = previewerMessagesInConversationRequestBody.newBuilder();
            Internal.redactElements(builderNewBuilder.index_skip_ranges, IndexSkipRange.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PreviewerMessagesInConversationRequestBody previewerMessagesInConversationRequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, previewerMessagesInConversationRequestBody.conversation_id);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, previewerMessagesInConversationRequestBody.conversation_type);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(3, previewerMessagesInConversationRequestBody.conversation_short_id) + MessageDirection.ADAPTER.encodedSizeWithTag(4, previewerMessagesInConversationRequestBody.direction) + protoAdapter2.encodedSizeWithTag(5, previewerMessagesInConversationRequestBody.anchor_index) + protoAdapter.encodedSizeWithTag(6, previewerMessagesInConversationRequestBody.limit) + protoAdapter2.encodedSizeWithTag(7, previewerMessagesInConversationRequestBody.max_index) + IndexSkipRange.ADAPTER.asRepeated().encodedSizeWithTag(8, previewerMessagesInConversationRequestBody.index_skip_ranges) + protoAdapter2.encodedSizeWithTag(9, previewerMessagesInConversationRequestBody.sub_conversation_short_id) + previewerMessagesInConversationRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PreviewerMessagesInConversationRequestBody decode(ProtoReader protoReader) {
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
                            try {
                                builder.direction(MessageDirection.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.pre137", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 5:
                            builder.anchor_index(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.limit(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.max_index(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 8:
                            builder.index_skip_ranges.add(IndexSkipRange.ADAPTER.decode(protoReader));
                            break;
                        case 9:
                            builder.sub_conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, PreviewerMessagesInConversationRequestBody previewerMessagesInConversationRequestBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, previewerMessagesInConversationRequestBody.conversation_id);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 2, previewerMessagesInConversationRequestBody.conversation_type);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 3, previewerMessagesInConversationRequestBody.conversation_short_id);
            MessageDirection.ADAPTER.encodeWithTag(protoWriter, 4, previewerMessagesInConversationRequestBody.direction);
            protoAdapter2.encodeWithTag(protoWriter, 5, previewerMessagesInConversationRequestBody.anchor_index);
            protoAdapter.encodeWithTag(protoWriter, 6, previewerMessagesInConversationRequestBody.limit);
            protoAdapter2.encodeWithTag(protoWriter, 7, previewerMessagesInConversationRequestBody.max_index);
            IndexSkipRange.ADAPTER.asRepeated().encodeWithTag(protoWriter, 8, previewerMessagesInConversationRequestBody.index_skip_ranges);
            protoAdapter2.encodeWithTag(protoWriter, 9, previewerMessagesInConversationRequestBody.sub_conversation_short_id);
            protoWriter.writeBytes(previewerMessagesInConversationRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<PreviewerMessagesInConversationRequestBody, Builder> {
        public Long anchor_index;
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public MessageDirection direction;
        public List<IndexSkipRange> index_skip_ranges = Internal.newMutableList();
        public Integer limit;
        public Long max_index;
        public Long sub_conversation_short_id;

        @Override // com.squareup.wire.Message.Builder
        public PreviewerMessagesInConversationRequestBody build() {
            return new PreviewerMessagesInConversationRequestBody(this.conversation_id, this.conversation_type, this.conversation_short_id, this.direction, this.anchor_index, this.limit, this.max_index, this.index_skip_ranges, this.sub_conversation_short_id, buildUnknownFields());
        }

        public Builder anchor_index(Long l) {
            this.anchor_index = l;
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

        public Builder direction(MessageDirection messageDirection) {
            this.direction = messageDirection;
            return this;
        }

        public Builder limit(Integer num) {
            this.limit = num;
            return this;
        }

        public Builder max_index(Long l) {
            this.max_index = l;
            return this;
        }

        public Builder sub_conversation_short_id(Long l) {
            this.sub_conversation_short_id = l;
            return this;
        }

        public Builder index_skip_ranges(List<IndexSkipRange> list) {
            Internal.checkElementsNotNull(list);
            this.index_skip_ranges = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_type = this.conversation_type;
        builder.conversation_short_id = this.conversation_short_id;
        builder.direction = this.direction;
        builder.anchor_index = this.anchor_index;
        builder.limit = this.limit;
        builder.max_index = this.max_index;
        builder.index_skip_ranges = Internal.copyOf("index_skip_ranges", this.index_skip_ranges);
        builder.sub_conversation_short_id = this.sub_conversation_short_id;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode8 = unknownFields().hashCode() * 37;
            String str = this.conversation_id;
            int iHashCode9 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode8 + iHashCode) * 37;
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
            int i4 = (i3 + iHashCode3) * 37;
            MessageDirection messageDirection = this.direction;
            if (messageDirection != null) {
                iHashCode4 = messageDirection.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Long l2 = this.anchor_index;
            if (l2 != null) {
                iHashCode5 = l2.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Integer num2 = this.limit;
            if (num2 != null) {
                iHashCode6 = num2.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            Long l3 = this.max_index;
            if (l3 != null) {
                iHashCode7 = l3.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int iHashCode10 = (((i7 + iHashCode7) * 37) + this.index_skip_ranges.hashCode()) * 37;
            Long l4 = this.sub_conversation_short_id;
            if (l4 != null) {
                iHashCode9 = l4.hashCode();
            }
            int i8 = iHashCode10 + iHashCode9;
            this.hashCode = i8;
            return i8;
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
        if (this.direction != null) {
            sb.append(", direction=");
            sb.append(this.direction);
        }
        if (this.anchor_index != null) {
            sb.append(", anchor_index=");
            sb.append(this.anchor_index);
        }
        if (this.limit != null) {
            sb.append(", limit=");
            sb.append(this.limit);
        }
        if (this.max_index != null) {
            sb.append(", max_index=");
            sb.append(this.max_index);
        }
        if (!this.index_skip_ranges.isEmpty()) {
            sb.append(", index_skip_ranges=");
            sb.append(this.index_skip_ranges);
        }
        if (this.sub_conversation_short_id != null) {
            sb.append(", sub_conversation_short_id=");
            sb.append(this.sub_conversation_short_id);
        }
        sb.replace(0, 2, "PreviewerMessagesInConversationRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PreviewerMessagesInConversationRequestBody)) {
            return false;
        }
        PreviewerMessagesInConversationRequestBody previewerMessagesInConversationRequestBody = (PreviewerMessagesInConversationRequestBody) obj;
        if (unknownFields().equals(previewerMessagesInConversationRequestBody.unknownFields()) && Internal.equals(this.conversation_id, previewerMessagesInConversationRequestBody.conversation_id) && Internal.equals(this.conversation_type, previewerMessagesInConversationRequestBody.conversation_type) && Internal.equals(this.conversation_short_id, previewerMessagesInConversationRequestBody.conversation_short_id) && Internal.equals(this.direction, previewerMessagesInConversationRequestBody.direction) && Internal.equals(this.anchor_index, previewerMessagesInConversationRequestBody.anchor_index) && Internal.equals(this.limit, previewerMessagesInConversationRequestBody.limit) && Internal.equals(this.max_index, previewerMessagesInConversationRequestBody.max_index) && this.index_skip_ranges.equals(previewerMessagesInConversationRequestBody.index_skip_ranges) && Internal.equals(this.sub_conversation_short_id, previewerMessagesInConversationRequestBody.sub_conversation_short_id)) {
            return true;
        }
        return false;
    }

    public PreviewerMessagesInConversationRequestBody(String str, Integer num, Long l, MessageDirection messageDirection, Long l2, Integer num2, Long l3, List<IndexSkipRange> list, Long l4) {
        this(str, num, l, messageDirection, l2, num2, l3, list, l4, ByteString.EMPTY);
    }

    public PreviewerMessagesInConversationRequestBody(String str, Integer num, Long l, MessageDirection messageDirection, Long l2, Integer num2, Long l3, List<IndexSkipRange> list, Long l4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_type = num;
        this.conversation_short_id = l;
        this.direction = messageDirection;
        this.anchor_index = l2;
        this.limit = num2;
        this.max_index = l3;
        this.index_skip_ranges = Internal.immutableCopyOf("index_skip_ranges", list);
        this.sub_conversation_short_id = l4;
    }
}
