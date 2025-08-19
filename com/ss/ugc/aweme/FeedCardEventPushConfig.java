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

/* loaded from: classes37.dex */
public final class FeedCardEventPushConfig extends Message<FeedCardEventPushConfig, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("enable")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean enable;

    @SerializedName("subscription_ids")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public List<String> subscriptionIds;
    public static final Parcelable.Creator<FeedCardEventPushConfig> CREATOR = new C445510HSg(FeedCardEventPushConfig.class);
    public static final ProtoAdapter<FeedCardEventPushConfig> ADAPTER = new ProtoAdapter_FeedCardEventPushConfig();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.enable ? (byte) 1 : (byte) 0);
        parcel.writeStringList(this.subscriptionIds);
    }

    public static final class ProtoAdapter_FeedCardEventPushConfig extends ProtoAdapter<FeedCardEventPushConfig> {
        public ProtoAdapter_FeedCardEventPushConfig() {
            super(FieldEncoding.LENGTH_DELIMITED, FeedCardEventPushConfig.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FeedCardEventPushConfig feedCardEventPushConfig) {
            return ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(feedCardEventPushConfig.enable)) + ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(2, feedCardEventPushConfig.subscriptionIds) + feedCardEventPushConfig.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FeedCardEventPushConfig decode(ProtoReader protoReader) {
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
                            builder.subscription_ids.add(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.enable(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FeedCardEventPushConfig feedCardEventPushConfig) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(feedCardEventPushConfig.enable));
            ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 2, feedCardEventPushConfig.subscriptionIds);
            protoWriter.writeBytes(feedCardEventPushConfig.unknownFields());
        }
    }

    public FeedCardEventPushConfig() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FeedCardEventPushConfig, Builder> {
        public boolean enable;
        public List<String> subscription_ids = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public FeedCardEventPushConfig build() {
            return new FeedCardEventPushConfig(Boolean.valueOf(this.enable), this.subscription_ids, buildUnknownFields());
        }

        public Builder subscription_ids(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.subscription_ids = list;
            return this;
        }

        public Builder enable(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.enable = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.enable = this.enable;
        builder.subscription_ids = Internal.copyOf("subscriptionIds", this.subscriptionIds);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.enable), this.subscriptionIds);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", enable=");
        sb.append(this.enable);
        List<String> list = this.subscriptionIds;
        if (list != null && !list.isEmpty()) {
            sb.append(", subscription_ids=");
            sb.append(this.subscriptionIds);
        }
        sb.replace(0, 2, "FeedCardEventPushConfig{");
        sb.append('}');
        return sb.toString();
    }

    public FeedCardEventPushConfig(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.enable = z;
        this.subscriptionIds = parcel.createStringArrayList();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeedCardEventPushConfig)) {
            return false;
        }
        FeedCardEventPushConfig feedCardEventPushConfig = (FeedCardEventPushConfig) obj;
        if (unknownFields().equals(feedCardEventPushConfig.unknownFields()) && Internal.equals(Boolean.valueOf(this.enable), Boolean.valueOf(feedCardEventPushConfig.enable)) && Internal.equals(this.subscriptionIds, feedCardEventPushConfig.subscriptionIds)) {
            return true;
        }
        return false;
    }

    public FeedCardEventPushConfig(Boolean bool, List<String> list) {
        this(bool, list, ByteString.EMPTY);
    }

    public FeedCardEventPushConfig(Boolean bool, List<String> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.enable = bool.booleanValue();
        this.subscriptionIds = Internal.immutableCopyOf("subscriptionIds", list);
    }
}
