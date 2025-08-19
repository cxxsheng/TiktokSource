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
public final class ReplyFriendApplyResponseBody extends Message<ReplyFriendApplyResponseBody, Builder> {
    public static final ProtoAdapter<ReplyFriendApplyResponseBody> ADAPTER = new ProtoAdapter_ReplyFriendApplyResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.FailedInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<FailedInfo> FailedInfos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Map<Long, String> apply_ids;

    public static final class Builder extends Message.Builder<ReplyFriendApplyResponseBody, Builder> {
        public List<FailedInfo> FailedInfos = Internal.newMutableList();
        public Map<Long, String> apply_ids = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public ReplyFriendApplyResponseBody build() {
            return new ReplyFriendApplyResponseBody(this.FailedInfos, this.apply_ids, buildUnknownFields());
        }

        public Builder FailedInfos(List<FailedInfo> list) {
            Internal.checkElementsNotNull(list);
            this.FailedInfos = list;
            return this;
        }

        public Builder apply_ids(Map<Long, String> map) {
            Internal.checkElementsNotNull(map);
            this.apply_ids = map;
            return this;
        }
    }

    public static final class ProtoAdapter_ReplyFriendApplyResponseBody extends ProtoAdapter<ReplyFriendApplyResponseBody> {
        public final ProtoAdapter<Map<Long, String>> apply_ids;

        public ProtoAdapter_ReplyFriendApplyResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ReplyFriendApplyResponseBody.class);
            this.apply_ids = ProtoAdapter.newMapAdapter(ProtoAdapter.INT64, ProtoAdapter.STRING);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ReplyFriendApplyResponseBody redact(ReplyFriendApplyResponseBody replyFriendApplyResponseBody) {
            Builder builderNewBuilder = replyFriendApplyResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.FailedInfos, FailedInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ReplyFriendApplyResponseBody replyFriendApplyResponseBody) {
            return FailedInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, replyFriendApplyResponseBody.FailedInfos) + this.apply_ids.encodedSizeWithTag(2, replyFriendApplyResponseBody.apply_ids) + replyFriendApplyResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ReplyFriendApplyResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.apply_ids.putAll(this.apply_ids.decode(protoReader));
                        }
                    } else {
                        builder.FailedInfos.add(FailedInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ReplyFriendApplyResponseBody replyFriendApplyResponseBody) {
            FailedInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, replyFriendApplyResponseBody.FailedInfos);
            this.apply_ids.encodeWithTag(protoWriter, 2, replyFriendApplyResponseBody.apply_ids);
            protoWriter.writeBytes(replyFriendApplyResponseBody.unknownFields());
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((unknownFields().hashCode() * 37) + this.FailedInfos.hashCode()) * 37) + this.apply_ids.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.FailedInfos = Internal.copyOf("FailedInfos", this.FailedInfos);
        builder.apply_ids = Internal.copyOf("apply_ids", this.apply_ids);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.FailedInfos.isEmpty()) {
            sb.append(", FailedInfos=");
            sb.append(this.FailedInfos);
        }
        if (!this.apply_ids.isEmpty()) {
            sb.append(", apply_ids=");
            sb.append(this.apply_ids);
        }
        sb.replace(0, 2, "ReplyFriendApplyResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReplyFriendApplyResponseBody)) {
            return false;
        }
        ReplyFriendApplyResponseBody replyFriendApplyResponseBody = (ReplyFriendApplyResponseBody) obj;
        if (unknownFields().equals(replyFriendApplyResponseBody.unknownFields()) && this.FailedInfos.equals(replyFriendApplyResponseBody.FailedInfos) && this.apply_ids.equals(replyFriendApplyResponseBody.apply_ids)) {
            return true;
        }
        return false;
    }

    public ReplyFriendApplyResponseBody(List<FailedInfo> list, Map<Long, String> map) {
        this(list, map, ByteString.EMPTY);
    }

    public ReplyFriendApplyResponseBody(List<FailedInfo> list, Map<Long, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.FailedInfos = Internal.immutableCopyOf("FailedInfos", list);
        this.apply_ids = Internal.immutableCopyOf("apply_ids", map);
    }
}
