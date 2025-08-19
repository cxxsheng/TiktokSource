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
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class FeedCardTemplateInfo extends Message<FeedCardTemplateInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("action_button")
    @WireField(adapter = "com.ss.ugc.aweme.FeedCardActionButtonInfo#ADAPTER", tag = 2)
    public FeedCardActionButtonInfo actionButton;

    @SerializedName("background")
    @WireField(adapter = "com.ss.ugc.aweme.FeedCardBackgroundInfo#ADAPTER", tag = 1)
    public FeedCardBackgroundInfo background;

    @SerializedName("container_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = MotionEventCompat.AXIS_GAS)
    public String containerType;

    @SerializedName("dislike_button")
    @WireField(adapter = "com.ss.ugc.aweme.FeedCardDislikeButtonInfo#ADAPTER", tag = 3)
    public FeedCardDislikeButtonInfo dislikeButton;

    @SerializedName("dynamic_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String dynamicUrl;

    @SerializedName("event_push_config")
    @WireField(adapter = "com.ss.ugc.aweme.FeedCardEventPushConfig#ADAPTER", tag = MotionEventCompat.AXIS_BRAKE)
    public FeedCardEventPushConfig eventPushConfig;

    @SerializedName("event_track")
    @WireField(adapter = "com.ss.ugc.aweme.FeedCardEventTrackInfo#ADAPTER", tag = 9)
    public FeedCardEventTrackInfo eventTrack;

    @SerializedName("feed_card_uuid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 24)
    public String feedCardUuid;

    @SerializedName("frame_card_unique_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public String frameCardUniqueId;

    @SerializedName("frame_extra")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public String frameExtra;

    @SerializedName("gaiya_info")
    @WireField(adapter = "com.ss.ugc.aweme.FeedCardGaiYaInfo#ADAPTER", tag = MotionEventCompat.AXIS_LTRIGGER)
    public FeedCardGaiYaInfo gaiyaInfo;

    @SerializedName("is_gray")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 19)
    public boolean isGray;

    @SerializedName("is_lynx_template")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public boolean isLynxTemplate;

    @SerializedName("left_slide_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public String leftSlideSchema;

    @SerializedName("left_slide_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public int leftSlideType;

    @SerializedName("lynx_config")
    @WireField(adapter = "com.ss.ugc.aweme.FeedCardLynxConfig#ADAPTER", tag = 14)
    public FeedCardLynxConfig lynxConfig;

    @SerializedName("margin_top")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int marginTop;

    @SerializedName("native_config")
    @WireField(adapter = "com.ss.ugc.aweme.FeedCardNativeConfig#ADAPTER", tag = 13)
    public FeedCardNativeConfig nativeConfig;

    @SerializedName("server_data")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String serverData;

    @SerializedName("should_precreate_lynx")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 15)
    public boolean shouldPrecreateLynx;

    @SerializedName("slide_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String slideColor;

    @SerializedName("subscribe_card_config")
    @WireField(adapter = "com.ss.ugc.aweme.FeedCardSubscribeConfig#ADAPTER", tag = 18)
    public FeedCardSubscribeConfig subscribeCardConfig;

    @SerializedName("trans_info")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String transInfo;

    @SerializedName("use_pitaya")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 16)
    public boolean usePitaya;
    public static final Parcelable.Creator<FeedCardTemplateInfo> CREATOR = new C445510HSg(FeedCardTemplateInfo.class);
    public static final ProtoAdapter<FeedCardTemplateInfo> ADAPTER = new ProtoAdapter_FeedCardTemplateInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.background, i);
        parcel.writeParcelable(this.actionButton, i);
        parcel.writeParcelable(this.dislikeButton, i);
        parcel.writeInt(this.marginTop);
        parcel.writeString(this.slideColor);
        parcel.writeString(this.serverData);
        parcel.writeString(this.dynamicUrl);
        parcel.writeString(this.transInfo);
        parcel.writeParcelable(this.eventTrack, i);
        parcel.writeByte(this.isLynxTemplate ? (byte) 1 : (byte) 0);
        parcel.writeString(this.leftSlideSchema);
        parcel.writeInt(this.leftSlideType);
        parcel.writeParcelable(this.nativeConfig, i);
        parcel.writeParcelable(this.lynxConfig, i);
        parcel.writeByte(this.shouldPrecreateLynx ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.usePitaya ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.gaiyaInfo, i);
        parcel.writeParcelable(this.subscribeCardConfig, i);
        parcel.writeByte(this.isGray ? (byte) 1 : (byte) 0);
        parcel.writeString(this.frameCardUniqueId);
        parcel.writeString(this.frameExtra);
        parcel.writeString(this.containerType);
        parcel.writeParcelable(this.eventPushConfig, i);
        parcel.writeString(this.feedCardUuid);
    }

    public static final class ProtoAdapter_FeedCardTemplateInfo extends ProtoAdapter<FeedCardTemplateInfo> {
        public ProtoAdapter_FeedCardTemplateInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, FeedCardTemplateInfo.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FeedCardTemplateInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.background(FeedCardBackgroundInfo.ADAPTER.decode(protoReader));
                            break;
                        case 2:
                            builder.action_button(FeedCardActionButtonInfo.ADAPTER.decode(protoReader));
                            break;
                        case 3:
                            builder.dislike_button(FeedCardDislikeButtonInfo.ADAPTER.decode(protoReader));
                            break;
                        case 4:
                            builder.margin_top(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.slide_color(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.server_data(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.dynamic_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.trans_info(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.event_track(FeedCardEventTrackInfo.ADAPTER.decode(protoReader));
                            break;
                        case 10:
                            builder.is_lynx_template(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 11:
                            builder.left_slide_schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 12:
                            builder.left_slide_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 13:
                            builder.native_config(FeedCardNativeConfig.ADAPTER.decode(protoReader));
                            break;
                        case 14:
                            builder.lynx_config(FeedCardLynxConfig.ADAPTER.decode(protoReader));
                            break;
                        case 15:
                            builder.should_precreate_lynx(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 16:
                            builder.use_pitaya(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                            builder.gaiya_info(FeedCardGaiYaInfo.ADAPTER.decode(protoReader));
                            break;
                        case 18:
                            builder.subscribe_card_config(FeedCardSubscribeConfig.ADAPTER.decode(protoReader));
                            break;
                        case 19:
                            builder.is_gray(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 20:
                            builder.frame_card_unique_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 21:
                            builder.frame_extra(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GAS /* 22 */:
                            builder.container_type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_BRAKE /* 23 */:
                            builder.event_push_config(FeedCardEventPushConfig.ADAPTER.decode(protoReader));
                            break;
                        case 24:
                            builder.feed_card_uuid(ProtoAdapter.STRING.decode(protoReader));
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
        public int encodedSize(FeedCardTemplateInfo feedCardTemplateInfo) {
            int iEncodedSizeWithTag = FeedCardBackgroundInfo.ADAPTER.encodedSizeWithTag(1, feedCardTemplateInfo.background) + FeedCardActionButtonInfo.ADAPTER.encodedSizeWithTag(2, feedCardTemplateInfo.actionButton) + FeedCardDislikeButtonInfo.ADAPTER.encodedSizeWithTag(3, feedCardTemplateInfo.dislikeButton);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(4, Integer.valueOf(feedCardTemplateInfo.marginTop));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(5, feedCardTemplateInfo.slideColor) + protoAdapter2.encodedSizeWithTag(6, feedCardTemplateInfo.serverData) + protoAdapter2.encodedSizeWithTag(7, feedCardTemplateInfo.dynamicUrl) + protoAdapter2.encodedSizeWithTag(8, feedCardTemplateInfo.transInfo) + FeedCardEventTrackInfo.ADAPTER.encodedSizeWithTag(9, feedCardTemplateInfo.eventTrack);
            ProtoAdapter<Boolean> protoAdapter3 = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag3 + protoAdapter3.encodedSizeWithTag(10, Boolean.valueOf(feedCardTemplateInfo.isLynxTemplate)) + protoAdapter2.encodedSizeWithTag(11, feedCardTemplateInfo.leftSlideSchema) + protoAdapter.encodedSizeWithTag(12, Integer.valueOf(feedCardTemplateInfo.leftSlideType)) + FeedCardNativeConfig.ADAPTER.encodedSizeWithTag(13, feedCardTemplateInfo.nativeConfig) + FeedCardLynxConfig.ADAPTER.encodedSizeWithTag(14, feedCardTemplateInfo.lynxConfig) + protoAdapter3.encodedSizeWithTag(15, Boolean.valueOf(feedCardTemplateInfo.shouldPrecreateLynx)) + protoAdapter3.encodedSizeWithTag(16, Boolean.valueOf(feedCardTemplateInfo.usePitaya)) + FeedCardGaiYaInfo.ADAPTER.encodedSizeWithTag(17, feedCardTemplateInfo.gaiyaInfo) + FeedCardSubscribeConfig.ADAPTER.encodedSizeWithTag(18, feedCardTemplateInfo.subscribeCardConfig) + protoAdapter3.encodedSizeWithTag(19, Boolean.valueOf(feedCardTemplateInfo.isGray)) + protoAdapter2.encodedSizeWithTag(20, feedCardTemplateInfo.frameCardUniqueId) + protoAdapter2.encodedSizeWithTag(21, feedCardTemplateInfo.frameExtra) + protoAdapter2.encodedSizeWithTag(22, feedCardTemplateInfo.containerType) + FeedCardEventPushConfig.ADAPTER.encodedSizeWithTag(23, feedCardTemplateInfo.eventPushConfig) + protoAdapter2.encodedSizeWithTag(24, feedCardTemplateInfo.feedCardUuid) + feedCardTemplateInfo.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FeedCardTemplateInfo feedCardTemplateInfo) {
            FeedCardBackgroundInfo.ADAPTER.encodeWithTag(protoWriter, 1, feedCardTemplateInfo.background);
            FeedCardActionButtonInfo.ADAPTER.encodeWithTag(protoWriter, 2, feedCardTemplateInfo.actionButton);
            FeedCardDislikeButtonInfo.ADAPTER.encodeWithTag(protoWriter, 3, feedCardTemplateInfo.dislikeButton);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 4, Integer.valueOf(feedCardTemplateInfo.marginTop));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 5, feedCardTemplateInfo.slideColor);
            protoAdapter2.encodeWithTag(protoWriter, 6, feedCardTemplateInfo.serverData);
            protoAdapter2.encodeWithTag(protoWriter, 7, feedCardTemplateInfo.dynamicUrl);
            protoAdapter2.encodeWithTag(protoWriter, 8, feedCardTemplateInfo.transInfo);
            FeedCardEventTrackInfo.ADAPTER.encodeWithTag(protoWriter, 9, feedCardTemplateInfo.eventTrack);
            ProtoAdapter<Boolean> protoAdapter3 = ProtoAdapter.BOOL;
            protoAdapter3.encodeWithTag(protoWriter, 10, Boolean.valueOf(feedCardTemplateInfo.isLynxTemplate));
            protoAdapter2.encodeWithTag(protoWriter, 11, feedCardTemplateInfo.leftSlideSchema);
            protoAdapter.encodeWithTag(protoWriter, 12, Integer.valueOf(feedCardTemplateInfo.leftSlideType));
            FeedCardNativeConfig.ADAPTER.encodeWithTag(protoWriter, 13, feedCardTemplateInfo.nativeConfig);
            FeedCardLynxConfig.ADAPTER.encodeWithTag(protoWriter, 14, feedCardTemplateInfo.lynxConfig);
            protoAdapter3.encodeWithTag(protoWriter, 15, Boolean.valueOf(feedCardTemplateInfo.shouldPrecreateLynx));
            protoAdapter3.encodeWithTag(protoWriter, 16, Boolean.valueOf(feedCardTemplateInfo.usePitaya));
            FeedCardGaiYaInfo.ADAPTER.encodeWithTag(protoWriter, 17, feedCardTemplateInfo.gaiyaInfo);
            FeedCardSubscribeConfig.ADAPTER.encodeWithTag(protoWriter, 18, feedCardTemplateInfo.subscribeCardConfig);
            protoAdapter3.encodeWithTag(protoWriter, 19, Boolean.valueOf(feedCardTemplateInfo.isGray));
            protoAdapter2.encodeWithTag(protoWriter, 20, feedCardTemplateInfo.frameCardUniqueId);
            protoAdapter2.encodeWithTag(protoWriter, 21, feedCardTemplateInfo.frameExtra);
            protoAdapter2.encodeWithTag(protoWriter, 22, feedCardTemplateInfo.containerType);
            FeedCardEventPushConfig.ADAPTER.encodeWithTag(protoWriter, 23, feedCardTemplateInfo.eventPushConfig);
            protoAdapter2.encodeWithTag(protoWriter, 24, feedCardTemplateInfo.feedCardUuid);
            protoWriter.writeBytes(feedCardTemplateInfo.unknownFields());
        }
    }

    public FeedCardTemplateInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FeedCardTemplateInfo, Builder> {
        public FeedCardActionButtonInfo action_button;
        public FeedCardBackgroundInfo background;
        public String container_type;
        public FeedCardDislikeButtonInfo dislike_button;
        public String dynamic_url;
        public FeedCardEventPushConfig event_push_config;
        public FeedCardEventTrackInfo event_track;
        public String feed_card_uuid;
        public String frame_card_unique_id;
        public String frame_extra;
        public FeedCardGaiYaInfo gaiya_info;
        public boolean is_gray;
        public boolean is_lynx_template;
        public String left_slide_schema;
        public int left_slide_type;
        public FeedCardLynxConfig lynx_config;
        public int margin_top;
        public FeedCardNativeConfig native_config;
        public String server_data;
        public boolean should_precreate_lynx;
        public String slide_color;
        public FeedCardSubscribeConfig subscribe_card_config;
        public String trans_info;
        public boolean use_pitaya;

        @Override // com.squareup.wire.Message.Builder
        public FeedCardTemplateInfo build() {
            return new FeedCardTemplateInfo(this, buildUnknownFields());
        }

        public Builder action_button(FeedCardActionButtonInfo feedCardActionButtonInfo) {
            this.action_button = feedCardActionButtonInfo;
            return this;
        }

        public Builder background(FeedCardBackgroundInfo feedCardBackgroundInfo) {
            this.background = feedCardBackgroundInfo;
            return this;
        }

        public Builder container_type(String str) {
            this.container_type = str;
            return this;
        }

        public Builder dislike_button(FeedCardDislikeButtonInfo feedCardDislikeButtonInfo) {
            this.dislike_button = feedCardDislikeButtonInfo;
            return this;
        }

        public Builder dynamic_url(String str) {
            this.dynamic_url = str;
            return this;
        }

        public Builder event_push_config(FeedCardEventPushConfig feedCardEventPushConfig) {
            this.event_push_config = feedCardEventPushConfig;
            return this;
        }

        public Builder event_track(FeedCardEventTrackInfo feedCardEventTrackInfo) {
            this.event_track = feedCardEventTrackInfo;
            return this;
        }

        public Builder feed_card_uuid(String str) {
            this.feed_card_uuid = str;
            return this;
        }

        public Builder frame_card_unique_id(String str) {
            this.frame_card_unique_id = str;
            return this;
        }

        public Builder frame_extra(String str) {
            this.frame_extra = str;
            return this;
        }

        public Builder gaiya_info(FeedCardGaiYaInfo feedCardGaiYaInfo) {
            this.gaiya_info = feedCardGaiYaInfo;
            return this;
        }

        public Builder left_slide_schema(String str) {
            this.left_slide_schema = str;
            return this;
        }

        public Builder lynx_config(FeedCardLynxConfig feedCardLynxConfig) {
            this.lynx_config = feedCardLynxConfig;
            return this;
        }

        public Builder native_config(FeedCardNativeConfig feedCardNativeConfig) {
            this.native_config = feedCardNativeConfig;
            return this;
        }

        public Builder server_data(String str) {
            this.server_data = str;
            return this;
        }

        public Builder slide_color(String str) {
            this.slide_color = str;
            return this;
        }

        public Builder subscribe_card_config(FeedCardSubscribeConfig feedCardSubscribeConfig) {
            this.subscribe_card_config = feedCardSubscribeConfig;
            return this;
        }

        public Builder trans_info(String str) {
            this.trans_info = str;
            return this;
        }

        public Builder is_gray(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_gray = bool.booleanValue();
            return this;
        }

        public Builder is_lynx_template(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_lynx_template = bool.booleanValue();
            return this;
        }

        public Builder left_slide_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.left_slide_type = num.intValue();
            return this;
        }

        public Builder margin_top(Integer num) {
            if (num == null) {
                return this;
            }
            this.margin_top = num.intValue();
            return this;
        }

        public Builder should_precreate_lynx(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.should_precreate_lynx = bool.booleanValue();
            return this;
        }

        public Builder use_pitaya(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.use_pitaya = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.background = this.background;
        builder.action_button = this.actionButton;
        builder.dislike_button = this.dislikeButton;
        builder.margin_top = this.marginTop;
        builder.slide_color = this.slideColor;
        builder.server_data = this.serverData;
        builder.dynamic_url = this.dynamicUrl;
        builder.trans_info = this.transInfo;
        builder.event_track = this.eventTrack;
        builder.is_lynx_template = this.isLynxTemplate;
        builder.left_slide_schema = this.leftSlideSchema;
        builder.left_slide_type = this.leftSlideType;
        builder.native_config = this.nativeConfig;
        builder.lynx_config = this.lynxConfig;
        builder.should_precreate_lynx = this.shouldPrecreateLynx;
        builder.use_pitaya = this.usePitaya;
        builder.gaiya_info = this.gaiyaInfo;
        builder.subscribe_card_config = this.subscribeCardConfig;
        builder.is_gray = this.isGray;
        builder.frame_card_unique_id = this.frameCardUniqueId;
        builder.frame_extra = this.frameExtra;
        builder.container_type = this.containerType;
        builder.event_push_config = this.eventPushConfig;
        builder.feed_card_uuid = this.feedCardUuid;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.background, this.actionButton, this.dislikeButton, Integer.valueOf(this.marginTop), this.slideColor, this.serverData, this.dynamicUrl, this.transInfo, this.eventTrack, Boolean.valueOf(this.isLynxTemplate), this.leftSlideSchema, Integer.valueOf(this.leftSlideType), this.nativeConfig, this.lynxConfig, Boolean.valueOf(this.shouldPrecreateLynx), Boolean.valueOf(this.usePitaya), this.gaiyaInfo, this.subscribeCardConfig, Boolean.valueOf(this.isGray), this.frameCardUniqueId, this.frameExtra, this.containerType, this.eventPushConfig, this.feedCardUuid);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.background != null) {
            sb.append(", background=");
            sb.append(this.background);
        }
        if (this.actionButton != null) {
            sb.append(", action_button=");
            sb.append(this.actionButton);
        }
        if (this.dislikeButton != null) {
            sb.append(", dislike_button=");
            sb.append(this.dislikeButton);
        }
        sb.append(", margin_top=");
        sb.append(this.marginTop);
        if (this.slideColor != null) {
            sb.append(", slide_color=");
            sb.append(this.slideColor);
        }
        if (this.serverData != null) {
            sb.append(", server_data=");
            sb.append(this.serverData);
        }
        if (this.dynamicUrl != null) {
            sb.append(", dynamic_url=");
            sb.append(this.dynamicUrl);
        }
        if (this.transInfo != null) {
            sb.append(", trans_info=");
            sb.append(this.transInfo);
        }
        if (this.eventTrack != null) {
            sb.append(", event_track=");
            sb.append(this.eventTrack);
        }
        sb.append(", is_lynx_template=");
        sb.append(this.isLynxTemplate);
        if (this.leftSlideSchema != null) {
            sb.append(", left_slide_schema=");
            sb.append(this.leftSlideSchema);
        }
        sb.append(", left_slide_type=");
        sb.append(this.leftSlideType);
        if (this.nativeConfig != null) {
            sb.append(", native_config=");
            sb.append(this.nativeConfig);
        }
        if (this.lynxConfig != null) {
            sb.append(", lynx_config=");
            sb.append(this.lynxConfig);
        }
        sb.append(", should_precreate_lynx=");
        sb.append(this.shouldPrecreateLynx);
        sb.append(", use_pitaya=");
        sb.append(this.usePitaya);
        if (this.gaiyaInfo != null) {
            sb.append(", gaiya_info=");
            sb.append(this.gaiyaInfo);
        }
        if (this.subscribeCardConfig != null) {
            sb.append(", subscribe_card_config=");
            sb.append(this.subscribeCardConfig);
        }
        sb.append(", is_gray=");
        sb.append(this.isGray);
        if (this.frameCardUniqueId != null) {
            sb.append(", frame_card_unique_id=");
            sb.append(this.frameCardUniqueId);
        }
        if (this.frameExtra != null) {
            sb.append(", frame_extra=");
            sb.append(this.frameExtra);
        }
        if (this.containerType != null) {
            sb.append(", container_type=");
            sb.append(this.containerType);
        }
        if (this.eventPushConfig != null) {
            sb.append(", event_push_config=");
            sb.append(this.eventPushConfig);
        }
        if (this.feedCardUuid != null) {
            sb.append(", feed_card_uuid=");
            sb.append(this.feedCardUuid);
        }
        sb.replace(0, 2, "FeedCardTemplateInfo{");
        sb.append('}');
        return sb.toString();
    }

    public FeedCardTemplateInfo(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        super(parcel);
        this.background = (FeedCardBackgroundInfo) parcel.readParcelable(FeedCardBackgroundInfo.class.getClassLoader());
        this.actionButton = (FeedCardActionButtonInfo) parcel.readParcelable(FeedCardActionButtonInfo.class.getClassLoader());
        this.dislikeButton = (FeedCardDislikeButtonInfo) parcel.readParcelable(FeedCardDislikeButtonInfo.class.getClassLoader());
        this.marginTop = parcel.readInt();
        this.slideColor = parcel.readString();
        this.serverData = parcel.readString();
        this.dynamicUrl = parcel.readString();
        this.transInfo = parcel.readString();
        this.eventTrack = (FeedCardEventTrackInfo) parcel.readParcelable(FeedCardEventTrackInfo.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isLynxTemplate = z;
        this.leftSlideSchema = parcel.readString();
        this.leftSlideType = parcel.readInt();
        this.nativeConfig = (FeedCardNativeConfig) parcel.readParcelable(FeedCardNativeConfig.class.getClassLoader());
        this.lynxConfig = (FeedCardLynxConfig) parcel.readParcelable(FeedCardLynxConfig.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.shouldPrecreateLynx = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.usePitaya = z3;
        this.gaiyaInfo = (FeedCardGaiYaInfo) parcel.readParcelable(FeedCardGaiYaInfo.class.getClassLoader());
        this.subscribeCardConfig = (FeedCardSubscribeConfig) parcel.readParcelable(FeedCardSubscribeConfig.class.getClassLoader());
        this.isGray = parcel.readByte() != 0;
        this.frameCardUniqueId = parcel.readString();
        this.frameExtra = parcel.readString();
        this.containerType = parcel.readString();
        this.eventPushConfig = (FeedCardEventPushConfig) parcel.readParcelable(FeedCardEventPushConfig.class.getClassLoader());
        this.feedCardUuid = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeedCardTemplateInfo)) {
            return false;
        }
        FeedCardTemplateInfo feedCardTemplateInfo = (FeedCardTemplateInfo) obj;
        if (unknownFields().equals(feedCardTemplateInfo.unknownFields()) && Internal.equals(this.background, feedCardTemplateInfo.background) && Internal.equals(this.actionButton, feedCardTemplateInfo.actionButton) && Internal.equals(this.dislikeButton, feedCardTemplateInfo.dislikeButton) && Internal.equals(Integer.valueOf(this.marginTop), Integer.valueOf(feedCardTemplateInfo.marginTop)) && Internal.equals(this.slideColor, feedCardTemplateInfo.slideColor) && Internal.equals(this.serverData, feedCardTemplateInfo.serverData) && Internal.equals(this.dynamicUrl, feedCardTemplateInfo.dynamicUrl) && Internal.equals(this.transInfo, feedCardTemplateInfo.transInfo) && Internal.equals(this.eventTrack, feedCardTemplateInfo.eventTrack) && Internal.equals(Boolean.valueOf(this.isLynxTemplate), Boolean.valueOf(feedCardTemplateInfo.isLynxTemplate)) && Internal.equals(this.leftSlideSchema, feedCardTemplateInfo.leftSlideSchema) && Internal.equals(Integer.valueOf(this.leftSlideType), Integer.valueOf(feedCardTemplateInfo.leftSlideType)) && Internal.equals(this.nativeConfig, feedCardTemplateInfo.nativeConfig) && Internal.equals(this.lynxConfig, feedCardTemplateInfo.lynxConfig) && Internal.equals(Boolean.valueOf(this.shouldPrecreateLynx), Boolean.valueOf(feedCardTemplateInfo.shouldPrecreateLynx)) && Internal.equals(Boolean.valueOf(this.usePitaya), Boolean.valueOf(feedCardTemplateInfo.usePitaya)) && Internal.equals(this.gaiyaInfo, feedCardTemplateInfo.gaiyaInfo) && Internal.equals(this.subscribeCardConfig, feedCardTemplateInfo.subscribeCardConfig) && Internal.equals(Boolean.valueOf(this.isGray), Boolean.valueOf(feedCardTemplateInfo.isGray)) && Internal.equals(this.frameCardUniqueId, feedCardTemplateInfo.frameCardUniqueId) && Internal.equals(this.frameExtra, feedCardTemplateInfo.frameExtra) && Internal.equals(this.containerType, feedCardTemplateInfo.containerType) && Internal.equals(this.eventPushConfig, feedCardTemplateInfo.eventPushConfig) && Internal.equals(this.feedCardUuid, feedCardTemplateInfo.feedCardUuid)) {
            return true;
        }
        return false;
    }

    public FeedCardTemplateInfo(Builder builder, ByteString byteString) {
        super(ADAPTER, byteString);
        this.background = builder.background;
        this.actionButton = builder.action_button;
        this.dislikeButton = builder.dislike_button;
        this.marginTop = builder.margin_top;
        this.slideColor = builder.slide_color;
        this.serverData = builder.server_data;
        this.dynamicUrl = builder.dynamic_url;
        this.transInfo = builder.trans_info;
        this.eventTrack = builder.event_track;
        this.isLynxTemplate = builder.is_lynx_template;
        this.leftSlideSchema = builder.left_slide_schema;
        this.leftSlideType = builder.left_slide_type;
        this.nativeConfig = builder.native_config;
        this.lynxConfig = builder.lynx_config;
        this.shouldPrecreateLynx = builder.should_precreate_lynx;
        this.usePitaya = builder.use_pitaya;
        this.gaiyaInfo = builder.gaiya_info;
        this.subscribeCardConfig = builder.subscribe_card_config;
        this.isGray = builder.is_gray;
        this.frameCardUniqueId = builder.frame_card_unique_id;
        this.frameExtra = builder.frame_extra;
        this.containerType = builder.container_type;
        this.eventPushConfig = builder.event_push_config;
        this.feedCardUuid = builder.feed_card_uuid;
    }
}
