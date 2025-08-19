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
public final class GetFriendApplyListResponseBody extends Message<GetFriendApplyListResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean has_more;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long next_cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long total_count;

    @WireField(adapter = "com.bytedance.im.core.proto.ApplyUserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<ApplyUserInfo> user_list;
    public static final ProtoAdapter<GetFriendApplyListResponseBody> ADAPTER = new ProtoAdapter_GetFriendApplyListResponseBody();
    public static final Long DEFAULT_NEXT_CURSOR = 0L;
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;
    public static final Long DEFAULT_TOTAL_COUNT = 0L;

    public static final class ProtoAdapter_GetFriendApplyListResponseBody extends ProtoAdapter<GetFriendApplyListResponseBody> {
        public ProtoAdapter_GetFriendApplyListResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetFriendApplyListResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetFriendApplyListResponseBody redact(GetFriendApplyListResponseBody getFriendApplyListResponseBody) {
            Builder builderNewBuilder = getFriendApplyListResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.user_list, ApplyUserInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetFriendApplyListResponseBody getFriendApplyListResponseBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, getFriendApplyListResponseBody.next_cursor) + ProtoAdapter.BOOL.encodedSizeWithTag(2, getFriendApplyListResponseBody.has_more) + ApplyUserInfo.ADAPTER.asRepeated().encodedSizeWithTag(3, getFriendApplyListResponseBody.user_list) + protoAdapter.encodedSizeWithTag(4, getFriendApplyListResponseBody.total_count) + getFriendApplyListResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetFriendApplyListResponseBody decode(ProtoReader protoReader) {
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
                                builder.user_list.add(ApplyUserInfo.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, GetFriendApplyListResponseBody getFriendApplyListResponseBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, getFriendApplyListResponseBody.next_cursor);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, getFriendApplyListResponseBody.has_more);
            ApplyUserInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, getFriendApplyListResponseBody.user_list);
            protoAdapter.encodeWithTag(protoWriter, 4, getFriendApplyListResponseBody.total_count);
            protoWriter.writeBytes(getFriendApplyListResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetFriendApplyListResponseBody, Builder> {
        public Boolean has_more;
        public Long next_cursor;
        public Long total_count;
        public List<ApplyUserInfo> user_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetFriendApplyListResponseBody build() {
            return new GetFriendApplyListResponseBody(this.next_cursor, this.has_more, this.user_list, this.total_count, buildUnknownFields());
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

        public Builder user_list(List<ApplyUserInfo> list) {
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
        sb.replace(0, 2, "GetFriendApplyListResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetFriendApplyListResponseBody)) {
            return false;
        }
        GetFriendApplyListResponseBody getFriendApplyListResponseBody = (GetFriendApplyListResponseBody) obj;
        if (unknownFields().equals(getFriendApplyListResponseBody.unknownFields()) && Internal.equals(this.next_cursor, getFriendApplyListResponseBody.next_cursor) && Internal.equals(this.has_more, getFriendApplyListResponseBody.has_more) && this.user_list.equals(getFriendApplyListResponseBody.user_list) && Internal.equals(this.total_count, getFriendApplyListResponseBody.total_count)) {
            return true;
        }
        return false;
    }

    public GetFriendApplyListResponseBody(Long l, Boolean bool, List<ApplyUserInfo> list, Long l2) {
        this(l, bool, list, l2, ByteString.EMPTY);
    }

    public GetFriendApplyListResponseBody(Long l, Boolean bool, List<ApplyUserInfo> list, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.next_cursor = l;
        this.has_more = bool;
        this.user_list = Internal.immutableCopyOf("user_list", list);
        this.total_count = l2;
    }
}
