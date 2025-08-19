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
import okio.ByteString;

/* loaded from: classes37.dex */
public final class NewMassChatMessageNotify extends Message<NewMassChatMessageNotify, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long index_in_conversation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long index_in_conversation_v2;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageBody#ADAPTER", tag = 4)
    public final MessageBody message;

    @WireField(adapter = "com.bytedance.im.core.proto.NewMessageNotifyType#ADAPTER", tag = 3)
    public final NewMessageNotifyType notify_type;

    @WireField(adapter = "com.bytedance.im.core.proto.ReferenceInfo#ADAPTER", tag = 7)
    public final ReferenceInfo ref_msg_info;

    @WireField(adapter = "com.bytedance.im.core.proto.MsgTrace#ADAPTER", tag = 6)
    public final MsgTrace trace;
    public static final ProtoAdapter<NewMassChatMessageNotify> ADAPTER = new ProtoAdapter_NewMassChatMessageNotify();
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final NewMessageNotifyType DEFAULT_NOTIFY_TYPE = NewMessageNotifyType.PER_USER;
    public static final Long DEFAULT_INDEX_IN_CONVERSATION = 0L;
    public static final Long DEFAULT_INDEX_IN_CONVERSATION_V2 = 0L;

    public static final class ProtoAdapter_NewMassChatMessageNotify extends ProtoAdapter<NewMassChatMessageNotify> {
        public ProtoAdapter_NewMassChatMessageNotify() {
            super(FieldEncoding.LENGTH_DELIMITED, NewMassChatMessageNotify.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public NewMassChatMessageNotify redact(NewMassChatMessageNotify newMassChatMessageNotify) {
            Builder builderNewBuilder = newMassChatMessageNotify.newBuilder();
            MessageBody messageBody = builderNewBuilder.message;
            if (messageBody != null) {
                builderNewBuilder.message = MessageBody.ADAPTER.redact(messageBody);
            }
            MsgTrace msgTrace = builderNewBuilder.trace;
            if (msgTrace != null) {
                builderNewBuilder.trace = MsgTrace.ADAPTER.redact(msgTrace);
            }
            ReferenceInfo referenceInfo = builderNewBuilder.ref_msg_info;
            if (referenceInfo != null) {
                builderNewBuilder.ref_msg_info = ReferenceInfo.ADAPTER.redact(referenceInfo);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(NewMassChatMessageNotify newMassChatMessageNotify) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, newMassChatMessageNotify.conversation_id) + ProtoAdapter.INT32.encodedSizeWithTag(2, newMassChatMessageNotify.conversation_type) + NewMessageNotifyType.ADAPTER.encodedSizeWithTag(3, newMassChatMessageNotify.notify_type) + MessageBody.ADAPTER.encodedSizeWithTag(4, newMassChatMessageNotify.message);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(5, newMassChatMessageNotify.index_in_conversation) + MsgTrace.ADAPTER.encodedSizeWithTag(6, newMassChatMessageNotify.trace) + ReferenceInfo.ADAPTER.encodedSizeWithTag(7, newMassChatMessageNotify.ref_msg_info) + protoAdapter.encodedSizeWithTag(8, newMassChatMessageNotify.index_in_conversation_v2) + newMassChatMessageNotify.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public NewMassChatMessageNotify decode(ProtoReader protoReader) {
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
                            try {
                                builder.notify_type(NewMessageNotifyType.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.new85", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 4:
                            builder.message(MessageBody.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.index_in_conversation(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.trace(MsgTrace.ADAPTER.decode(protoReader));
                            break;
                        case 7:
                            builder.ref_msg_info(ReferenceInfo.ADAPTER.decode(protoReader));
                            break;
                        case 8:
                            builder.index_in_conversation_v2(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, NewMassChatMessageNotify newMassChatMessageNotify) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, newMassChatMessageNotify.conversation_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, newMassChatMessageNotify.conversation_type);
            NewMessageNotifyType.ADAPTER.encodeWithTag(protoWriter, 3, newMassChatMessageNotify.notify_type);
            MessageBody.ADAPTER.encodeWithTag(protoWriter, 4, newMassChatMessageNotify.message);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 5, newMassChatMessageNotify.index_in_conversation);
            MsgTrace.ADAPTER.encodeWithTag(protoWriter, 6, newMassChatMessageNotify.trace);
            ReferenceInfo.ADAPTER.encodeWithTag(protoWriter, 7, newMassChatMessageNotify.ref_msg_info);
            protoAdapter.encodeWithTag(protoWriter, 8, newMassChatMessageNotify.index_in_conversation_v2);
            protoWriter.writeBytes(newMassChatMessageNotify.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<NewMassChatMessageNotify, Builder> {
        public String conversation_id;
        public Integer conversation_type;
        public Long index_in_conversation;
        public Long index_in_conversation_v2;
        public MessageBody message;
        public NewMessageNotifyType notify_type;
        public ReferenceInfo ref_msg_info;
        public MsgTrace trace;

        @Override // com.squareup.wire.Message.Builder
        public NewMassChatMessageNotify build() {
            return new NewMassChatMessageNotify(this.conversation_id, this.conversation_type, this.notify_type, this.message, this.index_in_conversation, this.trace, this.ref_msg_info, this.index_in_conversation_v2, buildUnknownFields());
        }

        public Builder conversation_id(String str) {
            this.conversation_id = str;
            return this;
        }

        public Builder conversation_type(Integer num) {
            this.conversation_type = num;
            return this;
        }

        public Builder index_in_conversation(Long l) {
            this.index_in_conversation = l;
            return this;
        }

        public Builder index_in_conversation_v2(Long l) {
            this.index_in_conversation_v2 = l;
            return this;
        }

        public Builder message(MessageBody messageBody) {
            this.message = messageBody;
            return this;
        }

        public Builder notify_type(NewMessageNotifyType newMessageNotifyType) {
            this.notify_type = newMessageNotifyType;
            return this;
        }

        public Builder ref_msg_info(ReferenceInfo referenceInfo) {
            this.ref_msg_info = referenceInfo;
            return this;
        }

        public Builder trace(MsgTrace msgTrace) {
            this.trace = msgTrace;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_type = this.conversation_type;
        builder.notify_type = this.notify_type;
        builder.message = this.message;
        builder.index_in_conversation = this.index_in_conversation;
        builder.trace = this.trace;
        builder.ref_msg_info = this.ref_msg_info;
        builder.index_in_conversation_v2 = this.index_in_conversation_v2;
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
            NewMessageNotifyType newMessageNotifyType = this.notify_type;
            if (newMessageNotifyType != null) {
                iHashCode3 = newMessageNotifyType.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            MessageBody messageBody = this.message;
            if (messageBody != null) {
                iHashCode4 = messageBody.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Long l = this.index_in_conversation;
            if (l != null) {
                iHashCode5 = l.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            MsgTrace msgTrace = this.trace;
            if (msgTrace != null) {
                iHashCode6 = msgTrace.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            ReferenceInfo referenceInfo = this.ref_msg_info;
            if (referenceInfo != null) {
                iHashCode7 = referenceInfo.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            Long l2 = this.index_in_conversation_v2;
            if (l2 != null) {
                iHashCode9 = l2.hashCode();
            }
            int i9 = i8 + iHashCode9;
            this.hashCode = i9;
            return i9;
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
        if (this.notify_type != null) {
            sb.append(", notify_type=");
            sb.append(this.notify_type);
        }
        if (this.message != null) {
            sb.append(", message=");
            sb.append(this.message);
        }
        if (this.index_in_conversation != null) {
            sb.append(", index_in_conversation=");
            sb.append(this.index_in_conversation);
        }
        if (this.trace != null) {
            sb.append(", trace=");
            sb.append(this.trace);
        }
        if (this.ref_msg_info != null) {
            sb.append(", ref_msg_info=");
            sb.append(this.ref_msg_info);
        }
        if (this.index_in_conversation_v2 != null) {
            sb.append(", index_in_conversation_v2=");
            sb.append(this.index_in_conversation_v2);
        }
        sb.replace(0, 2, "NewMassChatMessageNotify{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NewMassChatMessageNotify)) {
            return false;
        }
        NewMassChatMessageNotify newMassChatMessageNotify = (NewMassChatMessageNotify) obj;
        if (unknownFields().equals(newMassChatMessageNotify.unknownFields()) && Internal.equals(this.conversation_id, newMassChatMessageNotify.conversation_id) && Internal.equals(this.conversation_type, newMassChatMessageNotify.conversation_type) && Internal.equals(this.notify_type, newMassChatMessageNotify.notify_type) && Internal.equals(this.message, newMassChatMessageNotify.message) && Internal.equals(this.index_in_conversation, newMassChatMessageNotify.index_in_conversation) && Internal.equals(this.trace, newMassChatMessageNotify.trace) && Internal.equals(this.ref_msg_info, newMassChatMessageNotify.ref_msg_info) && Internal.equals(this.index_in_conversation_v2, newMassChatMessageNotify.index_in_conversation_v2)) {
            return true;
        }
        return false;
    }

    public NewMassChatMessageNotify(String str, Integer num, NewMessageNotifyType newMessageNotifyType, MessageBody messageBody, Long l, MsgTrace msgTrace, ReferenceInfo referenceInfo, Long l2) {
        this(str, num, newMessageNotifyType, messageBody, l, msgTrace, referenceInfo, l2, ByteString.EMPTY);
    }

    public NewMassChatMessageNotify(String str, Integer num, NewMessageNotifyType newMessageNotifyType, MessageBody messageBody, Long l, MsgTrace msgTrace, ReferenceInfo referenceInfo, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_type = num;
        this.notify_type = newMessageNotifyType;
        this.message = messageBody;
        this.index_in_conversation = l;
        this.trace = msgTrace;
        this.ref_msg_info = referenceInfo;
        this.index_in_conversation_v2 = l2;
    }
}
