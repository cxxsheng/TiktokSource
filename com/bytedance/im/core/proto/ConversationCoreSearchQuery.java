package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ConversationCoreSearchQuery extends Message<ConversationCoreSearchQuery, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String conv_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long conv_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String conv_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long creat_end_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long creat_start_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 7)
    public final List<String> ext_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long owner_id;
    public static final ProtoAdapter<ConversationCoreSearchQuery> ADAPTER = new ProtoAdapter_ConversationCoreSearchQuery();
    public static final Long DEFAULT_CONV_SHORT_ID = 0L;
    public static final Long DEFAULT_CREAT_START_TIME = 0L;
    public static final Long DEFAULT_CREAT_END_TIME = 0L;
    public static final Long DEFAULT_OWNER_ID = 0L;

    public static final class ProtoAdapter_ConversationCoreSearchQuery extends ProtoAdapter<ConversationCoreSearchQuery> {
        public ProtoAdapter_ConversationCoreSearchQuery() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationCoreSearchQuery.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationCoreSearchQuery redact(ConversationCoreSearchQuery conversationCoreSearchQuery) {
            Builder builderNewBuilder = conversationCoreSearchQuery.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationCoreSearchQuery conversationCoreSearchQuery) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, conversationCoreSearchQuery.conv_short_id);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, conversationCoreSearchQuery.conv_name) + protoAdapter2.encodedSizeWithTag(3, conversationCoreSearchQuery.conv_status) + protoAdapter.encodedSizeWithTag(4, conversationCoreSearchQuery.creat_start_time) + protoAdapter.encodedSizeWithTag(5, conversationCoreSearchQuery.creat_end_time) + protoAdapter.encodedSizeWithTag(6, conversationCoreSearchQuery.owner_id) + protoAdapter2.asRepeated().encodedSizeWithTag(7, conversationCoreSearchQuery.ext_list) + conversationCoreSearchQuery.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationCoreSearchQuery decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.conv_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.conv_name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.conv_status(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.creat_start_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.creat_end_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.owner_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.ext_list.add(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ConversationCoreSearchQuery conversationCoreSearchQuery) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, conversationCoreSearchQuery.conv_short_id);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 2, conversationCoreSearchQuery.conv_name);
            protoAdapter2.encodeWithTag(protoWriter, 3, conversationCoreSearchQuery.conv_status);
            protoAdapter.encodeWithTag(protoWriter, 4, conversationCoreSearchQuery.creat_start_time);
            protoAdapter.encodeWithTag(protoWriter, 5, conversationCoreSearchQuery.creat_end_time);
            protoAdapter.encodeWithTag(protoWriter, 6, conversationCoreSearchQuery.owner_id);
            protoAdapter2.asRepeated().encodeWithTag(protoWriter, 7, conversationCoreSearchQuery.ext_list);
            protoWriter.writeBytes(conversationCoreSearchQuery.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ConversationCoreSearchQuery, Builder> {
        public String conv_name;
        public Long conv_short_id;
        public String conv_status;
        public Long creat_end_time;
        public Long creat_start_time;
        public List<String> ext_list = Internal.newMutableList();
        public Long owner_id;

        @Override // com.squareup.wire.Message.Builder
        public ConversationCoreSearchQuery build() {
            return new ConversationCoreSearchQuery(this.conv_short_id, this.conv_name, this.conv_status, this.creat_start_time, this.creat_end_time, this.owner_id, this.ext_list, buildUnknownFields());
        }

        public Builder conv_name(String str) {
            this.conv_name = str;
            return this;
        }

        public Builder conv_short_id(Long l) {
            this.conv_short_id = l;
            return this;
        }

        public Builder conv_status(String str) {
            this.conv_status = str;
            return this;
        }

        public Builder creat_end_time(Long l) {
            this.creat_end_time = l;
            return this;
        }

        public Builder creat_start_time(Long l) {
            this.creat_start_time = l;
            return this;
        }

        public Builder owner_id(Long l) {
            this.owner_id = l;
            return this;
        }

        public Builder ext_list(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.ext_list = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conv_short_id = this.conv_short_id;
        builder.conv_name = this.conv_name;
        builder.conv_status = this.conv_status;
        builder.creat_start_time = this.creat_start_time;
        builder.creat_end_time = this.creat_end_time;
        builder.owner_id = this.owner_id;
        builder.ext_list = Internal.copyOf("ext_list", this.ext_list);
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
            int iHashCode6 = unknownFields().hashCode() * 37;
            Long l = this.conv_short_id;
            int iHashCode7 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode6 + iHashCode) * 37;
            String str = this.conv_name;
            if (str != null) {
                iHashCode2 = str.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            String str2 = this.conv_status;
            if (str2 != null) {
                iHashCode3 = str2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Long l2 = this.creat_start_time;
            if (l2 != null) {
                iHashCode4 = l2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Long l3 = this.creat_end_time;
            if (l3 != null) {
                iHashCode5 = l3.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Long l4 = this.owner_id;
            if (l4 != null) {
                iHashCode7 = l4.hashCode();
            }
            int iHashCode8 = ((i6 + iHashCode7) * 37) + this.ext_list.hashCode();
            this.hashCode = iHashCode8;
            return iHashCode8;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.conv_short_id != null) {
            sb.append(", conv_short_id=");
            sb.append(this.conv_short_id);
        }
        if (this.conv_name != null) {
            sb.append(", conv_name=");
            sb.append(this.conv_name);
        }
        if (this.conv_status != null) {
            sb.append(", conv_status=");
            sb.append(this.conv_status);
        }
        if (this.creat_start_time != null) {
            sb.append(", creat_start_time=");
            sb.append(this.creat_start_time);
        }
        if (this.creat_end_time != null) {
            sb.append(", creat_end_time=");
            sb.append(this.creat_end_time);
        }
        if (this.owner_id != null) {
            sb.append(", owner_id=");
            sb.append(this.owner_id);
        }
        if (!this.ext_list.isEmpty()) {
            sb.append(", ext_list=");
            sb.append(this.ext_list);
        }
        sb.replace(0, 2, "ConversationCoreSearchQuery{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationCoreSearchQuery)) {
            return false;
        }
        ConversationCoreSearchQuery conversationCoreSearchQuery = (ConversationCoreSearchQuery) obj;
        if (unknownFields().equals(conversationCoreSearchQuery.unknownFields()) && Internal.equals(this.conv_short_id, conversationCoreSearchQuery.conv_short_id) && Internal.equals(this.conv_name, conversationCoreSearchQuery.conv_name) && Internal.equals(this.conv_status, conversationCoreSearchQuery.conv_status) && Internal.equals(this.creat_start_time, conversationCoreSearchQuery.creat_start_time) && Internal.equals(this.creat_end_time, conversationCoreSearchQuery.creat_end_time) && Internal.equals(this.owner_id, conversationCoreSearchQuery.owner_id) && this.ext_list.equals(conversationCoreSearchQuery.ext_list)) {
            return true;
        }
        return false;
    }

    public ConversationCoreSearchQuery(Long l, String str, String str2, Long l2, Long l3, Long l4, List<String> list) {
        this(l, str, str2, l2, l3, l4, list, ByteString.EMPTY);
    }

    public ConversationCoreSearchQuery(Long l, String str, String str2, Long l2, Long l3, Long l4, List<String> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conv_short_id = l;
        this.conv_name = str;
        this.conv_status = str2;
        this.creat_start_time = l2;
        this.creat_end_time = l3;
        this.owner_id = l4;
        this.ext_list = Internal.immutableCopyOf("ext_list", list);
    }
}
