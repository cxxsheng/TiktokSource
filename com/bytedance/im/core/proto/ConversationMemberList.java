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
public final class ConversationMemberList extends Message<ConversationMemberList, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 100)
    public final Long check_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 101)
    public final String check_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer conversation_type;

    @WireField(adapter = "com.bytedance.im.core.proto.DiffParticipantsInfo#ADAPTER", tag = 7)
    public final DiffParticipantsInfo diff_participants_info;

    @WireField(adapter = "com.bytedance.im.core.proto.ParticipantsPage#ADAPTER", tag = 6)
    public final ParticipantsPage full_participants_page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 4)
    public final Long member_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 5)
    public final Long participants_count;
    public static final ProtoAdapter<ConversationMemberList> ADAPTER = new ProtoAdapter_ConversationMemberList();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_MEMBER_VERSION = 0L;
    public static final Long DEFAULT_PARTICIPANTS_COUNT = 0L;
    public static final Long DEFAULT_CHECK_CODE = 0L;

    public static final class ProtoAdapter_ConversationMemberList extends ProtoAdapter<ConversationMemberList> {
        public ProtoAdapter_ConversationMemberList() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationMemberList.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationMemberList redact(ConversationMemberList conversationMemberList) {
            Builder builderNewBuilder = conversationMemberList.newBuilder();
            ParticipantsPage participantsPage = builderNewBuilder.full_participants_page;
            if (participantsPage != null) {
                builderNewBuilder.full_participants_page = ParticipantsPage.ADAPTER.redact(participantsPage);
            }
            DiffParticipantsInfo diffParticipantsInfo = builderNewBuilder.diff_participants_info;
            if (diffParticipantsInfo != null) {
                builderNewBuilder.diff_participants_info = DiffParticipantsInfo.ADAPTER.redact(diffParticipantsInfo);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationMemberList conversationMemberList) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, conversationMemberList.conversation_id);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, conversationMemberList.conversation_short_id) + ProtoAdapter.INT32.encodedSizeWithTag(3, conversationMemberList.conversation_type) + protoAdapter2.encodedSizeWithTag(4, conversationMemberList.member_version) + protoAdapter2.encodedSizeWithTag(5, conversationMemberList.participants_count) + ParticipantsPage.ADAPTER.encodedSizeWithTag(6, conversationMemberList.full_participants_page) + DiffParticipantsInfo.ADAPTER.encodedSizeWithTag(7, conversationMemberList.diff_participants_info) + protoAdapter2.encodedSizeWithTag(100, conversationMemberList.check_code) + protoAdapter.encodedSizeWithTag(101, conversationMemberList.check_msg) + conversationMemberList.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationMemberList decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 100) {
                        if (iNextTag != 101) {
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
                                    builder.member_version(ProtoAdapter.INT64.decode(protoReader));
                                    break;
                                case 5:
                                    builder.participants_count(ProtoAdapter.INT64.decode(protoReader));
                                    break;
                                case 6:
                                    builder.full_participants_page(ParticipantsPage.ADAPTER.decode(protoReader));
                                    break;
                                case 7:
                                    builder.diff_participants_info(DiffParticipantsInfo.ADAPTER.decode(protoReader));
                                    break;
                                default:
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    break;
                            }
                        } else {
                            builder.check_msg(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.check_code(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ConversationMemberList conversationMemberList) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, conversationMemberList.conversation_id);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 2, conversationMemberList.conversation_short_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, conversationMemberList.conversation_type);
            protoAdapter2.encodeWithTag(protoWriter, 4, conversationMemberList.member_version);
            protoAdapter2.encodeWithTag(protoWriter, 5, conversationMemberList.participants_count);
            ParticipantsPage.ADAPTER.encodeWithTag(protoWriter, 6, conversationMemberList.full_participants_page);
            DiffParticipantsInfo.ADAPTER.encodeWithTag(protoWriter, 7, conversationMemberList.diff_participants_info);
            protoAdapter2.encodeWithTag(protoWriter, 100, conversationMemberList.check_code);
            protoAdapter.encodeWithTag(protoWriter, 101, conversationMemberList.check_msg);
            protoWriter.writeBytes(conversationMemberList.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_short_id = this.conversation_short_id;
        builder.conversation_type = this.conversation_type;
        builder.member_version = this.member_version;
        builder.participants_count = this.participants_count;
        builder.full_participants_page = this.full_participants_page;
        builder.diff_participants_info = this.diff_participants_info;
        builder.check_code = this.check_code;
        builder.check_msg = this.check_msg;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<ConversationMemberList, Builder> {
        public Long check_code;
        public String check_msg;
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public DiffParticipantsInfo diff_participants_info;
        public ParticipantsPage full_participants_page;
        public Long member_version;
        public Long participants_count;

        @Override // com.squareup.wire.Message.Builder
        public ConversationMemberList build() {
            Long l = this.member_version;
            if (l != null && this.participants_count != null && this.check_code != null) {
                return new ConversationMemberList(this.conversation_id, this.conversation_short_id, this.conversation_type, this.member_version, this.participants_count, this.full_participants_page, this.diff_participants_info, this.check_code, this.check_msg, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "member_version", this.participants_count, "participants_count", this.check_code, "check_code");
        }

        public Builder check_code(Long l) {
            this.check_code = l;
            return this;
        }

        public Builder check_msg(String str) {
            this.check_msg = str;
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

        public Builder diff_participants_info(DiffParticipantsInfo diffParticipantsInfo) {
            this.diff_participants_info = diffParticipantsInfo;
            return this;
        }

        public Builder full_participants_page(ParticipantsPage participantsPage) {
            this.full_participants_page = participantsPage;
            return this;
        }

        public Builder member_version(Long l) {
            this.member_version = l;
            return this;
        }

        public Builder participants_count(Long l) {
            this.participants_count = l;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode6 = unknownFields().hashCode() * 37;
            String str = this.conversation_id;
            int iHashCode7 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode6 + iHashCode) * 37;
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
            int iHashCode8 = (((((i3 + iHashCode3) * 37) + this.member_version.hashCode()) * 37) + this.participants_count.hashCode()) * 37;
            ParticipantsPage participantsPage = this.full_participants_page;
            if (participantsPage != null) {
                iHashCode4 = participantsPage.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i4 = (iHashCode8 + iHashCode4) * 37;
            DiffParticipantsInfo diffParticipantsInfo = this.diff_participants_info;
            if (diffParticipantsInfo != null) {
                iHashCode5 = diffParticipantsInfo.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int iHashCode9 = (((i4 + iHashCode5) * 37) + this.check_code.hashCode()) * 37;
            String str2 = this.check_msg;
            if (str2 != null) {
                iHashCode7 = str2.hashCode();
            }
            int i5 = iHashCode9 + iHashCode7;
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
        if (this.conversation_short_id != null) {
            sb.append(", conversation_short_id=");
            sb.append(this.conversation_short_id);
        }
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        sb.append(", member_version=");
        sb.append(this.member_version);
        sb.append(", participants_count=");
        sb.append(this.participants_count);
        if (this.full_participants_page != null) {
            sb.append(", full_participants_page=");
            sb.append(this.full_participants_page);
        }
        if (this.diff_participants_info != null) {
            sb.append(", diff_participants_info=");
            sb.append(this.diff_participants_info);
        }
        sb.append(", check_code=");
        sb.append(this.check_code);
        if (this.check_msg != null) {
            sb.append(", check_msg=");
            sb.append(this.check_msg);
        }
        sb.replace(0, 2, "ConversationMemberList{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationMemberList)) {
            return false;
        }
        ConversationMemberList conversationMemberList = (ConversationMemberList) obj;
        if (unknownFields().equals(conversationMemberList.unknownFields()) && Internal.equals(this.conversation_id, conversationMemberList.conversation_id) && Internal.equals(this.conversation_short_id, conversationMemberList.conversation_short_id) && Internal.equals(this.conversation_type, conversationMemberList.conversation_type) && this.member_version.equals(conversationMemberList.member_version) && this.participants_count.equals(conversationMemberList.participants_count) && Internal.equals(this.full_participants_page, conversationMemberList.full_participants_page) && Internal.equals(this.diff_participants_info, conversationMemberList.diff_participants_info) && this.check_code.equals(conversationMemberList.check_code) && Internal.equals(this.check_msg, conversationMemberList.check_msg)) {
            return true;
        }
        return false;
    }

    public ConversationMemberList(String str, Long l, Integer num, Long l2, Long l3, ParticipantsPage participantsPage, DiffParticipantsInfo diffParticipantsInfo, Long l4, String str2) {
        this(str, l, num, l2, l3, participantsPage, diffParticipantsInfo, l4, str2, ByteString.EMPTY);
    }

    public ConversationMemberList(String str, Long l, Integer num, Long l2, Long l3, ParticipantsPage participantsPage, DiffParticipantsInfo diffParticipantsInfo, Long l4, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_short_id = l;
        this.conversation_type = num;
        this.member_version = l2;
        this.participants_count = l3;
        this.full_participants_page = participantsPage;
        this.diff_participants_info = diffParticipantsInfo;
        this.check_code = l4;
        this.check_msg = str2;
    }
}
