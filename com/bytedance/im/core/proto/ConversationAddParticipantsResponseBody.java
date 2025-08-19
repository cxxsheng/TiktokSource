package com.bytedance.im.core.proto;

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
public final class ConversationAddParticipantsResponseBody extends Message<ConversationAddParticipantsResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Map<Long, Boolean> BlockConversationWhiteList;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long NowLastConversationIndex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long check_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String check_message;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationInfoV2#ADAPTER", tag = 10)
    public final ConversationInfoV2 conversation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String extra_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> failed_participants;

    @WireField(adapter = "com.bytedance.im.core.proto.SecUidPair#ADAPTER", label = WireField.Label.REPEATED, tag = 8)
    public final List<SecUidPair> sec_failed_participants;

    @WireField(adapter = "com.bytedance.im.core.proto.SecUidPair#ADAPTER", label = WireField.Label.REPEATED, tag = 7)
    public final List<SecUidPair> sec_success_participants;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> success_participants;
    public static final ProtoAdapter<ConversationAddParticipantsResponseBody> ADAPTER = new ProtoAdapter_ConversationAddParticipantsResponseBody();
    public static final Integer DEFAULT_STATUS = 0;
    public static final Long DEFAULT_CHECK_CODE = 0L;
    public static final Long DEFAULT_NOWLASTCONVERSATIONINDEX = 0L;

    public static final class ProtoAdapter_ConversationAddParticipantsResponseBody extends ProtoAdapter<ConversationAddParticipantsResponseBody> {
        public final ProtoAdapter<Map<Long, Boolean>> BlockConversationWhiteList;
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_ConversationAddParticipantsResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationAddParticipantsResponseBody.class);
            this.BlockConversationWhiteList = ProtoAdapter.newMapAdapter(ProtoAdapter.INT64, ProtoAdapter.BOOL);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationAddParticipantsResponseBody redact(ConversationAddParticipantsResponseBody conversationAddParticipantsResponseBody) {
            Builder builderNewBuilder = conversationAddParticipantsResponseBody.newBuilder();
            List<SecUidPair> list = builderNewBuilder.sec_success_participants;
            ProtoAdapter<SecUidPair> protoAdapter = SecUidPair.ADAPTER;
            Internal.redactElements(list, protoAdapter);
            Internal.redactElements(builderNewBuilder.sec_failed_participants, protoAdapter);
            ConversationInfoV2 conversationInfoV2 = builderNewBuilder.conversation;
            if (conversationInfoV2 != null) {
                builderNewBuilder.conversation = ConversationInfoV2.ADAPTER.redact(conversationInfoV2);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationAddParticipantsResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.success_participants.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.failed_participants.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.extra_info(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.check_code(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.check_message(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.sec_success_participants.add(SecUidPair.ADAPTER.decode(protoReader));
                            break;
                        case 8:
                            builder.sec_failed_participants.add(SecUidPair.ADAPTER.decode(protoReader));
                            break;
                        case 9:
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                        case 10:
                            builder.conversation(ConversationInfoV2.ADAPTER.decode(protoReader));
                            break;
                        case 11:
                            builder.NowLastConversationIndex(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 12:
                            builder.BlockConversationWhiteList.putAll(this.BlockConversationWhiteList.decode(protoReader));
                            break;
                        case 13:
                            builder.ext.putAll(this.ext.decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationAddParticipantsResponseBody conversationAddParticipantsResponseBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(1, conversationAddParticipantsResponseBody.success_participants) + protoAdapter.asRepeated().encodedSizeWithTag(2, conversationAddParticipantsResponseBody.failed_participants) + ProtoAdapter.INT32.encodedSizeWithTag(3, conversationAddParticipantsResponseBody.status);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, conversationAddParticipantsResponseBody.extra_info) + protoAdapter.encodedSizeWithTag(5, conversationAddParticipantsResponseBody.check_code) + protoAdapter2.encodedSizeWithTag(6, conversationAddParticipantsResponseBody.check_message);
            ProtoAdapter<SecUidPair> protoAdapter3 = SecUidPair.ADAPTER;
            return iEncodedSizeWithTag2 + protoAdapter3.asRepeated().encodedSizeWithTag(7, conversationAddParticipantsResponseBody.sec_success_participants) + protoAdapter3.asRepeated().encodedSizeWithTag(8, conversationAddParticipantsResponseBody.sec_failed_participants) + ConversationInfoV2.ADAPTER.encodedSizeWithTag(10, conversationAddParticipantsResponseBody.conversation) + protoAdapter.encodedSizeWithTag(11, conversationAddParticipantsResponseBody.NowLastConversationIndex) + this.BlockConversationWhiteList.encodedSizeWithTag(12, conversationAddParticipantsResponseBody.BlockConversationWhiteList) + this.ext.encodedSizeWithTag(13, conversationAddParticipantsResponseBody.ext) + conversationAddParticipantsResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ConversationAddParticipantsResponseBody conversationAddParticipantsResponseBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, conversationAddParticipantsResponseBody.success_participants);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, conversationAddParticipantsResponseBody.failed_participants);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, conversationAddParticipantsResponseBody.status);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 4, conversationAddParticipantsResponseBody.extra_info);
            protoAdapter.encodeWithTag(protoWriter, 5, conversationAddParticipantsResponseBody.check_code);
            protoAdapter2.encodeWithTag(protoWriter, 6, conversationAddParticipantsResponseBody.check_message);
            ProtoAdapter<SecUidPair> protoAdapter3 = SecUidPair.ADAPTER;
            protoAdapter3.asRepeated().encodeWithTag(protoWriter, 7, conversationAddParticipantsResponseBody.sec_success_participants);
            protoAdapter3.asRepeated().encodeWithTag(protoWriter, 8, conversationAddParticipantsResponseBody.sec_failed_participants);
            ConversationInfoV2.ADAPTER.encodeWithTag(protoWriter, 10, conversationAddParticipantsResponseBody.conversation);
            protoAdapter.encodeWithTag(protoWriter, 11, conversationAddParticipantsResponseBody.NowLastConversationIndex);
            this.BlockConversationWhiteList.encodeWithTag(protoWriter, 12, conversationAddParticipantsResponseBody.BlockConversationWhiteList);
            this.ext.encodeWithTag(protoWriter, 13, conversationAddParticipantsResponseBody.ext);
            protoWriter.writeBytes(conversationAddParticipantsResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ConversationAddParticipantsResponseBody, Builder> {
        public Long NowLastConversationIndex;
        public Long check_code;
        public String check_message;
        public ConversationInfoV2 conversation;
        public String extra_info;
        public Integer status;
        public List<Long> success_participants = Internal.newMutableList();
        public List<Long> failed_participants = Internal.newMutableList();
        public List<SecUidPair> sec_success_participants = Internal.newMutableList();
        public List<SecUidPair> sec_failed_participants = Internal.newMutableList();
        public Map<Long, Boolean> BlockConversationWhiteList = Internal.newMutableMap();
        public Map<String, String> ext = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public ConversationAddParticipantsResponseBody build() {
            return new ConversationAddParticipantsResponseBody(this.success_participants, this.failed_participants, this.status, this.extra_info, this.check_code, this.check_message, this.sec_success_participants, this.sec_failed_participants, this.conversation, this.NowLastConversationIndex, this.BlockConversationWhiteList, this.ext, buildUnknownFields());
        }

        public Builder NowLastConversationIndex(Long l) {
            this.NowLastConversationIndex = l;
            return this;
        }

        public Builder check_code(Long l) {
            this.check_code = l;
            return this;
        }

        public Builder check_message(String str) {
            this.check_message = str;
            return this;
        }

        public Builder conversation(ConversationInfoV2 conversationInfoV2) {
            this.conversation = conversationInfoV2;
            return this;
        }

        public Builder extra_info(String str) {
            this.extra_info = str;
            return this;
        }

        public Builder status(Integer num) {
            this.status = num;
            return this;
        }

        public Builder BlockConversationWhiteList(Map<Long, Boolean> map) {
            Internal.checkElementsNotNull(map);
            this.BlockConversationWhiteList = map;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }

        public Builder failed_participants(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.failed_participants = list;
            return this;
        }

        public Builder sec_failed_participants(List<SecUidPair> list) {
            Internal.checkElementsNotNull(list);
            this.sec_failed_participants = list;
            return this;
        }

        public Builder sec_success_participants(List<SecUidPair> list) {
            Internal.checkElementsNotNull(list);
            this.sec_success_participants = list;
            return this;
        }

        public Builder success_participants(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.success_participants = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.success_participants = Internal.copyOf("success_participants", this.success_participants);
        builder.failed_participants = Internal.copyOf("failed_participants", this.failed_participants);
        builder.status = this.status;
        builder.extra_info = this.extra_info;
        builder.check_code = this.check_code;
        builder.check_message = this.check_message;
        builder.sec_success_participants = Internal.copyOf("sec_success_participants", this.sec_success_participants);
        builder.sec_failed_participants = Internal.copyOf("sec_failed_participants", this.sec_failed_participants);
        builder.conversation = this.conversation;
        builder.NowLastConversationIndex = this.NowLastConversationIndex;
        builder.BlockConversationWhiteList = Internal.copyOf("BlockConversationWhiteList", this.BlockConversationWhiteList);
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode6 = ((((unknownFields().hashCode() * 37) + this.success_participants.hashCode()) * 37) + this.failed_participants.hashCode()) * 37;
            Integer num = this.status;
            int iHashCode7 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode6 + iHashCode) * 37;
            String str = this.extra_info;
            if (str != null) {
                iHashCode2 = str.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l = this.check_code;
            if (l != null) {
                iHashCode3 = l.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str2 = this.check_message;
            if (str2 != null) {
                iHashCode4 = str2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int iHashCode8 = (((((i4 + iHashCode4) * 37) + this.sec_success_participants.hashCode()) * 37) + this.sec_failed_participants.hashCode()) * 37;
            ConversationInfoV2 conversationInfoV2 = this.conversation;
            if (conversationInfoV2 != null) {
                iHashCode5 = conversationInfoV2.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i5 = (iHashCode8 + iHashCode5) * 37;
            Long l2 = this.NowLastConversationIndex;
            if (l2 != null) {
                iHashCode7 = l2.hashCode();
            }
            int iHashCode9 = ((((i5 + iHashCode7) * 37) + this.BlockConversationWhiteList.hashCode()) * 37) + this.ext.hashCode();
            this.hashCode = iHashCode9;
            return iHashCode9;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.success_participants.isEmpty()) {
            sb.append(", success_participants=");
            sb.append(this.success_participants);
        }
        if (!this.failed_participants.isEmpty()) {
            sb.append(", failed_participants=");
            sb.append(this.failed_participants);
        }
        if (this.status != null) {
            sb.append(", status=");
            sb.append(this.status);
        }
        if (this.extra_info != null) {
            sb.append(", extra_info=");
            sb.append(this.extra_info);
        }
        if (this.check_code != null) {
            sb.append(", check_code=");
            sb.append(this.check_code);
        }
        if (this.check_message != null) {
            sb.append(", check_message=");
            sb.append(this.check_message);
        }
        if (!this.sec_success_participants.isEmpty()) {
            sb.append(", sec_success_participants=");
            sb.append(this.sec_success_participants);
        }
        if (!this.sec_failed_participants.isEmpty()) {
            sb.append(", sec_failed_participants=");
            sb.append(this.sec_failed_participants);
        }
        if (this.conversation != null) {
            sb.append(", conversation=");
            sb.append(this.conversation);
        }
        if (this.NowLastConversationIndex != null) {
            sb.append(", NowLastConversationIndex=");
            sb.append(this.NowLastConversationIndex);
        }
        if (!this.BlockConversationWhiteList.isEmpty()) {
            sb.append(", BlockConversationWhiteList=");
            sb.append(this.BlockConversationWhiteList);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        sb.replace(0, 2, "ConversationAddParticipantsResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationAddParticipantsResponseBody)) {
            return false;
        }
        ConversationAddParticipantsResponseBody conversationAddParticipantsResponseBody = (ConversationAddParticipantsResponseBody) obj;
        if (unknownFields().equals(conversationAddParticipantsResponseBody.unknownFields()) && this.success_participants.equals(conversationAddParticipantsResponseBody.success_participants) && this.failed_participants.equals(conversationAddParticipantsResponseBody.failed_participants) && Internal.equals(this.status, conversationAddParticipantsResponseBody.status) && Internal.equals(this.extra_info, conversationAddParticipantsResponseBody.extra_info) && Internal.equals(this.check_code, conversationAddParticipantsResponseBody.check_code) && Internal.equals(this.check_message, conversationAddParticipantsResponseBody.check_message) && this.sec_success_participants.equals(conversationAddParticipantsResponseBody.sec_success_participants) && this.sec_failed_participants.equals(conversationAddParticipantsResponseBody.sec_failed_participants) && Internal.equals(this.conversation, conversationAddParticipantsResponseBody.conversation) && Internal.equals(this.NowLastConversationIndex, conversationAddParticipantsResponseBody.NowLastConversationIndex) && this.BlockConversationWhiteList.equals(conversationAddParticipantsResponseBody.BlockConversationWhiteList) && this.ext.equals(conversationAddParticipantsResponseBody.ext)) {
            return true;
        }
        return false;
    }

    public ConversationAddParticipantsResponseBody(List<Long> list, List<Long> list2, Integer num, String str, Long l, String str2, List<SecUidPair> list3, List<SecUidPair> list4, ConversationInfoV2 conversationInfoV2, Long l2, Map<Long, Boolean> map, Map<String, String> map2) {
        this(list, list2, num, str, l, str2, list3, list4, conversationInfoV2, l2, map, map2, ByteString.EMPTY);
    }

    public ConversationAddParticipantsResponseBody(List<Long> list, List<Long> list2, Integer num, String str, Long l, String str2, List<SecUidPair> list3, List<SecUidPair> list4, ConversationInfoV2 conversationInfoV2, Long l2, Map<Long, Boolean> map, Map<String, String> map2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.success_participants = Internal.immutableCopyOf("success_participants", list);
        this.failed_participants = Internal.immutableCopyOf("failed_participants", list2);
        this.status = num;
        this.extra_info = str;
        this.check_code = l;
        this.check_message = str2;
        this.sec_success_participants = Internal.immutableCopyOf("sec_success_participants", list3);
        this.sec_failed_participants = Internal.immutableCopyOf("sec_failed_participants", list4);
        this.conversation = conversationInfoV2;
        this.NowLastConversationIndex = l2;
        this.BlockConversationWhiteList = Internal.immutableCopyOf("BlockConversationWhiteList", map);
        this.ext = Internal.immutableCopyOf("ext", map2);
    }
}
