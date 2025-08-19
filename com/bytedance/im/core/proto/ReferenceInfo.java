package com.bytedance.im.core.proto;

import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.utils.Exclude;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.HashMap;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ReferenceInfo extends AndroidMessage<ReferenceInfo, Builder> {
    public static final ProtoAdapter<ReferenceInfo> ADAPTER;
    public static final Parcelable.Creator<ReferenceInfo> CREATOR;
    public static final Long DEFAULT_REFERENCED_MESSAGE_ID;
    public static final MessageStatus DEFAULT_REFERENCED_MESSAGE_STATUS;
    public static final Long DEFAULT_REF_MESSAGE_TYPE;
    public static final Long DEFAULT_REF_MSG_INDEX_IN_CONV_V1;
    public static final Long DEFAULT_REF_MSG_INDEX_IN_CONV_V2;
    public static final Integer DEFAULT_REF_MSG_INVISIBLE_IN_MR_CONTENT_SHARE;
    public static final Long DEFAULT_ROOT_MESSAGE_CONV_INDEX;
    public static final Long DEFAULT_ROOT_MESSAGE_ID;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    @Exclude
    public final String hint;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 3)
    public final Long ref_message_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long ref_msg_index_in_conv_v1;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long ref_msg_index_in_conv_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer ref_msg_invisible_in_mr_content_share;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long referenced_message_id;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageStatus#ADAPTER", label = WireField.Label.REQUIRED, tag = 4)
    public final MessageStatus referenced_message_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long root_message_conv_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long root_message_id;

    public static final class ProtoAdapter_ReferenceInfo extends ProtoAdapter<ReferenceInfo> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_ReferenceInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ReferenceInfo.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ReferenceInfo redact(ReferenceInfo referenceInfo) {
            Builder builderNewBuilder = referenceInfo.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ReferenceInfo referenceInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, referenceInfo.referenced_message_id) + ProtoAdapter.STRING.encodedSizeWithTag(2, referenceInfo.hint) + protoAdapter.encodedSizeWithTag(3, referenceInfo.ref_message_type) + MessageStatus.ADAPTER.encodedSizeWithTag(4, referenceInfo.referenced_message_status) + protoAdapter.encodedSizeWithTag(5, referenceInfo.root_message_id) + protoAdapter.encodedSizeWithTag(6, referenceInfo.root_message_conv_index) + this.ext.encodedSizeWithTag(7, referenceInfo.ext) + protoAdapter.encodedSizeWithTag(8, referenceInfo.ref_msg_index_in_conv_v1) + protoAdapter.encodedSizeWithTag(9, referenceInfo.ref_msg_index_in_conv_v2) + ProtoAdapter.INT32.encodedSizeWithTag(10, referenceInfo.ref_msg_invisible_in_mr_content_share) + referenceInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ReferenceInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.referenced_message_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.hint(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.ref_message_type(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            try {
                                builder.referenced_message_status(MessageStatus.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.ref15", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 5:
                            builder.root_message_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.root_message_conv_index(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.ext.putAll(this.ext.decode(protoReader));
                            break;
                        case 8:
                            builder.ref_msg_index_in_conv_v1(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 9:
                            builder.ref_msg_index_in_conv_v2(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 10:
                            builder.ref_msg_invisible_in_mr_content_share(ProtoAdapter.INT32.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ReferenceInfo referenceInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, referenceInfo.referenced_message_id);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, referenceInfo.hint);
            protoAdapter.encodeWithTag(protoWriter, 3, referenceInfo.ref_message_type);
            MessageStatus.ADAPTER.encodeWithTag(protoWriter, 4, referenceInfo.referenced_message_status);
            protoAdapter.encodeWithTag(protoWriter, 5, referenceInfo.root_message_id);
            protoAdapter.encodeWithTag(protoWriter, 6, referenceInfo.root_message_conv_index);
            this.ext.encodeWithTag(protoWriter, 7, referenceInfo.ext);
            protoAdapter.encodeWithTag(protoWriter, 8, referenceInfo.ref_msg_index_in_conv_v1);
            protoAdapter.encodeWithTag(protoWriter, 9, referenceInfo.ref_msg_index_in_conv_v2);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 10, referenceInfo.ref_msg_invisible_in_mr_content_share);
            protoWriter.writeBytes(referenceInfo.unknownFields());
        }
    }

    static {
        ProtoAdapter_ReferenceInfo protoAdapter_ReferenceInfo = new ProtoAdapter_ReferenceInfo();
        ADAPTER = protoAdapter_ReferenceInfo;
        CREATOR = AndroidMessage.newCreator(protoAdapter_ReferenceInfo);
        DEFAULT_REFERENCED_MESSAGE_ID = 0L;
        DEFAULT_REF_MESSAGE_TYPE = 0L;
        DEFAULT_REFERENCED_MESSAGE_STATUS = MessageStatus.AVAILABLE;
        DEFAULT_ROOT_MESSAGE_ID = 0L;
        DEFAULT_ROOT_MESSAGE_CONV_INDEX = 0L;
        DEFAULT_REF_MSG_INDEX_IN_CONV_V1 = 0L;
        DEFAULT_REF_MSG_INDEX_IN_CONV_V2 = 0L;
        DEFAULT_REF_MSG_INVISIBLE_IN_MR_CONTENT_SHARE = 0;
    }

    public static final class Builder extends Message.Builder<ReferenceInfo, Builder> {
        public Map<String, String> ext = Internal.newMutableMap();
        public String hint;
        public Long ref_message_type;
        public Long ref_msg_index_in_conv_v1;
        public Long ref_msg_index_in_conv_v2;
        public Integer ref_msg_invisible_in_mr_content_share;
        public Long referenced_message_id;
        public MessageStatus referenced_message_status;
        public Long root_message_conv_index;
        public Long root_message_id;

        @Override // com.squareup.wire.Message.Builder
        public ReferenceInfo build() {
            Long l = this.referenced_message_id;
            if (l != null && this.hint != null && this.ref_message_type != null && this.referenced_message_status != null) {
                return new ReferenceInfo(this.referenced_message_id, this.hint, this.ref_message_type, this.referenced_message_status, this.root_message_id, this.root_message_conv_index, this.ext, this.ref_msg_index_in_conv_v1, this.ref_msg_index_in_conv_v2, this.ref_msg_invisible_in_mr_content_share, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "referenced_message_id", this.hint, "hint", this.ref_message_type, "ref_message_type", this.referenced_message_status, "referenced_message_status");
        }

        public Builder hint(String str) {
            this.hint = str;
            return this;
        }

        public Builder ref_message_type(Long l) {
            this.ref_message_type = l;
            return this;
        }

        public Builder ref_msg_index_in_conv_v1(Long l) {
            this.ref_msg_index_in_conv_v1 = l;
            return this;
        }

        public Builder ref_msg_index_in_conv_v2(Long l) {
            this.ref_msg_index_in_conv_v2 = l;
            return this;
        }

        public Builder ref_msg_invisible_in_mr_content_share(Integer num) {
            this.ref_msg_invisible_in_mr_content_share = num;
            return this;
        }

        public Builder referenced_message_id(Long l) {
            this.referenced_message_id = l;
            return this;
        }

        public Builder referenced_message_status(MessageStatus messageStatus) {
            this.referenced_message_status = messageStatus;
            return this;
        }

        public Builder root_message_conv_index(Long l) {
            this.root_message_conv_index = l;
            return this;
        }

        public Builder root_message_id(Long l) {
            this.root_message_id = l;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode5 = ((((((((unknownFields().hashCode() * 37) + this.referenced_message_id.hashCode()) * 37) + this.hint.hashCode()) * 37) + this.ref_message_type.hashCode()) * 37) + this.referenced_message_status.hashCode()) * 37;
            Long l = this.root_message_id;
            int iHashCode6 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode5 + iHashCode) * 37;
            Long l2 = this.root_message_conv_index;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int iHashCode7 = (((i2 + iHashCode2) * 37) + this.ext.hashCode()) * 37;
            Long l3 = this.ref_msg_index_in_conv_v1;
            if (l3 != null) {
                iHashCode3 = l3.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i3 = (iHashCode7 + iHashCode3) * 37;
            Long l4 = this.ref_msg_index_in_conv_v2;
            if (l4 != null) {
                iHashCode4 = l4.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i4 = (i3 + iHashCode4) * 37;
            Integer num = this.ref_msg_invisible_in_mr_content_share;
            if (num != null) {
                iHashCode6 = num.hashCode();
            }
            int i5 = i4 + iHashCode6;
            this.hashCode = i5;
            return i5;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.referenced_message_id = this.referenced_message_id;
        builder.hint = this.hint;
        builder.ref_message_type = this.ref_message_type;
        builder.referenced_message_status = this.referenced_message_status;
        builder.root_message_id = this.root_message_id;
        builder.root_message_conv_index = this.root_message_conv_index;
        Map<String, String> map = this.ext;
        if (map != null) {
            builder.ext = Internal.copyOf("ext", map);
        } else {
            builder.ext = new HashMap();
        }
        builder.ref_msg_index_in_conv_v1 = this.ref_msg_index_in_conv_v1;
        builder.ref_msg_index_in_conv_v2 = this.ref_msg_index_in_conv_v2;
        builder.ref_msg_invisible_in_mr_content_share = this.ref_msg_invisible_in_mr_content_share;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", referenced_message_id=");
        sb.append(this.referenced_message_id);
        sb.append(", hint=");
        sb.append(this.hint);
        sb.append(", ref_message_type=");
        sb.append(this.ref_message_type);
        sb.append(", referenced_message_status=");
        sb.append(this.referenced_message_status);
        if (this.root_message_id != null) {
            sb.append(", root_message_id=");
            sb.append(this.root_message_id);
        }
        if (this.root_message_conv_index != null) {
            sb.append(", root_message_conv_index=");
            sb.append(this.root_message_conv_index);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        if (this.ref_msg_index_in_conv_v1 != null) {
            sb.append(", ref_msg_index_in_conv_v1=");
            sb.append(this.ref_msg_index_in_conv_v1);
        }
        if (this.ref_msg_index_in_conv_v2 != null) {
            sb.append(", ref_msg_index_in_conv_v2=");
            sb.append(this.ref_msg_index_in_conv_v2);
        }
        if (this.ref_msg_invisible_in_mr_content_share != null) {
            sb.append(", ref_msg_invisible_in_mr_content_share=");
            sb.append(this.ref_msg_invisible_in_mr_content_share);
        }
        sb.replace(0, 2, "ReferenceInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReferenceInfo)) {
            return false;
        }
        ReferenceInfo referenceInfo = (ReferenceInfo) obj;
        if (unknownFields().equals(referenceInfo.unknownFields()) && this.referenced_message_id.equals(referenceInfo.referenced_message_id) && this.hint.equals(referenceInfo.hint) && this.ref_message_type.equals(referenceInfo.ref_message_type) && this.referenced_message_status.equals(referenceInfo.referenced_message_status) && Internal.equals(this.root_message_id, referenceInfo.root_message_id) && Internal.equals(this.root_message_conv_index, referenceInfo.root_message_conv_index) && this.ext.equals(referenceInfo.ext) && Internal.equals(this.ref_msg_index_in_conv_v1, referenceInfo.ref_msg_index_in_conv_v1) && Internal.equals(this.ref_msg_index_in_conv_v2, referenceInfo.ref_msg_index_in_conv_v2) && Internal.equals(this.ref_msg_invisible_in_mr_content_share, referenceInfo.ref_msg_invisible_in_mr_content_share)) {
            return true;
        }
        return false;
    }

    public ReferenceInfo(Long l, String str, Long l2, MessageStatus messageStatus, Long l3, Long l4, Map<String, String> map, Long l5, Long l6, Integer num) {
        this(l, str, l2, messageStatus, l3, l4, map, l5, l6, num, ByteString.EMPTY);
    }

    public ReferenceInfo(Long l, String str, Long l2, MessageStatus messageStatus, Long l3, Long l4, Map<String, String> map, Long l5, Long l6, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.referenced_message_id = l;
        this.hint = str;
        this.ref_message_type = l2;
        this.referenced_message_status = messageStatus;
        this.root_message_id = l3;
        this.root_message_conv_index = l4;
        this.ext = Internal.immutableCopyOf("ext", map);
        this.ref_msg_index_in_conv_v1 = l5;
        this.ref_msg_index_in_conv_v2 = l6;
        this.ref_msg_invisible_in_mr_content_share = num;
    }
}
