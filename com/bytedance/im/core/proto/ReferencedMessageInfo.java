package com.bytedance.im.core.proto;

import android.os.Parcelable;
import com.bytedance.im.core.internal.utils.Exclude;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ReferencedMessageInfo extends AndroidMessage<ReferencedMessageInfo, Builder> {
    public static final ProtoAdapter<ReferencedMessageInfo> ADAPTER;
    public static final Parcelable.Creator<ReferencedMessageInfo> CREATOR;
    public static final Long DEFAULT_REFERENCED_MESSAGE_ID;
    public static final Long DEFAULT_ROOT_MESSAGE_CONV_INDEX;
    public static final Long DEFAULT_ROOT_MESSAGE_ID;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    @Exclude
    public final String hint;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long referenced_message_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long root_message_conv_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long root_message_id;

    public static final class ProtoAdapter_ReferencedMessageInfo extends ProtoAdapter<ReferencedMessageInfo> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_ReferencedMessageInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ReferencedMessageInfo.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ReferencedMessageInfo redact(ReferencedMessageInfo referencedMessageInfo) {
            Builder builderNewBuilder = referencedMessageInfo.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ReferencedMessageInfo referencedMessageInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, referencedMessageInfo.referenced_message_id) + ProtoAdapter.STRING.encodedSizeWithTag(2, referencedMessageInfo.hint) + protoAdapter.encodedSizeWithTag(3, referencedMessageInfo.root_message_id) + protoAdapter.encodedSizeWithTag(4, referencedMessageInfo.root_message_conv_index) + this.ext.encodedSizeWithTag(5, referencedMessageInfo.ext) + referencedMessageInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ReferencedMessageInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.ext.putAll(this.ext.decode(protoReader));
                                    }
                                } else {
                                    builder.root_message_conv_index(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.root_message_id(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.hint(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.referenced_message_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ReferencedMessageInfo referencedMessageInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, referencedMessageInfo.referenced_message_id);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, referencedMessageInfo.hint);
            protoAdapter.encodeWithTag(protoWriter, 3, referencedMessageInfo.root_message_id);
            protoAdapter.encodeWithTag(protoWriter, 4, referencedMessageInfo.root_message_conv_index);
            this.ext.encodeWithTag(protoWriter, 5, referencedMessageInfo.ext);
            protoWriter.writeBytes(referencedMessageInfo.unknownFields());
        }
    }

    static {
        ProtoAdapter_ReferencedMessageInfo protoAdapter_ReferencedMessageInfo = new ProtoAdapter_ReferencedMessageInfo();
        ADAPTER = protoAdapter_ReferencedMessageInfo;
        CREATOR = AndroidMessage.newCreator(protoAdapter_ReferencedMessageInfo);
        DEFAULT_REFERENCED_MESSAGE_ID = 0L;
        DEFAULT_ROOT_MESSAGE_ID = 0L;
        DEFAULT_ROOT_MESSAGE_CONV_INDEX = 0L;
    }

    public static final class Builder extends Message.Builder<ReferencedMessageInfo, Builder> {
        public Map<String, String> ext = Internal.newMutableMap();
        public String hint;
        public Long referenced_message_id;
        public Long root_message_conv_index;
        public Long root_message_id;

        @Override // com.squareup.wire.Message.Builder
        public ReferencedMessageInfo build() {
            Long l = this.referenced_message_id;
            if (l != null && this.hint != null) {
                return new ReferencedMessageInfo(this.referenced_message_id, this.hint, this.root_message_id, this.root_message_conv_index, this.ext, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "referenced_message_id", this.hint, "hint");
        }

        public Builder hint(String str) {
            this.hint = str;
            return this;
        }

        public Builder referenced_message_id(Long l) {
            this.referenced_message_id = l;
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

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.referenced_message_id = this.referenced_message_id;
        builder.hint = this.hint;
        builder.root_message_id = this.root_message_id;
        builder.root_message_conv_index = this.root_message_conv_index;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((((unknownFields().hashCode() * 37) + this.referenced_message_id.hashCode()) * 37) + this.hint.hashCode()) * 37;
            Long l = this.root_message_id;
            int iHashCode3 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            Long l2 = this.root_message_conv_index;
            if (l2 != null) {
                iHashCode3 = l2.hashCode();
            }
            int iHashCode4 = ((i2 + iHashCode3) * 37) + this.ext.hashCode();
            this.hashCode = iHashCode4;
            return iHashCode4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", referenced_message_id=");
        sb.append(this.referenced_message_id);
        sb.append(", hint=");
        sb.append(this.hint);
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
        sb.replace(0, 2, "ReferencedMessageInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReferencedMessageInfo)) {
            return false;
        }
        ReferencedMessageInfo referencedMessageInfo = (ReferencedMessageInfo) obj;
        if (unknownFields().equals(referencedMessageInfo.unknownFields()) && this.referenced_message_id.equals(referencedMessageInfo.referenced_message_id) && this.hint.equals(referencedMessageInfo.hint) && Internal.equals(this.root_message_id, referencedMessageInfo.root_message_id) && Internal.equals(this.root_message_conv_index, referencedMessageInfo.root_message_conv_index) && this.ext.equals(referencedMessageInfo.ext)) {
            return true;
        }
        return false;
    }

    public ReferencedMessageInfo(Long l, String str, Long l2, Long l3, Map<String, String> map) {
        this(l, str, l2, l3, map, ByteString.EMPTY);
    }

    public ReferencedMessageInfo(Long l, String str, Long l2, Long l3, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.referenced_message_id = l;
        this.hint = str;
        this.root_message_id = l2;
        this.root_message_conv_index = l3;
        this.ext = Internal.immutableCopyOf("ext", map);
    }
}
