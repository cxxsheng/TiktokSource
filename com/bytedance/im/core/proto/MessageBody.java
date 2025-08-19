package com.bytedance.im.core.proto;

import androidx.core.view.MotionEventCompat;
import com.bytedance.im.core.internal.utils.Exclude;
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
public final class MessageBody extends Message<MessageBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = MotionEventCompat.AXIS_BRAKE)
    public final Long cmd_message_chain_v2_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long cmd_message_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    @Exclude
    public final String content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final Map<String, String> ext;

    @WireField(adapter = "com.bytedance.im.core.proto.ExtData#ADAPTER", label = WireField.Label.REPEATED, tag = MotionEventCompat.AXIS_GAS)
    public final List<ExtData> ext_data;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long index_in_conversation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 19)
    public final Long index_in_conversation_v1;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = MotionEventCompat.AXIS_LTRIGGER)
    public final Long index_in_conversation_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer message_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long order_in_conversation;

    @WireField(adapter = "com.bytedance.im.core.proto.PropertyItemList#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final Map<String, PropertyItemList> property_list;

    @WireField(adapter = "com.bytedance.im.core.proto.ReferenceInfo#ADAPTER", tag = 18)
    public final ReferenceInfo reference_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String sec_sender;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long sender;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long server_message_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long sub_conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final Map<String, String> user_profile;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long version;
    public static final ProtoAdapter<MessageBody> ADAPTER = new ProtoAdapter_MessageBody();
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_SERVER_MESSAGE_ID = 0L;
    public static final Long DEFAULT_INDEX_IN_CONVERSATION = 0L;
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_MESSAGE_TYPE = 0;
    public static final Long DEFAULT_SENDER = 0L;
    public static final Long DEFAULT_CREATE_TIME = 0L;
    public static final Long DEFAULT_VERSION = 0L;
    public static final Integer DEFAULT_STATUS = 0;
    public static final Long DEFAULT_ORDER_IN_CONVERSATION = 0L;
    public static final Long DEFAULT_INDEX_IN_CONVERSATION_V2 = 0L;
    public static final Long DEFAULT_INDEX_IN_CONVERSATION_V1 = 0L;
    public static final Long DEFAULT_SUB_CONVERSATION_SHORT_ID = 0L;
    public static final Long DEFAULT_CMD_MESSAGE_INDEX = 0L;
    public static final Long DEFAULT_CMD_MESSAGE_CHAIN_V2_INDEX = 0L;

    public static final class ProtoAdapter_MessageBody extends ProtoAdapter<MessageBody> {
        public final ProtoAdapter<Map<String, String>> ext;
        public final ProtoAdapter<Map<String, PropertyItemList>> property_list;
        public final ProtoAdapter<Map<String, String>> user_profile;

        public ProtoAdapter_MessageBody() {
            super(FieldEncoding.LENGTH_DELIMITED, MessageBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
            this.property_list = ProtoAdapter.newMapAdapter(protoAdapter, PropertyItemList.ADAPTER);
            this.user_profile = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MessageBody redact(MessageBody messageBody) {
            Builder builderNewBuilder = messageBody.newBuilder();
            Internal.redactElements(builderNewBuilder.property_list, PropertyItemList.ADAPTER);
            ReferenceInfo referenceInfo = builderNewBuilder.reference_info;
            if (referenceInfo != null) {
                builderNewBuilder.reference_info = ReferenceInfo.ADAPTER.redact(referenceInfo);
            }
            Internal.redactElements(builderNewBuilder.ext_data, ExtData.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MessageBody messageBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, messageBody.conversation_id);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, messageBody.conversation_type);
            ProtoAdapter<Long> protoAdapter3 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(3, messageBody.server_message_id) + protoAdapter3.encodedSizeWithTag(4, messageBody.index_in_conversation) + protoAdapter3.encodedSizeWithTag(5, messageBody.conversation_short_id) + protoAdapter2.encodedSizeWithTag(6, messageBody.message_type) + protoAdapter3.encodedSizeWithTag(7, messageBody.sender) + protoAdapter.encodedSizeWithTag(8, messageBody.content) + this.ext.encodedSizeWithTag(9, messageBody.ext) + protoAdapter3.encodedSizeWithTag(10, messageBody.create_time) + protoAdapter3.encodedSizeWithTag(11, messageBody.version) + protoAdapter2.encodedSizeWithTag(12, messageBody.status) + protoAdapter3.encodedSizeWithTag(13, messageBody.order_in_conversation) + protoAdapter.encodedSizeWithTag(14, messageBody.sec_sender) + this.property_list.encodedSizeWithTag(15, messageBody.property_list) + this.user_profile.encodedSizeWithTag(16, messageBody.user_profile) + protoAdapter3.encodedSizeWithTag(17, messageBody.index_in_conversation_v2) + ReferenceInfo.ADAPTER.encodedSizeWithTag(18, messageBody.reference_info) + protoAdapter3.encodedSizeWithTag(19, messageBody.index_in_conversation_v1) + protoAdapter3.encodedSizeWithTag(20, messageBody.sub_conversation_short_id) + protoAdapter3.encodedSizeWithTag(21, messageBody.cmd_message_index) + ExtData.ADAPTER.asRepeated().encodedSizeWithTag(22, messageBody.ext_data) + protoAdapter3.encodedSizeWithTag(23, messageBody.cmd_message_chain_v2_index) + messageBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MessageBody decode(ProtoReader protoReader) {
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
                            builder.server_message_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.index_in_conversation(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.message_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.sender(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 8:
                            builder.content(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.ext.putAll(this.ext.decode(protoReader));
                            break;
                        case 10:
                            builder.create_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 11:
                            builder.version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 12:
                            builder.status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 13:
                            builder.order_in_conversation(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 14:
                            builder.sec_sender(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 15:
                            builder.property_list.putAll(this.property_list.decode(protoReader));
                            break;
                        case 16:
                            builder.user_profile.putAll(this.user_profile.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                            builder.index_in_conversation_v2(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 18:
                            builder.reference_info(ReferenceInfo.ADAPTER.decode(protoReader));
                            break;
                        case 19:
                            builder.index_in_conversation_v1(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 20:
                            builder.sub_conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 21:
                            builder.cmd_message_index(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GAS /* 22 */:
                            builder.ext_data.add(ExtData.ADAPTER.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_BRAKE /* 23 */:
                            builder.cmd_message_chain_v2_index(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, MessageBody messageBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, messageBody.conversation_id);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 2, messageBody.conversation_type);
            ProtoAdapter<Long> protoAdapter3 = ProtoAdapter.INT64;
            protoAdapter3.encodeWithTag(protoWriter, 3, messageBody.server_message_id);
            protoAdapter3.encodeWithTag(protoWriter, 4, messageBody.index_in_conversation);
            protoAdapter3.encodeWithTag(protoWriter, 5, messageBody.conversation_short_id);
            protoAdapter2.encodeWithTag(protoWriter, 6, messageBody.message_type);
            protoAdapter3.encodeWithTag(protoWriter, 7, messageBody.sender);
            protoAdapter.encodeWithTag(protoWriter, 8, messageBody.content);
            this.ext.encodeWithTag(protoWriter, 9, messageBody.ext);
            protoAdapter3.encodeWithTag(protoWriter, 10, messageBody.create_time);
            protoAdapter3.encodeWithTag(protoWriter, 11, messageBody.version);
            protoAdapter2.encodeWithTag(protoWriter, 12, messageBody.status);
            protoAdapter3.encodeWithTag(protoWriter, 13, messageBody.order_in_conversation);
            protoAdapter.encodeWithTag(protoWriter, 14, messageBody.sec_sender);
            this.property_list.encodeWithTag(protoWriter, 15, messageBody.property_list);
            this.user_profile.encodeWithTag(protoWriter, 16, messageBody.user_profile);
            protoAdapter3.encodeWithTag(protoWriter, 17, messageBody.index_in_conversation_v2);
            ReferenceInfo.ADAPTER.encodeWithTag(protoWriter, 18, messageBody.reference_info);
            protoAdapter3.encodeWithTag(protoWriter, 19, messageBody.index_in_conversation_v1);
            protoAdapter3.encodeWithTag(protoWriter, 20, messageBody.sub_conversation_short_id);
            protoAdapter3.encodeWithTag(protoWriter, 21, messageBody.cmd_message_index);
            ExtData.ADAPTER.asRepeated().encodeWithTag(protoWriter, 22, messageBody.ext_data);
            protoAdapter3.encodeWithTag(protoWriter, 23, messageBody.cmd_message_chain_v2_index);
            protoWriter.writeBytes(messageBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MessageBody, Builder> {
        public Long cmd_message_chain_v2_index;
        public Long cmd_message_index;
        public String content;
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public Long create_time;
        public Long index_in_conversation;
        public Long index_in_conversation_v1;
        public Long index_in_conversation_v2;
        public Integer message_type;
        public Long order_in_conversation;
        public ReferenceInfo reference_info;
        public String sec_sender;
        public Long sender;
        public Long server_message_id;
        public Integer status;
        public Long sub_conversation_short_id;
        public Long version;
        public Map<String, String> ext = Internal.newMutableMap();
        public Map<String, PropertyItemList> property_list = Internal.newMutableMap();
        public Map<String, String> user_profile = Internal.newMutableMap();
        public List<ExtData> ext_data = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public MessageBody build() {
            return new MessageBody(this.conversation_id, this.conversation_type, this.server_message_id, this.index_in_conversation, this.conversation_short_id, this.message_type, this.sender, this.content, this.ext, this.create_time, this.version, this.status, this.order_in_conversation, this.sec_sender, this.property_list, this.user_profile, this.index_in_conversation_v2, this.reference_info, this.index_in_conversation_v1, this.sub_conversation_short_id, this.cmd_message_index, this.ext_data, this.cmd_message_chain_v2_index, buildUnknownFields());
        }

        public Builder cmd_message_chain_v2_index(Long l) {
            this.cmd_message_chain_v2_index = l;
            return this;
        }

        public Builder cmd_message_index(Long l) {
            this.cmd_message_index = l;
            return this;
        }

        public Builder content(String str) {
            this.content = str;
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

        public Builder create_time(Long l) {
            this.create_time = l;
            return this;
        }

        public Builder index_in_conversation(Long l) {
            this.index_in_conversation = l;
            return this;
        }

        public Builder index_in_conversation_v1(Long l) {
            this.index_in_conversation_v1 = l;
            return this;
        }

        public Builder index_in_conversation_v2(Long l) {
            this.index_in_conversation_v2 = l;
            return this;
        }

        public Builder message_type(Integer num) {
            this.message_type = num;
            return this;
        }

        public Builder order_in_conversation(Long l) {
            this.order_in_conversation = l;
            return this;
        }

        public Builder reference_info(ReferenceInfo referenceInfo) {
            this.reference_info = referenceInfo;
            return this;
        }

        public Builder sec_sender(String str) {
            this.sec_sender = str;
            return this;
        }

        public Builder sender(Long l) {
            this.sender = l;
            return this;
        }

        public Builder server_message_id(Long l) {
            this.server_message_id = l;
            return this;
        }

        public Builder status(Integer num) {
            this.status = num;
            return this;
        }

        public Builder sub_conversation_short_id(Long l) {
            this.sub_conversation_short_id = l;
            return this;
        }

        public Builder version(Long l) {
            this.version = l;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }

        public Builder ext_data(List<ExtData> list) {
            Internal.checkElementsNotNull(list);
            this.ext_data = list;
            return this;
        }

        public Builder property_list(Map<String, PropertyItemList> map) {
            Internal.checkElementsNotNull(map);
            this.property_list = map;
            return this;
        }

        public Builder user_profile(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.user_profile = map;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_type = this.conversation_type;
        builder.server_message_id = this.server_message_id;
        builder.index_in_conversation = this.index_in_conversation;
        builder.conversation_short_id = this.conversation_short_id;
        builder.message_type = this.message_type;
        builder.sender = this.sender;
        builder.content = this.content;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.create_time = this.create_time;
        builder.version = this.version;
        builder.status = this.status;
        builder.order_in_conversation = this.order_in_conversation;
        builder.sec_sender = this.sec_sender;
        builder.property_list = Internal.copyOf("property_list", this.property_list);
        builder.user_profile = Internal.copyOf("user_profile", this.user_profile);
        builder.index_in_conversation_v2 = this.index_in_conversation_v2;
        builder.reference_info = this.reference_info;
        builder.index_in_conversation_v1 = this.index_in_conversation_v1;
        builder.sub_conversation_short_id = this.sub_conversation_short_id;
        builder.cmd_message_index = this.cmd_message_index;
        builder.ext_data = Internal.copyOf("ext_data", this.ext_data);
        builder.cmd_message_chain_v2_index = this.cmd_message_chain_v2_index;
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
        int iHashCode16;
        int iHashCode17;
        int iHashCode18;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode19 = unknownFields().hashCode() * 37;
            String str = this.conversation_id;
            int iHashCode20 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode19 + iHashCode) * 37;
            Integer num = this.conversation_type;
            if (num != null) {
                iHashCode2 = num.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l = this.server_message_id;
            if (l != null) {
                iHashCode3 = l.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Long l2 = this.index_in_conversation;
            if (l2 != null) {
                iHashCode4 = l2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Long l3 = this.conversation_short_id;
            if (l3 != null) {
                iHashCode5 = l3.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Integer num2 = this.message_type;
            if (num2 != null) {
                iHashCode6 = num2.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            Long l4 = this.sender;
            if (l4 != null) {
                iHashCode7 = l4.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            String str2 = this.content;
            if (str2 != null) {
                iHashCode8 = str2.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int iHashCode21 = (((i8 + iHashCode8) * 37) + this.ext.hashCode()) * 37;
            Long l5 = this.create_time;
            if (l5 != null) {
                iHashCode9 = l5.hashCode();
            } else {
                iHashCode9 = 0;
            }
            int i9 = (iHashCode21 + iHashCode9) * 37;
            Long l6 = this.version;
            if (l6 != null) {
                iHashCode10 = l6.hashCode();
            } else {
                iHashCode10 = 0;
            }
            int i10 = (i9 + iHashCode10) * 37;
            Integer num3 = this.status;
            if (num3 != null) {
                iHashCode11 = num3.hashCode();
            } else {
                iHashCode11 = 0;
            }
            int i11 = (i10 + iHashCode11) * 37;
            Long l7 = this.order_in_conversation;
            if (l7 != null) {
                iHashCode12 = l7.hashCode();
            } else {
                iHashCode12 = 0;
            }
            int i12 = (i11 + iHashCode12) * 37;
            String str3 = this.sec_sender;
            if (str3 != null) {
                iHashCode13 = str3.hashCode();
            } else {
                iHashCode13 = 0;
            }
            int iHashCode22 = (((((i12 + iHashCode13) * 37) + this.property_list.hashCode()) * 37) + this.user_profile.hashCode()) * 37;
            Long l8 = this.index_in_conversation_v2;
            if (l8 != null) {
                iHashCode14 = l8.hashCode();
            } else {
                iHashCode14 = 0;
            }
            int i13 = (iHashCode22 + iHashCode14) * 37;
            ReferenceInfo referenceInfo = this.reference_info;
            if (referenceInfo != null) {
                iHashCode15 = referenceInfo.hashCode();
            } else {
                iHashCode15 = 0;
            }
            int i14 = (i13 + iHashCode15) * 37;
            Long l9 = this.index_in_conversation_v1;
            if (l9 != null) {
                iHashCode16 = l9.hashCode();
            } else {
                iHashCode16 = 0;
            }
            int i15 = (i14 + iHashCode16) * 37;
            Long l10 = this.sub_conversation_short_id;
            if (l10 != null) {
                iHashCode17 = l10.hashCode();
            } else {
                iHashCode17 = 0;
            }
            int i16 = (i15 + iHashCode17) * 37;
            Long l11 = this.cmd_message_index;
            if (l11 != null) {
                iHashCode18 = l11.hashCode();
            } else {
                iHashCode18 = 0;
            }
            int iHashCode23 = (((i16 + iHashCode18) * 37) + this.ext_data.hashCode()) * 37;
            Long l12 = this.cmd_message_chain_v2_index;
            if (l12 != null) {
                iHashCode20 = l12.hashCode();
            }
            int i17 = iHashCode23 + iHashCode20;
            this.hashCode = i17;
            return i17;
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
        if (this.server_message_id != null) {
            sb.append(", server_message_id=");
            sb.append(this.server_message_id);
        }
        if (this.index_in_conversation != null) {
            sb.append(", index_in_conversation=");
            sb.append(this.index_in_conversation);
        }
        if (this.conversation_short_id != null) {
            sb.append(", conversation_short_id=");
            sb.append(this.conversation_short_id);
        }
        if (this.message_type != null) {
            sb.append(", message_type=");
            sb.append(this.message_type);
        }
        if (this.sender != null) {
            sb.append(", sender=");
            sb.append(this.sender);
        }
        if (this.content != null) {
            sb.append(", content=");
            sb.append(this.content);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        if (this.create_time != null) {
            sb.append(", create_time=");
            sb.append(this.create_time);
        }
        if (this.version != null) {
            sb.append(", version=");
            sb.append(this.version);
        }
        if (this.status != null) {
            sb.append(", status=");
            sb.append(this.status);
        }
        if (this.order_in_conversation != null) {
            sb.append(", order_in_conversation=");
            sb.append(this.order_in_conversation);
        }
        if (this.sec_sender != null) {
            sb.append(", sec_sender=");
            sb.append(this.sec_sender);
        }
        if (!this.property_list.isEmpty()) {
            sb.append(", property_list=");
            sb.append(this.property_list);
        }
        if (!this.user_profile.isEmpty()) {
            sb.append(", user_profile=");
            sb.append(this.user_profile);
        }
        if (this.index_in_conversation_v2 != null) {
            sb.append(", index_in_conversation_v2=");
            sb.append(this.index_in_conversation_v2);
        }
        if (this.reference_info != null) {
            sb.append(", reference_info=");
            sb.append(this.reference_info);
        }
        if (this.index_in_conversation_v1 != null) {
            sb.append(", index_in_conversation_v1=");
            sb.append(this.index_in_conversation_v1);
        }
        if (this.sub_conversation_short_id != null) {
            sb.append(", sub_conversation_short_id=");
            sb.append(this.sub_conversation_short_id);
        }
        if (this.cmd_message_index != null) {
            sb.append(", cmd_message_index=");
            sb.append(this.cmd_message_index);
        }
        if (!this.ext_data.isEmpty()) {
            sb.append(", ext_data=");
            sb.append(this.ext_data);
        }
        if (this.cmd_message_chain_v2_index != null) {
            sb.append(", cmd_message_chain_v2_index=");
            sb.append(this.cmd_message_chain_v2_index);
        }
        sb.replace(0, 2, "MessageBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MessageBody)) {
            return false;
        }
        MessageBody messageBody = (MessageBody) obj;
        if (unknownFields().equals(messageBody.unknownFields()) && Internal.equals(this.conversation_id, messageBody.conversation_id) && Internal.equals(this.conversation_type, messageBody.conversation_type) && Internal.equals(this.server_message_id, messageBody.server_message_id) && Internal.equals(this.index_in_conversation, messageBody.index_in_conversation) && Internal.equals(this.conversation_short_id, messageBody.conversation_short_id) && Internal.equals(this.message_type, messageBody.message_type) && Internal.equals(this.sender, messageBody.sender) && Internal.equals(this.content, messageBody.content) && this.ext.equals(messageBody.ext) && Internal.equals(this.create_time, messageBody.create_time) && Internal.equals(this.version, messageBody.version) && Internal.equals(this.status, messageBody.status) && Internal.equals(this.order_in_conversation, messageBody.order_in_conversation) && Internal.equals(this.sec_sender, messageBody.sec_sender) && this.property_list.equals(messageBody.property_list) && this.user_profile.equals(messageBody.user_profile) && Internal.equals(this.index_in_conversation_v2, messageBody.index_in_conversation_v2) && Internal.equals(this.reference_info, messageBody.reference_info) && Internal.equals(this.index_in_conversation_v1, messageBody.index_in_conversation_v1) && Internal.equals(this.sub_conversation_short_id, messageBody.sub_conversation_short_id) && Internal.equals(this.cmd_message_index, messageBody.cmd_message_index) && this.ext_data.equals(messageBody.ext_data) && Internal.equals(this.cmd_message_chain_v2_index, messageBody.cmd_message_chain_v2_index)) {
            return true;
        }
        return false;
    }

    public MessageBody(String str, Integer num, Long l, Long l2, Long l3, Integer num2, Long l4, String str2, Map<String, String> map, Long l5, Long l6, Integer num3, Long l7, String str3, Map<String, PropertyItemList> map2, Map<String, String> map3, Long l8, ReferenceInfo referenceInfo, Long l9, Long l10, Long l11, List<ExtData> list, Long l12) {
        this(str, num, l, l2, l3, num2, l4, str2, map, l5, l6, num3, l7, str3, map2, map3, l8, referenceInfo, l9, l10, l11, list, l12, ByteString.EMPTY);
    }

    public MessageBody(String str, Integer num, Long l, Long l2, Long l3, Integer num2, Long l4, String str2, Map<String, String> map, Long l5, Long l6, Integer num3, Long l7, String str3, Map<String, PropertyItemList> map2, Map<String, String> map3, Long l8, ReferenceInfo referenceInfo, Long l9, Long l10, Long l11, List<ExtData> list, Long l12, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_type = num;
        this.server_message_id = l;
        this.index_in_conversation = l2;
        this.conversation_short_id = l3;
        this.message_type = num2;
        this.sender = l4;
        this.content = str2;
        this.ext = Internal.immutableCopyOf("ext", map);
        this.create_time = l5;
        this.version = l6;
        this.status = num3;
        this.order_in_conversation = l7;
        this.sec_sender = str3;
        this.property_list = Internal.immutableCopyOf("property_list", map2);
        this.user_profile = Internal.immutableCopyOf("user_profile", map3);
        this.index_in_conversation_v2 = l8;
        this.reference_info = referenceInfo;
        this.index_in_conversation_v1 = l9;
        this.sub_conversation_short_id = l10;
        this.cmd_message_index = l11;
        this.ext_data = Internal.immutableCopyOf("ext_data", list);
        this.cmd_message_chain_v2_index = l12;
    }
}
