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
public final class SetConversationSettingInfoRequestBody extends Message<SetConversationSettingInfoRequestBody, Builder> {
    public static final ProtoAdapter<SetConversationSettingInfoRequestBody> ADAPTER = new ProtoAdapter_SetConversationSettingInfoRequestBody();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Integer DEFAULT_FAVORITE_TAG;
    public static final Integer DEFAULT_PUSH_STATUS;
    public static final Boolean DEFAULT_SET_FAVORITE;
    public static final Boolean DEFAULT_SET_MUTE;
    public static final Boolean DEFAULT_SET_STICK_ON_TOP;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer favorite_tag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer push_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean set_favorite;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean set_mute;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean set_stick_on_top;

    public static final class ProtoAdapter_SetConversationSettingInfoRequestBody extends ProtoAdapter<SetConversationSettingInfoRequestBody> {
        public ProtoAdapter_SetConversationSettingInfoRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, SetConversationSettingInfoRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public SetConversationSettingInfoRequestBody redact(SetConversationSettingInfoRequestBody setConversationSettingInfoRequestBody) {
            Builder builderNewBuilder = setConversationSettingInfoRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SetConversationSettingInfoRequestBody setConversationSettingInfoRequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, setConversationSettingInfoRequestBody.conversation_id) + ProtoAdapter.INT64.encodedSizeWithTag(2, setConversationSettingInfoRequestBody.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, setConversationSettingInfoRequestBody.conversation_type);
            ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(4, setConversationSettingInfoRequestBody.set_stick_on_top) + protoAdapter2.encodedSizeWithTag(5, setConversationSettingInfoRequestBody.set_mute) + protoAdapter2.encodedSizeWithTag(6, setConversationSettingInfoRequestBody.set_favorite) + protoAdapter.encodedSizeWithTag(7, setConversationSettingInfoRequestBody.push_status) + protoAdapter.encodedSizeWithTag(8, setConversationSettingInfoRequestBody.favorite_tag) + setConversationSettingInfoRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SetConversationSettingInfoRequestBody decode(ProtoReader protoReader) {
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
                            builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.set_stick_on_top(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 5:
                            builder.set_mute(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 6:
                            builder.set_favorite(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 7:
                            builder.push_status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 8:
                            builder.favorite_tag(ProtoAdapter.INT32.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, SetConversationSettingInfoRequestBody setConversationSettingInfoRequestBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, setConversationSettingInfoRequestBody.conversation_id);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, setConversationSettingInfoRequestBody.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 3, setConversationSettingInfoRequestBody.conversation_type);
            ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
            protoAdapter2.encodeWithTag(protoWriter, 4, setConversationSettingInfoRequestBody.set_stick_on_top);
            protoAdapter2.encodeWithTag(protoWriter, 5, setConversationSettingInfoRequestBody.set_mute);
            protoAdapter2.encodeWithTag(protoWriter, 6, setConversationSettingInfoRequestBody.set_favorite);
            protoAdapter.encodeWithTag(protoWriter, 7, setConversationSettingInfoRequestBody.push_status);
            protoAdapter.encodeWithTag(protoWriter, 8, setConversationSettingInfoRequestBody.favorite_tag);
            protoWriter.writeBytes(setConversationSettingInfoRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SetConversationSettingInfoRequestBody, Builder> {
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public Integer favorite_tag;
        public Integer push_status;
        public Boolean set_favorite;
        public Boolean set_mute;
        public Boolean set_stick_on_top;

        @Override // com.squareup.wire.Message.Builder
        public SetConversationSettingInfoRequestBody build() {
            return new SetConversationSettingInfoRequestBody(this.conversation_id, this.conversation_short_id, this.conversation_type, this.set_stick_on_top, this.set_mute, this.set_favorite, this.push_status, this.favorite_tag, buildUnknownFields());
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

        public Builder favorite_tag(Integer num) {
            this.favorite_tag = num;
            return this;
        }

        public Builder push_status(Integer num) {
            this.push_status = num;
            return this;
        }

        public Builder set_favorite(Boolean bool) {
            this.set_favorite = bool;
            return this;
        }

        public Builder set_mute(Boolean bool) {
            this.set_mute = bool;
            return this;
        }

        public Builder set_stick_on_top(Boolean bool) {
            this.set_stick_on_top = bool;
            return this;
        }
    }

    static {
        Boolean bool = Boolean.FALSE;
        DEFAULT_SET_STICK_ON_TOP = bool;
        DEFAULT_SET_MUTE = bool;
        DEFAULT_SET_FAVORITE = bool;
        DEFAULT_PUSH_STATUS = 0;
        DEFAULT_FAVORITE_TAG = 0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_short_id = this.conversation_short_id;
        builder.conversation_type = this.conversation_type;
        builder.set_stick_on_top = this.set_stick_on_top;
        builder.set_mute = this.set_mute;
        builder.set_favorite = this.set_favorite;
        builder.push_status = this.push_status;
        builder.favorite_tag = this.favorite_tag;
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
            Long l = this.conversation_short_id;
            if (l != null) {
                iHashCode2 = l.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num = this.conversation_type;
            if (num != null) {
                iHashCode3 = num.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Boolean bool = this.set_stick_on_top;
            if (bool != null) {
                iHashCode4 = bool.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Boolean bool2 = this.set_mute;
            if (bool2 != null) {
                iHashCode5 = bool2.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Boolean bool3 = this.set_favorite;
            if (bool3 != null) {
                iHashCode6 = bool3.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            Integer num2 = this.push_status;
            if (num2 != null) {
                iHashCode7 = num2.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            Integer num3 = this.favorite_tag;
            if (num3 != null) {
                iHashCode9 = num3.hashCode();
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
        if (this.conversation_short_id != null) {
            sb.append(", conversation_short_id=");
            sb.append(this.conversation_short_id);
        }
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        if (this.set_stick_on_top != null) {
            sb.append(", set_stick_on_top=");
            sb.append(this.set_stick_on_top);
        }
        if (this.set_mute != null) {
            sb.append(", set_mute=");
            sb.append(this.set_mute);
        }
        if (this.set_favorite != null) {
            sb.append(", set_favorite=");
            sb.append(this.set_favorite);
        }
        if (this.push_status != null) {
            sb.append(", push_status=");
            sb.append(this.push_status);
        }
        if (this.favorite_tag != null) {
            sb.append(", favorite_tag=");
            sb.append(this.favorite_tag);
        }
        sb.replace(0, 2, "SetConversationSettingInfoRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SetConversationSettingInfoRequestBody)) {
            return false;
        }
        SetConversationSettingInfoRequestBody setConversationSettingInfoRequestBody = (SetConversationSettingInfoRequestBody) obj;
        if (unknownFields().equals(setConversationSettingInfoRequestBody.unknownFields()) && Internal.equals(this.conversation_id, setConversationSettingInfoRequestBody.conversation_id) && Internal.equals(this.conversation_short_id, setConversationSettingInfoRequestBody.conversation_short_id) && Internal.equals(this.conversation_type, setConversationSettingInfoRequestBody.conversation_type) && Internal.equals(this.set_stick_on_top, setConversationSettingInfoRequestBody.set_stick_on_top) && Internal.equals(this.set_mute, setConversationSettingInfoRequestBody.set_mute) && Internal.equals(this.set_favorite, setConversationSettingInfoRequestBody.set_favorite) && Internal.equals(this.push_status, setConversationSettingInfoRequestBody.push_status) && Internal.equals(this.favorite_tag, setConversationSettingInfoRequestBody.favorite_tag)) {
            return true;
        }
        return false;
    }

    public SetConversationSettingInfoRequestBody(String str, Long l, Integer num, Boolean bool, Boolean bool2, Boolean bool3, Integer num2, Integer num3) {
        this(str, l, num, bool, bool2, bool3, num2, num3, ByteString.EMPTY);
    }

    public SetConversationSettingInfoRequestBody(String str, Long l, Integer num, Boolean bool, Boolean bool2, Boolean bool3, Integer num2, Integer num3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_short_id = l;
        this.conversation_type = num;
        this.set_stick_on_top = bool;
        this.set_mute = bool2;
        this.set_favorite = bool3;
        this.push_status = num2;
        this.favorite_tag = num3;
    }
}
