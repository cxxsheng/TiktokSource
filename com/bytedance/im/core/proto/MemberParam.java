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
public final class MemberParam extends Message<MemberParam, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long local_member_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer use_new_member_sync;
    public static final ProtoAdapter<MemberParam> ADAPTER = new ProtoAdapter_MemberParam();
    public static final Integer DEFAULT_USE_NEW_MEMBER_SYNC = 0;
    public static final Long DEFAULT_LOCAL_MEMBER_VERSION = 0L;

    public static final class ProtoAdapter_MemberParam extends ProtoAdapter<MemberParam> {
        public ProtoAdapter_MemberParam() {
            super(FieldEncoding.LENGTH_DELIMITED, MemberParam.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MemberParam redact(MemberParam memberParam) {
            Builder builderNewBuilder = memberParam.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MemberParam memberParam) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, memberParam.use_new_member_sync) + ProtoAdapter.INT64.encodedSizeWithTag(2, memberParam.local_member_version) + memberParam.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MemberParam decode(ProtoReader protoReader) {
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
                            builder.local_member_version(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.use_new_member_sync(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MemberParam memberParam) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, memberParam.use_new_member_sync);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, memberParam.local_member_version);
            protoWriter.writeBytes(memberParam.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MemberParam, Builder> {
        public Long local_member_version;
        public Integer use_new_member_sync;

        @Override // com.squareup.wire.Message.Builder
        public MemberParam build() {
            return new MemberParam(this.use_new_member_sync, this.local_member_version, buildUnknownFields());
        }

        public Builder local_member_version(Long l) {
            this.local_member_version = l;
            return this;
        }

        public Builder use_new_member_sync(Integer num) {
            this.use_new_member_sync = num;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.use_new_member_sync = this.use_new_member_sync;
        builder.local_member_version = this.local_member_version;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Integer num = this.use_new_member_sync;
            int iHashCode3 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            Long l = this.local_member_version;
            if (l != null) {
                iHashCode3 = l.hashCode();
            }
            int i3 = i2 + iHashCode3;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.use_new_member_sync != null) {
            sb.append(", use_new_member_sync=");
            sb.append(this.use_new_member_sync);
        }
        if (this.local_member_version != null) {
            sb.append(", local_member_version=");
            sb.append(this.local_member_version);
        }
        sb.replace(0, 2, "MemberParam{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MemberParam)) {
            return false;
        }
        MemberParam memberParam = (MemberParam) obj;
        if (unknownFields().equals(memberParam.unknownFields()) && Internal.equals(this.use_new_member_sync, memberParam.use_new_member_sync) && Internal.equals(this.local_member_version, memberParam.local_member_version)) {
            return true;
        }
        return false;
    }

    public MemberParam(Integer num, Long l) {
        this(num, l, ByteString.EMPTY);
    }

    public MemberParam(Integer num, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.use_new_member_sync = num;
        this.local_member_version = l;
    }
}
