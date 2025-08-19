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
public final class FriendInitResponseBody extends Message<FriendInitResponseBody, Builder> {
    public static final Boolean DEFAULT_APPLY_HAS_MORE;
    public static final Long DEFAULT_APPLY_NEXT_CURSOR;
    public static final Long DEFAULT_APPLY_TOTAL_COUNT;
    public static final Long DEFAULT_APPLY_UNREAD_COUNT;
    public static final Long DEFAULT_COMMAND_CURSOR;
    public static final Boolean DEFAULT_FRIEND_HAS_MORE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 9)
    public final Boolean apply_has_more;

    @WireField(adapter = "com.bytedance.im.core.proto.ApplyUserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public final List<ApplyUserInfo> apply_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 7)
    public final Long apply_next_cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 6)
    public final Long apply_total_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 8)
    public final Long apply_unread_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 10)
    public final Long command_cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 4)
    public final Boolean friend_has_more;

    @WireField(adapter = "com.bytedance.im.core.proto.FriendUserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<FriendUserInfo> friend_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 3)
    public final Long friend_next_cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public final Long friend_total_count;
    public static final ProtoAdapter<FriendInitResponseBody> ADAPTER = new ProtoAdapter_FriendInitResponseBody();
    public static final Long DEFAULT_FRIEND_TOTAL_COUNT = 0L;
    public static final Long DEFAULT_FRIEND_NEXT_CURSOR = 0L;

    public static final class ProtoAdapter_FriendInitResponseBody extends ProtoAdapter<FriendInitResponseBody> {
        public ProtoAdapter_FriendInitResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, FriendInitResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public FriendInitResponseBody redact(FriendInitResponseBody friendInitResponseBody) {
            Builder builderNewBuilder = friendInitResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.friend_list, FriendUserInfo.ADAPTER);
            Internal.redactElements(builderNewBuilder.apply_list, ApplyUserInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FriendInitResponseBody friendInitResponseBody) {
            int iEncodedSizeWithTag = FriendUserInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, friendInitResponseBody.friend_list);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, friendInitResponseBody.friend_total_count) + protoAdapter.encodedSizeWithTag(3, friendInitResponseBody.friend_next_cursor);
            ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(4, friendInitResponseBody.friend_has_more) + ApplyUserInfo.ADAPTER.asRepeated().encodedSizeWithTag(5, friendInitResponseBody.apply_list) + protoAdapter.encodedSizeWithTag(6, friendInitResponseBody.apply_total_count) + protoAdapter.encodedSizeWithTag(7, friendInitResponseBody.apply_next_cursor) + protoAdapter.encodedSizeWithTag(8, friendInitResponseBody.apply_unread_count) + protoAdapter2.encodedSizeWithTag(9, friendInitResponseBody.apply_has_more) + protoAdapter.encodedSizeWithTag(10, friendInitResponseBody.command_cursor) + friendInitResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FriendInitResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.friend_list.add(FriendUserInfo.ADAPTER.decode(protoReader));
                            break;
                        case 2:
                            builder.friend_total_count(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.friend_next_cursor(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.friend_has_more(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 5:
                            builder.apply_list.add(ApplyUserInfo.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.apply_total_count(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.apply_next_cursor(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 8:
                            builder.apply_unread_count(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 9:
                            builder.apply_has_more(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 10:
                            builder.command_cursor(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, FriendInitResponseBody friendInitResponseBody) {
            FriendUserInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, friendInitResponseBody.friend_list);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, friendInitResponseBody.friend_total_count);
            protoAdapter.encodeWithTag(protoWriter, 3, friendInitResponseBody.friend_next_cursor);
            ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
            protoAdapter2.encodeWithTag(protoWriter, 4, friendInitResponseBody.friend_has_more);
            ApplyUserInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, friendInitResponseBody.apply_list);
            protoAdapter.encodeWithTag(protoWriter, 6, friendInitResponseBody.apply_total_count);
            protoAdapter.encodeWithTag(protoWriter, 7, friendInitResponseBody.apply_next_cursor);
            protoAdapter.encodeWithTag(protoWriter, 8, friendInitResponseBody.apply_unread_count);
            protoAdapter2.encodeWithTag(protoWriter, 9, friendInitResponseBody.apply_has_more);
            protoAdapter.encodeWithTag(protoWriter, 10, friendInitResponseBody.command_cursor);
            protoWriter.writeBytes(friendInitResponseBody.unknownFields());
        }
    }

    static {
        Boolean bool = Boolean.FALSE;
        DEFAULT_FRIEND_HAS_MORE = bool;
        DEFAULT_APPLY_TOTAL_COUNT = 0L;
        DEFAULT_APPLY_NEXT_CURSOR = 0L;
        DEFAULT_APPLY_UNREAD_COUNT = 0L;
        DEFAULT_APPLY_HAS_MORE = bool;
        DEFAULT_COMMAND_CURSOR = 0L;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((((((((((((((((unknownFields().hashCode() * 37) + this.friend_list.hashCode()) * 37) + this.friend_total_count.hashCode()) * 37) + this.friend_next_cursor.hashCode()) * 37) + this.friend_has_more.hashCode()) * 37) + this.apply_list.hashCode()) * 37) + this.apply_total_count.hashCode()) * 37) + this.apply_next_cursor.hashCode()) * 37) + this.apply_unread_count.hashCode()) * 37) + this.apply_has_more.hashCode()) * 37) + this.command_cursor.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.friend_list = Internal.copyOf("friend_list", this.friend_list);
        builder.friend_total_count = this.friend_total_count;
        builder.friend_next_cursor = this.friend_next_cursor;
        builder.friend_has_more = this.friend_has_more;
        builder.apply_list = Internal.copyOf("apply_list", this.apply_list);
        builder.apply_total_count = this.apply_total_count;
        builder.apply_next_cursor = this.apply_next_cursor;
        builder.apply_unread_count = this.apply_unread_count;
        builder.apply_has_more = this.apply_has_more;
        builder.command_cursor = this.command_cursor;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<FriendInitResponseBody, Builder> {
        public Boolean apply_has_more;
        public Long apply_next_cursor;
        public Long apply_total_count;
        public Long apply_unread_count;
        public Long command_cursor;
        public Boolean friend_has_more;
        public Long friend_next_cursor;
        public Long friend_total_count;
        public List<FriendUserInfo> friend_list = Internal.newMutableList();
        public List<ApplyUserInfo> apply_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public FriendInitResponseBody build() {
            Long l = this.friend_total_count;
            if (l != null && this.friend_next_cursor != null && this.friend_has_more != null && this.apply_total_count != null && this.apply_next_cursor != null && this.apply_unread_count != null && this.apply_has_more != null && this.command_cursor != null) {
                return new FriendInitResponseBody(this.friend_list, this.friend_total_count, this.friend_next_cursor, this.friend_has_more, this.apply_list, this.apply_total_count, this.apply_next_cursor, this.apply_unread_count, this.apply_has_more, this.command_cursor, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "friend_total_count", this.friend_next_cursor, "friend_next_cursor", this.friend_has_more, "friend_has_more", this.apply_total_count, "apply_total_count", this.apply_next_cursor, "apply_next_cursor", this.apply_unread_count, "apply_unread_count", this.apply_has_more, "apply_has_more", this.command_cursor, "command_cursor");
        }

        public Builder apply_has_more(Boolean bool) {
            this.apply_has_more = bool;
            return this;
        }

        public Builder apply_next_cursor(Long l) {
            this.apply_next_cursor = l;
            return this;
        }

        public Builder apply_total_count(Long l) {
            this.apply_total_count = l;
            return this;
        }

        public Builder apply_unread_count(Long l) {
            this.apply_unread_count = l;
            return this;
        }

        public Builder command_cursor(Long l) {
            this.command_cursor = l;
            return this;
        }

        public Builder friend_has_more(Boolean bool) {
            this.friend_has_more = bool;
            return this;
        }

        public Builder friend_next_cursor(Long l) {
            this.friend_next_cursor = l;
            return this;
        }

        public Builder friend_total_count(Long l) {
            this.friend_total_count = l;
            return this;
        }

        public Builder apply_list(List<ApplyUserInfo> list) {
            Internal.checkElementsNotNull(list);
            this.apply_list = list;
            return this;
        }

        public Builder friend_list(List<FriendUserInfo> list) {
            Internal.checkElementsNotNull(list);
            this.friend_list = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.friend_list.isEmpty()) {
            sb.append(", friend_list=");
            sb.append(this.friend_list);
        }
        sb.append(", friend_total_count=");
        sb.append(this.friend_total_count);
        sb.append(", friend_next_cursor=");
        sb.append(this.friend_next_cursor);
        sb.append(", friend_has_more=");
        sb.append(this.friend_has_more);
        if (!this.apply_list.isEmpty()) {
            sb.append(", apply_list=");
            sb.append(this.apply_list);
        }
        sb.append(", apply_total_count=");
        sb.append(this.apply_total_count);
        sb.append(", apply_next_cursor=");
        sb.append(this.apply_next_cursor);
        sb.append(", apply_unread_count=");
        sb.append(this.apply_unread_count);
        sb.append(", apply_has_more=");
        sb.append(this.apply_has_more);
        sb.append(", command_cursor=");
        sb.append(this.command_cursor);
        sb.replace(0, 2, "FriendInitResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FriendInitResponseBody)) {
            return false;
        }
        FriendInitResponseBody friendInitResponseBody = (FriendInitResponseBody) obj;
        if (unknownFields().equals(friendInitResponseBody.unknownFields()) && this.friend_list.equals(friendInitResponseBody.friend_list) && this.friend_total_count.equals(friendInitResponseBody.friend_total_count) && this.friend_next_cursor.equals(friendInitResponseBody.friend_next_cursor) && this.friend_has_more.equals(friendInitResponseBody.friend_has_more) && this.apply_list.equals(friendInitResponseBody.apply_list) && this.apply_total_count.equals(friendInitResponseBody.apply_total_count) && this.apply_next_cursor.equals(friendInitResponseBody.apply_next_cursor) && this.apply_unread_count.equals(friendInitResponseBody.apply_unread_count) && this.apply_has_more.equals(friendInitResponseBody.apply_has_more) && this.command_cursor.equals(friendInitResponseBody.command_cursor)) {
            return true;
        }
        return false;
    }

    public FriendInitResponseBody(List<FriendUserInfo> list, Long l, Long l2, Boolean bool, List<ApplyUserInfo> list2, Long l3, Long l4, Long l5, Boolean bool2, Long l6) {
        this(list, l, l2, bool, list2, l3, l4, l5, bool2, l6, ByteString.EMPTY);
    }

    public FriendInitResponseBody(List<FriendUserInfo> list, Long l, Long l2, Boolean bool, List<ApplyUserInfo> list2, Long l3, Long l4, Long l5, Boolean bool2, Long l6, ByteString byteString) {
        super(ADAPTER, byteString);
        this.friend_list = Internal.immutableCopyOf("friend_list", list);
        this.friend_total_count = l;
        this.friend_next_cursor = l2;
        this.friend_has_more = bool;
        this.apply_list = Internal.immutableCopyOf("apply_list", list2);
        this.apply_total_count = l3;
        this.apply_next_cursor = l4;
        this.apply_unread_count = l5;
        this.apply_has_more = bool2;
        this.command_cursor = l6;
    }
}
