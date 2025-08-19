package com.ss.ugc.live.sdk.msg.unify.data.idl;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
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
public final class UMGWEventData extends AndroidMessage<UMGWEventData, Builder> {
    public static final ProtoAdapter<UMGWEventData> ADAPTER;
    public static final Parcelable.Creator<UMGWEventData> CREATOR;
    public static final Integer DEFAULT_METHOD;
    public static final ByteString DEFAULT_PAYLOAD;
    public static final Integer DEFAULT_SERVICE;
    public static final Long DEFAULT_TOKEN;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer method;

    @WireField(adapter = "com.ss.ugc.live.sdk.msg.UMGWCustomData#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<UMGWCustomData> params;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 5)
    public final ByteString payload;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer service;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long token;

    public static final class ProtoAdapter_UMGWEventData extends ProtoAdapter<UMGWEventData> {
        public ProtoAdapter_UMGWEventData() {
            super(FieldEncoding.LENGTH_DELIMITED, UMGWEventData.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UMGWEventData redact(UMGWEventData uMGWEventData) {
            Builder builderNewBuilder = uMGWEventData.newBuilder();
            Internal.redactElements(builderNewBuilder.params, UMGWCustomData.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UMGWEventData uMGWEventData) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, uMGWEventData.service) + protoAdapter.encodedSizeWithTag(2, uMGWEventData.method) + ProtoAdapter.INT64.encodedSizeWithTag(3, uMGWEventData.token) + UMGWCustomData.ADAPTER.asRepeated().encodedSizeWithTag(4, uMGWEventData.params) + ProtoAdapter.BYTES.encodedSizeWithTag(5, uMGWEventData.payload) + uMGWEventData.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UMGWEventData decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.payload(ProtoAdapter.BYTES.decode(protoReader));
                                    }
                                } else {
                                    builder.params.add(UMGWCustomData.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.token(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.method(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.service(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, UMGWEventData uMGWEventData) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, uMGWEventData.service);
            protoAdapter.encodeWithTag(protoWriter, 2, uMGWEventData.method);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, uMGWEventData.token);
            UMGWCustomData.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, uMGWEventData.params);
            ProtoAdapter.BYTES.encodeWithTag(protoWriter, 5, uMGWEventData.payload);
            protoWriter.writeBytes(uMGWEventData.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<UMGWEventData, Builder> {
        public Integer service = 0;
        public Integer method = 0;
        public Long token = 0L;
        public ByteString payload = ByteString.EMPTY;
        public List<UMGWCustomData> params = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public UMGWEventData build() {
            return new UMGWEventData(this.service, this.method, this.token, this.params, this.payload, buildUnknownFields());
        }

        public Builder method(Integer num) {
            this.method = num;
            return this;
        }

        public Builder payload(ByteString byteString) {
            this.payload = byteString;
            return this;
        }

        public Builder service(Integer num) {
            this.service = num;
            return this;
        }

        public Builder token(Long l) {
            this.token = l;
            return this;
        }

        public Builder params(List<UMGWCustomData> list) {
            Internal.checkElementsNotNull(list);
            this.params = list;
            return this;
        }
    }

    static {
        ProtoAdapter_UMGWEventData protoAdapter_UMGWEventData = new ProtoAdapter_UMGWEventData();
        ADAPTER = protoAdapter_UMGWEventData;
        CREATOR = AndroidMessage.newCreator(protoAdapter_UMGWEventData);
        DEFAULT_SERVICE = 0;
        DEFAULT_METHOD = 0;
        DEFAULT_TOKEN = 0L;
        DEFAULT_PAYLOAD = ByteString.EMPTY;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.service = this.service;
        builder.method = this.method;
        builder.token = this.token;
        builder.params = Internal.copyOf("params", this.params);
        builder.payload = this.payload;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode4 = unknownFields().hashCode() * 37;
            Integer num = this.service;
            int iHashCode5 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
            Integer num2 = this.method;
            if (num2 != null) {
                iHashCode2 = num2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l = this.token;
            if (l != null) {
                iHashCode3 = l.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int iHashCode6 = (((i3 + iHashCode3) * 37) + this.params.hashCode()) * 37;
            ByteString byteString = this.payload;
            if (byteString != null) {
                iHashCode5 = byteString.hashCode();
            }
            int i4 = iHashCode6 + iHashCode5;
            this.hashCode = i4;
            return i4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.service != null) {
            sb.append(", service=");
            sb.append(this.service);
        }
        if (this.method != null) {
            sb.append(", method=");
            sb.append(this.method);
        }
        if (this.token != null) {
            sb.append(", token=");
            sb.append(this.token);
        }
        List<UMGWCustomData> list = this.params;
        if (list != null && !list.isEmpty()) {
            sb.append(", params=");
            sb.append(this.params);
        }
        sb.replace(0, 2, "UMGWEventData{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UMGWEventData)) {
            return false;
        }
        UMGWEventData uMGWEventData = (UMGWEventData) obj;
        if (unknownFields().equals(uMGWEventData.unknownFields()) && Internal.equals(this.service, uMGWEventData.service) && Internal.equals(this.method, uMGWEventData.method) && Internal.equals(this.token, uMGWEventData.token) && this.params.equals(uMGWEventData.params) && Internal.equals(this.payload, uMGWEventData.payload)) {
            return true;
        }
        return false;
    }

    public UMGWEventData(Integer num, Integer num2, Long l, List<UMGWCustomData> list, ByteString byteString) {
        this(num, num2, l, list, byteString, ByteString.EMPTY);
    }

    public UMGWEventData(Integer num, Integer num2, Long l, List<UMGWCustomData> list, ByteString byteString, ByteString byteString2) {
        super(ADAPTER, byteString2);
        this.service = num;
        this.method = num2;
        this.token = l;
        this.params = Internal.immutableCopyOf("params", list);
        this.payload = byteString;
    }
}
