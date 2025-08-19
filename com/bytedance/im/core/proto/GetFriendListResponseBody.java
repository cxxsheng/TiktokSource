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
public final class GetFriendListResponseBody extends Message<GetFriendListResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean has_more;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long next_cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long total_count;

    @WireField(adapter = "com.bytedance.im.core.proto.FriendUserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<FriendUserInfo> user_list;
    public static final ProtoAdapter<GetFriendListResponseBody> ADAPTER = new ProtoAdapter_GetFriendListResponseBody();
    public static final Long DEFAULT_NEXT_CURSOR = 0L;
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;
    public static final Long DEFAULT_TOTAL_COUNT = 0L;

    public static final class ProtoAdapter_GetFriendListResponseBody extends ProtoAdapter<GetFriendListResponseBody> {
        public ProtoAdapter_GetFriendListResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetFriendListResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetFriendListResponseBody redact(GetFriendListResponseBody getFriendListResponseBody) {
            Builder builderNewBuilder = getFriendListResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.user_list, FriendUserInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetFriendListResponseBody getFriendListResponseBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, getFriendListResponseBody.next_cursor) + ProtoAdapter.BOOL.encodedSizeWithTag(2, getFriendListResponseBody.has_more) + FriendUserInfo.ADAPTER.asRepeated().encodedSizeWithTag(3, getFriendListResponseBody.user_list) + protoAdapter.encodedSizeWithTag(4, getFriendListResponseBody.total_count) + getFriendListResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetFriendListResponseBody decode(ProtoReader protoReader) {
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
                                builder.user_list.add(FriendUserInfo.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, GetFriendListResponseBody getFriendListResponseBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, getFriendListResponseBody.next_cursor);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, getFriendListResponseBody.has_more);
            FriendUserInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, getFriendListResponseBody.user_list);
            protoAdapter.encodeWithTag(protoWriter, 4, getFriendListResponseBody.total_count);
            protoWriter.writeBytes(getFriendListResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetFriendListResponseBody, Builder> {
        public Boolean has_more;
        public Long next_cursor;
        public Long total_count;
        public List<FriendUserInfo> user_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetFriendListResponseBody build() {
            return new GetFriendListResponseBody(this.next_cursor, this.has_more, this.user_list, this.total_count, buildUnknownFields());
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

        public Builder user_list(List<FriendUserInfo> list) {
            Internal.checkElementsNotNull(list);
            this.user_list = list;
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
            int iHashCode5 = (((i2 + iHashCode2) * 37) + this.user_list.hashCode()) * 37;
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
        builder.user_list = Internal.copyOf("user_list", this.user_list);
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
        if (!this.user_list.isEmpty()) {
            sb.append(", user_list=");
            sb.append(this.user_list);
        }
        if (this.total_count != null) {
            sb.append(", total_count=");
            sb.append(this.total_count);
        }
        sb.replace(0, 2, "GetFriendListResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetFriendListResponseBody)) {
            return false;
        }
        GetFriendListResponseBody getFriendListResponseBody = (GetFriendListResponseBody) obj;
        if (unknownFields().equals(getFriendListResponseBody.unknownFields()) && Internal.equals(this.next_cursor, getFriendListResponseBody.next_cursor) && Internal.equals(this.has_more, getFriendListResponseBody.has_more) && this.user_list.equals(getFriendListResponseBody.user_list) && Internal.equals(this.total_count, getFriendListResponseBody.total_count)) {
            return true;
        }
        return false;
    }

    public GetFriendListResponseBody(Long l, Boolean bool, List<FriendUserInfo> list, Long l2) {
        this(l, bool, list, l2, ByteString.EMPTY);
    }

    public GetFriendListResponseBody(Long l, Boolean bool, List<FriendUserInfo> list, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.next_cursor = l;
        this.has_more = bool;
        this.user_list = Internal.immutableCopyOf("user_list", list);
        this.total_count = l2;
    }
}
