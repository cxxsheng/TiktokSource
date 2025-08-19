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
public final class BlockMembersResponseBody extends Message<BlockMembersResponseBody, Builder> {
    public static final ProtoAdapter<BlockMembersResponseBody> ADAPTER = new ProtoAdapter_BlockMembersResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> failed_members;

    public static final class Builder extends Message.Builder<BlockMembersResponseBody, Builder> {
        public List<Long> failed_members = Internal.newMutableList();
        public Map<String, String> ext = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public BlockMembersResponseBody build() {
            return new BlockMembersResponseBody(this.failed_members, this.ext, buildUnknownFields());
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }

        public Builder failed_members(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.failed_members = list;
            return this;
        }
    }

    public static final class ProtoAdapter_BlockMembersResponseBody extends ProtoAdapter<BlockMembersResponseBody> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_BlockMembersResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BlockMembersResponseBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BlockMembersResponseBody redact(BlockMembersResponseBody blockMembersResponseBody) {
            Builder builderNewBuilder = blockMembersResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BlockMembersResponseBody blockMembersResponseBody) {
            return ProtoAdapter.INT64.asRepeated().encodedSizeWithTag(1, blockMembersResponseBody.failed_members) + this.ext.encodedSizeWithTag(2, blockMembersResponseBody.ext) + blockMembersResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BlockMembersResponseBody decode(ProtoReader protoReader) {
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
                            builder.ext.putAll(this.ext.decode(protoReader));
                        }
                    } else {
                        builder.failed_members.add(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BlockMembersResponseBody blockMembersResponseBody) {
            ProtoAdapter.INT64.asRepeated().encodeWithTag(protoWriter, 1, blockMembersResponseBody.failed_members);
            this.ext.encodeWithTag(protoWriter, 2, blockMembersResponseBody.ext);
            protoWriter.writeBytes(blockMembersResponseBody.unknownFields());
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((unknownFields().hashCode() * 37) + this.failed_members.hashCode()) * 37) + this.ext.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.failed_members = Internal.copyOf("failed_members", this.failed_members);
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.failed_members.isEmpty()) {
            sb.append(", failed_members=");
            sb.append(this.failed_members);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        sb.replace(0, 2, "BlockMembersResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BlockMembersResponseBody)) {
            return false;
        }
        BlockMembersResponseBody blockMembersResponseBody = (BlockMembersResponseBody) obj;
        if (unknownFields().equals(blockMembersResponseBody.unknownFields()) && this.failed_members.equals(blockMembersResponseBody.failed_members) && this.ext.equals(blockMembersResponseBody.ext)) {
            return true;
        }
        return false;
    }

    public BlockMembersResponseBody(List<Long> list, Map<String, String> map) {
        this(list, map, ByteString.EMPTY);
    }

    public BlockMembersResponseBody(List<Long> list, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.failed_members = Internal.immutableCopyOf("failed_members", list);
        this.ext = Internal.immutableCopyOf("ext", map);
    }
}
