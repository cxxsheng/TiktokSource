package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class SubConversation extends Message<SubConversation, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String biz_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final Map<String, String> extra;

    @WireField(adapter = "com.bytedance.im.core.proto.ParticipantsPage#ADAPTER", tag = 100)
    public final ParticipantsPage first_page_participants;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer inbox_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long modify_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String parent_con_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long parent_con_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String sub_con_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sub_con_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long version;
    public static final ProtoAdapter<SubConversation> ADAPTER = new ProtoAdapter_SubConversation();
    public static final Long DEFAULT_PARENT_CON_SHORT_ID = 0L;
    public static final Long DEFAULT_SUB_CON_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Integer DEFAULT_INBOX_TYPE = 0;
    public static final Integer DEFAULT_STATUS = 0;
    public static final Long DEFAULT_CREATE_TIME = 0L;
    public static final Long DEFAULT_MODIFY_TIME = 0L;
    public static final Long DEFAULT_VERSION = 0L;

    public static final class ProtoAdapter_SubConversation extends ProtoAdapter<SubConversation> {
        public final ProtoAdapter<Map<String, String>> extra;

        public ProtoAdapter_SubConversation() {
            super(FieldEncoding.LENGTH_DELIMITED, SubConversation.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.extra = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public SubConversation redact(SubConversation subConversation) {
            Builder builderNewBuilder = subConversation.newBuilder();
            ParticipantsPage participantsPage = builderNewBuilder.first_page_participants;
            if (participantsPage != null) {
                builderNewBuilder.first_page_participants = ParticipantsPage.ADAPTER.redact(participantsPage);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SubConversation decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 100) {
                        switch (iNextTag) {
                            case 1:
                                builder.parent_con_short_id(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 2:
                                builder.sub_con_short_id(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 3:
                                builder.parent_con_id(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 4:
                                builder.sub_con_id(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 5:
                                builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                                break;
                            case 6:
                                builder.inbox_type(ProtoAdapter.INT32.decode(protoReader));
                                break;
                            case 7:
                                builder.status(ProtoAdapter.INT32.decode(protoReader));
                                break;
                            case 8:
                                builder.biz_status(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 9:
                                builder.extra.putAll(this.extra.decode(protoReader));
                                break;
                            case 10:
                                builder.create_time(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 11:
                                builder.modify_time(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 12:
                                builder.version(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            default:
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                break;
                        }
                    } else {
                        builder.first_page_participants(ParticipantsPage.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SubConversation subConversation) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, subConversation.parent_con_short_id) + protoAdapter.encodedSizeWithTag(2, subConversation.sub_con_short_id);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, subConversation.parent_con_id) + protoAdapter2.encodedSizeWithTag(4, subConversation.sub_con_id);
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(5, subConversation.conversation_type) + protoAdapter3.encodedSizeWithTag(6, subConversation.inbox_type) + protoAdapter3.encodedSizeWithTag(7, subConversation.status) + protoAdapter2.encodedSizeWithTag(8, subConversation.biz_status) + this.extra.encodedSizeWithTag(9, subConversation.extra) + protoAdapter.encodedSizeWithTag(10, subConversation.create_time) + protoAdapter.encodedSizeWithTag(11, subConversation.modify_time) + protoAdapter.encodedSizeWithTag(12, subConversation.version) + ParticipantsPage.ADAPTER.encodedSizeWithTag(100, subConversation.first_page_participants) + subConversation.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SubConversation subConversation) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, subConversation.parent_con_short_id);
            protoAdapter.encodeWithTag(protoWriter, 2, subConversation.sub_con_short_id);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 3, subConversation.parent_con_id);
            protoAdapter2.encodeWithTag(protoWriter, 4, subConversation.sub_con_id);
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            protoAdapter3.encodeWithTag(protoWriter, 5, subConversation.conversation_type);
            protoAdapter3.encodeWithTag(protoWriter, 6, subConversation.inbox_type);
            protoAdapter3.encodeWithTag(protoWriter, 7, subConversation.status);
            protoAdapter2.encodeWithTag(protoWriter, 8, subConversation.biz_status);
            this.extra.encodeWithTag(protoWriter, 9, subConversation.extra);
            protoAdapter.encodeWithTag(protoWriter, 10, subConversation.create_time);
            protoAdapter.encodeWithTag(protoWriter, 11, subConversation.modify_time);
            protoAdapter.encodeWithTag(protoWriter, 12, subConversation.version);
            ParticipantsPage.ADAPTER.encodeWithTag(protoWriter, 100, subConversation.first_page_participants);
            protoWriter.writeBytes(subConversation.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SubConversation, Builder> {
        public String biz_status;
        public Integer conversation_type;
        public Long create_time;
        public Map<String, String> extra = Internal.newMutableMap();
        public ParticipantsPage first_page_participants;
        public Integer inbox_type;
        public Long modify_time;
        public String parent_con_id;
        public Long parent_con_short_id;
        public Integer status;
        public String sub_con_id;
        public Long sub_con_short_id;
        public Long version;

        @Override // com.squareup.wire.Message.Builder
        public SubConversation build() {
            return new SubConversation(this.parent_con_short_id, this.sub_con_short_id, this.parent_con_id, this.sub_con_id, this.conversation_type, this.inbox_type, this.status, this.biz_status, this.extra, this.create_time, this.modify_time, this.version, this.first_page_participants, buildUnknownFields());
        }

        public Builder biz_status(String str) {
            this.biz_status = str;
            return this;
        }

        public Builder conversation_type(Integer num) {
            this.conversation_type = num;
            return this;
        }

        public Builder create_time(Long l) {
            this.create_time = l;
            return this;
        }

        public Builder first_page_participants(ParticipantsPage participantsPage) {
            this.first_page_participants = participantsPage;
            return this;
        }

        public Builder inbox_type(Integer num) {
            this.inbox_type = num;
            return this;
        }

        public Builder modify_time(Long l) {
            this.modify_time = l;
            return this;
        }

        public Builder parent_con_id(String str) {
            this.parent_con_id = str;
            return this;
        }

        public Builder parent_con_short_id(Long l) {
            this.parent_con_short_id = l;
            return this;
        }

        public Builder status(Integer num) {
            this.status = num;
            return this;
        }

        public Builder sub_con_id(String str) {
            this.sub_con_id = str;
            return this;
        }

        public Builder sub_con_short_id(Long l) {
            this.sub_con_short_id = l;
            return this;
        }

        public Builder version(Long l) {
            this.version = l;
            return this;
        }

        public Builder extra(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.extra = map;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.parent_con_short_id = this.parent_con_short_id;
        builder.sub_con_short_id = this.sub_con_short_id;
        builder.parent_con_id = this.parent_con_id;
        builder.sub_con_id = this.sub_con_id;
        builder.conversation_type = this.conversation_type;
        builder.inbox_type = this.inbox_type;
        builder.status = this.status;
        builder.biz_status = this.biz_status;
        builder.extra = Internal.copyOf(MiPushMessage.KEY_EXTRA, this.extra);
        builder.create_time = this.create_time;
        builder.modify_time = this.modify_time;
        builder.version = this.version;
        builder.first_page_participants = this.first_page_participants;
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
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode12 = unknownFields().hashCode() * 37;
            Long l = this.parent_con_short_id;
            int iHashCode13 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode12 + iHashCode) * 37;
            Long l2 = this.sub_con_short_id;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            String str = this.parent_con_id;
            if (str != null) {
                iHashCode3 = str.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str2 = this.sub_con_id;
            if (str2 != null) {
                iHashCode4 = str2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Integer num = this.conversation_type;
            if (num != null) {
                iHashCode5 = num.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Integer num2 = this.inbox_type;
            if (num2 != null) {
                iHashCode6 = num2.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            Integer num3 = this.status;
            if (num3 != null) {
                iHashCode7 = num3.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            String str3 = this.biz_status;
            if (str3 != null) {
                iHashCode8 = str3.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int iHashCode14 = (((i8 + iHashCode8) * 37) + this.extra.hashCode()) * 37;
            Long l3 = this.create_time;
            if (l3 != null) {
                iHashCode9 = l3.hashCode();
            } else {
                iHashCode9 = 0;
            }
            int i9 = (iHashCode14 + iHashCode9) * 37;
            Long l4 = this.modify_time;
            if (l4 != null) {
                iHashCode10 = l4.hashCode();
            } else {
                iHashCode10 = 0;
            }
            int i10 = (i9 + iHashCode10) * 37;
            Long l5 = this.version;
            if (l5 != null) {
                iHashCode11 = l5.hashCode();
            } else {
                iHashCode11 = 0;
            }
            int i11 = (i10 + iHashCode11) * 37;
            ParticipantsPage participantsPage = this.first_page_participants;
            if (participantsPage != null) {
                iHashCode13 = participantsPage.hashCode();
            }
            int i12 = i11 + iHashCode13;
            this.hashCode = i12;
            return i12;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.parent_con_short_id != null) {
            sb.append(", parent_con_short_id=");
            sb.append(this.parent_con_short_id);
        }
        if (this.sub_con_short_id != null) {
            sb.append(", sub_con_short_id=");
            sb.append(this.sub_con_short_id);
        }
        if (this.parent_con_id != null) {
            sb.append(", parent_con_id=");
            sb.append(this.parent_con_id);
        }
        if (this.sub_con_id != null) {
            sb.append(", sub_con_id=");
            sb.append(this.sub_con_id);
        }
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        if (this.inbox_type != null) {
            sb.append(", inbox_type=");
            sb.append(this.inbox_type);
        }
        if (this.status != null) {
            sb.append(", status=");
            sb.append(this.status);
        }
        if (this.biz_status != null) {
            sb.append(", biz_status=");
            sb.append(this.biz_status);
        }
        if (!this.extra.isEmpty()) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        if (this.create_time != null) {
            sb.append(", create_time=");
            sb.append(this.create_time);
        }
        if (this.modify_time != null) {
            sb.append(", modify_time=");
            sb.append(this.modify_time);
        }
        if (this.version != null) {
            sb.append(", version=");
            sb.append(this.version);
        }
        if (this.first_page_participants != null) {
            sb.append(", first_page_participants=");
            sb.append(this.first_page_participants);
        }
        sb.replace(0, 2, "SubConversation{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SubConversation)) {
            return false;
        }
        SubConversation subConversation = (SubConversation) obj;
        if (unknownFields().equals(subConversation.unknownFields()) && Internal.equals(this.parent_con_short_id, subConversation.parent_con_short_id) && Internal.equals(this.sub_con_short_id, subConversation.sub_con_short_id) && Internal.equals(this.parent_con_id, subConversation.parent_con_id) && Internal.equals(this.sub_con_id, subConversation.sub_con_id) && Internal.equals(this.conversation_type, subConversation.conversation_type) && Internal.equals(this.inbox_type, subConversation.inbox_type) && Internal.equals(this.status, subConversation.status) && Internal.equals(this.biz_status, subConversation.biz_status) && this.extra.equals(subConversation.extra) && Internal.equals(this.create_time, subConversation.create_time) && Internal.equals(this.modify_time, subConversation.modify_time) && Internal.equals(this.version, subConversation.version) && Internal.equals(this.first_page_participants, subConversation.first_page_participants)) {
            return true;
        }
        return false;
    }

    public SubConversation(Long l, Long l2, String str, String str2, Integer num, Integer num2, Integer num3, String str3, Map<String, String> map, Long l3, Long l4, Long l5, ParticipantsPage participantsPage) {
        this(l, l2, str, str2, num, num2, num3, str3, map, l3, l4, l5, participantsPage, ByteString.EMPTY);
    }

    public SubConversation(Long l, Long l2, String str, String str2, Integer num, Integer num2, Integer num3, String str3, Map<String, String> map, Long l3, Long l4, Long l5, ParticipantsPage participantsPage, ByteString byteString) {
        super(ADAPTER, byteString);
        this.parent_con_short_id = l;
        this.sub_con_short_id = l2;
        this.parent_con_id = str;
        this.sub_con_id = str2;
        this.conversation_type = num;
        this.inbox_type = num2;
        this.status = num3;
        this.biz_status = str3;
        this.extra = Internal.immutableCopyOf(MiPushMessage.KEY_EXTRA, map);
        this.create_time = l3;
        this.modify_time = l4;
        this.version = l5;
        this.first_page_participants = participantsPage;
    }
}
