package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ReplyFriendApplyRequestBody extends Message<ReplyFriendApplyRequestBody, Builder> {
    public static final ProtoAdapter<ReplyFriendApplyRequestBody> ADAPTER = new ProtoAdapter_ReplyFriendApplyRequestBody();
    public static final Integer DEFAULT_ATTITUDE = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer attitude;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 4)
    public final List<Long> from_user_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> user_id;

    public static final class ProtoAdapter_ReplyFriendApplyRequestBody extends ProtoAdapter<ReplyFriendApplyRequestBody> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_ReplyFriendApplyRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ReplyFriendApplyRequestBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ReplyFriendApplyRequestBody redact(ReplyFriendApplyRequestBody replyFriendApplyRequestBody) {
            Builder builderNewBuilder = replyFriendApplyRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ReplyFriendApplyRequestBody replyFriendApplyRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.asRepeated().encodedSizeWithTag(1, replyFriendApplyRequestBody.user_id) + ProtoAdapter.INT32.encodedSizeWithTag(2, replyFriendApplyRequestBody.attitude) + this.ext.encodedSizeWithTag(3, replyFriendApplyRequestBody.ext) + protoAdapter.asRepeated().encodedSizeWithTag(4, replyFriendApplyRequestBody.from_user_ids) + replyFriendApplyRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ReplyFriendApplyRequestBody decode(ProtoReader protoReader) {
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
                                    builder.from_user_ids.add(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.ext.putAll(this.ext.decode(protoReader));
                            }
                        } else {
                            builder.attitude(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.user_id.add(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ReplyFriendApplyRequestBody replyFriendApplyRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, replyFriendApplyRequestBody.user_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, replyFriendApplyRequestBody.attitude);
            this.ext.encodeWithTag(protoWriter, 3, replyFriendApplyRequestBody.ext);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 4, replyFriendApplyRequestBody.from_user_ids);
            protoWriter.writeBytes(replyFriendApplyRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ReplyFriendApplyRequestBody, Builder> {
        public Integer attitude;
        public List<Long> user_id = Internal.newMutableList();
        public Map<String, String> ext = Internal.newMutableMap();
        public List<Long> from_user_ids = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ReplyFriendApplyRequestBody build() {
            return new ReplyFriendApplyRequestBody(this.user_id, this.attitude, this.ext, this.from_user_ids, buildUnknownFields());
        }

        public Builder attitude(Integer num) {
            this.attitude = num;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }

        public Builder from_user_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.from_user_ids = list;
            return this;
        }

        public Builder user_id(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.user_id = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.user_id.hashCode()) * 37;
            Integer num = this.attitude;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode3 = ((((iHashCode2 + iHashCode) * 37) + this.ext.hashCode()) * 37) + this.from_user_ids.hashCode();
            this.hashCode = iHashCode3;
            return iHashCode3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.user_id = Internal.copyOf("user_id", this.user_id);
        builder.attitude = this.attitude;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.from_user_ids = Internal.copyOf("from_user_ids", this.from_user_ids);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.user_id.isEmpty()) {
            sb.append(", user_id=");
            sb.append(this.user_id);
        }
        if (this.attitude != null) {
            sb.append(", attitude=");
            sb.append(this.attitude);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        if (!this.from_user_ids.isEmpty()) {
            sb.append(", from_user_ids=");
            sb.append(this.from_user_ids);
        }
        sb.replace(0, 2, "ReplyFriendApplyRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReplyFriendApplyRequestBody)) {
            return false;
        }
        ReplyFriendApplyRequestBody replyFriendApplyRequestBody = (ReplyFriendApplyRequestBody) obj;
        if (unknownFields().equals(replyFriendApplyRequestBody.unknownFields()) && this.user_id.equals(replyFriendApplyRequestBody.user_id) && Internal.equals(this.attitude, replyFriendApplyRequestBody.attitude) && this.ext.equals(replyFriendApplyRequestBody.ext) && this.from_user_ids.equals(replyFriendApplyRequestBody.from_user_ids)) {
            return true;
        }
        return false;
    }

    public ReplyFriendApplyRequestBody(List<Long> list, Integer num, Map<String, String> map, List<Long> list2) {
        this(list, num, map, list2, ByteString.EMPTY);
    }

    public ReplyFriendApplyRequestBody(List<Long> list, Integer num, Map<String, String> map, List<Long> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.user_id = Internal.immutableCopyOf("user_id", list);
        this.attitude = num;
        this.ext = Internal.immutableCopyOf("ext", map);
        this.from_user_ids = Internal.immutableCopyOf("from_user_ids", list2);
    }
}
