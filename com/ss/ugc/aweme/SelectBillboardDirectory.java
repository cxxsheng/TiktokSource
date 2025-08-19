package com.ss.ugc.aweme;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class SelectBillboardDirectory extends Message<SelectBillboardDirectory, Builder> {
    public static final ProtoAdapter<SelectBillboardDirectory> ADAPTER = new ProtoAdapter_SelectBillboardDirectory();
    public static final long serialVersionUID = 0;

    @SerializedName("status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int status;

    @SerializedName("term")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long term;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String title;

    public static final class ProtoAdapter_SelectBillboardDirectory extends ProtoAdapter<SelectBillboardDirectory> {
        public ProtoAdapter_SelectBillboardDirectory() {
            super(FieldEncoding.LENGTH_DELIMITED, SelectBillboardDirectory.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SelectBillboardDirectory selectBillboardDirectory) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(selectBillboardDirectory.term)) + ProtoAdapter.STRING.encodedSizeWithTag(2, selectBillboardDirectory.title) + ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(selectBillboardDirectory.status)) + selectBillboardDirectory.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SelectBillboardDirectory decode(ProtoReader protoReader) {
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
                                builder.status(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.term(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SelectBillboardDirectory selectBillboardDirectory) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(selectBillboardDirectory.term));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, selectBillboardDirectory.title);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(selectBillboardDirectory.status));
            protoWriter.writeBytes(selectBillboardDirectory.unknownFields());
        }
    }

    public SelectBillboardDirectory() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<SelectBillboardDirectory, Builder> {
        public int status;
        public long term;
        public String title;

        @Override // com.squareup.wire.Message.Builder
        public SelectBillboardDirectory build() {
            return new SelectBillboardDirectory(Long.valueOf(this.term), this.title, Integer.valueOf(this.status), buildUnknownFields());
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder status(Integer num) {
            if (num == null) {
                return this;
            }
            this.status = num.intValue();
            return this;
        }

        public Builder term(Long l) {
            if (l == null) {
                return this;
            }
            this.term = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.term = this.term;
        builder.title = this.title;
        builder.status = this.status;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.term), this.title, Integer.valueOf(this.status));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", term=");
        sb.append(this.term);
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        sb.append(", status=");
        sb.append(this.status);
        sb.replace(0, 2, "SelectBillboardDirectory{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SelectBillboardDirectory)) {
            return false;
        }
        SelectBillboardDirectory selectBillboardDirectory = (SelectBillboardDirectory) obj;
        if (unknownFields().equals(selectBillboardDirectory.unknownFields()) && Internal.equals(Long.valueOf(this.term), Long.valueOf(selectBillboardDirectory.term)) && Internal.equals(this.title, selectBillboardDirectory.title) && Internal.equals(Integer.valueOf(this.status), Integer.valueOf(selectBillboardDirectory.status))) {
            return true;
        }
        return false;
    }

    public SelectBillboardDirectory(Long l, String str, Integer num) {
        this(l, str, num, ByteString.EMPTY);
    }

    public SelectBillboardDirectory(Long l, String str, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.term = l.longValue();
        this.title = str;
        this.status = num.intValue();
    }
}
