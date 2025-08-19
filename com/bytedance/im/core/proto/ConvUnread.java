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
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ConvUnread extends Message<ConvUnread, Builder> {
    public static final ProtoAdapter<ConvUnread> ADAPTER = new ProtoAdapter_ConvUnread();
    public static final Integer DEFAULT_BADGE_COUNT = 0;
    public static final Integer DEFAULT_READ_BADGE_COUNT = 0;
    public static final long serialVersionUID = 0;

    @SerializedName("badge_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer badge_count;

    @SerializedName("read_badge_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer read_badge_count;

    public static final class ProtoAdapter_ConvUnread extends ProtoAdapter<ConvUnread> {
        public ProtoAdapter_ConvUnread() {
            super(FieldEncoding.LENGTH_DELIMITED, ConvUnread.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConvUnread redact(ConvUnread convUnread) {
            Builder builderNewBuilder = convUnread.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConvUnread convUnread) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, convUnread.badge_count) + protoAdapter.encodedSizeWithTag(2, convUnread.read_badge_count) + convUnread.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConvUnread decode(ProtoReader protoReader) {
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
                            builder.read_badge_count(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.badge_count(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ConvUnread convUnread) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, convUnread.badge_count);
            protoAdapter.encodeWithTag(protoWriter, 2, convUnread.read_badge_count);
            protoWriter.writeBytes(convUnread.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ConvUnread, Builder> {
        public Integer badge_count;
        public Integer read_badge_count;

        @Override // com.squareup.wire.Message.Builder
        public ConvUnread build() {
            return new ConvUnread(this.badge_count, this.read_badge_count, buildUnknownFields());
        }

        public Builder badge_count(Integer num) {
            this.badge_count = num;
            return this;
        }

        public Builder read_badge_count(Integer num) {
            this.read_badge_count = num;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.badge_count = this.badge_count;
        builder.read_badge_count = this.read_badge_count;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConvUnread");
        sb.append(GsonProtectorUtils.toJson(GsonUtil.getGson(), this));
        return StringBuilderCache.release(sb);
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Integer num = this.badge_count;
            int iHashCode3 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            Integer num2 = this.read_badge_count;
            if (num2 != null) {
                iHashCode3 = num2.hashCode();
            }
            int i3 = i2 + iHashCode3;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConvUnread)) {
            return false;
        }
        ConvUnread convUnread = (ConvUnread) obj;
        if (unknownFields().equals(convUnread.unknownFields()) && Internal.equals(this.badge_count, convUnread.badge_count) && Internal.equals(this.read_badge_count, convUnread.read_badge_count)) {
            return true;
        }
        return false;
    }

    public ConvUnread(Integer num, Integer num2) {
        this(num, num2, ByteString.EMPTY);
    }

    public ConvUnread(Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.badge_count = num;
        this.read_badge_count = num2;
    }
}
