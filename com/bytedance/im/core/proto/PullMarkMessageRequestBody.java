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
public final class PullMarkMessageRequestBody extends Message<PullMarkMessageRequestBody, Builder> {
    public static final ActionType DEFAULT_ACTION_TYPE;
    public static final Boolean DEFAULT_ASC;
    public static final Boolean DEFAULT_CLEAR_UNREAD_COUNT;
    public static final Long DEFAULT_TAG;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ActionType#ADAPTER", tag = 7)
    public final ActionType action_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean asc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean clear_unread_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long tag;
    public static final ProtoAdapter<PullMarkMessageRequestBody> ADAPTER = new ProtoAdapter_PullMarkMessageRequestBody();
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Long DEFAULT_CURSOR = 0L;
    public static final Long DEFAULT_LIMIT = 0L;

    public static final class ProtoAdapter_PullMarkMessageRequestBody extends ProtoAdapter<PullMarkMessageRequestBody> {
        public ProtoAdapter_PullMarkMessageRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, PullMarkMessageRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public PullMarkMessageRequestBody redact(PullMarkMessageRequestBody pullMarkMessageRequestBody) {
            Builder builderNewBuilder = pullMarkMessageRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PullMarkMessageRequestBody pullMarkMessageRequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, pullMarkMessageRequestBody.conversation_id) + ProtoAdapter.INT32.encodedSizeWithTag(2, pullMarkMessageRequestBody.conversation_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, pullMarkMessageRequestBody.conversation_short_id) + protoAdapter.encodedSizeWithTag(4, pullMarkMessageRequestBody.cursor) + protoAdapter.encodedSizeWithTag(5, pullMarkMessageRequestBody.limit);
            ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(6, pullMarkMessageRequestBody.asc) + ActionType.ADAPTER.encodedSizeWithTag(7, pullMarkMessageRequestBody.action_type) + protoAdapter.encodedSizeWithTag(8, pullMarkMessageRequestBody.tag) + protoAdapter2.encodedSizeWithTag(9, pullMarkMessageRequestBody.clear_unread_count) + pullMarkMessageRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PullMarkMessageRequestBody decode(ProtoReader protoReader) {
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
                            builder.cursor(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.limit(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.asc(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 7:
                            try {
                                builder.action_type(ActionType.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.pul7", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 8:
                            builder.tag(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 9:
                            builder.clear_unread_count(ProtoAdapter.BOOL.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, PullMarkMessageRequestBody pullMarkMessageRequestBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, pullMarkMessageRequestBody.conversation_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, pullMarkMessageRequestBody.conversation_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 3, pullMarkMessageRequestBody.conversation_short_id);
            protoAdapter.encodeWithTag(protoWriter, 4, pullMarkMessageRequestBody.cursor);
            protoAdapter.encodeWithTag(protoWriter, 5, pullMarkMessageRequestBody.limit);
            ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
            protoAdapter2.encodeWithTag(protoWriter, 6, pullMarkMessageRequestBody.asc);
            ActionType.ADAPTER.encodeWithTag(protoWriter, 7, pullMarkMessageRequestBody.action_type);
            protoAdapter.encodeWithTag(protoWriter, 8, pullMarkMessageRequestBody.tag);
            protoAdapter2.encodeWithTag(protoWriter, 9, pullMarkMessageRequestBody.clear_unread_count);
            protoWriter.writeBytes(pullMarkMessageRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<PullMarkMessageRequestBody, Builder> {
        public ActionType action_type;
        public Boolean asc;
        public Boolean clear_unread_count;
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public Long cursor;
        public Long limit;
        public Long tag;

        @Override // com.squareup.wire.Message.Builder
        public PullMarkMessageRequestBody build() {
            return new PullMarkMessageRequestBody(this.conversation_id, this.conversation_type, this.conversation_short_id, this.cursor, this.limit, this.asc, this.action_type, this.tag, this.clear_unread_count, buildUnknownFields());
        }

        public Builder action_type(ActionType actionType) {
            this.action_type = actionType;
            return this;
        }

        public Builder asc(Boolean bool) {
            this.asc = bool;
            return this;
        }

        public Builder clear_unread_count(Boolean bool) {
            this.clear_unread_count = bool;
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

        public Builder cursor(Long l) {
            this.cursor = l;
            return this;
        }

        public Builder limit(Long l) {
            this.limit = l;
            return this;
        }

        public Builder tag(Long l) {
            this.tag = l;
            return this;
        }
    }

    static {
        Boolean bool = Boolean.FALSE;
        DEFAULT_ASC = bool;
        DEFAULT_ACTION_TYPE = ActionType.UNKNOWN_ACTION;
        DEFAULT_TAG = 0L;
        DEFAULT_CLEAR_UNREAD_COUNT = bool;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_type = this.conversation_type;
        builder.conversation_short_id = this.conversation_short_id;
        builder.cursor = this.cursor;
        builder.limit = this.limit;
        builder.asc = this.asc;
        builder.action_type = this.action_type;
        builder.tag = this.tag;
        builder.clear_unread_count = this.clear_unread_count;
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
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode9 = unknownFields().hashCode() * 37;
            String str = this.conversation_id;
            int iHashCode10 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode9 + iHashCode) * 37;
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
            Long l2 = this.cursor;
            if (l2 != null) {
                iHashCode4 = l2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Long l3 = this.limit;
            if (l3 != null) {
                iHashCode5 = l3.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Boolean bool = this.asc;
            if (bool != null) {
                iHashCode6 = bool.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            ActionType actionType = this.action_type;
            if (actionType != null) {
                iHashCode7 = actionType.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            Long l4 = this.tag;
            if (l4 != null) {
                iHashCode8 = l4.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int i9 = (i8 + iHashCode8) * 37;
            Boolean bool2 = this.clear_unread_count;
            if (bool2 != null) {
                iHashCode10 = bool2.hashCode();
            }
            int i10 = i9 + iHashCode10;
            this.hashCode = i10;
            return i10;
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
        if (this.cursor != null) {
            sb.append(", cursor=");
            sb.append(this.cursor);
        }
        if (this.limit != null) {
            sb.append(", limit=");
            sb.append(this.limit);
        }
        if (this.asc != null) {
            sb.append(", asc=");
            sb.append(this.asc);
        }
        if (this.action_type != null) {
            sb.append(", action_type=");
            sb.append(this.action_type);
        }
        if (this.tag != null) {
            sb.append(", tag=");
            sb.append(this.tag);
        }
        if (this.clear_unread_count != null) {
            sb.append(", clear_unread_count=");
            sb.append(this.clear_unread_count);
        }
        sb.replace(0, 2, "PullMarkMessageRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PullMarkMessageRequestBody)) {
            return false;
        }
        PullMarkMessageRequestBody pullMarkMessageRequestBody = (PullMarkMessageRequestBody) obj;
        if (unknownFields().equals(pullMarkMessageRequestBody.unknownFields()) && Internal.equals(this.conversation_id, pullMarkMessageRequestBody.conversation_id) && Internal.equals(this.conversation_type, pullMarkMessageRequestBody.conversation_type) && Internal.equals(this.conversation_short_id, pullMarkMessageRequestBody.conversation_short_id) && Internal.equals(this.cursor, pullMarkMessageRequestBody.cursor) && Internal.equals(this.limit, pullMarkMessageRequestBody.limit) && Internal.equals(this.asc, pullMarkMessageRequestBody.asc) && Internal.equals(this.action_type, pullMarkMessageRequestBody.action_type) && Internal.equals(this.tag, pullMarkMessageRequestBody.tag) && Internal.equals(this.clear_unread_count, pullMarkMessageRequestBody.clear_unread_count)) {
            return true;
        }
        return false;
    }

    public PullMarkMessageRequestBody(String str, Integer num, Long l, Long l2, Long l3, Boolean bool, ActionType actionType, Long l4, Boolean bool2) {
        this(str, num, l, l2, l3, bool, actionType, l4, bool2, ByteString.EMPTY);
    }

    public PullMarkMessageRequestBody(String str, Integer num, Long l, Long l2, Long l3, Boolean bool, ActionType actionType, Long l4, Boolean bool2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_type = num;
        this.conversation_short_id = l;
        this.cursor = l2;
        this.limit = l3;
        this.asc = bool;
        this.action_type = actionType;
        this.tag = l4;
        this.clear_unread_count = bool2;
    }
}
