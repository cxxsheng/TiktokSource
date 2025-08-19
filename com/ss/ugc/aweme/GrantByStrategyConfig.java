package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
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

/* loaded from: classes49.dex */
public final class GrantByStrategyConfig extends Message<GrantByStrategyConfig, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("certificate")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String certificate;

    @SerializedName("grant_strategy_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String grantStrategyType;

    @SerializedName("send_uniq_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String sendUniqId;

    @SerializedName("sign")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String sign;

    @SerializedName("timestamp")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public long timestamp;
    public static final Parcelable.Creator<GrantByStrategyConfig> CREATOR = new C445510HSg(GrantByStrategyConfig.class);
    public static final ProtoAdapter<GrantByStrategyConfig> ADAPTER = new ProtoAdapter_GrantByStrategyConfig();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.grantStrategyType);
        parcel.writeString(this.certificate);
        parcel.writeString(this.sign);
        parcel.writeLong(this.timestamp);
        parcel.writeString(this.sendUniqId);
    }

    public static final class ProtoAdapter_GrantByStrategyConfig extends ProtoAdapter<GrantByStrategyConfig> {
        public ProtoAdapter_GrantByStrategyConfig() {
            super(FieldEncoding.LENGTH_DELIMITED, GrantByStrategyConfig.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GrantByStrategyConfig grantByStrategyConfig) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, grantByStrategyConfig.grantStrategyType) + protoAdapter.encodedSizeWithTag(2, grantByStrategyConfig.certificate) + protoAdapter.encodedSizeWithTag(3, grantByStrategyConfig.sign) + ProtoAdapter.INT64.encodedSizeWithTag(4, Long.valueOf(grantByStrategyConfig.timestamp)) + protoAdapter.encodedSizeWithTag(5, grantByStrategyConfig.sendUniqId) + grantByStrategyConfig.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GrantByStrategyConfig decode(ProtoReader protoReader) {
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
                                        builder.send_uniq_id(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.timestamp(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.sign(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.certificate(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.grant_strategy_type(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GrantByStrategyConfig grantByStrategyConfig) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, grantByStrategyConfig.grantStrategyType);
            protoAdapter.encodeWithTag(protoWriter, 2, grantByStrategyConfig.certificate);
            protoAdapter.encodeWithTag(protoWriter, 3, grantByStrategyConfig.sign);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 4, Long.valueOf(grantByStrategyConfig.timestamp));
            protoAdapter.encodeWithTag(protoWriter, 5, grantByStrategyConfig.sendUniqId);
            protoWriter.writeBytes(grantByStrategyConfig.unknownFields());
        }
    }

    public GrantByStrategyConfig() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<GrantByStrategyConfig, Builder> {
        public String certificate;
        public String grant_strategy_type;
        public String send_uniq_id;
        public String sign;
        public long timestamp;

        @Override // com.squareup.wire.Message.Builder
        public GrantByStrategyConfig build() {
            return new GrantByStrategyConfig(this.grant_strategy_type, this.certificate, this.sign, Long.valueOf(this.timestamp), this.send_uniq_id, buildUnknownFields());
        }

        public Builder certificate(String str) {
            this.certificate = str;
            return this;
        }

        public Builder grant_strategy_type(String str) {
            this.grant_strategy_type = str;
            return this;
        }

        public Builder send_uniq_id(String str) {
            this.send_uniq_id = str;
            return this;
        }

        public Builder sign(String str) {
            this.sign = str;
            return this;
        }

        public Builder timestamp(Long l) {
            if (l == null) {
                return this;
            }
            this.timestamp = l.longValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.grantStrategyType, this.certificate, this.sign, Long.valueOf(this.timestamp), this.sendUniqId);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.grant_strategy_type = this.grantStrategyType;
        builder.certificate = this.certificate;
        builder.sign = this.sign;
        builder.timestamp = this.timestamp;
        builder.send_uniq_id = this.sendUniqId;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.grantStrategyType != null) {
            sb.append(", grant_strategy_type=");
            sb.append(this.grantStrategyType);
        }
        if (this.certificate != null) {
            sb.append(", certificate=");
            sb.append(this.certificate);
        }
        if (this.sign != null) {
            sb.append(", sign=");
            sb.append(this.sign);
        }
        sb.append(", timestamp=");
        sb.append(this.timestamp);
        if (this.sendUniqId != null) {
            sb.append(", send_uniq_id=");
            sb.append(this.sendUniqId);
        }
        sb.replace(0, 2, "GrantByStrategyConfig{");
        sb.append('}');
        return sb.toString();
    }

    public GrantByStrategyConfig(Parcel parcel) {
        super(parcel);
        this.grantStrategyType = parcel.readString();
        this.certificate = parcel.readString();
        this.sign = parcel.readString();
        this.timestamp = parcel.readLong();
        this.sendUniqId = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GrantByStrategyConfig)) {
            return false;
        }
        GrantByStrategyConfig grantByStrategyConfig = (GrantByStrategyConfig) obj;
        if (unknownFields().equals(grantByStrategyConfig.unknownFields()) && Internal.equals(this.grantStrategyType, grantByStrategyConfig.grantStrategyType) && Internal.equals(this.certificate, grantByStrategyConfig.certificate) && Internal.equals(this.sign, grantByStrategyConfig.sign) && Internal.equals(Long.valueOf(this.timestamp), Long.valueOf(grantByStrategyConfig.timestamp)) && Internal.equals(this.sendUniqId, grantByStrategyConfig.sendUniqId)) {
            return true;
        }
        return false;
    }

    public GrantByStrategyConfig(String str, String str2, String str3, Long l, String str4) {
        this(str, str2, str3, l, str4, ByteString.EMPTY);
    }

    public GrantByStrategyConfig(String str, String str2, String str3, Long l, String str4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.grantStrategyType = str;
        this.certificate = str2;
        this.sign = str3;
        this.timestamp = l.longValue();
        this.sendUniqId = str4;
    }
}
