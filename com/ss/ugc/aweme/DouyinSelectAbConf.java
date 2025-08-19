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
public final class DouyinSelectAbConf extends Message<DouyinSelectAbConf, Builder> {
    public static final ProtoAdapter<DouyinSelectAbConf> ADAPTER = new ProtoAdapter_DouyinSelectAbConf();
    public static final long serialVersionUID = 0;

    @SerializedName("digg_recall_btn")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long diggRecallBtn;

    public static final class ProtoAdapter_DouyinSelectAbConf extends ProtoAdapter<DouyinSelectAbConf> {
        public ProtoAdapter_DouyinSelectAbConf() {
            super(FieldEncoding.LENGTH_DELIMITED, DouyinSelectAbConf.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DouyinSelectAbConf douyinSelectAbConf) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(douyinSelectAbConf.diggRecallBtn)) + douyinSelectAbConf.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DouyinSelectAbConf decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.digg_recall_btn(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DouyinSelectAbConf douyinSelectAbConf) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(douyinSelectAbConf.diggRecallBtn));
            protoWriter.writeBytes(douyinSelectAbConf.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<DouyinSelectAbConf, Builder> {
        public long digg_recall_btn;

        @Override // com.squareup.wire.Message.Builder
        public DouyinSelectAbConf build() {
            return new DouyinSelectAbConf(Long.valueOf(this.digg_recall_btn), buildUnknownFields());
        }

        public Builder digg_recall_btn(Long l) {
            if (l == null) {
                return this;
            }
            this.digg_recall_btn = l.longValue();
            return this;
        }
    }

    public DouyinSelectAbConf() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.diggRecallBtn));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.digg_recall_btn = this.diggRecallBtn;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", digg_recall_btn=");
        sb.append(this.diggRecallBtn);
        sb.replace(0, 2, "DouyinSelectAbConf{");
        sb.append('}');
        return sb.toString();
    }

    public DouyinSelectAbConf(Long l) {
        this(l, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DouyinSelectAbConf)) {
            return false;
        }
        DouyinSelectAbConf douyinSelectAbConf = (DouyinSelectAbConf) obj;
        if (unknownFields().equals(douyinSelectAbConf.unknownFields()) && Internal.equals(Long.valueOf(this.diggRecallBtn), Long.valueOf(douyinSelectAbConf.diggRecallBtn))) {
            return true;
        }
        return false;
    }

    public DouyinSelectAbConf(Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.diggRecallBtn = l.longValue();
    }
}
