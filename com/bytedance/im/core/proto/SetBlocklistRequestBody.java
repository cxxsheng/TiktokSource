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
import okio.ByteString;

/* loaded from: classes37.dex */
public final class SetBlocklistRequestBody extends Message<SetBlocklistRequestBody, Builder> {
    public static final ProtoAdapter<SetBlocklistRequestBody> ADAPTER = new ProtoAdapter_SetBlocklistRequestBody();
    public static final Boolean DEFAULT_BLOCK_TYPE;
    public static final Long DEFAULT_CONV_SHORT_ID;
    public static final ConversationType DEFAULT_CONV_TYPE;
    public static final Integer DEFAULT_CUSTOMED_CONV_TYPE;
    public static final Boolean DEFAULT_SET_BLOCK_LIST;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean block_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> blocklist;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String conv_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long conv_short_id;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationType#ADAPTER", tag = 4)
    public final ConversationType conv_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer customed_conv_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean set_block_list;

    public static final class ProtoAdapter_SetBlocklistRequestBody extends ProtoAdapter<SetBlocklistRequestBody> {
        public ProtoAdapter_SetBlocklistRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, SetBlocklistRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public SetBlocklistRequestBody redact(SetBlocklistRequestBody setBlocklistRequestBody) {
            Builder builderNewBuilder = setBlocklistRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SetBlocklistRequestBody setBlocklistRequestBody) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, setBlocklistRequestBody.set_block_list);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.asRepeated().encodedSizeWithTag(2, setBlocklistRequestBody.blocklist) + protoAdapter.encodedSizeWithTag(3, setBlocklistRequestBody.block_type) + ConversationType.ADAPTER.encodedSizeWithTag(4, setBlocklistRequestBody.conv_type) + protoAdapter2.encodedSizeWithTag(5, setBlocklistRequestBody.conv_short_id) + ProtoAdapter.STRING.encodedSizeWithTag(6, setBlocklistRequestBody.conv_id) + ProtoAdapter.INT32.encodedSizeWithTag(7, setBlocklistRequestBody.customed_conv_type) + setBlocklistRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SetBlocklistRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.set_block_list(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 2:
                            builder.blocklist.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.block_type(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 4:
                            try {
                                builder.conv_type(ConversationType.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.set33", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 5:
                            builder.conv_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.conv_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.customed_conv_type(ProtoAdapter.INT32.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, SetBlocklistRequestBody setBlocklistRequestBody) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            protoAdapter.encodeWithTag(protoWriter, 1, setBlocklistRequestBody.set_block_list);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.asRepeated().encodeWithTag(protoWriter, 2, setBlocklistRequestBody.blocklist);
            protoAdapter.encodeWithTag(protoWriter, 3, setBlocklistRequestBody.block_type);
            ConversationType.ADAPTER.encodeWithTag(protoWriter, 4, setBlocklistRequestBody.conv_type);
            protoAdapter2.encodeWithTag(protoWriter, 5, setBlocklistRequestBody.conv_short_id);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, setBlocklistRequestBody.conv_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 7, setBlocklistRequestBody.customed_conv_type);
            protoWriter.writeBytes(setBlocklistRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SetBlocklistRequestBody, Builder> {
        public Boolean block_type;
        public List<Long> blocklist = Internal.newMutableList();
        public String conv_id;
        public Long conv_short_id;
        public ConversationType conv_type;
        public Integer customed_conv_type;
        public Boolean set_block_list;

        @Override // com.squareup.wire.Message.Builder
        public SetBlocklistRequestBody build() {
            return new SetBlocklistRequestBody(this.set_block_list, this.blocklist, this.block_type, this.conv_type, this.conv_short_id, this.conv_id, this.customed_conv_type, buildUnknownFields());
        }

        public Builder block_type(Boolean bool) {
            this.block_type = bool;
            return this;
        }

        public Builder conv_id(String str) {
            this.conv_id = str;
            return this;
        }

        public Builder conv_short_id(Long l) {
            this.conv_short_id = l;
            return this;
        }

        public Builder conv_type(ConversationType conversationType) {
            this.conv_type = conversationType;
            return this;
        }

        public Builder customed_conv_type(Integer num) {
            this.customed_conv_type = num;
            return this;
        }

        public Builder set_block_list(Boolean bool) {
            this.set_block_list = bool;
            return this;
        }

        public Builder blocklist(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.blocklist = list;
            return this;
        }
    }

    static {
        Boolean bool = Boolean.FALSE;
        DEFAULT_SET_BLOCK_LIST = bool;
        DEFAULT_BLOCK_TYPE = bool;
        DEFAULT_CONV_TYPE = ConversationType.ONE_TO_ONE_CHAT;
        DEFAULT_CONV_SHORT_ID = 0L;
        DEFAULT_CUSTOMED_CONV_TYPE = 0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.set_block_list = this.set_block_list;
        builder.blocklist = Internal.copyOf("blocklist", this.blocklist);
        builder.block_type = this.block_type;
        builder.conv_type = this.conv_type;
        builder.conv_short_id = this.conv_short_id;
        builder.conv_id = this.conv_id;
        builder.customed_conv_type = this.customed_conv_type;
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
            Boolean bool = this.set_block_list;
            int iHashCode7 = 0;
            if (bool != null) {
                iHashCode = bool.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode8 = (((iHashCode6 + iHashCode) * 37) + this.blocklist.hashCode()) * 37;
            Boolean bool2 = this.block_type;
            if (bool2 != null) {
                iHashCode2 = bool2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i2 = (iHashCode8 + iHashCode2) * 37;
            ConversationType conversationType = this.conv_type;
            if (conversationType != null) {
                iHashCode3 = conversationType.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i3 = (i2 + iHashCode3) * 37;
            Long l = this.conv_short_id;
            if (l != null) {
                iHashCode4 = l.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i4 = (i3 + iHashCode4) * 37;
            String str = this.conv_id;
            if (str != null) {
                iHashCode5 = str.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i5 = (i4 + iHashCode5) * 37;
            Integer num = this.customed_conv_type;
            if (num != null) {
                iHashCode7 = num.hashCode();
            }
            int i6 = i5 + iHashCode7;
            this.hashCode = i6;
            return i6;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.set_block_list != null) {
            sb.append(", set_block_list=");
            sb.append(this.set_block_list);
        }
        if (!this.blocklist.isEmpty()) {
            sb.append(", blocklist=");
            sb.append(this.blocklist);
        }
        if (this.block_type != null) {
            sb.append(", block_type=");
            sb.append(this.block_type);
        }
        if (this.conv_type != null) {
            sb.append(", conv_type=");
            sb.append(this.conv_type);
        }
        if (this.conv_short_id != null) {
            sb.append(", conv_short_id=");
            sb.append(this.conv_short_id);
        }
        if (this.conv_id != null) {
            sb.append(", conv_id=");
            sb.append(this.conv_id);
        }
        if (this.customed_conv_type != null) {
            sb.append(", customed_conv_type=");
            sb.append(this.customed_conv_type);
        }
        sb.replace(0, 2, "SetBlocklistRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SetBlocklistRequestBody)) {
            return false;
        }
        SetBlocklistRequestBody setBlocklistRequestBody = (SetBlocklistRequestBody) obj;
        if (unknownFields().equals(setBlocklistRequestBody.unknownFields()) && Internal.equals(this.set_block_list, setBlocklistRequestBody.set_block_list) && this.blocklist.equals(setBlocklistRequestBody.blocklist) && Internal.equals(this.block_type, setBlocklistRequestBody.block_type) && Internal.equals(this.conv_type, setBlocklistRequestBody.conv_type) && Internal.equals(this.conv_short_id, setBlocklistRequestBody.conv_short_id) && Internal.equals(this.conv_id, setBlocklistRequestBody.conv_id) && Internal.equals(this.customed_conv_type, setBlocklistRequestBody.customed_conv_type)) {
            return true;
        }
        return false;
    }

    public SetBlocklistRequestBody(Boolean bool, List<Long> list, Boolean bool2, ConversationType conversationType, Long l, String str, Integer num) {
        this(bool, list, bool2, conversationType, l, str, num, ByteString.EMPTY);
    }

    public SetBlocklistRequestBody(Boolean bool, List<Long> list, Boolean bool2, ConversationType conversationType, Long l, String str, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.set_block_list = bool;
        this.blocklist = Internal.immutableCopyOf("blocklist", list);
        this.block_type = bool2;
        this.conv_type = conversationType;
        this.conv_short_id = l;
        this.conv_id = str;
        this.customed_conv_type = num;
    }
}
