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
public final class LoadDeletedConversationResponseInfo extends Message<LoadDeletedConversationResponseInfo, Builder> {
    public static final ProtoAdapter<LoadDeletedConversationResponseInfo> ADAPTER = new ProtoAdapter_LoadDeletedConversationResponseInfo();
    public static final Long DEFAULT_MESSAGE_COUNT = 0L;
    public static final Long DEFAULT_REMAINING_DAYS = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.DeletedConversationBasicInfo#ADAPTER", tag = 1)
    public final DeletedConversationBasicInfo basic_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long message_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long remaining_days;

    public static final class ProtoAdapter_LoadDeletedConversationResponseInfo extends ProtoAdapter<LoadDeletedConversationResponseInfo> {
        public ProtoAdapter_LoadDeletedConversationResponseInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, LoadDeletedConversationResponseInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public LoadDeletedConversationResponseInfo redact(LoadDeletedConversationResponseInfo loadDeletedConversationResponseInfo) {
            Builder builderNewBuilder = loadDeletedConversationResponseInfo.newBuilder();
            DeletedConversationBasicInfo deletedConversationBasicInfo = builderNewBuilder.basic_info;
            if (deletedConversationBasicInfo != null) {
                builderNewBuilder.basic_info = DeletedConversationBasicInfo.ADAPTER.redact(deletedConversationBasicInfo);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LoadDeletedConversationResponseInfo loadDeletedConversationResponseInfo) {
            int iEncodedSizeWithTag = DeletedConversationBasicInfo.ADAPTER.encodedSizeWithTag(1, loadDeletedConversationResponseInfo.basic_info);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, loadDeletedConversationResponseInfo.message_count) + protoAdapter.encodedSizeWithTag(3, loadDeletedConversationResponseInfo.remaining_days) + loadDeletedConversationResponseInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LoadDeletedConversationResponseInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.remaining_days(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.message_count(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.basic_info(DeletedConversationBasicInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LoadDeletedConversationResponseInfo loadDeletedConversationResponseInfo) {
            DeletedConversationBasicInfo.ADAPTER.encodeWithTag(protoWriter, 1, loadDeletedConversationResponseInfo.basic_info);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, loadDeletedConversationResponseInfo.message_count);
            protoAdapter.encodeWithTag(protoWriter, 3, loadDeletedConversationResponseInfo.remaining_days);
            protoWriter.writeBytes(loadDeletedConversationResponseInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<LoadDeletedConversationResponseInfo, Builder> {
        public DeletedConversationBasicInfo basic_info;
        public Long message_count;
        public Long remaining_days;

        @Override // com.squareup.wire.Message.Builder
        public LoadDeletedConversationResponseInfo build() {
            return new LoadDeletedConversationResponseInfo(this.basic_info, this.message_count, this.remaining_days, buildUnknownFields());
        }

        public Builder basic_info(DeletedConversationBasicInfo deletedConversationBasicInfo) {
            this.basic_info = deletedConversationBasicInfo;
            return this;
        }

        public Builder message_count(Long l) {
            this.message_count = l;
            return this;
        }

        public Builder remaining_days(Long l) {
            this.remaining_days = l;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.basic_info = this.basic_info;
        builder.message_count = this.message_count;
        builder.remaining_days = this.remaining_days;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            DeletedConversationBasicInfo deletedConversationBasicInfo = this.basic_info;
            int iHashCode4 = 0;
            if (deletedConversationBasicInfo != null) {
                iHashCode = deletedConversationBasicInfo.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            Long l = this.message_count;
            if (l != null) {
                iHashCode2 = l.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l2 = this.remaining_days;
            if (l2 != null) {
                iHashCode4 = l2.hashCode();
            }
            int i4 = i3 + iHashCode4;
            this.hashCode = i4;
            return i4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.basic_info != null) {
            sb.append(", basic_info=");
            sb.append(this.basic_info);
        }
        if (this.message_count != null) {
            sb.append(", message_count=");
            sb.append(this.message_count);
        }
        if (this.remaining_days != null) {
            sb.append(", remaining_days=");
            sb.append(this.remaining_days);
        }
        sb.replace(0, 2, "LoadDeletedConversationResponseInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LoadDeletedConversationResponseInfo)) {
            return false;
        }
        LoadDeletedConversationResponseInfo loadDeletedConversationResponseInfo = (LoadDeletedConversationResponseInfo) obj;
        if (unknownFields().equals(loadDeletedConversationResponseInfo.unknownFields()) && Internal.equals(this.basic_info, loadDeletedConversationResponseInfo.basic_info) && Internal.equals(this.message_count, loadDeletedConversationResponseInfo.message_count) && Internal.equals(this.remaining_days, loadDeletedConversationResponseInfo.remaining_days)) {
            return true;
        }
        return false;
    }

    public LoadDeletedConversationResponseInfo(DeletedConversationBasicInfo deletedConversationBasicInfo, Long l, Long l2) {
        this(deletedConversationBasicInfo, l, l2, ByteString.EMPTY);
    }

    public LoadDeletedConversationResponseInfo(DeletedConversationBasicInfo deletedConversationBasicInfo, Long l, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.basic_info = deletedConversationBasicInfo;
        this.message_count = l;
        this.remaining_days = l2;
    }
}
