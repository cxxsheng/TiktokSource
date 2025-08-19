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

/* loaded from: classes37.dex */
public final class AdChargePassiveUnlockConfig extends Message<AdChargePassiveUnlockConfig, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("broadcast_btn_config")
    @WireField(adapter = "com.ss.ugc.aweme.PassiveUnlockBtnConfig#ADAPTER", tag = 2)
    public PassiveUnlockBtnConfig broadcastBtnConfig;

    @SerializedName("trial_btn_config")
    @WireField(adapter = "com.ss.ugc.aweme.PassiveUnlockBtnConfig#ADAPTER", tag = 1)
    public PassiveUnlockBtnConfig trialBtnConfig;
    public static final Parcelable.Creator<AdChargePassiveUnlockConfig> CREATOR = new C445510HSg(AdChargePassiveUnlockConfig.class);
    public static final ProtoAdapter<AdChargePassiveUnlockConfig> ADAPTER = new ProtoAdapter_AdChargePassiveUnlockConfig();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.trialBtnConfig, i);
        parcel.writeParcelable(this.broadcastBtnConfig, i);
    }

    public static final class ProtoAdapter_AdChargePassiveUnlockConfig extends ProtoAdapter<AdChargePassiveUnlockConfig> {
        public ProtoAdapter_AdChargePassiveUnlockConfig() {
            super(FieldEncoding.LENGTH_DELIMITED, AdChargePassiveUnlockConfig.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AdChargePassiveUnlockConfig adChargePassiveUnlockConfig) {
            ProtoAdapter<PassiveUnlockBtnConfig> protoAdapter = PassiveUnlockBtnConfig.ADAPTER;
            return protoAdapter.encodedSizeWithTag(1, adChargePassiveUnlockConfig.trialBtnConfig) + protoAdapter.encodedSizeWithTag(2, adChargePassiveUnlockConfig.broadcastBtnConfig) + adChargePassiveUnlockConfig.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AdChargePassiveUnlockConfig decode(ProtoReader protoReader) {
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
                            builder.broadcast_btn_config(PassiveUnlockBtnConfig.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.trial_btn_config(PassiveUnlockBtnConfig.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AdChargePassiveUnlockConfig adChargePassiveUnlockConfig) {
            ProtoAdapter<PassiveUnlockBtnConfig> protoAdapter = PassiveUnlockBtnConfig.ADAPTER;
            protoAdapter.encodeWithTag(protoWriter, 1, adChargePassiveUnlockConfig.trialBtnConfig);
            protoAdapter.encodeWithTag(protoWriter, 2, adChargePassiveUnlockConfig.broadcastBtnConfig);
            protoWriter.writeBytes(adChargePassiveUnlockConfig.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<AdChargePassiveUnlockConfig, Builder> {
        public PassiveUnlockBtnConfig broadcast_btn_config;
        public PassiveUnlockBtnConfig trial_btn_config;

        @Override // com.squareup.wire.Message.Builder
        public AdChargePassiveUnlockConfig build() {
            return new AdChargePassiveUnlockConfig(this.trial_btn_config, this.broadcast_btn_config, buildUnknownFields());
        }

        public Builder broadcast_btn_config(PassiveUnlockBtnConfig passiveUnlockBtnConfig) {
            this.broadcast_btn_config = passiveUnlockBtnConfig;
            return this;
        }

        public Builder trial_btn_config(PassiveUnlockBtnConfig passiveUnlockBtnConfig) {
            this.trial_btn_config = passiveUnlockBtnConfig;
            return this;
        }
    }

    public AdChargePassiveUnlockConfig() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.trial_btn_config = this.trialBtnConfig;
        builder.broadcast_btn_config = this.broadcastBtnConfig;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.trialBtnConfig, this.broadcastBtnConfig);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.trialBtnConfig != null) {
            sb.append(", trial_btn_config=");
            sb.append(this.trialBtnConfig);
        }
        if (this.broadcastBtnConfig != null) {
            sb.append(", broadcast_btn_config=");
            sb.append(this.broadcastBtnConfig);
        }
        sb.replace(0, 2, "AdChargePassiveUnlockConfig{");
        sb.append('}');
        return sb.toString();
    }

    public AdChargePassiveUnlockConfig(Parcel parcel) {
        super(parcel);
        this.trialBtnConfig = (PassiveUnlockBtnConfig) parcel.readParcelable(PassiveUnlockBtnConfig.class.getClassLoader());
        this.broadcastBtnConfig = (PassiveUnlockBtnConfig) parcel.readParcelable(PassiveUnlockBtnConfig.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AdChargePassiveUnlockConfig)) {
            return false;
        }
        AdChargePassiveUnlockConfig adChargePassiveUnlockConfig = (AdChargePassiveUnlockConfig) obj;
        if (unknownFields().equals(adChargePassiveUnlockConfig.unknownFields()) && Internal.equals(this.trialBtnConfig, adChargePassiveUnlockConfig.trialBtnConfig) && Internal.equals(this.broadcastBtnConfig, adChargePassiveUnlockConfig.broadcastBtnConfig)) {
            return true;
        }
        return false;
    }

    public AdChargePassiveUnlockConfig(PassiveUnlockBtnConfig passiveUnlockBtnConfig, PassiveUnlockBtnConfig passiveUnlockBtnConfig2) {
        this(passiveUnlockBtnConfig, passiveUnlockBtnConfig2, ByteString.EMPTY);
    }

    public AdChargePassiveUnlockConfig(PassiveUnlockBtnConfig passiveUnlockBtnConfig, PassiveUnlockBtnConfig passiveUnlockBtnConfig2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.trialBtnConfig = passiveUnlockBtnConfig;
        this.broadcastBtnConfig = passiveUnlockBtnConfig2;
    }
}
