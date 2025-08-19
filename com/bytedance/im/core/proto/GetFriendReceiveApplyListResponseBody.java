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
public final class GetFriendReceiveApplyListResponseBody extends Message<GetFriendReceiveApplyListResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean has_more;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long next_cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long read_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long total_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long unread_count;

    @WireField(adapter = "com.bytedance.im.core.proto.ApplyUserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<ApplyUserInfo> user_list;
    public static final ProtoAdapter<GetFriendReceiveApplyListResponseBody> ADAPTER = new ProtoAdapter_GetFriendReceiveApplyListResponseBody();
    public static final Long DEFAULT_NEXT_CURSOR = 0L;
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;
    public static final Long DEFAULT_TOTAL_COUNT = 0L;
    public static final Long DEFAULT_READ_INDEX = 0L;
    public static final Long DEFAULT_UNREAD_COUNT = 0L;

    public static final class ProtoAdapter_GetFriendReceiveApplyListResponseBody extends ProtoAdapter<GetFriendReceiveApplyListResponseBody> {
        public ProtoAdapter_GetFriendReceiveApplyListResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetFriendReceiveApplyListResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetFriendReceiveApplyListResponseBody redact(GetFriendReceiveApplyListResponseBody getFriendReceiveApplyListResponseBody) {
            Builder builderNewBuilder = getFriendReceiveApplyListResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.user_list, ApplyUserInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetFriendReceiveApplyListResponseBody getFriendReceiveApplyListResponseBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, getFriendReceiveApplyListResponseBody.next_cursor) + ProtoAdapter.BOOL.encodedSizeWithTag(2, getFriendReceiveApplyListResponseBody.has_more) + ApplyUserInfo.ADAPTER.asRepeated().encodedSizeWithTag(3, getFriendReceiveApplyListResponseBody.user_list) + protoAdapter.encodedSizeWithTag(4, getFriendReceiveApplyListResponseBody.total_count) + protoAdapter.encodedSizeWithTag(5, getFriendReceiveApplyListResponseBody.read_index) + protoAdapter.encodedSizeWithTag(6, getFriendReceiveApplyListResponseBody.unread_count) + getFriendReceiveApplyListResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetFriendReceiveApplyListResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.next_cursor(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 3:
                            builder.user_list.add(ApplyUserInfo.ADAPTER.decode(protoReader));
                            break;
                        case 4:
                            builder.total_count(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.read_index(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.unread_count(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, GetFriendReceiveApplyListResponseBody getFriendReceiveApplyListResponseBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, getFriendReceiveApplyListResponseBody.next_cursor);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, getFriendReceiveApplyListResponseBody.has_more);
            ApplyUserInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, getFriendReceiveApplyListResponseBody.user_list);
            protoAdapter.encodeWithTag(protoWriter, 4, getFriendReceiveApplyListResponseBody.total_count);
            protoAdapter.encodeWithTag(protoWriter, 5, getFriendReceiveApplyListResponseBody.read_index);
            protoAdapter.encodeWithTag(protoWriter, 6, getFriendReceiveApplyListResponseBody.unread_count);
            protoWriter.writeBytes(getFriendReceiveApplyListResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetFriendReceiveApplyListResponseBody, Builder> {
        public Boolean has_more;
        public Long next_cursor;
        public Long read_index;
        public Long total_count;
        public Long unread_count;
        public List<ApplyUserInfo> user_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetFriendReceiveApplyListResponseBody build() {
            return new GetFriendReceiveApplyListResponseBody(this.next_cursor, this.has_more, this.user_list, this.total_count, this.read_index, this.unread_count, buildUnknownFields());
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder next_cursor(Long l) {
            this.next_cursor = l;
            return this;
        }

        public Builder read_index(Long l) {
            this.read_index = l;
            return this;
        }

        public Builder total_count(Long l) {
            this.total_count = l;
            return this;
        }

        public Builder unread_count(Long l) {
            this.unread_count = l;
            return this;
        }

        public Builder user_list(List<ApplyUserInfo> list) {
            Internal.checkElementsNotNull(list);
            this.user_list = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.next_cursor = this.next_cursor;
        builder.has_more = this.has_more;
        builder.user_list = Internal.copyOf("user_list", this.user_list);
        builder.total_count = this.total_count;
        builder.read_index = this.read_index;
        builder.unread_count = this.unread_count;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode5 = unknownFields().hashCode() * 37;
            Long l = this.next_cursor;
            int iHashCode6 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode5 + iHashCode) * 37;
            Boolean bool = this.has_more;
            if (bool != null) {
                iHashCode2 = bool.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int iHashCode7 = (((i2 + iHashCode2) * 37) + this.user_list.hashCode()) * 37;
            Long l2 = this.total_count;
            if (l2 != null) {
                iHashCode3 = l2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i3 = (iHashCode7 + iHashCode3) * 37;
            Long l3 = this.read_index;
            if (l3 != null) {
                iHashCode4 = l3.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i4 = (i3 + iHashCode4) * 37;
            Long l4 = this.unread_count;
            if (l4 != null) {
                iHashCode6 = l4.hashCode();
            }
            int i5 = i4 + iHashCode6;
            this.hashCode = i5;
            return i5;
        }
        return i;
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
        if (!this.user_list.isEmpty()) {
            sb.append(", user_list=");
            sb.append(this.user_list);
        }
        if (this.total_count != null) {
            sb.append(", total_count=");
            sb.append(this.total_count);
        }
        if (this.read_index != null) {
            sb.append(", read_index=");
            sb.append(this.read_index);
        }
        if (this.unread_count != null) {
            sb.append(", unread_count=");
            sb.append(this.unread_count);
        }
        sb.replace(0, 2, "GetFriendReceiveApplyListResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetFriendReceiveApplyListResponseBody)) {
            return false;
        }
        GetFriendReceiveApplyListResponseBody getFriendReceiveApplyListResponseBody = (GetFriendReceiveApplyListResponseBody) obj;
        if (unknownFields().equals(getFriendReceiveApplyListResponseBody.unknownFields()) && Internal.equals(this.next_cursor, getFriendReceiveApplyListResponseBody.next_cursor) && Internal.equals(this.has_more, getFriendReceiveApplyListResponseBody.has_more) && this.user_list.equals(getFriendReceiveApplyListResponseBody.user_list) && Internal.equals(this.total_count, getFriendReceiveApplyListResponseBody.total_count) && Internal.equals(this.read_index, getFriendReceiveApplyListResponseBody.read_index) && Internal.equals(this.unread_count, getFriendReceiveApplyListResponseBody.unread_count)) {
            return true;
        }
        return false;
    }

    public GetFriendReceiveApplyListResponseBody(Long l, Boolean bool, List<ApplyUserInfo> list, Long l2, Long l3, Long l4) {
        this(l, bool, list, l2, l3, l4, ByteString.EMPTY);
    }

    public GetFriendReceiveApplyListResponseBody(Long l, Boolean bool, List<ApplyUserInfo> list, Long l2, Long l3, Long l4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.next_cursor = l;
        this.has_more = bool;
        this.user_list = Internal.immutableCopyOf("user_list", list);
        this.total_count = l2;
        this.read_index = l3;
        this.unread_count = l4;
    }
}
