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
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class BatchUpdateConversationParticipantRequestBody extends Message<BatchUpdateConversationParticipantRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.MarkAction#ADAPTER", tag = 8)
    public final MarkAction action;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final Map<String, String> biz_ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean only_update_mass_member_info;

    @WireField(adapter = "com.bytedance.im.core.proto.Participant#ADAPTER", label = WireField.Label.REPEATED, tag = 9)
    public final List<Participant> participant_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 4)
    public final List<Long> participants;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer role;
    public static final ProtoAdapter<BatchUpdateConversationParticipantRequestBody> ADAPTER = new ProtoAdapter_BatchUpdateConversationParticipantRequestBody();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Integer DEFAULT_ROLE = 0;
    public static final Boolean DEFAULT_ONLY_UPDATE_MASS_MEMBER_INFO = Boolean.FALSE;
    public static final MarkAction DEFAULT_ACTION = MarkAction.ADD;

    public static final class Builder extends Message.Builder<BatchUpdateConversationParticipantRequestBody, Builder> {
        public MarkAction action;
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public Boolean only_update_mass_member_info;
        public Integer role;
        public List<Long> participants = Internal.newMutableList();
        public Map<String, String> biz_ext = Internal.newMutableMap();
        public List<Participant> participant_infos = Internal.newMutableList();
        public Map<String, String> ext = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public BatchUpdateConversationParticipantRequestBody build() {
            return new BatchUpdateConversationParticipantRequestBody(this.conversation_id, this.conversation_short_id, this.conversation_type, this.participants, this.role, this.biz_ext, this.only_update_mass_member_info, this.action, this.participant_infos, this.ext, buildUnknownFields());
        }

        public Builder action(MarkAction markAction) {
            this.action = markAction;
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

        public Builder only_update_mass_member_info(Boolean bool) {
            this.only_update_mass_member_info = bool;
            return this;
        }

        public Builder role(Integer num) {
            this.role = num;
            return this;
        }

        public Builder biz_ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.biz_ext = map;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }

        public Builder participant_infos(List<Participant> list) {
            Internal.checkElementsNotNull(list);
            this.participant_infos = list;
            return this;
        }

        public Builder participants(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.participants = list;
            return this;
        }
    }

    public static final class ProtoAdapter_BatchUpdateConversationParticipantRequestBody extends ProtoAdapter<BatchUpdateConversationParticipantRequestBody> {
        public final ProtoAdapter<Map<String, String>> biz_ext;
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_BatchUpdateConversationParticipantRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BatchUpdateConversationParticipantRequestBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.biz_ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BatchUpdateConversationParticipantRequestBody redact(BatchUpdateConversationParticipantRequestBody batchUpdateConversationParticipantRequestBody) {
            Builder builderNewBuilder = batchUpdateConversationParticipantRequestBody.newBuilder();
            Internal.redactElements(builderNewBuilder.participant_infos, Participant.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BatchUpdateConversationParticipantRequestBody batchUpdateConversationParticipantRequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, batchUpdateConversationParticipantRequestBody.conversation_id);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, batchUpdateConversationParticipantRequestBody.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(3, batchUpdateConversationParticipantRequestBody.conversation_type) + protoAdapter.asRepeated().encodedSizeWithTag(4, batchUpdateConversationParticipantRequestBody.participants) + protoAdapter2.encodedSizeWithTag(5, batchUpdateConversationParticipantRequestBody.role) + this.biz_ext.encodedSizeWithTag(6, batchUpdateConversationParticipantRequestBody.biz_ext) + ProtoAdapter.BOOL.encodedSizeWithTag(7, batchUpdateConversationParticipantRequestBody.only_update_mass_member_info) + MarkAction.ADAPTER.encodedSizeWithTag(8, batchUpdateConversationParticipantRequestBody.action) + Participant.ADAPTER.asRepeated().encodedSizeWithTag(9, batchUpdateConversationParticipantRequestBody.participant_infos) + this.ext.encodedSizeWithTag(10, batchUpdateConversationParticipantRequestBody.ext) + batchUpdateConversationParticipantRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BatchUpdateConversationParticipantRequestBody decode(ProtoReader protoReader) {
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
                            builder.participants.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.role(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.biz_ext.putAll(this.biz_ext.decode(protoReader));
                            break;
                        case 7:
                            builder.only_update_mass_member_info(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 8:
                            try {
                                builder.action(MarkAction.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.BatchUpdateConversationParticipantRequestBody$ProtoAdapter_BatchUpdateConversationParticipantRequestBody", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 9:
                            builder.participant_infos.add(Participant.ADAPTER.decode(protoReader));
                            break;
                        case 10:
                            builder.ext.putAll(this.ext.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, BatchUpdateConversationParticipantRequestBody batchUpdateConversationParticipantRequestBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, batchUpdateConversationParticipantRequestBody.conversation_id);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, batchUpdateConversationParticipantRequestBody.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 3, batchUpdateConversationParticipantRequestBody.conversation_type);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 4, batchUpdateConversationParticipantRequestBody.participants);
            protoAdapter2.encodeWithTag(protoWriter, 5, batchUpdateConversationParticipantRequestBody.role);
            this.biz_ext.encodeWithTag(protoWriter, 6, batchUpdateConversationParticipantRequestBody.biz_ext);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 7, batchUpdateConversationParticipantRequestBody.only_update_mass_member_info);
            MarkAction.ADAPTER.encodeWithTag(protoWriter, 8, batchUpdateConversationParticipantRequestBody.action);
            Participant.ADAPTER.asRepeated().encodeWithTag(protoWriter, 9, batchUpdateConversationParticipantRequestBody.participant_infos);
            this.ext.encodeWithTag(protoWriter, 10, batchUpdateConversationParticipantRequestBody.ext);
            protoWriter.writeBytes(batchUpdateConversationParticipantRequestBody.unknownFields());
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
            int iHashCode8 = (((i3 + iHashCode3) * 37) + this.participants.hashCode()) * 37;
            Integer num2 = this.role;
            if (num2 != null) {
                iHashCode4 = num2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int iHashCode9 = (((iHashCode8 + iHashCode4) * 37) + this.biz_ext.hashCode()) * 37;
            Boolean bool = this.only_update_mass_member_info;
            if (bool != null) {
                iHashCode5 = bool.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i4 = (iHashCode9 + iHashCode5) * 37;
            MarkAction markAction = this.action;
            if (markAction != null) {
                iHashCode7 = markAction.hashCode();
            }
            int iHashCode10 = ((((i4 + iHashCode7) * 37) + this.participant_infos.hashCode()) * 37) + this.ext.hashCode();
            this.hashCode = iHashCode10;
            return iHashCode10;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_short_id = this.conversation_short_id;
        builder.conversation_type = this.conversation_type;
        builder.participants = Internal.copyOf("participants", this.participants);
        builder.role = this.role;
        builder.biz_ext = Internal.copyOf("biz_ext", this.biz_ext);
        builder.only_update_mass_member_info = this.only_update_mass_member_info;
        builder.action = this.action;
        builder.participant_infos = Internal.copyOf("participant_infos", this.participant_infos);
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.addUnknownFields(unknownFields());
        return builder;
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
        if (!this.participants.isEmpty()) {
            sb.append(", participants=");
            sb.append(this.participants);
        }
        if (this.role != null) {
            sb.append(", role=");
            sb.append(this.role);
        }
        if (!this.biz_ext.isEmpty()) {
            sb.append(", biz_ext=");
            sb.append(this.biz_ext);
        }
        if (this.only_update_mass_member_info != null) {
            sb.append(", only_update_mass_member_info=");
            sb.append(this.only_update_mass_member_info);
        }
        if (this.action != null) {
            sb.append(", action=");
            sb.append(this.action);
        }
        if (!this.participant_infos.isEmpty()) {
            sb.append(", participant_infos=");
            sb.append(this.participant_infos);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        sb.replace(0, 2, "BatchUpdateConversationParticipantRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BatchUpdateConversationParticipantRequestBody)) {
            return false;
        }
        BatchUpdateConversationParticipantRequestBody batchUpdateConversationParticipantRequestBody = (BatchUpdateConversationParticipantRequestBody) obj;
        if (unknownFields().equals(batchUpdateConversationParticipantRequestBody.unknownFields()) && Internal.equals(this.conversation_id, batchUpdateConversationParticipantRequestBody.conversation_id) && Internal.equals(this.conversation_short_id, batchUpdateConversationParticipantRequestBody.conversation_short_id) && Internal.equals(this.conversation_type, batchUpdateConversationParticipantRequestBody.conversation_type) && this.participants.equals(batchUpdateConversationParticipantRequestBody.participants) && Internal.equals(this.role, batchUpdateConversationParticipantRequestBody.role) && this.biz_ext.equals(batchUpdateConversationParticipantRequestBody.biz_ext) && Internal.equals(this.only_update_mass_member_info, batchUpdateConversationParticipantRequestBody.only_update_mass_member_info) && Internal.equals(this.action, batchUpdateConversationParticipantRequestBody.action) && this.participant_infos.equals(batchUpdateConversationParticipantRequestBody.participant_infos) && this.ext.equals(batchUpdateConversationParticipantRequestBody.ext)) {
            return true;
        }
        return false;
    }

    public BatchUpdateConversationParticipantRequestBody(String str, Long l, Integer num, List<Long> list, Integer num2, Map<String, String> map, Boolean bool, MarkAction markAction, List<Participant> list2, Map<String, String> map2) {
        this(str, l, num, list, num2, map, bool, markAction, list2, map2, ByteString.EMPTY);
    }

    public BatchUpdateConversationParticipantRequestBody(String str, Long l, Integer num, List<Long> list, Integer num2, Map<String, String> map, Boolean bool, MarkAction markAction, List<Participant> list2, Map<String, String> map2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_short_id = l;
        this.conversation_type = num;
        this.participants = Internal.immutableCopyOf("participants", list);
        this.role = num2;
        this.biz_ext = Internal.immutableCopyOf("biz_ext", map);
        this.only_update_mass_member_info = bool;
        this.action = markAction;
        this.participant_infos = Internal.immutableCopyOf("participant_infos", list2);
        this.ext = Internal.immutableCopyOf("ext", map2);
    }
}
