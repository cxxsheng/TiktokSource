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
public final class ClientCacheStrategy extends Message<ClientCacheStrategy, Builder> {
    public static final ProtoAdapter<ClientCacheStrategy> ADAPTER = new ProtoAdapter_ClientCacheStrategy();
    public static final long serialVersionUID = 0;

    @SerializedName("action")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int action;

    @SerializedName("msg")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String msg;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int type;

    public static final class ProtoAdapter_ClientCacheStrategy extends ProtoAdapter<ClientCacheStrategy> {
        public ProtoAdapter_ClientCacheStrategy() {
            super(FieldEncoding.LENGTH_DELIMITED, ClientCacheStrategy.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ClientCacheStrategy clientCacheStrategy) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, Integer.valueOf(clientCacheStrategy.type)) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(clientCacheStrategy.action)) + ProtoAdapter.STRING.encodedSizeWithTag(3, clientCacheStrategy.msg) + clientCacheStrategy.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ClientCacheStrategy decode(ProtoReader protoReader) {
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
                                builder.msg(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.action(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ClientCacheStrategy clientCacheStrategy) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(clientCacheStrategy.type));
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(clientCacheStrategy.action));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, clientCacheStrategy.msg);
            protoWriter.writeBytes(clientCacheStrategy.unknownFields());
        }
    }

    public ClientCacheStrategy() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ClientCacheStrategy, Builder> {
        public int action;
        public String msg;
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public ClientCacheStrategy build() {
            return new ClientCacheStrategy(Integer.valueOf(this.type), Integer.valueOf(this.action), this.msg, buildUnknownFields());
        }

        public Builder msg(String str) {
            this.msg = str;
            return this;
        }

        public Builder action(Integer num) {
            if (num == null) {
                return this;
            }
            this.action = num.intValue();
            return this;
        }

        public Builder type(Integer num) {
            if (num == null) {
                return this;
            }
            this.type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.type = this.type;
        builder.action = this.action;
        builder.msg = this.msg;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.type), Integer.valueOf(this.action), this.msg);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", action=");
        sb.append(this.action);
        if (this.msg != null) {
            sb.append(", msg=");
            sb.append(this.msg);
        }
        sb.replace(0, 2, "ClientCacheStrategy{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClientCacheStrategy)) {
            return false;
        }
        ClientCacheStrategy clientCacheStrategy = (ClientCacheStrategy) obj;
        if (unknownFields().equals(clientCacheStrategy.unknownFields()) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(clientCacheStrategy.type)) && Internal.equals(Integer.valueOf(this.action), Integer.valueOf(clientCacheStrategy.action)) && Internal.equals(this.msg, clientCacheStrategy.msg)) {
            return true;
        }
        return false;
    }

    public ClientCacheStrategy(Integer num, Integer num2, String str) {
        this(num, num2, str, ByteString.EMPTY);
    }

    public ClientCacheStrategy(Integer num, Integer num2, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = num.intValue();
        this.action = num2.intValue();
        this.msg = str;
    }
}
