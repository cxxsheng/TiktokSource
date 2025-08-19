package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class HintInfo extends Message<HintInfo, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long end_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String hint_string;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer hint_type;
    public static final ProtoAdapter<HintInfo> ADAPTER = new ProtoAdapter_HintInfo();
    public static final Integer DEFAULT_HINT_TYPE = 0;
    public static final Long DEFAULT_END_TIME = 0L;

    public static final class ProtoAdapter_HintInfo extends ProtoAdapter<HintInfo> {
        public ProtoAdapter_HintInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, HintInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public HintInfo redact(HintInfo hintInfo) {
            Builder builderNewBuilder = hintInfo.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(HintInfo hintInfo) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, hintInfo.hint_type) + ProtoAdapter.STRING.encodedSizeWithTag(2, hintInfo.hint_string) + ProtoAdapter.INT64.encodedSizeWithTag(3, hintInfo.end_time) + hintInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public HintInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.end_time(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.hint_string(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.hint_type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, HintInfo hintInfo) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, hintInfo.hint_type);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, hintInfo.hint_string);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, hintInfo.end_time);
            protoWriter.writeBytes(hintInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<HintInfo, Builder> {
        public Long end_time;
        public String hint_string;
        public Integer hint_type;

        @Override // com.squareup.wire.Message.Builder
        public HintInfo build() {
            return new HintInfo(this.hint_type, this.hint_string, this.end_time, buildUnknownFields());
        }

        public Builder end_time(Long l) {
            this.end_time = l;
            return this;
        }

        public Builder hint_string(String str) {
            this.hint_string = str;
            return this;
        }

        public Builder hint_type(Integer num) {
            this.hint_type = num;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.hint_type = this.hint_type;
        builder.hint_string = this.hint_string;
        builder.end_time = this.end_time;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            Integer num = this.hint_type;
            int iHashCode4 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            String str = this.hint_string;
            if (str != null) {
                iHashCode2 = str.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l = this.end_time;
            if (l != null) {
                iHashCode4 = l.hashCode();
            }
            int i4 = i3 + iHashCode4;
            this.hashCode = i4;
            return i4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.hint_type != null) {
            sb.append(", hint_type=");
            sb.append(this.hint_type);
        }
        if (this.hint_string != null) {
            sb.append(", hint_string=");
            sb.append(this.hint_string);
        }
        if (this.end_time != null) {
            sb.append(", end_time=");
            sb.append(this.end_time);
        }
        sb.replace(0, 2, "HintInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HintInfo)) {
            return false;
        }
        HintInfo hintInfo = (HintInfo) obj;
        if (unknownFields().equals(hintInfo.unknownFields()) && Internal.equals(this.hint_type, hintInfo.hint_type) && Internal.equals(this.hint_string, hintInfo.hint_string) && Internal.equals(this.end_time, hintInfo.end_time)) {
            return true;
        }
        return false;
    }

    public HintInfo(Integer num, String str, Long l) {
        this(num, str, l, ByteString.EMPTY);
    }

    public HintInfo(Integer num, String str, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.hint_type = num;
        this.hint_string = str;
        this.end_time = l;
    }
}
