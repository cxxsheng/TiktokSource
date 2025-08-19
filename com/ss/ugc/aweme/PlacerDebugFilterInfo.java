package com.ss.ugc.aweme;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class PlacerDebugFilterInfo extends Message<PlacerDebugFilterInfo, Builder> {
    public static final ProtoAdapter<PlacerDebugFilterInfo> ADAPTER = new ProtoAdapter_PlacerDebugFilterInfo();
    public static final long serialVersionUID = 0;

    @SerializedName("filter_reason")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String filterReason;

    @SerializedName("item_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long itemId;

    public static final class ProtoAdapter_PlacerDebugFilterInfo extends ProtoAdapter<PlacerDebugFilterInfo> {
        public ProtoAdapter_PlacerDebugFilterInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, PlacerDebugFilterInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PlacerDebugFilterInfo placerDebugFilterInfo) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(placerDebugFilterInfo.itemId)) + ProtoAdapter.STRING.encodedSizeWithTag(2, placerDebugFilterInfo.filterReason) + placerDebugFilterInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PlacerDebugFilterInfo decode(ProtoReader protoReader) {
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
                            builder.filter_reason(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.item_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, PlacerDebugFilterInfo placerDebugFilterInfo) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(placerDebugFilterInfo.itemId));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, placerDebugFilterInfo.filterReason);
            protoWriter.writeBytes(placerDebugFilterInfo.unknownFields());
        }
    }

    public PlacerDebugFilterInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<PlacerDebugFilterInfo, Builder> {
        public String filter_reason;
        public long item_id;

        @Override // com.squareup.wire.Message.Builder
        public PlacerDebugFilterInfo build() {
            return new PlacerDebugFilterInfo(Long.valueOf(this.item_id), this.filter_reason, buildUnknownFields());
        }

        public Builder filter_reason(String str) {
            this.filter_reason = str;
            return this;
        }

        public Builder item_id(Long l) {
            if (l == null) {
                return this;
            }
            this.item_id = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.item_id = this.itemId;
        builder.filter_reason = this.filterReason;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.itemId), this.filterReason);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", item_id=");
        sb.append(this.itemId);
        if (this.filterReason != null) {
            sb.append(", filter_reason=");
            sb.append(this.filterReason);
        }
        sb.replace(0, 2, "PlacerDebugFilterInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlacerDebugFilterInfo)) {
            return false;
        }
        PlacerDebugFilterInfo placerDebugFilterInfo = (PlacerDebugFilterInfo) obj;
        if (unknownFields().equals(placerDebugFilterInfo.unknownFields()) && Internal.equals(Long.valueOf(this.itemId), Long.valueOf(placerDebugFilterInfo.itemId)) && Internal.equals(this.filterReason, placerDebugFilterInfo.filterReason)) {
            return true;
        }
        return false;
    }

    public PlacerDebugFilterInfo(Long l, String str) {
        this(l, str, ByteString.EMPTY);
    }

    public PlacerDebugFilterInfo(Long l, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.itemId = l.longValue();
        this.filterReason = str;
    }
}
