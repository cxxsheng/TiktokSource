package com.bytedance.im.core.proto;

import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ConvUnreadUnion extends Message<ConvUnreadUnion, Builder> {
    public static final ProtoAdapter<ConvUnreadUnion> ADAPTER = new ProtoAdapter_ConvUnreadUnion();
    public static final long serialVersionUID = 0;

    @SerializedName("ConvUnreadInfo")
    @WireField(adapter = "com.bytedance.im.core.proto.ConvUnread#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Map<Integer, ConvUnread> ConvUnreadInfo;

    public static final class Builder extends Message.Builder<ConvUnreadUnion, Builder> {
        public Map<Integer, ConvUnread> ConvUnreadInfo = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public ConvUnreadUnion build() {
            return new ConvUnreadUnion(this.ConvUnreadInfo, buildUnknownFields());
        }

        public Builder ConvUnreadInfo(Map<Integer, ConvUnread> map) {
            Internal.checkElementsNotNull(map);
            this.ConvUnreadInfo = map;
            return this;
        }
    }

    public static final class ProtoAdapter_ConvUnreadUnion extends ProtoAdapter<ConvUnreadUnion> {
        public final ProtoAdapter<Map<Integer, ConvUnread>> ConvUnreadInfo;

        public ProtoAdapter_ConvUnreadUnion() {
            super(FieldEncoding.LENGTH_DELIMITED, ConvUnreadUnion.class);
            this.ConvUnreadInfo = ProtoAdapter.newMapAdapter(ProtoAdapter.INT32, ConvUnread.ADAPTER);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConvUnreadUnion convUnreadUnion) {
            return this.ConvUnreadInfo.encodedSizeWithTag(1, convUnreadUnion.ConvUnreadInfo) + convUnreadUnion.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConvUnreadUnion redact(ConvUnreadUnion convUnreadUnion) {
            Builder builderNewBuilder = convUnreadUnion.newBuilder();
            Internal.redactElements(builderNewBuilder.ConvUnreadInfo, ConvUnread.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConvUnreadUnion decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.ConvUnreadInfo.putAll(this.ConvUnreadInfo.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ConvUnreadUnion convUnreadUnion) {
            this.ConvUnreadInfo.encodeWithTag(protoWriter, 1, convUnreadUnion.ConvUnreadInfo);
            protoWriter.writeBytes(convUnreadUnion.unknownFields());
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.ConvUnreadInfo.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.ConvUnreadInfo = Internal.copyOf("ConvUnreadInfo", this.ConvUnreadInfo);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConvUnreadUnion");
        sb.append(GsonProtectorUtils.toJson(GsonUtil.getGson(), this));
        return StringBuilderCache.release(sb);
    }

    public ConvUnreadUnion(Map<Integer, ConvUnread> map) {
        this(map, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConvUnreadUnion)) {
            return false;
        }
        ConvUnreadUnion convUnreadUnion = (ConvUnreadUnion) obj;
        if (unknownFields().equals(convUnreadUnion.unknownFields()) && this.ConvUnreadInfo.equals(convUnreadUnion.ConvUnreadInfo)) {
            return true;
        }
        return false;
    }

    public ConvUnreadUnion(Map<Integer, ConvUnread> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.ConvUnreadInfo = Internal.immutableCopyOf("ConvUnreadInfo", map);
    }
}
