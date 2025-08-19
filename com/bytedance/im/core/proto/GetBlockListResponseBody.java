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
public final class GetBlockListResponseBody extends Message<GetBlockListResponseBody, Builder> {
    public static final ProtoAdapter<GetBlockListResponseBody> ADAPTER = new ProtoAdapter_GetBlockListResponseBody();
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;
    public static final Long DEFAULT_NEXT_CURSOR = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean has_more;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long next_cursor;

    @WireField(adapter = "com.bytedance.im.core.proto.BlockUserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<BlockUserInfo> user_info;

    public static final class ProtoAdapter_GetBlockListResponseBody extends ProtoAdapter<GetBlockListResponseBody> {
        public ProtoAdapter_GetBlockListResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetBlockListResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetBlockListResponseBody redact(GetBlockListResponseBody getBlockListResponseBody) {
            Builder builderNewBuilder = getBlockListResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.user_info, BlockUserInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetBlockListResponseBody getBlockListResponseBody) {
            return BlockUserInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, getBlockListResponseBody.user_info) + ProtoAdapter.BOOL.encodedSizeWithTag(2, getBlockListResponseBody.has_more) + ProtoAdapter.INT64.encodedSizeWithTag(3, getBlockListResponseBody.next_cursor) + getBlockListResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetBlockListResponseBody decode(ProtoReader protoReader) {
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
                                builder.next_cursor(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.user_info.add(BlockUserInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetBlockListResponseBody getBlockListResponseBody) {
            BlockUserInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, getBlockListResponseBody.user_info);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, getBlockListResponseBody.has_more);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, getBlockListResponseBody.next_cursor);
            protoWriter.writeBytes(getBlockListResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetBlockListResponseBody, Builder> {
        public Boolean has_more;
        public Long next_cursor;
        public List<BlockUserInfo> user_info = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetBlockListResponseBody build() {
            return new GetBlockListResponseBody(this.user_info, this.has_more, this.next_cursor, buildUnknownFields());
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder next_cursor(Long l) {
            this.next_cursor = l;
            return this;
        }

        public Builder user_info(List<BlockUserInfo> list) {
            Internal.checkElementsNotNull(list);
            this.user_info = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.user_info = Internal.copyOf("user_info", this.user_info);
        builder.has_more = this.has_more;
        builder.next_cursor = this.next_cursor;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.user_info.hashCode()) * 37;
            Boolean bool = this.has_more;
            int iHashCode3 = 0;
            if (bool != null) {
                iHashCode = bool.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            Long l = this.next_cursor;
            if (l != null) {
                iHashCode3 = l.hashCode();
            }
            int i3 = i2 + iHashCode3;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.user_info.isEmpty()) {
            sb.append(", user_info=");
            sb.append(this.user_info);
        }
        if (this.has_more != null) {
            sb.append(", has_more=");
            sb.append(this.has_more);
        }
        if (this.next_cursor != null) {
            sb.append(", next_cursor=");
            sb.append(this.next_cursor);
        }
        sb.replace(0, 2, "GetBlockListResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetBlockListResponseBody)) {
            return false;
        }
        GetBlockListResponseBody getBlockListResponseBody = (GetBlockListResponseBody) obj;
        if (unknownFields().equals(getBlockListResponseBody.unknownFields()) && this.user_info.equals(getBlockListResponseBody.user_info) && Internal.equals(this.has_more, getBlockListResponseBody.has_more) && Internal.equals(this.next_cursor, getBlockListResponseBody.next_cursor)) {
            return true;
        }
        return false;
    }

    public GetBlockListResponseBody(List<BlockUserInfo> list, Boolean bool, Long l) {
        this(list, bool, l, ByteString.EMPTY);
    }

    public GetBlockListResponseBody(List<BlockUserInfo> list, Boolean bool, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.user_info = Internal.immutableCopyOf("user_info", list);
        this.has_more = bool;
        this.next_cursor = l;
    }
}
