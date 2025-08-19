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
public final class AdSettingInfo extends Message<AdSettingInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("biz_extra")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String bizExtra;

    @SerializedName("mid_ads_index")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 1)
    public List<Integer> midAdsIndex;

    @SerializedName("rewarded_ads_index")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 3)
    public List<Integer> rewardedAdsIndex;
    public static final Parcelable.Creator<AdSettingInfo> CREATOR = new C445510HSg(AdSettingInfo.class);
    public static final ProtoAdapter<AdSettingInfo> ADAPTER = new ProtoAdapter_AdSettingInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeList(this.midAdsIndex);
        parcel.writeList(this.rewardedAdsIndex);
        parcel.writeString(this.bizExtra);
    }

    public static final class ProtoAdapter_AdSettingInfo extends ProtoAdapter<AdSettingInfo> {
        public ProtoAdapter_AdSettingInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, AdSettingInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AdSettingInfo adSettingInfo) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.asRepeated().encodedSizeWithTag(1, adSettingInfo.midAdsIndex) + protoAdapter.asRepeated().encodedSizeWithTag(3, adSettingInfo.rewardedAdsIndex) + ProtoAdapter.STRING.encodedSizeWithTag(4, adSettingInfo.bizExtra) + adSettingInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AdSettingInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 3) {
                            if (iNextTag != 4) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.biz_extra(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.rewarded_ads_index.add(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.mid_ads_index.add(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AdSettingInfo adSettingInfo) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, adSettingInfo.midAdsIndex);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, adSettingInfo.rewardedAdsIndex);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, adSettingInfo.bizExtra);
            protoWriter.writeBytes(adSettingInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<AdSettingInfo, Builder> {
        public String biz_extra;
        public List<Integer> mid_ads_index = Internal.newMutableList();
        public List<Integer> rewarded_ads_index = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public AdSettingInfo build() {
            return new AdSettingInfo(this.mid_ads_index, this.rewarded_ads_index, this.biz_extra, buildUnknownFields());
        }

        public Builder biz_extra(String str) {
            this.biz_extra = str;
            return this;
        }

        public Builder mid_ads_index(List<Integer> list) {
            Internal.checkElementsNotNull(list);
            this.mid_ads_index = list;
            return this;
        }

        public Builder rewarded_ads_index(List<Integer> list) {
            Internal.checkElementsNotNull(list);
            this.rewarded_ads_index = list;
            return this;
        }
    }

    public AdSettingInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.midAdsIndex, this.rewardedAdsIndex, this.bizExtra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.mid_ads_index = Internal.copyOf("midAdsIndex", this.midAdsIndex);
        builder.rewarded_ads_index = Internal.copyOf("rewardedAdsIndex", this.rewardedAdsIndex);
        builder.biz_extra = this.bizExtra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<Integer> list = this.midAdsIndex;
        if (list != null && !list.isEmpty()) {
            sb.append(", mid_ads_index=");
            sb.append(this.midAdsIndex);
        }
        List<Integer> list2 = this.rewardedAdsIndex;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", rewarded_ads_index=");
            sb.append(this.rewardedAdsIndex);
        }
        if (this.bizExtra != null) {
            sb.append(", biz_extra=");
            sb.append(this.bizExtra);
        }
        sb.replace(0, 2, "AdSettingInfo{");
        sb.append('}');
        return sb.toString();
    }

    public AdSettingInfo(Parcel parcel) {
        super(parcel);
        this.midAdsIndex = parcel.readArrayList(AdSettingInfo.class.getClassLoader());
        this.rewardedAdsIndex = parcel.readArrayList(AdSettingInfo.class.getClassLoader());
        this.bizExtra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AdSettingInfo)) {
            return false;
        }
        AdSettingInfo adSettingInfo = (AdSettingInfo) obj;
        if (unknownFields().equals(adSettingInfo.unknownFields()) && Internal.equals(this.midAdsIndex, adSettingInfo.midAdsIndex) && Internal.equals(this.rewardedAdsIndex, adSettingInfo.rewardedAdsIndex) && Internal.equals(this.bizExtra, adSettingInfo.bizExtra)) {
            return true;
        }
        return false;
    }

    public AdSettingInfo(List<Integer> list, List<Integer> list2, String str) {
        this(list, list2, str, ByteString.EMPTY);
    }

    public AdSettingInfo(List<Integer> list, List<Integer> list2, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.midAdsIndex = Internal.immutableCopyOf("midAdsIndex", list);
        this.rewardedAdsIndex = Internal.immutableCopyOf("rewardedAdsIndex", list2);
        this.bizExtra = str;
    }
}
