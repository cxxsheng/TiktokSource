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
public final class MarkConversationRequestBody extends Message<MarkConversationRequestBody, Builder> {
    public static final ProtoAdapter<MarkConversationRequestBody> ADAPTER = new ProtoAdapter_MarkConversationRequestBody();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final MarkAction DEFAULT_MARK_ACTION = MarkAction.ADD;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conversation_type;

    @WireField(adapter = "com.bytedance.im.core.proto.MarkAction#ADAPTER", label = WireField.Label.REQUIRED, tag = 3)
    public final MarkAction mark_action;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
    public final List<String> mark_types;

    public static final class ProtoAdapter_MarkConversationRequestBody extends ProtoAdapter<MarkConversationRequestBody> {
        public ProtoAdapter_MarkConversationRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, MarkConversationRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MarkConversationRequestBody redact(MarkConversationRequestBody markConversationRequestBody) {
            Builder builderNewBuilder = markConversationRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MarkConversationRequestBody markConversationRequestBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, markConversationRequestBody.conversation_short_id) + ProtoAdapter.INT32.encodedSizeWithTag(2, markConversationRequestBody.conversation_type) + MarkAction.ADAPTER.encodedSizeWithTag(3, markConversationRequestBody.mark_action) + ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(4, markConversationRequestBody.mark_types) + markConversationRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MarkConversationRequestBody decode(ProtoReader protoReader) {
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
                                    builder.mark_types.add(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                try {
                                    builder.mark_action(MarkAction.ADAPTER.decode(protoReader));
                                } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.MarkConversationRequestBody$ProtoAdapter_MarkConversationRequestBody", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                    builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                }
                            }
                        } else {
                            builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MarkConversationRequestBody markConversationRequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, markConversationRequestBody.conversation_short_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, markConversationRequestBody.conversation_type);
            MarkAction.ADAPTER.encodeWithTag(protoWriter, 3, markConversationRequestBody.mark_action);
            ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 4, markConversationRequestBody.mark_types);
            protoWriter.writeBytes(markConversationRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MarkConversationRequestBody, Builder> {
        public Long conversation_short_id;
        public Integer conversation_type;
        public MarkAction mark_action;
        public List<String> mark_types = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public MarkConversationRequestBody build() {
            Long l = this.conversation_short_id;
            if (l != null && this.mark_action != null) {
                return new MarkConversationRequestBody(this.conversation_short_id, this.conversation_type, this.mark_action, this.mark_types, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "conversation_short_id", this.mark_action, "mark_action");
        }

        public Builder conversation_short_id(Long l) {
            this.conversation_short_id = l;
            return this;
        }

        public Builder conversation_type(Integer num) {
            this.conversation_type = num;
            return this;
        }

        public Builder mark_action(MarkAction markAction) {
            this.mark_action = markAction;
            return this;
        }

        public Builder mark_types(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.mark_types = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.conversation_short_id.hashCode()) * 37;
            Integer num = this.conversation_type;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode3 = ((((iHashCode2 + iHashCode) * 37) + this.mark_action.hashCode()) * 37) + this.mark_types.hashCode();
            this.hashCode = iHashCode3;
            return iHashCode3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_short_id = this.conversation_short_id;
        builder.conversation_type = this.conversation_type;
        builder.mark_action = this.mark_action;
        builder.mark_types = Internal.copyOf("mark_types", this.mark_types);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", conversation_short_id=");
        sb.append(this.conversation_short_id);
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        sb.append(", mark_action=");
        sb.append(this.mark_action);
        if (!this.mark_types.isEmpty()) {
            sb.append(", mark_types=");
            sb.append(this.mark_types);
        }
        sb.replace(0, 2, "MarkConversationRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MarkConversationRequestBody)) {
            return false;
        }
        MarkConversationRequestBody markConversationRequestBody = (MarkConversationRequestBody) obj;
        if (unknownFields().equals(markConversationRequestBody.unknownFields()) && this.conversation_short_id.equals(markConversationRequestBody.conversation_short_id) && Internal.equals(this.conversation_type, markConversationRequestBody.conversation_type) && this.mark_action.equals(markConversationRequestBody.mark_action) && this.mark_types.equals(markConversationRequestBody.mark_types)) {
            return true;
        }
        return false;
    }

    public MarkConversationRequestBody(Long l, Integer num, MarkAction markAction, List<String> list) {
        this(l, num, markAction, list, ByteString.EMPTY);
    }

    public MarkConversationRequestBody(Long l, Integer num, MarkAction markAction, List<String> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_short_id = l;
        this.conversation_type = num;
        this.mark_action = markAction;
        this.mark_types = Internal.immutableCopyOf("mark_types", list);
    }
}
