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
public final class GetBlackListResponseBody extends Message<GetBlackListResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.BlackUserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<BlackUserInfo> black_user_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean has_more;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long next_cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long total_count;
    public static final ProtoAdapter<GetBlackListResponseBody> ADAPTER = new ProtoAdapter_GetBlackListResponseBody();
    public static final Long DEFAULT_NEXT_CURSOR = 0L;
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;
    public static final Long DEFAULT_TOTAL_COUNT = 0L;

    public static final class ProtoAdapter_GetBlackListResponseBody extends ProtoAdapter<GetBlackListResponseBody> {
        public ProtoAdapter_GetBlackListResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetBlackListResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetBlackListResponseBody redact(GetBlackListResponseBody getBlackListResponseBody) {
            Builder builderNewBuilder = getBlackListResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.black_user_list, BlackUserInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetBlackListResponseBody getBlackListResponseBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, getBlackListResponseBody.next_cursor) + ProtoAdapter.BOOL.encodedSizeWithTag(2, getBlackListResponseBody.has_more) + BlackUserInfo.ADAPTER.asRepeated().encodedSizeWithTag(3, getBlackListResponseBody.black_user_list) + protoAdapter.encodedSizeWithTag(4, getBlackListResponseBody.total_count) + getBlackListResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetBlackListResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.total_count(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.black_user_list.add(BlackUserInfo.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.next_cursor(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetBlackListResponseBody getBlackListResponseBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, getBlackListResponseBody.next_cursor);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, getBlackListResponseBody.has_more);
            BlackUserInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, getBlackListResponseBody.black_user_list);
            protoAdapter.encodeWithTag(protoWriter, 4, getBlackListResponseBody.total_count);
            protoWriter.writeBytes(getBlackListResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetBlackListResponseBody, Builder> {
        public List<BlackUserInfo> black_user_list = Internal.newMutableList();
        public Boolean has_more;
        public Long next_cursor;
        public Long total_count;

        @Override // com.squareup.wire.Message.Builder
        public GetBlackListResponseBody build() {
            return new GetBlackListResponseBody(this.next_cursor, this.has_more, this.black_user_list, this.total_count, buildUnknownFields());
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder next_cursor(Long l) {
            this.next_cursor = l;
            return this;
        }

        public Builder total_count(Long l) {
            this.total_count = l;
            return this;
        }

        public Builder black_user_list(List<BlackUserInfo> list) {
            Internal.checkElementsNotNull(list);
            this.black_user_list = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            Long l = this.next_cursor;
            int iHashCode4 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            Boolean bool = this.has_more;
            if (bool != null) {
                iHashCode2 = bool.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int iHashCode5 = (((i2 + iHashCode2) * 37) + this.black_user_list.hashCode()) * 37;
            Long l2 = this.total_count;
            if (l2 != null) {
                iHashCode4 = l2.hashCode();
            }
            int i3 = iHashCode5 + iHashCode4;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.next_cursor = this.next_cursor;
        builder.has_more = this.has_more;
        builder.black_user_list = Internal.copyOf("black_user_list", this.black_user_list);
        builder.total_count = this.total_count;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.next_cursor != null) {
            sb.append(", next_cursor=");
            sb.append(this.next_cursor);
        }
        if (this.has_more != null) {
            sb.append(", has_more=");
            sb.append(this.has_more);
        }
        if (!this.black_user_list.isEmpty()) {
            sb.append(", black_user_list=");
            sb.append(this.black_user_list);
        }
        if (this.total_count != null) {
            sb.append(", total_count=");
            sb.append(this.total_count);
        }
        sb.replace(0, 2, "GetBlackListResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetBlackListResponseBody)) {
            return false;
        }
        GetBlackListResponseBody getBlackListResponseBody = (GetBlackListResponseBody) obj;
        if (unknownFields().equals(getBlackListResponseBody.unknownFields()) && Internal.equals(this.next_cursor, getBlackListResponseBody.next_cursor) && Internal.equals(this.has_more, getBlackListResponseBody.has_more) && this.black_user_list.equals(getBlackListResponseBody.black_user_list) && Internal.equals(this.total_count, getBlackListResponseBody.total_count)) {
            return true;
        }
        return false;
    }

    public GetBlackListResponseBody(Long l, Boolean bool, List<BlackUserInfo> list, Long l2) {
        this(l, bool, list, l2, ByteString.EMPTY);
    }

    public GetBlackListResponseBody(Long l, Boolean bool, List<BlackUserInfo> list, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.next_cursor = l;
        this.has_more = bool;
        this.black_user_list = Internal.immutableCopyOf("black_user_list", list);
        this.total_count = l2;
    }
}
