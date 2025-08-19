package com.bytedance.sync.v4.protocal;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class BsyncPayload extends Message<BsyncPayload, Builder> {
    public static final ProtoAdapter<BsyncPayload> ADAPTER = new ProtoAdapter_BsyncPayload();
    public static final Integer DEFAULT_BUSINESS = 0;
    public static final ConsumeType DEFAULT_CONSUME_TYPE = ConsumeType.OneByOne;
    public static final ByteString DEFAULT_DATA = ByteString.EMPTY;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 1)
    public final Integer business;

    @WireField(adapter = "com.bytedance.sync.v4.protocal.ConsumeType#ADAPTER", tag = 2)
    public final ConsumeType consume_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 4)
    public final ByteString data;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String md5;

    public static final class ProtoAdapter_BsyncPayload extends ProtoAdapter<BsyncPayload> {
        public ProtoAdapter_BsyncPayload() {
            super(FieldEncoding.LENGTH_DELIMITED, BsyncPayload.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BsyncPayload redact(BsyncPayload bsyncPayload) {
            Builder builderNewBuilder = bsyncPayload.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BsyncPayload bsyncPayload) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, bsyncPayload.business) + ConsumeType.ADAPTER.encodedSizeWithTag(2, bsyncPayload.consume_type) + ProtoAdapter.STRING.encodedSizeWithTag(3, bsyncPayload.md5) + ProtoAdapter.BYTES.encodedSizeWithTag(4, bsyncPayload.data) + bsyncPayload.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BsyncPayload decode(ProtoReader protoReader) {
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
                                    builder.data(ProtoAdapter.BYTES.decode(protoReader));
                                }
                            } else {
                                builder.md5(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            try {
                                builder.consume_type(ConsumeType.ADAPTER.decode(protoReader));
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.sy.v4.protocal.BsyncPayload$ProtoAdapter_BsyncPayload", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                            }
                        }
                    } else {
                        builder.business(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BsyncPayload bsyncPayload) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, bsyncPayload.business);
            ConsumeType.ADAPTER.encodeWithTag(protoWriter, 2, bsyncPayload.consume_type);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, bsyncPayload.md5);
            ProtoAdapter.BYTES.encodeWithTag(protoWriter, 4, bsyncPayload.data);
            protoWriter.writeBytes(bsyncPayload.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.business = this.business;
        builder.consume_type = this.consume_type;
        builder.md5 = this.md5;
        builder.data = this.data;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<BsyncPayload, Builder> {
        public Integer business;
        public ConsumeType consume_type;
        public ByteString data;
        public String md5;

        @Override // com.squareup.wire.Message.Builder
        public BsyncPayload build() {
            Integer num = this.business;
            if (num != null) {
                return new BsyncPayload(this.business, this.consume_type, this.md5, this.data, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(num, "business");
        }

        public Builder business(Integer num) {
            this.business = num;
            return this;
        }

        public Builder consume_type(ConsumeType consumeType) {
            this.consume_type = consumeType;
            return this;
        }

        public Builder data(ByteString byteString) {
            this.data = byteString;
            return this;
        }

        public Builder md5(String str) {
            this.md5 = str;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = ((unknownFields().hashCode() * 37) + this.business.hashCode()) * 37;
            ConsumeType consumeType = this.consume_type;
            int iHashCode4 = 0;
            if (consumeType != null) {
                iHashCode = consumeType.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            String str = this.md5;
            if (str != null) {
                iHashCode2 = str.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            ByteString byteString = this.data;
            if (byteString != null) {
                iHashCode4 = byteString.hashCode();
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
        sb.append(", business=");
        sb.append(this.business);
        if (this.consume_type != null) {
            sb.append(", consume_type=");
            sb.append(this.consume_type);
        }
        if (this.md5 != null) {
            sb.append(", md5=");
            sb.append(this.md5);
        }
        if (this.data != null) {
            sb.append(", data=");
            sb.append(this.data);
        }
        sb.replace(0, 2, "BsyncPayload{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BsyncPayload)) {
            return false;
        }
        BsyncPayload bsyncPayload = (BsyncPayload) obj;
        if (unknownFields().equals(bsyncPayload.unknownFields()) && this.business.equals(bsyncPayload.business) && Internal.equals(this.consume_type, bsyncPayload.consume_type) && Internal.equals(this.md5, bsyncPayload.md5) && Internal.equals(this.data, bsyncPayload.data)) {
            return true;
        }
        return false;
    }

    public BsyncPayload(Integer num, ConsumeType consumeType, String str, ByteString byteString) {
        this(num, consumeType, str, byteString, ByteString.EMPTY);
    }

    public BsyncPayload(Integer num, ConsumeType consumeType, String str, ByteString byteString, ByteString byteString2) {
        super(ADAPTER, byteString2);
        this.business = num;
        this.consume_type = consumeType;
        this.md5 = str;
        this.data = byteString;
    }
}
