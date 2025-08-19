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
public final class MateRelationStruct extends Message<MateRelationStruct, Builder> {
    public static final ProtoAdapter<MateRelationStruct> ADAPTER = new ProtoAdapter_MateRelationStruct();
    public static final long serialVersionUID = 0;

    @SerializedName("mate_apply_uid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long mateApplyUid;

    public static final class ProtoAdapter_MateRelationStruct extends ProtoAdapter<MateRelationStruct> {
        public ProtoAdapter_MateRelationStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, MateRelationStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MateRelationStruct mateRelationStruct) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(mateRelationStruct.mateApplyUid)) + mateRelationStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MateRelationStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.mate_apply_uid(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MateRelationStruct mateRelationStruct) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(mateRelationStruct.mateApplyUid));
            protoWriter.writeBytes(mateRelationStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MateRelationStruct, Builder> {
        public long mate_apply_uid;

        @Override // com.squareup.wire.Message.Builder
        public MateRelationStruct build() {
            return new MateRelationStruct(Long.valueOf(this.mate_apply_uid), buildUnknownFields());
        }

        public Builder mate_apply_uid(Long l) {
            if (l == null) {
                return this;
            }
            this.mate_apply_uid = l.longValue();
            return this;
        }
    }

    public MateRelationStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.mateApplyUid));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.mate_apply_uid = this.mateApplyUid;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", mate_apply_uid=");
        sb.append(this.mateApplyUid);
        sb.replace(0, 2, "MateRelationStruct{");
        sb.append('}');
        return sb.toString();
    }

    public MateRelationStruct(Long l) {
        this(l, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MateRelationStruct)) {
            return false;
        }
        MateRelationStruct mateRelationStruct = (MateRelationStruct) obj;
        if (unknownFields().equals(mateRelationStruct.unknownFields()) && Internal.equals(Long.valueOf(this.mateApplyUid), Long.valueOf(mateRelationStruct.mateApplyUid))) {
            return true;
        }
        return false;
    }

    public MateRelationStruct(Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.mateApplyUid = l.longValue();
    }
}
