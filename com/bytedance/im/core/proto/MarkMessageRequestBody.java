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
public final class MarkMessageRequestBody extends Message<MarkMessageRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ActionType#ADAPTER", tag = 6)
    public final ActionType action_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean do_action;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long server_message_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long sort_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long tag;
    public static final ProtoAdapter<MarkMessageRequestBody> ADAPTER = new ProtoAdapter_MarkMessageRequestBody();
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Long DEFAULT_SERVER_MESSAGE_ID = 0L;
    public static final Boolean DEFAULT_DO_ACTION = Boolean.FALSE;
    public static final ActionType DEFAULT_ACTION_TYPE = ActionType.UNKNOWN_ACTION;
    public static final Long DEFAULT_SORT_TIME = 0L;
    public static final Long DEFAULT_TAG = 0L;

    public static final class ProtoAdapter_MarkMessageRequestBody extends ProtoAdapter<MarkMessageRequestBody> {
        public ProtoAdapter_MarkMessageRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, MarkMessageRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MarkMessageRequestBody redact(MarkMessageRequestBody markMessageRequestBody) {
            Builder builderNewBuilder = markMessageRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MarkMessageRequestBody markMessageRequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, markMessageRequestBody.conversation_id) + ProtoAdapter.INT32.encodedSizeWithTag(2, markMessageRequestBody.conversation_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, markMessageRequestBody.conversation_short_id) + protoAdapter.encodedSizeWithTag(4, markMessageRequestBody.server_message_id) + ProtoAdapter.BOOL.encodedSizeWithTag(5, markMessageRequestBody.do_action) + ActionType.ADAPTER.encodedSizeWithTag(6, markMessageRequestBody.action_type) + protoAdapter.encodedSizeWithTag(7, markMessageRequestBody.sort_time) + protoAdapter.encodedSizeWithTag(8, markMessageRequestBody.tag) + markMessageRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MarkMessageRequestBody decode(ProtoReader protoReader) {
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
                            builder.server_message_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.do_action(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 6:
                            try {
                                builder.action_type(ActionType.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.mar24", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 7:
                            builder.sort_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 8:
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
        public void encode(ProtoWriter protoWriter, MarkMessageRequestBody markMessageRequestBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, markMessageRequestBody.conversation_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, markMessageRequestBody.conversation_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 3, markMessageRequestBody.conversation_short_id);
            protoAdapter.encodeWithTag(protoWriter, 4, markMessageRequestBody.server_message_id);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, markMessageRequestBody.do_action);
            ActionType.ADAPTER.encodeWithTag(protoWriter, 6, markMessageRequestBody.action_type);
            protoAdapter.encodeWithTag(protoWriter, 7, markMessageRequestBody.sort_time);
            protoAdapter.encodeWithTag(protoWriter, 8, markMessageRequestBody.tag);
            protoWriter.writeBytes(markMessageRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MarkMessageRequestBody, Builder> {
        public ActionType action_type;
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public Boolean do_action;
        public Long server_message_id;
        public Long sort_time;
        public Long tag;

        @Override // com.squareup.wire.Message.Builder
        public MarkMessageRequestBody build() {
            return new MarkMessageRequestBody(this.conversation_id, this.conversation_type, this.conversation_short_id, this.server_message_id, this.do_action, this.action_type, this.sort_time, this.tag, buildUnknownFields());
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

        public Builder do_action(Boolean bool) {
            this.do_action = bool;
            return this;
        }

        public Builder server_message_id(Long l) {
            this.server_message_id = l;
            return this;
        }

        public Builder sort_time(Long l) {
            this.sort_time = l;
            return this;
        }

        public Builder tag(Long l) {
            this.tag = l;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_type = this.conversation_type;
        builder.conversation_short_id = this.conversation_short_id;
        builder.server_message_id = this.server_message_id;
        builder.do_action = this.do_action;
        builder.action_type = this.action_type;
        builder.sort_time = this.sort_time;
        builder.tag = this.tag;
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
            Long l2 = this.server_message_id;
            if (l2 != null) {
                iHashCode4 = l2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Boolean bool = this.do_action;
            if (bool != null) {
                iHashCode5 = bool.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            ActionType actionType = this.action_type;
            if (actionType != null) {
                iHashCode6 = actionType.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            Long l3 = this.sort_time;
            if (l3 != null) {
                iHashCode7 = l3.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            Long l4 = this.tag;
            if (l4 != null) {
                iHashCode9 = l4.hashCode();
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
        if (this.conversation_short_id != null) {
            sb.append(", conversation_short_id=");
            sb.append(this.conversation_short_id);
        }
        if (this.server_message_id != null) {
            sb.append(", server_message_id=");
            sb.append(this.server_message_id);
        }
        if (this.do_action != null) {
            sb.append(", do_action=");
            sb.append(this.do_action);
        }
        if (this.action_type != null) {
            sb.append(", action_type=");
            sb.append(this.action_type);
        }
        if (this.sort_time != null) {
            sb.append(", sort_time=");
            sb.append(this.sort_time);
        }
        if (this.tag != null) {
            sb.append(", tag=");
            sb.append(this.tag);
        }
        sb.replace(0, 2, "MarkMessageRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MarkMessageRequestBody)) {
            return false;
        }
        MarkMessageRequestBody markMessageRequestBody = (MarkMessageRequestBody) obj;
        if (unknownFields().equals(markMessageRequestBody.unknownFields()) && Internal.equals(this.conversation_id, markMessageRequestBody.conversation_id) && Internal.equals(this.conversation_type, markMessageRequestBody.conversation_type) && Internal.equals(this.conversation_short_id, markMessageRequestBody.conversation_short_id) && Internal.equals(this.server_message_id, markMessageRequestBody.server_message_id) && Internal.equals(this.do_action, markMessageRequestBody.do_action) && Internal.equals(this.action_type, markMessageRequestBody.action_type) && Internal.equals(this.sort_time, markMessageRequestBody.sort_time) && Internal.equals(this.tag, markMessageRequestBody.tag)) {
            return true;
        }
        return false;
    }

    public MarkMessageRequestBody(String str, Integer num, Long l, Long l2, Boolean bool, ActionType actionType, Long l3, Long l4) {
        this(str, num, l, l2, bool, actionType, l3, l4, ByteString.EMPTY);
    }

    public MarkMessageRequestBody(String str, Integer num, Long l, Long l2, Boolean bool, ActionType actionType, Long l3, Long l4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_type = num;
        this.conversation_short_id = l;
        this.server_message_id = l2;
        this.do_action = bool;
        this.action_type = actionType;
        this.sort_time = l3;
        this.tag = l4;
    }
}
