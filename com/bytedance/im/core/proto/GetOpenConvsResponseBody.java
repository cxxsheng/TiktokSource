package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class GetOpenConvsResponseBody extends Message<GetOpenConvsResponseBody, Builder> {
    public static final ProtoAdapter<GetOpenConvsResponseBody> ADAPTER = new ProtoAdapter_GetOpenConvsResponseBody();
    public static final Long DEFAULT_NEXT_OPENCONV_VERSION = 0L;
    public static final Boolean DEFAULT_OPEN_CONV_HAS_MORE = Boolean.FALSE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long next_openconv_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean open_conv_has_more;

    @WireField(adapter = "com.bytedance.im.core.proto.OpenConvsBody#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<OpenConvsBody> open_convs;

    public static final class ProtoAdapter_GetOpenConvsResponseBody extends ProtoAdapter<GetOpenConvsResponseBody> {
        public ProtoAdapter_GetOpenConvsResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetOpenConvsResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetOpenConvsResponseBody redact(GetOpenConvsResponseBody getOpenConvsResponseBody) {
            Builder builderNewBuilder = getOpenConvsResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.open_convs, OpenConvsBody.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetOpenConvsResponseBody getOpenConvsResponseBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, getOpenConvsResponseBody.next_openconv_version) + ProtoAdapter.BOOL.encodedSizeWithTag(2, getOpenConvsResponseBody.open_conv_has_more) + OpenConvsBody.ADAPTER.asRepeated().encodedSizeWithTag(3, getOpenConvsResponseBody.open_convs) + getOpenConvsResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetOpenConvsResponseBody decode(ProtoReader protoReader) {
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
                                builder.open_convs.add(OpenConvsBody.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.open_conv_has_more(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.next_openconv_version(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetOpenConvsResponseBody getOpenConvsResponseBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, getOpenConvsResponseBody.next_openconv_version);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, getOpenConvsResponseBody.open_conv_has_more);
            OpenConvsBody.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, getOpenConvsResponseBody.open_convs);
            protoWriter.writeBytes(getOpenConvsResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetOpenConvsResponseBody, Builder> {
        public Long next_openconv_version;
        public Boolean open_conv_has_more;
        public List<OpenConvsBody> open_convs = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetOpenConvsResponseBody build() {
            return new GetOpenConvsResponseBody(this.next_openconv_version, this.open_conv_has_more, this.open_convs, buildUnknownFields());
        }

        public Builder next_openconv_version(Long l) {
            this.next_openconv_version = l;
            return this;
        }

        public Builder open_conv_has_more(Boolean bool) {
            this.open_conv_has_more = bool;
            return this;
        }

        public Builder open_convs(List<OpenConvsBody> list) {
            Internal.checkElementsNotNull(list);
            this.open_convs = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.next_openconv_version = this.next_openconv_version;
        builder.open_conv_has_more = this.open_conv_has_more;
        builder.open_convs = Internal.copyOf("open_convs", this.open_convs);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Long l = this.next_openconv_version;
            int iHashCode3 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            Boolean bool = this.open_conv_has_more;
            if (bool != null) {
                iHashCode3 = bool.hashCode();
            }
            int iHashCode4 = ((i2 + iHashCode3) * 37) + this.open_convs.hashCode();
            this.hashCode = iHashCode4;
            return iHashCode4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.next_openconv_version != null) {
            sb.append(", next_openconv_version=");
            sb.append(this.next_openconv_version);
        }
        if (this.open_conv_has_more != null) {
            sb.append(", open_conv_has_more=");
            sb.append(this.open_conv_has_more);
        }
        if (!this.open_convs.isEmpty()) {
            sb.append(", open_convs=");
            sb.append(this.open_convs);
        }
        sb.replace(0, 2, "GetOpenConvsResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetOpenConvsResponseBody)) {
            return false;
        }
        GetOpenConvsResponseBody getOpenConvsResponseBody = (GetOpenConvsResponseBody) obj;
        if (unknownFields().equals(getOpenConvsResponseBody.unknownFields()) && Internal.equals(this.next_openconv_version, getOpenConvsResponseBody.next_openconv_version) && Internal.equals(this.open_conv_has_more, getOpenConvsResponseBody.open_conv_has_more) && this.open_convs.equals(getOpenConvsResponseBody.open_convs)) {
            return true;
        }
        return false;
    }

    public GetOpenConvsResponseBody(Long l, Boolean bool, List<OpenConvsBody> list) {
        this(l, bool, list, ByteString.EMPTY);
    }

    public GetOpenConvsResponseBody(Long l, Boolean bool, List<OpenConvsBody> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.next_openconv_version = l;
        this.open_conv_has_more = bool;
        this.open_convs = Internal.immutableCopyOf("open_convs", list);
    }
}
