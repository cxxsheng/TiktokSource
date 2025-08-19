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
public final class FeedCardLynxConfig extends Message<FeedCardLynxConfig, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("action_button")
    @WireField(adapter = "com.ss.ugc.aweme.FeedCardActionButtonInfo#ADAPTER", tag = 3)
    public FeedCardActionButtonInfo actionButton;

    @SerializedName("background")
    @WireField(adapter = "com.ss.ugc.aweme.FeedCardBackgroundInfo#ADAPTER", tag = 2)
    public FeedCardBackgroundInfo background;

    @SerializedName("button_padding_bottom")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public int buttonPaddingBottom;

    @SerializedName("content_padding_lr")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int contentPaddingLr;

    @SerializedName("dislike_button")
    @WireField(adapter = "com.ss.ugc.aweme.FeedCardDislikeButtonInfo#ADAPTER", tag = 4)
    public FeedCardDislikeButtonInfo dislikeButton;

    @SerializedName("dynamic_height")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public int dynamicHeight;

    @SerializedName("dynamic_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String dynamicUrl;

    @SerializedName("entrance_animation_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public String entranceAnimationType;

    @SerializedName("margin_top")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public int marginTop;

    @SerializedName("slide_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String slideColor;

    @SerializedName("swiper_background")
    @WireField(adapter = "com.ss.ugc.aweme.FeedCardSwiperBackground#ADAPTER", tag = 11)
    public FeedCardSwiperBackground swiperBackground;

    @SerializedName("swiper_button_config")
    @WireField(adapter = "com.ss.ugc.aweme.FeedCardSwiperButtonConfig#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public List<FeedCardSwiperButtonConfig> swiperButtonConfig;
    public static final Parcelable.Creator<FeedCardLynxConfig> CREATOR = new C445510HSg(FeedCardLynxConfig.class);
    public static final ProtoAdapter<FeedCardLynxConfig> ADAPTER = new ProtoAdapter_FeedCardLynxConfig();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.dynamicUrl);
        parcel.writeParcelable(this.background, i);
        parcel.writeParcelable(this.actionButton, i);
        parcel.writeParcelable(this.dislikeButton, i);
        parcel.writeInt(this.contentPaddingLr);
        parcel.writeInt(this.buttonPaddingBottom);
        parcel.writeInt(this.marginTop);
        parcel.writeString(this.slideColor);
        parcel.writeInt(this.dynamicHeight);
        parcel.writeString(this.entranceAnimationType);
        parcel.writeParcelable(this.swiperBackground, i);
        parcel.writeTypedList(this.swiperButtonConfig);
    }

    public static final class ProtoAdapter_FeedCardLynxConfig extends ProtoAdapter<FeedCardLynxConfig> {
        public ProtoAdapter_FeedCardLynxConfig() {
            super(FieldEncoding.LENGTH_DELIMITED, FeedCardLynxConfig.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FeedCardLynxConfig decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.dynamic_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.background(FeedCardBackgroundInfo.ADAPTER.decode(protoReader));
                            break;
                        case 3:
                            builder.action_button(FeedCardActionButtonInfo.ADAPTER.decode(protoReader));
                            break;
                        case 4:
                            builder.dislike_button(FeedCardDislikeButtonInfo.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.content_padding_lr(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.button_padding_bottom(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.margin_top(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 8:
                            builder.slide_color(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.dynamic_height(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 10:
                            builder.entrance_animation_type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 11:
                            builder.swiper_background(FeedCardSwiperBackground.ADAPTER.decode(protoReader));
                            break;
                        case 12:
                            builder.swiper_button_config.add(FeedCardSwiperButtonConfig.ADAPTER.decode(protoReader));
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
        public int encodedSize(FeedCardLynxConfig feedCardLynxConfig) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, feedCardLynxConfig.dynamicUrl) + FeedCardBackgroundInfo.ADAPTER.encodedSizeWithTag(2, feedCardLynxConfig.background) + FeedCardActionButtonInfo.ADAPTER.encodedSizeWithTag(3, feedCardLynxConfig.actionButton) + FeedCardDislikeButtonInfo.ADAPTER.encodedSizeWithTag(4, feedCardLynxConfig.dislikeButton);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(5, Integer.valueOf(feedCardLynxConfig.contentPaddingLr)) + protoAdapter2.encodedSizeWithTag(6, Integer.valueOf(feedCardLynxConfig.buttonPaddingBottom)) + protoAdapter2.encodedSizeWithTag(7, Integer.valueOf(feedCardLynxConfig.marginTop)) + protoAdapter.encodedSizeWithTag(8, feedCardLynxConfig.slideColor) + protoAdapter2.encodedSizeWithTag(9, Integer.valueOf(feedCardLynxConfig.dynamicHeight)) + protoAdapter.encodedSizeWithTag(10, feedCardLynxConfig.entranceAnimationType) + FeedCardSwiperBackground.ADAPTER.encodedSizeWithTag(11, feedCardLynxConfig.swiperBackground) + FeedCardSwiperButtonConfig.ADAPTER.asRepeated().encodedSizeWithTag(12, feedCardLynxConfig.swiperButtonConfig) + feedCardLynxConfig.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FeedCardLynxConfig feedCardLynxConfig) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, feedCardLynxConfig.dynamicUrl);
            FeedCardBackgroundInfo.ADAPTER.encodeWithTag(protoWriter, 2, feedCardLynxConfig.background);
            FeedCardActionButtonInfo.ADAPTER.encodeWithTag(protoWriter, 3, feedCardLynxConfig.actionButton);
            FeedCardDislikeButtonInfo.ADAPTER.encodeWithTag(protoWriter, 4, feedCardLynxConfig.dislikeButton);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 5, Integer.valueOf(feedCardLynxConfig.contentPaddingLr));
            protoAdapter2.encodeWithTag(protoWriter, 6, Integer.valueOf(feedCardLynxConfig.buttonPaddingBottom));
            protoAdapter2.encodeWithTag(protoWriter, 7, Integer.valueOf(feedCardLynxConfig.marginTop));
            protoAdapter.encodeWithTag(protoWriter, 8, feedCardLynxConfig.slideColor);
            protoAdapter2.encodeWithTag(protoWriter, 9, Integer.valueOf(feedCardLynxConfig.dynamicHeight));
            protoAdapter.encodeWithTag(protoWriter, 10, feedCardLynxConfig.entranceAnimationType);
            FeedCardSwiperBackground.ADAPTER.encodeWithTag(protoWriter, 11, feedCardLynxConfig.swiperBackground);
            FeedCardSwiperButtonConfig.ADAPTER.asRepeated().encodeWithTag(protoWriter, 12, feedCardLynxConfig.swiperButtonConfig);
            protoWriter.writeBytes(feedCardLynxConfig.unknownFields());
        }
    }

    public FeedCardLynxConfig() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FeedCardLynxConfig, Builder> {
        public FeedCardActionButtonInfo action_button;
        public FeedCardBackgroundInfo background;
        public int button_padding_bottom;
        public int content_padding_lr;
        public FeedCardDislikeButtonInfo dislike_button;
        public int dynamic_height;
        public String dynamic_url;
        public String entrance_animation_type;
        public int margin_top;
        public String slide_color;
        public FeedCardSwiperBackground swiper_background;
        public List<FeedCardSwiperButtonConfig> swiper_button_config = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public FeedCardLynxConfig build() {
            return new FeedCardLynxConfig(this.dynamic_url, this.background, this.action_button, this.dislike_button, Integer.valueOf(this.content_padding_lr), Integer.valueOf(this.button_padding_bottom), Integer.valueOf(this.margin_top), this.slide_color, Integer.valueOf(this.dynamic_height), this.entrance_animation_type, this.swiper_background, this.swiper_button_config, buildUnknownFields());
        }

        public Builder action_button(FeedCardActionButtonInfo feedCardActionButtonInfo) {
            this.action_button = feedCardActionButtonInfo;
            return this;
        }

        public Builder background(FeedCardBackgroundInfo feedCardBackgroundInfo) {
            this.background = feedCardBackgroundInfo;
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

        public Builder entrance_animation_type(String str) {
            this.entrance_animation_type = str;
            return this;
        }

        public Builder slide_color(String str) {
            this.slide_color = str;
            return this;
        }

        public Builder swiper_background(FeedCardSwiperBackground feedCardSwiperBackground) {
            this.swiper_background = feedCardSwiperBackground;
            return this;
        }

        public Builder swiper_button_config(List<FeedCardSwiperButtonConfig> list) {
            Internal.checkElementsNotNull(list);
            this.swiper_button_config = list;
            return this;
        }

        public Builder button_padding_bottom(Integer num) {
            if (num == null) {
                return this;
            }
            this.button_padding_bottom = num.intValue();
            return this;
        }

        public Builder content_padding_lr(Integer num) {
            if (num == null) {
                return this;
            }
            this.content_padding_lr = num.intValue();
            return this;
        }

        public Builder dynamic_height(Integer num) {
            if (num == null) {
                return this;
            }
            this.dynamic_height = num.intValue();
            return this;
        }

        public Builder margin_top(Integer num) {
            if (num == null) {
                return this;
            }
            this.margin_top = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.dynamicUrl, this.background, this.actionButton, this.dislikeButton, Integer.valueOf(this.contentPaddingLr), Integer.valueOf(this.buttonPaddingBottom), Integer.valueOf(this.marginTop), this.slideColor, Integer.valueOf(this.dynamicHeight), this.entranceAnimationType, this.swiperBackground, this.swiperButtonConfig);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.dynamic_url = this.dynamicUrl;
        builder.background = this.background;
        builder.action_button = this.actionButton;
        builder.dislike_button = this.dislikeButton;
        builder.content_padding_lr = this.contentPaddingLr;
        builder.button_padding_bottom = this.buttonPaddingBottom;
        builder.margin_top = this.marginTop;
        builder.slide_color = this.slideColor;
        builder.dynamic_height = this.dynamicHeight;
        builder.entrance_animation_type = this.entranceAnimationType;
        builder.swiper_background = this.swiperBackground;
        builder.swiper_button_config = Internal.copyOf("swiperButtonConfig", this.swiperButtonConfig);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.dynamicUrl != null) {
            sb.append(", dynamic_url=");
            sb.append(this.dynamicUrl);
        }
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
        sb.append(", content_padding_lr=");
        sb.append(this.contentPaddingLr);
        sb.append(", button_padding_bottom=");
        sb.append(this.buttonPaddingBottom);
        sb.append(", margin_top=");
        sb.append(this.marginTop);
        if (this.slideColor != null) {
            sb.append(", slide_color=");
            sb.append(this.slideColor);
        }
        sb.append(", dynamic_height=");
        sb.append(this.dynamicHeight);
        if (this.entranceAnimationType != null) {
            sb.append(", entrance_animation_type=");
            sb.append(this.entranceAnimationType);
        }
        if (this.swiperBackground != null) {
            sb.append(", swiper_background=");
            sb.append(this.swiperBackground);
        }
        List<FeedCardSwiperButtonConfig> list = this.swiperButtonConfig;
        if (list != null && !list.isEmpty()) {
            sb.append(", swiper_button_config=");
            sb.append(this.swiperButtonConfig);
        }
        sb.replace(0, 2, "FeedCardLynxConfig{");
        sb.append('}');
        return sb.toString();
    }

    public FeedCardLynxConfig(Parcel parcel) {
        super(parcel);
        this.dynamicUrl = parcel.readString();
        this.background = (FeedCardBackgroundInfo) parcel.readParcelable(FeedCardBackgroundInfo.class.getClassLoader());
        this.actionButton = (FeedCardActionButtonInfo) parcel.readParcelable(FeedCardActionButtonInfo.class.getClassLoader());
        this.dislikeButton = (FeedCardDislikeButtonInfo) parcel.readParcelable(FeedCardDislikeButtonInfo.class.getClassLoader());
        this.contentPaddingLr = parcel.readInt();
        this.buttonPaddingBottom = parcel.readInt();
        this.marginTop = parcel.readInt();
        this.slideColor = parcel.readString();
        this.dynamicHeight = parcel.readInt();
        this.entranceAnimationType = parcel.readString();
        this.swiperBackground = (FeedCardSwiperBackground) parcel.readParcelable(FeedCardSwiperBackground.class.getClassLoader());
        this.swiperButtonConfig = parcel.createTypedArrayList(FeedCardSwiperButtonConfig.CREATOR);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeedCardLynxConfig)) {
            return false;
        }
        FeedCardLynxConfig feedCardLynxConfig = (FeedCardLynxConfig) obj;
        if (unknownFields().equals(feedCardLynxConfig.unknownFields()) && Internal.equals(this.dynamicUrl, feedCardLynxConfig.dynamicUrl) && Internal.equals(this.background, feedCardLynxConfig.background) && Internal.equals(this.actionButton, feedCardLynxConfig.actionButton) && Internal.equals(this.dislikeButton, feedCardLynxConfig.dislikeButton) && Internal.equals(Integer.valueOf(this.contentPaddingLr), Integer.valueOf(feedCardLynxConfig.contentPaddingLr)) && Internal.equals(Integer.valueOf(this.buttonPaddingBottom), Integer.valueOf(feedCardLynxConfig.buttonPaddingBottom)) && Internal.equals(Integer.valueOf(this.marginTop), Integer.valueOf(feedCardLynxConfig.marginTop)) && Internal.equals(this.slideColor, feedCardLynxConfig.slideColor) && Internal.equals(Integer.valueOf(this.dynamicHeight), Integer.valueOf(feedCardLynxConfig.dynamicHeight)) && Internal.equals(this.entranceAnimationType, feedCardLynxConfig.entranceAnimationType) && Internal.equals(this.swiperBackground, feedCardLynxConfig.swiperBackground) && Internal.equals(this.swiperButtonConfig, feedCardLynxConfig.swiperButtonConfig)) {
            return true;
        }
        return false;
    }

    public FeedCardLynxConfig(String str, FeedCardBackgroundInfo feedCardBackgroundInfo, FeedCardActionButtonInfo feedCardActionButtonInfo, FeedCardDislikeButtonInfo feedCardDislikeButtonInfo, Integer num, Integer num2, Integer num3, String str2, Integer num4, String str3, FeedCardSwiperBackground feedCardSwiperBackground, List<FeedCardSwiperButtonConfig> list) {
        this(str, feedCardBackgroundInfo, feedCardActionButtonInfo, feedCardDislikeButtonInfo, num, num2, num3, str2, num4, str3, feedCardSwiperBackground, list, ByteString.EMPTY);
    }

    public FeedCardLynxConfig(String str, FeedCardBackgroundInfo feedCardBackgroundInfo, FeedCardActionButtonInfo feedCardActionButtonInfo, FeedCardDislikeButtonInfo feedCardDislikeButtonInfo, Integer num, Integer num2, Integer num3, String str2, Integer num4, String str3, FeedCardSwiperBackground feedCardSwiperBackground, List<FeedCardSwiperButtonConfig> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.dynamicUrl = str;
        this.background = feedCardBackgroundInfo;
        this.actionButton = feedCardActionButtonInfo;
        this.dislikeButton = feedCardDislikeButtonInfo;
        this.contentPaddingLr = num.intValue();
        this.buttonPaddingBottom = num2.intValue();
        this.marginTop = num3.intValue();
        this.slideColor = str2;
        this.dynamicHeight = num4.intValue();
        this.entranceAnimationType = str3;
        this.swiperBackground = feedCardSwiperBackground;
        this.swiperButtonConfig = Internal.immutableCopyOf("swiperButtonConfig", list);
    }
}
