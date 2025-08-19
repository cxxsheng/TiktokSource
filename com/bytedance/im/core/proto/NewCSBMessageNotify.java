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
public final class NewCSBMessageNotify extends Message<NewCSBMessageNotify, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer badge_count;

    @WireField(adapter = "com.bytedance.im.core.proto.CSBConversationCountStatusChangeEvent#ADAPTER", tag = 11)
    public final CSBConversationCountStatusChangeEvent conv_count_status_change_event;

    @WireField(adapter = "com.bytedance.im.core.proto.CSBConversationDeleteEvent#ADAPTER", tag = 10)
    public final CSBConversationDeleteEvent conv_delete_event;

    @WireField(adapter = "com.bytedance.im.core.proto.CSBConversationStatusChangeEvent#ADAPTER", tag = 12)
    public final CSBConversationStatusChangeEvent conv_status_change_event;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long conversation_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer csb_biz_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 15)
    public final Integer important_badge_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer inbox_type;

    @WireField(adapter = "com.bytedance.im.core.proto.CSBConversationMarkReadEvent#ADAPTER", tag = 9)
    public final CSBConversationMarkReadEvent mark_read_event;

    @WireField(adapter = "com.bytedance.im.core.proto.CSBMessage#ADAPTER", tag = 8)
    public final CSBMessage message;

    @WireField(adapter = "com.bytedance.im.core.proto.CSBModifyMsgInfoExtEvent#ADAPTER", tag = 16)
    public final CSBModifyMsgInfoExtEvent modify_msg_ext_event;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long previous_conversation_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long to_user_id;
    public static final ProtoAdapter<NewCSBMessageNotify> ADAPTER = new ProtoAdapter_NewCSBMessageNotify();
    public static final Integer DEFAULT_CSB_BIZ_ID = 0;
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_CONVERSATION_VERSION = 0L;
    public static final Long DEFAULT_PREVIOUS_CONVERSATION_VERSION = 0L;
    public static final Long DEFAULT_TO_USER_ID = 0L;
    public static final Integer DEFAULT_INBOX_TYPE = 0;
    public static final Integer DEFAULT_BADGE_COUNT = 0;
    public static final Integer DEFAULT_IMPORTANT_BADGE_COUNT = 0;

    public static final class ProtoAdapter_NewCSBMessageNotify extends ProtoAdapter<NewCSBMessageNotify> {
        public ProtoAdapter_NewCSBMessageNotify() {
            super(FieldEncoding.LENGTH_DELIMITED, NewCSBMessageNotify.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public NewCSBMessageNotify redact(NewCSBMessageNotify newCSBMessageNotify) {
            Builder builderNewBuilder = newCSBMessageNotify.newBuilder();
            CSBMessage cSBMessage = builderNewBuilder.message;
            if (cSBMessage != null) {
                builderNewBuilder.message = CSBMessage.ADAPTER.redact(cSBMessage);
            }
            CSBConversationMarkReadEvent cSBConversationMarkReadEvent = builderNewBuilder.mark_read_event;
            if (cSBConversationMarkReadEvent != null) {
                builderNewBuilder.mark_read_event = CSBConversationMarkReadEvent.ADAPTER.redact(cSBConversationMarkReadEvent);
            }
            CSBConversationDeleteEvent cSBConversationDeleteEvent = builderNewBuilder.conv_delete_event;
            if (cSBConversationDeleteEvent != null) {
                builderNewBuilder.conv_delete_event = CSBConversationDeleteEvent.ADAPTER.redact(cSBConversationDeleteEvent);
            }
            CSBConversationCountStatusChangeEvent cSBConversationCountStatusChangeEvent = builderNewBuilder.conv_count_status_change_event;
            if (cSBConversationCountStatusChangeEvent != null) {
                builderNewBuilder.conv_count_status_change_event = CSBConversationCountStatusChangeEvent.ADAPTER.redact(cSBConversationCountStatusChangeEvent);
            }
            CSBConversationStatusChangeEvent cSBConversationStatusChangeEvent = builderNewBuilder.conv_status_change_event;
            if (cSBConversationStatusChangeEvent != null) {
                builderNewBuilder.conv_status_change_event = CSBConversationStatusChangeEvent.ADAPTER.redact(cSBConversationStatusChangeEvent);
            }
            CSBModifyMsgInfoExtEvent cSBModifyMsgInfoExtEvent = builderNewBuilder.modify_msg_ext_event;
            if (cSBModifyMsgInfoExtEvent != null) {
                builderNewBuilder.modify_msg_ext_event = CSBModifyMsgInfoExtEvent.ADAPTER.redact(cSBModifyMsgInfoExtEvent);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(NewCSBMessageNotify newCSBMessageNotify) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, newCSBMessageNotify.csb_biz_id) + ProtoAdapter.STRING.encodedSizeWithTag(2, newCSBMessageNotify.conversation_id);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, newCSBMessageNotify.conversation_short_id) + protoAdapter.encodedSizeWithTag(4, newCSBMessageNotify.conversation_type) + protoAdapter2.encodedSizeWithTag(5, newCSBMessageNotify.conversation_version) + protoAdapter2.encodedSizeWithTag(6, newCSBMessageNotify.previous_conversation_version) + protoAdapter2.encodedSizeWithTag(7, newCSBMessageNotify.to_user_id) + CSBMessage.ADAPTER.encodedSizeWithTag(8, newCSBMessageNotify.message) + CSBConversationMarkReadEvent.ADAPTER.encodedSizeWithTag(9, newCSBMessageNotify.mark_read_event) + CSBConversationDeleteEvent.ADAPTER.encodedSizeWithTag(10, newCSBMessageNotify.conv_delete_event) + CSBConversationCountStatusChangeEvent.ADAPTER.encodedSizeWithTag(11, newCSBMessageNotify.conv_count_status_change_event) + CSBConversationStatusChangeEvent.ADAPTER.encodedSizeWithTag(12, newCSBMessageNotify.conv_status_change_event) + protoAdapter.encodedSizeWithTag(13, newCSBMessageNotify.inbox_type) + protoAdapter.encodedSizeWithTag(14, newCSBMessageNotify.badge_count) + protoAdapter.encodedSizeWithTag(15, newCSBMessageNotify.important_badge_count) + CSBModifyMsgInfoExtEvent.ADAPTER.encodedSizeWithTag(16, newCSBMessageNotify.modify_msg_ext_event) + newCSBMessageNotify.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public NewCSBMessageNotify decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.csb_biz_id(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.conversation_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.conversation_version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.previous_conversation_version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.to_user_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 8:
                            builder.message(CSBMessage.ADAPTER.decode(protoReader));
                            break;
                        case 9:
                            builder.mark_read_event(CSBConversationMarkReadEvent.ADAPTER.decode(protoReader));
                            break;
                        case 10:
                            builder.conv_delete_event(CSBConversationDeleteEvent.ADAPTER.decode(protoReader));
                            break;
                        case 11:
                            builder.conv_count_status_change_event(CSBConversationCountStatusChangeEvent.ADAPTER.decode(protoReader));
                            break;
                        case 12:
                            builder.conv_status_change_event(CSBConversationStatusChangeEvent.ADAPTER.decode(protoReader));
                            break;
                        case 13:
                            builder.inbox_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 14:
                            builder.badge_count(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 15:
                            builder.important_badge_count(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 16:
                            builder.modify_msg_ext_event(CSBModifyMsgInfoExtEvent.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, NewCSBMessageNotify newCSBMessageNotify) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, newCSBMessageNotify.csb_biz_id);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, newCSBMessageNotify.conversation_id);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 3, newCSBMessageNotify.conversation_short_id);
            protoAdapter.encodeWithTag(protoWriter, 4, newCSBMessageNotify.conversation_type);
            protoAdapter2.encodeWithTag(protoWriter, 5, newCSBMessageNotify.conversation_version);
            protoAdapter2.encodeWithTag(protoWriter, 6, newCSBMessageNotify.previous_conversation_version);
            protoAdapter2.encodeWithTag(protoWriter, 7, newCSBMessageNotify.to_user_id);
            CSBMessage.ADAPTER.encodeWithTag(protoWriter, 8, newCSBMessageNotify.message);
            CSBConversationMarkReadEvent.ADAPTER.encodeWithTag(protoWriter, 9, newCSBMessageNotify.mark_read_event);
            CSBConversationDeleteEvent.ADAPTER.encodeWithTag(protoWriter, 10, newCSBMessageNotify.conv_delete_event);
            CSBConversationCountStatusChangeEvent.ADAPTER.encodeWithTag(protoWriter, 11, newCSBMessageNotify.conv_count_status_change_event);
            CSBConversationStatusChangeEvent.ADAPTER.encodeWithTag(protoWriter, 12, newCSBMessageNotify.conv_status_change_event);
            protoAdapter.encodeWithTag(protoWriter, 13, newCSBMessageNotify.inbox_type);
            protoAdapter.encodeWithTag(protoWriter, 14, newCSBMessageNotify.badge_count);
            protoAdapter.encodeWithTag(protoWriter, 15, newCSBMessageNotify.important_badge_count);
            CSBModifyMsgInfoExtEvent.ADAPTER.encodeWithTag(protoWriter, 16, newCSBMessageNotify.modify_msg_ext_event);
            protoWriter.writeBytes(newCSBMessageNotify.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<NewCSBMessageNotify, Builder> {
        public Integer badge_count;
        public CSBConversationCountStatusChangeEvent conv_count_status_change_event;
        public CSBConversationDeleteEvent conv_delete_event;
        public CSBConversationStatusChangeEvent conv_status_change_event;
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public Long conversation_version;
        public Integer csb_biz_id;
        public Integer important_badge_count;
        public Integer inbox_type;
        public CSBConversationMarkReadEvent mark_read_event;
        public CSBMessage message;
        public CSBModifyMsgInfoExtEvent modify_msg_ext_event;
        public Long previous_conversation_version;
        public Long to_user_id;

        @Override // com.squareup.wire.Message.Builder
        public NewCSBMessageNotify build() {
            return new NewCSBMessageNotify(this.csb_biz_id, this.conversation_id, this.conversation_short_id, this.conversation_type, this.conversation_version, this.previous_conversation_version, this.to_user_id, this.message, this.mark_read_event, this.conv_delete_event, this.conv_count_status_change_event, this.conv_status_change_event, this.inbox_type, this.badge_count, this.important_badge_count, this.modify_msg_ext_event, buildUnknownFields());
        }

        public Builder badge_count(Integer num) {
            this.badge_count = num;
            return this;
        }

        public Builder conv_count_status_change_event(CSBConversationCountStatusChangeEvent cSBConversationCountStatusChangeEvent) {
            this.conv_count_status_change_event = cSBConversationCountStatusChangeEvent;
            return this;
        }

        public Builder conv_delete_event(CSBConversationDeleteEvent cSBConversationDeleteEvent) {
            this.conv_delete_event = cSBConversationDeleteEvent;
            return this;
        }

        public Builder conv_status_change_event(CSBConversationStatusChangeEvent cSBConversationStatusChangeEvent) {
            this.conv_status_change_event = cSBConversationStatusChangeEvent;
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

        public Builder conversation_version(Long l) {
            this.conversation_version = l;
            return this;
        }

        public Builder csb_biz_id(Integer num) {
            this.csb_biz_id = num;
            return this;
        }

        public Builder important_badge_count(Integer num) {
            this.important_badge_count = num;
            return this;
        }

        public Builder inbox_type(Integer num) {
            this.inbox_type = num;
            return this;
        }

        public Builder mark_read_event(CSBConversationMarkReadEvent cSBConversationMarkReadEvent) {
            this.mark_read_event = cSBConversationMarkReadEvent;
            return this;
        }

        public Builder message(CSBMessage cSBMessage) {
            this.message = cSBMessage;
            return this;
        }

        public Builder modify_msg_ext_event(CSBModifyMsgInfoExtEvent cSBModifyMsgInfoExtEvent) {
            this.modify_msg_ext_event = cSBModifyMsgInfoExtEvent;
            return this;
        }

        public Builder previous_conversation_version(Long l) {
            this.previous_conversation_version = l;
            return this;
        }

        public Builder to_user_id(Long l) {
            this.to_user_id = l;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.csb_biz_id = this.csb_biz_id;
        builder.conversation_id = this.conversation_id;
        builder.conversation_short_id = this.conversation_short_id;
        builder.conversation_type = this.conversation_type;
        builder.conversation_version = this.conversation_version;
        builder.previous_conversation_version = this.previous_conversation_version;
        builder.to_user_id = this.to_user_id;
        builder.message = this.message;
        builder.mark_read_event = this.mark_read_event;
        builder.conv_delete_event = this.conv_delete_event;
        builder.conv_count_status_change_event = this.conv_count_status_change_event;
        builder.conv_status_change_event = this.conv_status_change_event;
        builder.inbox_type = this.inbox_type;
        builder.badge_count = this.badge_count;
        builder.important_badge_count = this.important_badge_count;
        builder.modify_msg_ext_event = this.modify_msg_ext_event;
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
        int iHashCode8;
        int iHashCode9;
        int iHashCode10;
        int iHashCode11;
        int iHashCode12;
        int iHashCode13;
        int iHashCode14;
        int iHashCode15;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode16 = unknownFields().hashCode() * 37;
            Integer num = this.csb_biz_id;
            int iHashCode17 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode16 + iHashCode) * 37;
            String str = this.conversation_id;
            if (str != null) {
                iHashCode2 = str.hashCode();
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
            Integer num2 = this.conversation_type;
            if (num2 != null) {
                iHashCode4 = num2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Long l2 = this.conversation_version;
            if (l2 != null) {
                iHashCode5 = l2.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Long l3 = this.previous_conversation_version;
            if (l3 != null) {
                iHashCode6 = l3.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            Long l4 = this.to_user_id;
            if (l4 != null) {
                iHashCode7 = l4.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            CSBMessage cSBMessage = this.message;
            if (cSBMessage != null) {
                iHashCode8 = cSBMessage.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int i9 = (i8 + iHashCode8) * 37;
            CSBConversationMarkReadEvent cSBConversationMarkReadEvent = this.mark_read_event;
            if (cSBConversationMarkReadEvent != null) {
                iHashCode9 = cSBConversationMarkReadEvent.hashCode();
            } else {
                iHashCode9 = 0;
            }
            int i10 = (i9 + iHashCode9) * 37;
            CSBConversationDeleteEvent cSBConversationDeleteEvent = this.conv_delete_event;
            if (cSBConversationDeleteEvent != null) {
                iHashCode10 = cSBConversationDeleteEvent.hashCode();
            } else {
                iHashCode10 = 0;
            }
            int i11 = (i10 + iHashCode10) * 37;
            CSBConversationCountStatusChangeEvent cSBConversationCountStatusChangeEvent = this.conv_count_status_change_event;
            if (cSBConversationCountStatusChangeEvent != null) {
                iHashCode11 = cSBConversationCountStatusChangeEvent.hashCode();
            } else {
                iHashCode11 = 0;
            }
            int i12 = (i11 + iHashCode11) * 37;
            CSBConversationStatusChangeEvent cSBConversationStatusChangeEvent = this.conv_status_change_event;
            if (cSBConversationStatusChangeEvent != null) {
                iHashCode12 = cSBConversationStatusChangeEvent.hashCode();
            } else {
                iHashCode12 = 0;
            }
            int i13 = (i12 + iHashCode12) * 37;
            Integer num3 = this.inbox_type;
            if (num3 != null) {
                iHashCode13 = num3.hashCode();
            } else {
                iHashCode13 = 0;
            }
            int i14 = (i13 + iHashCode13) * 37;
            Integer num4 = this.badge_count;
            if (num4 != null) {
                iHashCode14 = num4.hashCode();
            } else {
                iHashCode14 = 0;
            }
            int i15 = (i14 + iHashCode14) * 37;
            Integer num5 = this.important_badge_count;
            if (num5 != null) {
                iHashCode15 = num5.hashCode();
            } else {
                iHashCode15 = 0;
            }
            int i16 = (i15 + iHashCode15) * 37;
            CSBModifyMsgInfoExtEvent cSBModifyMsgInfoExtEvent = this.modify_msg_ext_event;
            if (cSBModifyMsgInfoExtEvent != null) {
                iHashCode17 = cSBModifyMsgInfoExtEvent.hashCode();
            }
            int i17 = i16 + iHashCode17;
            this.hashCode = i17;
            return i17;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.csb_biz_id != null) {
            sb.append(", csb_biz_id=");
            sb.append(this.csb_biz_id);
        }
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
        if (this.conversation_version != null) {
            sb.append(", conversation_version=");
            sb.append(this.conversation_version);
        }
        if (this.previous_conversation_version != null) {
            sb.append(", previous_conversation_version=");
            sb.append(this.previous_conversation_version);
        }
        if (this.to_user_id != null) {
            sb.append(", to_user_id=");
            sb.append(this.to_user_id);
        }
        if (this.message != null) {
            sb.append(", message=");
            sb.append(this.message);
        }
        if (this.mark_read_event != null) {
            sb.append(", mark_read_event=");
            sb.append(this.mark_read_event);
        }
        if (this.conv_delete_event != null) {
            sb.append(", conv_delete_event=");
            sb.append(this.conv_delete_event);
        }
        if (this.conv_count_status_change_event != null) {
            sb.append(", conv_count_status_change_event=");
            sb.append(this.conv_count_status_change_event);
        }
        if (this.conv_status_change_event != null) {
            sb.append(", conv_status_change_event=");
            sb.append(this.conv_status_change_event);
        }
        if (this.inbox_type != null) {
            sb.append(", inbox_type=");
            sb.append(this.inbox_type);
        }
        if (this.badge_count != null) {
            sb.append(", badge_count=");
            sb.append(this.badge_count);
        }
        if (this.important_badge_count != null) {
            sb.append(", important_badge_count=");
            sb.append(this.important_badge_count);
        }
        if (this.modify_msg_ext_event != null) {
            sb.append(", modify_msg_ext_event=");
            sb.append(this.modify_msg_ext_event);
        }
        sb.replace(0, 2, "NewCSBMessageNotify{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NewCSBMessageNotify)) {
            return false;
        }
        NewCSBMessageNotify newCSBMessageNotify = (NewCSBMessageNotify) obj;
        if (unknownFields().equals(newCSBMessageNotify.unknownFields()) && Internal.equals(this.csb_biz_id, newCSBMessageNotify.csb_biz_id) && Internal.equals(this.conversation_id, newCSBMessageNotify.conversation_id) && Internal.equals(this.conversation_short_id, newCSBMessageNotify.conversation_short_id) && Internal.equals(this.conversation_type, newCSBMessageNotify.conversation_type) && Internal.equals(this.conversation_version, newCSBMessageNotify.conversation_version) && Internal.equals(this.previous_conversation_version, newCSBMessageNotify.previous_conversation_version) && Internal.equals(this.to_user_id, newCSBMessageNotify.to_user_id) && Internal.equals(this.message, newCSBMessageNotify.message) && Internal.equals(this.mark_read_event, newCSBMessageNotify.mark_read_event) && Internal.equals(this.conv_delete_event, newCSBMessageNotify.conv_delete_event) && Internal.equals(this.conv_count_status_change_event, newCSBMessageNotify.conv_count_status_change_event) && Internal.equals(this.conv_status_change_event, newCSBMessageNotify.conv_status_change_event) && Internal.equals(this.inbox_type, newCSBMessageNotify.inbox_type) && Internal.equals(this.badge_count, newCSBMessageNotify.badge_count) && Internal.equals(this.important_badge_count, newCSBMessageNotify.important_badge_count) && Internal.equals(this.modify_msg_ext_event, newCSBMessageNotify.modify_msg_ext_event)) {
            return true;
        }
        return false;
    }

    public NewCSBMessageNotify(Integer num, String str, Long l, Integer num2, Long l2, Long l3, Long l4, CSBMessage cSBMessage, CSBConversationMarkReadEvent cSBConversationMarkReadEvent, CSBConversationDeleteEvent cSBConversationDeleteEvent, CSBConversationCountStatusChangeEvent cSBConversationCountStatusChangeEvent, CSBConversationStatusChangeEvent cSBConversationStatusChangeEvent, Integer num3, Integer num4, Integer num5, CSBModifyMsgInfoExtEvent cSBModifyMsgInfoExtEvent) {
        this(num, str, l, num2, l2, l3, l4, cSBMessage, cSBConversationMarkReadEvent, cSBConversationDeleteEvent, cSBConversationCountStatusChangeEvent, cSBConversationStatusChangeEvent, num3, num4, num5, cSBModifyMsgInfoExtEvent, ByteString.EMPTY);
    }

    public NewCSBMessageNotify(Integer num, String str, Long l, Integer num2, Long l2, Long l3, Long l4, CSBMessage cSBMessage, CSBConversationMarkReadEvent cSBConversationMarkReadEvent, CSBConversationDeleteEvent cSBConversationDeleteEvent, CSBConversationCountStatusChangeEvent cSBConversationCountStatusChangeEvent, CSBConversationStatusChangeEvent cSBConversationStatusChangeEvent, Integer num3, Integer num4, Integer num5, CSBModifyMsgInfoExtEvent cSBModifyMsgInfoExtEvent, ByteString byteString) {
        super(ADAPTER, byteString);
        this.csb_biz_id = num;
        this.conversation_id = str;
        this.conversation_short_id = l;
        this.conversation_type = num2;
        this.conversation_version = l2;
        this.previous_conversation_version = l3;
        this.to_user_id = l4;
        this.message = cSBMessage;
        this.mark_read_event = cSBConversationMarkReadEvent;
        this.conv_delete_event = cSBConversationDeleteEvent;
        this.conv_count_status_change_event = cSBConversationCountStatusChangeEvent;
        this.conv_status_change_event = cSBConversationStatusChangeEvent;
        this.inbox_type = num3;
        this.badge_count = num4;
        this.important_badge_count = num5;
        this.modify_msg_ext_event = cSBModifyMsgInfoExtEvent;
    }
}
