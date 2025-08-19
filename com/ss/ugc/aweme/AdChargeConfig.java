package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.view.MotionEventCompat;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class AdChargeConfig extends Message<AdChargeConfig, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("ad_award_key")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = MotionEventCompat.AXIS_TILT)
    public String adAwardKey;

    @SerializedName("ad_from")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String adFrom;

    @SerializedName("additional_num")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int additionalNum;

    @SerializedName("after_finished_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = MotionEventCompat.AXIS_GAS)
    public int afterFinishedCount;

    @SerializedName("after_finished_progress")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = MotionEventCompat.AXIS_BRAKE)
    public int afterFinishedProgress;

    @SerializedName("certificate")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public String certificate;

    @SerializedName("cover_url")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 9)
    public UrlModel coverUrl;

    @SerializedName("creator_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public long creatorId;

    @SerializedName("creator_id_str")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public String creatorIdStr;

    @SerializedName("cursor")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 24)
    public long cursor;

    @SerializedName("detainment_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String detainmentText;

    @SerializedName("finished_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 20)
    public int finishedCount;

    @SerializedName("finished_progress")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 21)
    public int finishedProgress;

    @SerializedName("has_more")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 26)
    public boolean hasMore;

    @SerializedName("has_paid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean hasPaid;

    @SerializedName("has_right_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = MotionEventCompat.AXIS_LTRIGGER)
    public String hasRightText;

    @SerializedName("is_delivery")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 16)
    public boolean isDelivery;

    @SerializedName("preview_config")
    @WireField(adapter = "com.ss.ugc.aweme.PreviewConfig#ADAPTER", tag = 2)
    public PreviewConfig previewConfig;

    @SerializedName("required_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 19)
    public int requiredCount;

    @SerializedName("rit")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public int rit;

    @SerializedName("send_uniq_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public String sendUniqId;

    @SerializedName("sign")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public String sign;

    @SerializedName("strategy_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 18)
    public int strategyType;

    @SerializedName("text_after_unlock")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public String textAfterUnlock;

    @SerializedName("timestamp")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public long timestamp;

    @SerializedName("unlock_num")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int unlockNum;
    public static final Parcelable.Creator<AdChargeConfig> CREATOR = new C445510HSg(AdChargeConfig.class);
    public static final ProtoAdapter<AdChargeConfig> ADAPTER = new ProtoAdapter_AdChargeConfig();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.hasPaid ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.previewConfig, i);
        parcel.writeInt(this.unlockNum);
        parcel.writeInt(this.additionalNum);
        parcel.writeLong(this.creatorId);
        parcel.writeInt(this.rit);
        parcel.writeString(this.adFrom);
        parcel.writeString(this.detainmentText);
        parcel.writeParcelable(this.coverUrl, i);
        parcel.writeString(this.textAfterUnlock);
        parcel.writeLong(this.timestamp);
        parcel.writeString(this.certificate);
        parcel.writeString(this.sign);
        parcel.writeString(this.creatorIdStr);
        parcel.writeString(this.sendUniqId);
        parcel.writeByte(this.isDelivery ? (byte) 1 : (byte) 0);
        parcel.writeString(this.hasRightText);
        parcel.writeInt(this.strategyType);
        parcel.writeInt(this.requiredCount);
        parcel.writeInt(this.finishedCount);
        parcel.writeInt(this.finishedProgress);
        parcel.writeInt(this.afterFinishedCount);
        parcel.writeInt(this.afterFinishedProgress);
        parcel.writeLong(this.cursor);
        parcel.writeString(this.adAwardKey);
        parcel.writeByte(this.hasMore ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_AdChargeConfig extends ProtoAdapter<AdChargeConfig> {
        public ProtoAdapter_AdChargeConfig() {
            super(FieldEncoding.LENGTH_DELIMITED, AdChargeConfig.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AdChargeConfig decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.has_paid(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 2:
                            builder.preview_config(PreviewConfig.ADAPTER.decode(protoReader));
                            break;
                        case 3:
                            builder.unlock_num(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.additional_num(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.creator_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.rit(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.ad_from(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.detainment_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.cover_url(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 10:
                            builder.text_after_unlock(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 11:
                            builder.timestamp(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 12:
                            builder.certificate(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 13:
                            builder.sign(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 14:
                            builder.creator_id_str(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 15:
                            builder.send_uniq_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 16:
                            builder.is_delivery(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                            builder.has_right_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 18:
                            builder.strategy_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 19:
                            builder.required_count(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 20:
                            builder.finished_count(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 21:
                            builder.finished_progress(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GAS /* 22 */:
                            builder.after_finished_count(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_BRAKE /* 23 */:
                            builder.after_finished_progress(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 24:
                            builder.cursor(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_TILT /* 25 */:
                            builder.ad_award_key(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 26:
                            builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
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
        public int encodedSize(AdChargeConfig adChargeConfig) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Boolean.valueOf(adChargeConfig.hasPaid)) + PreviewConfig.ADAPTER.encodedSizeWithTag(2, adChargeConfig.previewConfig);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, Integer.valueOf(adChargeConfig.unlockNum)) + protoAdapter2.encodedSizeWithTag(4, Integer.valueOf(adChargeConfig.additionalNum));
            ProtoAdapter<Long> protoAdapter3 = ProtoAdapter.INT64;
            int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(5, Long.valueOf(adChargeConfig.creatorId)) + protoAdapter2.encodedSizeWithTag(6, Integer.valueOf(adChargeConfig.rit));
            ProtoAdapter<String> protoAdapter4 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag3 + protoAdapter4.encodedSizeWithTag(7, adChargeConfig.adFrom) + protoAdapter4.encodedSizeWithTag(8, adChargeConfig.detainmentText) + UrlModel.ADAPTER.encodedSizeWithTag(9, adChargeConfig.coverUrl) + protoAdapter4.encodedSizeWithTag(10, adChargeConfig.textAfterUnlock) + protoAdapter3.encodedSizeWithTag(11, Long.valueOf(adChargeConfig.timestamp)) + protoAdapter4.encodedSizeWithTag(12, adChargeConfig.certificate) + protoAdapter4.encodedSizeWithTag(13, adChargeConfig.sign) + protoAdapter4.encodedSizeWithTag(14, adChargeConfig.creatorIdStr) + protoAdapter4.encodedSizeWithTag(15, adChargeConfig.sendUniqId) + protoAdapter.encodedSizeWithTag(16, Boolean.valueOf(adChargeConfig.isDelivery)) + protoAdapter4.encodedSizeWithTag(17, adChargeConfig.hasRightText) + protoAdapter2.encodedSizeWithTag(18, Integer.valueOf(adChargeConfig.strategyType)) + protoAdapter2.encodedSizeWithTag(19, Integer.valueOf(adChargeConfig.requiredCount)) + protoAdapter2.encodedSizeWithTag(20, Integer.valueOf(adChargeConfig.finishedCount)) + protoAdapter2.encodedSizeWithTag(21, Integer.valueOf(adChargeConfig.finishedProgress)) + protoAdapter2.encodedSizeWithTag(22, Integer.valueOf(adChargeConfig.afterFinishedCount)) + protoAdapter2.encodedSizeWithTag(23, Integer.valueOf(adChargeConfig.afterFinishedProgress)) + protoAdapter3.encodedSizeWithTag(24, Long.valueOf(adChargeConfig.cursor)) + protoAdapter4.encodedSizeWithTag(25, adChargeConfig.adAwardKey) + protoAdapter.encodedSizeWithTag(26, Boolean.valueOf(adChargeConfig.hasMore)) + adChargeConfig.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AdChargeConfig adChargeConfig) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            protoAdapter.encodeWithTag(protoWriter, 1, Boolean.valueOf(adChargeConfig.hasPaid));
            PreviewConfig.ADAPTER.encodeWithTag(protoWriter, 2, adChargeConfig.previewConfig);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 3, Integer.valueOf(adChargeConfig.unlockNum));
            protoAdapter2.encodeWithTag(protoWriter, 4, Integer.valueOf(adChargeConfig.additionalNum));
            ProtoAdapter<Long> protoAdapter3 = ProtoAdapter.INT64;
            protoAdapter3.encodeWithTag(protoWriter, 5, Long.valueOf(adChargeConfig.creatorId));
            protoAdapter2.encodeWithTag(protoWriter, 6, Integer.valueOf(adChargeConfig.rit));
            ProtoAdapter<String> protoAdapter4 = ProtoAdapter.STRING;
            protoAdapter4.encodeWithTag(protoWriter, 7, adChargeConfig.adFrom);
            protoAdapter4.encodeWithTag(protoWriter, 8, adChargeConfig.detainmentText);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 9, adChargeConfig.coverUrl);
            protoAdapter4.encodeWithTag(protoWriter, 10, adChargeConfig.textAfterUnlock);
            protoAdapter3.encodeWithTag(protoWriter, 11, Long.valueOf(adChargeConfig.timestamp));
            protoAdapter4.encodeWithTag(protoWriter, 12, adChargeConfig.certificate);
            protoAdapter4.encodeWithTag(protoWriter, 13, adChargeConfig.sign);
            protoAdapter4.encodeWithTag(protoWriter, 14, adChargeConfig.creatorIdStr);
            protoAdapter4.encodeWithTag(protoWriter, 15, adChargeConfig.sendUniqId);
            protoAdapter.encodeWithTag(protoWriter, 16, Boolean.valueOf(adChargeConfig.isDelivery));
            protoAdapter4.encodeWithTag(protoWriter, 17, adChargeConfig.hasRightText);
            protoAdapter2.encodeWithTag(protoWriter, 18, Integer.valueOf(adChargeConfig.strategyType));
            protoAdapter2.encodeWithTag(protoWriter, 19, Integer.valueOf(adChargeConfig.requiredCount));
            protoAdapter2.encodeWithTag(protoWriter, 20, Integer.valueOf(adChargeConfig.finishedCount));
            protoAdapter2.encodeWithTag(protoWriter, 21, Integer.valueOf(adChargeConfig.finishedProgress));
            protoAdapter2.encodeWithTag(protoWriter, 22, Integer.valueOf(adChargeConfig.afterFinishedCount));
            protoAdapter2.encodeWithTag(protoWriter, 23, Integer.valueOf(adChargeConfig.afterFinishedProgress));
            protoAdapter3.encodeWithTag(protoWriter, 24, Long.valueOf(adChargeConfig.cursor));
            protoAdapter4.encodeWithTag(protoWriter, 25, adChargeConfig.adAwardKey);
            protoAdapter.encodeWithTag(protoWriter, 26, Boolean.valueOf(adChargeConfig.hasMore));
            protoWriter.writeBytes(adChargeConfig.unknownFields());
        }
    }

    public AdChargeConfig() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AdChargeConfig, Builder> {
        public String ad_award_key;
        public String ad_from;
        public int additional_num;
        public int after_finished_count;
        public int after_finished_progress;
        public String certificate;
        public UrlModel cover_url;
        public long creator_id;
        public String creator_id_str;
        public long cursor;
        public String detainment_text;
        public int finished_count;
        public int finished_progress;
        public boolean has_more;
        public boolean has_paid;
        public String has_right_text;
        public boolean is_delivery;
        public PreviewConfig preview_config;
        public int required_count;
        public int rit;
        public String send_uniq_id;
        public String sign;
        public int strategy_type;
        public String text_after_unlock;
        public long timestamp;
        public int unlock_num;

        @Override // com.squareup.wire.Message.Builder
        public AdChargeConfig build() {
            return new AdChargeConfig(this, buildUnknownFields());
        }

        public Builder ad_award_key(String str) {
            this.ad_award_key = str;
            return this;
        }

        public Builder ad_from(String str) {
            this.ad_from = str;
            return this;
        }

        public Builder certificate(String str) {
            this.certificate = str;
            return this;
        }

        public Builder cover_url(UrlModel urlModel) {
            this.cover_url = urlModel;
            return this;
        }

        public Builder creator_id_str(String str) {
            this.creator_id_str = str;
            return this;
        }

        public Builder detainment_text(String str) {
            this.detainment_text = str;
            return this;
        }

        public Builder has_right_text(String str) {
            this.has_right_text = str;
            return this;
        }

        public Builder preview_config(PreviewConfig previewConfig) {
            this.preview_config = previewConfig;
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

        public Builder text_after_unlock(String str) {
            this.text_after_unlock = str;
            return this;
        }

        public Builder additional_num(Integer num) {
            if (num == null) {
                return this;
            }
            this.additional_num = num.intValue();
            return this;
        }

        public Builder after_finished_count(Integer num) {
            if (num == null) {
                return this;
            }
            this.after_finished_count = num.intValue();
            return this;
        }

        public Builder after_finished_progress(Integer num) {
            if (num == null) {
                return this;
            }
            this.after_finished_progress = num.intValue();
            return this;
        }

        public Builder creator_id(Long l) {
            if (l == null) {
                return this;
            }
            this.creator_id = l.longValue();
            return this;
        }

        public Builder cursor(Long l) {
            if (l == null) {
                return this;
            }
            this.cursor = l.longValue();
            return this;
        }

        public Builder finished_count(Integer num) {
            if (num == null) {
                return this;
            }
            this.finished_count = num.intValue();
            return this;
        }

        public Builder finished_progress(Integer num) {
            if (num == null) {
                return this;
            }
            this.finished_progress = num.intValue();
            return this;
        }

        public Builder has_more(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.has_more = bool.booleanValue();
            return this;
        }

        public Builder has_paid(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.has_paid = bool.booleanValue();
            return this;
        }

        public Builder is_delivery(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_delivery = bool.booleanValue();
            return this;
        }

        public Builder required_count(Integer num) {
            if (num == null) {
                return this;
            }
            this.required_count = num.intValue();
            return this;
        }

        public Builder rit(Integer num) {
            if (num == null) {
                return this;
            }
            this.rit = num.intValue();
            return this;
        }

        public Builder strategy_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.strategy_type = num.intValue();
            return this;
        }

        public Builder timestamp(Long l) {
            if (l == null) {
                return this;
            }
            this.timestamp = l.longValue();
            return this;
        }

        public Builder unlock_num(Integer num) {
            if (num == null) {
                return this;
            }
            this.unlock_num = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.has_paid = this.hasPaid;
        builder.preview_config = this.previewConfig;
        builder.unlock_num = this.unlockNum;
        builder.additional_num = this.additionalNum;
        builder.creator_id = this.creatorId;
        builder.rit = this.rit;
        builder.ad_from = this.adFrom;
        builder.detainment_text = this.detainmentText;
        builder.cover_url = this.coverUrl;
        builder.text_after_unlock = this.textAfterUnlock;
        builder.timestamp = this.timestamp;
        builder.certificate = this.certificate;
        builder.sign = this.sign;
        builder.creator_id_str = this.creatorIdStr;
        builder.send_uniq_id = this.sendUniqId;
        builder.is_delivery = this.isDelivery;
        builder.has_right_text = this.hasRightText;
        builder.strategy_type = this.strategyType;
        builder.required_count = this.requiredCount;
        builder.finished_count = this.finishedCount;
        builder.finished_progress = this.finishedProgress;
        builder.after_finished_count = this.afterFinishedCount;
        builder.after_finished_progress = this.afterFinishedProgress;
        builder.cursor = this.cursor;
        builder.ad_award_key = this.adAwardKey;
        builder.has_more = this.hasMore;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.hasPaid), this.previewConfig, Integer.valueOf(this.unlockNum), Integer.valueOf(this.additionalNum), Long.valueOf(this.creatorId), Integer.valueOf(this.rit), this.adFrom, this.detainmentText, this.coverUrl, this.textAfterUnlock, Long.valueOf(this.timestamp), this.certificate, this.sign, this.creatorIdStr, this.sendUniqId, Boolean.valueOf(this.isDelivery), this.hasRightText, Integer.valueOf(this.strategyType), Integer.valueOf(this.requiredCount), Integer.valueOf(this.finishedCount), Integer.valueOf(this.finishedProgress), Integer.valueOf(this.afterFinishedCount), Integer.valueOf(this.afterFinishedProgress), Long.valueOf(this.cursor), this.adAwardKey, Boolean.valueOf(this.hasMore));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", has_paid=");
        sb.append(this.hasPaid);
        if (this.previewConfig != null) {
            sb.append(", preview_config=");
            sb.append(this.previewConfig);
        }
        sb.append(", unlock_num=");
        sb.append(this.unlockNum);
        sb.append(", additional_num=");
        sb.append(this.additionalNum);
        sb.append(", creator_id=");
        sb.append(this.creatorId);
        sb.append(", rit=");
        sb.append(this.rit);
        if (this.adFrom != null) {
            sb.append(", ad_from=");
            sb.append(this.adFrom);
        }
        if (this.detainmentText != null) {
            sb.append(", detainment_text=");
            sb.append(this.detainmentText);
        }
        if (this.coverUrl != null) {
            sb.append(", cover_url=");
            sb.append(this.coverUrl);
        }
        if (this.textAfterUnlock != null) {
            sb.append(", text_after_unlock=");
            sb.append(this.textAfterUnlock);
        }
        sb.append(", timestamp=");
        sb.append(this.timestamp);
        if (this.certificate != null) {
            sb.append(", certificate=");
            sb.append(this.certificate);
        }
        if (this.sign != null) {
            sb.append(", sign=");
            sb.append(this.sign);
        }
        if (this.creatorIdStr != null) {
            sb.append(", creator_id_str=");
            sb.append(this.creatorIdStr);
        }
        if (this.sendUniqId != null) {
            sb.append(", send_uniq_id=");
            sb.append(this.sendUniqId);
        }
        sb.append(", is_delivery=");
        sb.append(this.isDelivery);
        if (this.hasRightText != null) {
            sb.append(", has_right_text=");
            sb.append(this.hasRightText);
        }
        sb.append(", strategy_type=");
        sb.append(this.strategyType);
        sb.append(", required_count=");
        sb.append(this.requiredCount);
        sb.append(", finished_count=");
        sb.append(this.finishedCount);
        sb.append(", finished_progress=");
        sb.append(this.finishedProgress);
        sb.append(", after_finished_count=");
        sb.append(this.afterFinishedCount);
        sb.append(", after_finished_progress=");
        sb.append(this.afterFinishedProgress);
        sb.append(", cursor=");
        sb.append(this.cursor);
        if (this.adAwardKey != null) {
            sb.append(", ad_award_key=");
            sb.append(this.adAwardKey);
        }
        sb.append(", has_more=");
        sb.append(this.hasMore);
        sb.replace(0, 2, "AdChargeConfig{");
        sb.append('}');
        return sb.toString();
    }

    public AdChargeConfig(Parcel parcel) {
        boolean z;
        boolean z2;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasPaid = z;
        this.previewConfig = (PreviewConfig) parcel.readParcelable(PreviewConfig.class.getClassLoader());
        this.unlockNum = parcel.readInt();
        this.additionalNum = parcel.readInt();
        this.creatorId = parcel.readLong();
        this.rit = parcel.readInt();
        this.adFrom = parcel.readString();
        this.detainmentText = parcel.readString();
        this.coverUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.textAfterUnlock = parcel.readString();
        this.timestamp = parcel.readLong();
        this.certificate = parcel.readString();
        this.sign = parcel.readString();
        this.creatorIdStr = parcel.readString();
        this.sendUniqId = parcel.readString();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isDelivery = z2;
        this.hasRightText = parcel.readString();
        this.strategyType = parcel.readInt();
        this.requiredCount = parcel.readInt();
        this.finishedCount = parcel.readInt();
        this.finishedProgress = parcel.readInt();
        this.afterFinishedCount = parcel.readInt();
        this.afterFinishedProgress = parcel.readInt();
        this.cursor = parcel.readLong();
        this.adAwardKey = parcel.readString();
        this.hasMore = parcel.readByte() != 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AdChargeConfig)) {
            return false;
        }
        AdChargeConfig adChargeConfig = (AdChargeConfig) obj;
        if (unknownFields().equals(adChargeConfig.unknownFields()) && Internal.equals(Boolean.valueOf(this.hasPaid), Boolean.valueOf(adChargeConfig.hasPaid)) && Internal.equals(this.previewConfig, adChargeConfig.previewConfig) && Internal.equals(Integer.valueOf(this.unlockNum), Integer.valueOf(adChargeConfig.unlockNum)) && Internal.equals(Integer.valueOf(this.additionalNum), Integer.valueOf(adChargeConfig.additionalNum)) && Internal.equals(Long.valueOf(this.creatorId), Long.valueOf(adChargeConfig.creatorId)) && Internal.equals(Integer.valueOf(this.rit), Integer.valueOf(adChargeConfig.rit)) && Internal.equals(this.adFrom, adChargeConfig.adFrom) && Internal.equals(this.detainmentText, adChargeConfig.detainmentText) && Internal.equals(this.coverUrl, adChargeConfig.coverUrl) && Internal.equals(this.textAfterUnlock, adChargeConfig.textAfterUnlock) && Internal.equals(Long.valueOf(this.timestamp), Long.valueOf(adChargeConfig.timestamp)) && Internal.equals(this.certificate, adChargeConfig.certificate) && Internal.equals(this.sign, adChargeConfig.sign) && Internal.equals(this.creatorIdStr, adChargeConfig.creatorIdStr) && Internal.equals(this.sendUniqId, adChargeConfig.sendUniqId) && Internal.equals(Boolean.valueOf(this.isDelivery), Boolean.valueOf(adChargeConfig.isDelivery)) && Internal.equals(this.hasRightText, adChargeConfig.hasRightText) && Internal.equals(Integer.valueOf(this.strategyType), Integer.valueOf(adChargeConfig.strategyType)) && Internal.equals(Integer.valueOf(this.requiredCount), Integer.valueOf(adChargeConfig.requiredCount)) && Internal.equals(Integer.valueOf(this.finishedCount), Integer.valueOf(adChargeConfig.finishedCount)) && Internal.equals(Integer.valueOf(this.finishedProgress), Integer.valueOf(adChargeConfig.finishedProgress)) && Internal.equals(Integer.valueOf(this.afterFinishedCount), Integer.valueOf(adChargeConfig.afterFinishedCount)) && Internal.equals(Integer.valueOf(this.afterFinishedProgress), Integer.valueOf(adChargeConfig.afterFinishedProgress)) && Internal.equals(Long.valueOf(this.cursor), Long.valueOf(adChargeConfig.cursor)) && Internal.equals(this.adAwardKey, adChargeConfig.adAwardKey) && Internal.equals(Boolean.valueOf(this.hasMore), Boolean.valueOf(adChargeConfig.hasMore))) {
            return true;
        }
        return false;
    }

    public AdChargeConfig(Builder builder, ByteString byteString) {
        super(ADAPTER, byteString);
        this.hasPaid = builder.has_paid;
        this.previewConfig = builder.preview_config;
        this.unlockNum = builder.unlock_num;
        this.additionalNum = builder.additional_num;
        this.creatorId = builder.creator_id;
        this.rit = builder.rit;
        this.adFrom = builder.ad_from;
        this.detainmentText = builder.detainment_text;
        this.coverUrl = builder.cover_url;
        this.textAfterUnlock = builder.text_after_unlock;
        this.timestamp = builder.timestamp;
        this.certificate = builder.certificate;
        this.sign = builder.sign;
        this.creatorIdStr = builder.creator_id_str;
        this.sendUniqId = builder.send_uniq_id;
        this.isDelivery = builder.is_delivery;
        this.hasRightText = builder.has_right_text;
        this.strategyType = builder.strategy_type;
        this.requiredCount = builder.required_count;
        this.finishedCount = builder.finished_count;
        this.finishedProgress = builder.finished_progress;
        this.afterFinishedCount = builder.after_finished_count;
        this.afterFinishedProgress = builder.after_finished_progress;
        this.cursor = builder.cursor;
        this.adAwardKey = builder.ad_award_key;
        this.hasMore = builder.has_more;
    }
}
