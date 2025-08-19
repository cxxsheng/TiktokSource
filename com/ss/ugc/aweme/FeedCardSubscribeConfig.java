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
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class FeedCardSubscribeConfig extends Message<FeedCardSubscribeConfig, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("button_meta_configs")
    @WireField(adapter = "com.ss.ugc.aweme.FeedCardSubscribeButtonConfig#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public List<FeedCardSubscribeButtonConfig> buttonMetaConfigs;

    @SerializedName("cancel_subscribe_configs")
    @WireField(adapter = "com.ss.ugc.aweme.FeedCardSubscribeCancelConfig#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public List<FeedCardSubscribeCancelConfig> cancelSubscribeConfigs;

    @SerializedName("card_type_configs")
    @WireField(adapter = "com.ss.ugc.aweme.FeedCardSubscribeCardTypeConfig#ADAPTER", label = WireField.Label.REPEATED, tag = 7)
    public List<FeedCardSubscribeCardTypeConfig> cardTypeConfigs;

    @SerializedName("is_subscribe_card")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean isSubscribeCard;

    @SerializedName("is_subscribed_for_client")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public boolean isSubscribedForClient;

    @SerializedName("is_user_subscribed")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public boolean isUserSubscribed;

    @SerializedName("subscribe_popup_configs")
    @WireField(adapter = "com.ss.ugc.aweme.FeedCardSubscribePopupConfig#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public List<FeedCardSubscribePopupConfig> subscribePopupConfigs;
    public static final Parcelable.Creator<FeedCardSubscribeConfig> CREATOR = new C445510HSg(FeedCardSubscribeConfig.class);
    public static final ProtoAdapter<FeedCardSubscribeConfig> ADAPTER = new ProtoAdapter_FeedCardSubscribeConfig();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.isSubscribeCard ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isUserSubscribed ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isSubscribedForClient ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.subscribePopupConfigs);
        parcel.writeTypedList(this.cancelSubscribeConfigs);
        parcel.writeTypedList(this.buttonMetaConfigs);
        parcel.writeTypedList(this.cardTypeConfigs);
    }

    public static final class ProtoAdapter_FeedCardSubscribeConfig extends ProtoAdapter<FeedCardSubscribeConfig> {
        public ProtoAdapter_FeedCardSubscribeConfig() {
            super(FieldEncoding.LENGTH_DELIMITED, FeedCardSubscribeConfig.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FeedCardSubscribeConfig feedCardSubscribeConfig) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            return protoAdapter.encodedSizeWithTag(1, Boolean.valueOf(feedCardSubscribeConfig.isSubscribeCard)) + protoAdapter.encodedSizeWithTag(2, Boolean.valueOf(feedCardSubscribeConfig.isUserSubscribed)) + protoAdapter.encodedSizeWithTag(3, Boolean.valueOf(feedCardSubscribeConfig.isSubscribedForClient)) + FeedCardSubscribePopupConfig.ADAPTER.asRepeated().encodedSizeWithTag(4, feedCardSubscribeConfig.subscribePopupConfigs) + FeedCardSubscribeCancelConfig.ADAPTER.asRepeated().encodedSizeWithTag(5, feedCardSubscribeConfig.cancelSubscribeConfigs) + FeedCardSubscribeButtonConfig.ADAPTER.asRepeated().encodedSizeWithTag(6, feedCardSubscribeConfig.buttonMetaConfigs) + FeedCardSubscribeCardTypeConfig.ADAPTER.asRepeated().encodedSizeWithTag(7, feedCardSubscribeConfig.cardTypeConfigs) + feedCardSubscribeConfig.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FeedCardSubscribeConfig decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.is_subscribe_card(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 2:
                            builder.is_user_subscribed(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 3:
                            builder.is_subscribed_for_client(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 4:
                            builder.subscribe_popup_configs.add(FeedCardSubscribePopupConfig.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.cancel_subscribe_configs.add(FeedCardSubscribeCancelConfig.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.button_meta_configs.add(FeedCardSubscribeButtonConfig.ADAPTER.decode(protoReader));
                            break;
                        case 7:
                            builder.card_type_configs.add(FeedCardSubscribeCardTypeConfig.ADAPTER.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FeedCardSubscribeConfig feedCardSubscribeConfig) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            protoAdapter.encodeWithTag(protoWriter, 1, Boolean.valueOf(feedCardSubscribeConfig.isSubscribeCard));
            protoAdapter.encodeWithTag(protoWriter, 2, Boolean.valueOf(feedCardSubscribeConfig.isUserSubscribed));
            protoAdapter.encodeWithTag(protoWriter, 3, Boolean.valueOf(feedCardSubscribeConfig.isSubscribedForClient));
            FeedCardSubscribePopupConfig.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, feedCardSubscribeConfig.subscribePopupConfigs);
            FeedCardSubscribeCancelConfig.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, feedCardSubscribeConfig.cancelSubscribeConfigs);
            FeedCardSubscribeButtonConfig.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, feedCardSubscribeConfig.buttonMetaConfigs);
            FeedCardSubscribeCardTypeConfig.ADAPTER.asRepeated().encodeWithTag(protoWriter, 7, feedCardSubscribeConfig.cardTypeConfigs);
            protoWriter.writeBytes(feedCardSubscribeConfig.unknownFields());
        }
    }

    public FeedCardSubscribeConfig() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FeedCardSubscribeConfig, Builder> {
        public boolean is_subscribe_card;
        public boolean is_subscribed_for_client;
        public boolean is_user_subscribed;
        public List<FeedCardSubscribePopupConfig> subscribe_popup_configs = Internal.newMutableList();
        public List<FeedCardSubscribeCancelConfig> cancel_subscribe_configs = Internal.newMutableList();
        public List<FeedCardSubscribeButtonConfig> button_meta_configs = Internal.newMutableList();
        public List<FeedCardSubscribeCardTypeConfig> card_type_configs = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public FeedCardSubscribeConfig build() {
            return new FeedCardSubscribeConfig(Boolean.valueOf(this.is_subscribe_card), Boolean.valueOf(this.is_user_subscribed), Boolean.valueOf(this.is_subscribed_for_client), this.subscribe_popup_configs, this.cancel_subscribe_configs, this.button_meta_configs, this.card_type_configs, buildUnknownFields());
        }

        public Builder button_meta_configs(List<FeedCardSubscribeButtonConfig> list) {
            Internal.checkElementsNotNull(list);
            this.button_meta_configs = list;
            return this;
        }

        public Builder cancel_subscribe_configs(List<FeedCardSubscribeCancelConfig> list) {
            Internal.checkElementsNotNull(list);
            this.cancel_subscribe_configs = list;
            return this;
        }

        public Builder card_type_configs(List<FeedCardSubscribeCardTypeConfig> list) {
            Internal.checkElementsNotNull(list);
            this.card_type_configs = list;
            return this;
        }

        public Builder subscribe_popup_configs(List<FeedCardSubscribePopupConfig> list) {
            Internal.checkElementsNotNull(list);
            this.subscribe_popup_configs = list;
            return this;
        }

        public Builder is_subscribe_card(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_subscribe_card = bool.booleanValue();
            return this;
        }

        public Builder is_subscribed_for_client(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_subscribed_for_client = bool.booleanValue();
            return this;
        }

        public Builder is_user_subscribed(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_user_subscribed = bool.booleanValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.isSubscribeCard), Boolean.valueOf(this.isUserSubscribed), Boolean.valueOf(this.isSubscribedForClient), this.subscribePopupConfigs, this.cancelSubscribeConfigs, this.buttonMetaConfigs, this.cardTypeConfigs);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.is_subscribe_card = this.isSubscribeCard;
        builder.is_user_subscribed = this.isUserSubscribed;
        builder.is_subscribed_for_client = this.isSubscribedForClient;
        builder.subscribe_popup_configs = Internal.copyOf("subscribePopupConfigs", this.subscribePopupConfigs);
        builder.cancel_subscribe_configs = Internal.copyOf("cancelSubscribeConfigs", this.cancelSubscribeConfigs);
        builder.button_meta_configs = Internal.copyOf("buttonMetaConfigs", this.buttonMetaConfigs);
        builder.card_type_configs = Internal.copyOf("cardTypeConfigs", this.cardTypeConfigs);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", is_subscribe_card=");
        sb.append(this.isSubscribeCard);
        sb.append(", is_user_subscribed=");
        sb.append(this.isUserSubscribed);
        sb.append(", is_subscribed_for_client=");
        sb.append(this.isSubscribedForClient);
        List<FeedCardSubscribePopupConfig> list = this.subscribePopupConfigs;
        if (list != null && !list.isEmpty()) {
            sb.append(", subscribe_popup_configs=");
            sb.append(this.subscribePopupConfigs);
        }
        List<FeedCardSubscribeCancelConfig> list2 = this.cancelSubscribeConfigs;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", cancel_subscribe_configs=");
            sb.append(this.cancelSubscribeConfigs);
        }
        List<FeedCardSubscribeButtonConfig> list3 = this.buttonMetaConfigs;
        if (list3 != null && !list3.isEmpty()) {
            sb.append(", button_meta_configs=");
            sb.append(this.buttonMetaConfigs);
        }
        List<FeedCardSubscribeCardTypeConfig> list4 = this.cardTypeConfigs;
        if (list4 != null && !list4.isEmpty()) {
            sb.append(", card_type_configs=");
            sb.append(this.cardTypeConfigs);
        }
        sb.replace(0, 2, "FeedCardSubscribeConfig{");
        sb.append('}');
        return sb.toString();
    }

    public FeedCardSubscribeConfig(Parcel parcel) {
        boolean z;
        boolean z2;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isSubscribeCard = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isUserSubscribed = z2;
        this.isSubscribedForClient = parcel.readByte() != 0;
        this.subscribePopupConfigs = parcel.createTypedArrayList(FeedCardSubscribePopupConfig.CREATOR);
        this.cancelSubscribeConfigs = parcel.createTypedArrayList(FeedCardSubscribeCancelConfig.CREATOR);
        this.buttonMetaConfigs = parcel.createTypedArrayList(FeedCardSubscribeButtonConfig.CREATOR);
        this.cardTypeConfigs = parcel.createTypedArrayList(FeedCardSubscribeCardTypeConfig.CREATOR);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeedCardSubscribeConfig)) {
            return false;
        }
        FeedCardSubscribeConfig feedCardSubscribeConfig = (FeedCardSubscribeConfig) obj;
        if (unknownFields().equals(feedCardSubscribeConfig.unknownFields()) && Internal.equals(Boolean.valueOf(this.isSubscribeCard), Boolean.valueOf(feedCardSubscribeConfig.isSubscribeCard)) && Internal.equals(Boolean.valueOf(this.isUserSubscribed), Boolean.valueOf(feedCardSubscribeConfig.isUserSubscribed)) && Internal.equals(Boolean.valueOf(this.isSubscribedForClient), Boolean.valueOf(feedCardSubscribeConfig.isSubscribedForClient)) && Internal.equals(this.subscribePopupConfigs, feedCardSubscribeConfig.subscribePopupConfigs) && Internal.equals(this.cancelSubscribeConfigs, feedCardSubscribeConfig.cancelSubscribeConfigs) && Internal.equals(this.buttonMetaConfigs, feedCardSubscribeConfig.buttonMetaConfigs) && Internal.equals(this.cardTypeConfigs, feedCardSubscribeConfig.cardTypeConfigs)) {
            return true;
        }
        return false;
    }

    public FeedCardSubscribeConfig(Boolean bool, Boolean bool2, Boolean bool3, List<FeedCardSubscribePopupConfig> list, List<FeedCardSubscribeCancelConfig> list2, List<FeedCardSubscribeButtonConfig> list3, List<FeedCardSubscribeCardTypeConfig> list4) {
        this(bool, bool2, bool3, list, list2, list3, list4, ByteString.EMPTY);
    }

    public FeedCardSubscribeConfig(Boolean bool, Boolean bool2, Boolean bool3, List<FeedCardSubscribePopupConfig> list, List<FeedCardSubscribeCancelConfig> list2, List<FeedCardSubscribeButtonConfig> list3, List<FeedCardSubscribeCardTypeConfig> list4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.isSubscribeCard = bool.booleanValue();
        this.isUserSubscribed = bool2.booleanValue();
        this.isSubscribedForClient = bool3.booleanValue();
        this.subscribePopupConfigs = Internal.immutableCopyOf("subscribePopupConfigs", list);
        this.cancelSubscribeConfigs = Internal.immutableCopyOf("cancelSubscribeConfigs", list2);
        this.buttonMetaConfigs = Internal.immutableCopyOf("buttonMetaConfigs", list3);
        this.cardTypeConfigs = Internal.immutableCopyOf("cardTypeConfigs", list4);
    }
}
