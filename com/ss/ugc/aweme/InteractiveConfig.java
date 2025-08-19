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
public final class InteractiveConfig extends Message<InteractiveConfig, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("collection_button_copy")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String collectionButtonCopy;

    @SerializedName("hide_desk_guide")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public boolean hideDeskGuide;

    @SerializedName("hide_find_top_tab")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public boolean hideFindTopTab;

    @SerializedName("hide_intro_card")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public boolean hideIntroCard;

    @SerializedName("hide_intro_card_details_module")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public boolean hideIntroCardDetailsModule;

    @SerializedName("hide_intro_card_tags")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public boolean hideIntroCardTags;

    @SerializedName("hide_more_series_bottom_btn")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public boolean hideMoreSeriesBottomBtn;

    @SerializedName("hide_more_series_module")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public boolean hideMoreSeriesModule;

    @SerializedName("hide_recommendation_module")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean hideRecommendationModule;

    @SerializedName("more_series_module_copy")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String moreSeriesModuleCopy;

    @SerializedName("recommendation_module_title_copy")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String recommendationModuleTitleCopy;

    @SerializedName("unlock_button_copy")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String unlockButtonCopy;
    public static final Parcelable.Creator<InteractiveConfig> CREATOR = new C445510HSg(InteractiveConfig.class);
    public static final ProtoAdapter<InteractiveConfig> ADAPTER = new ProtoAdapter_InteractiveConfig();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.hideRecommendationModule ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hideIntroCard ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hideIntroCardTags ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hideIntroCardDetailsModule ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hideDeskGuide ? (byte) 1 : (byte) 0);
        parcel.writeString(this.recommendationModuleTitleCopy);
        parcel.writeString(this.moreSeriesModuleCopy);
        parcel.writeString(this.collectionButtonCopy);
        parcel.writeString(this.unlockButtonCopy);
        parcel.writeByte(this.hideMoreSeriesModule ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hideMoreSeriesBottomBtn ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hideFindTopTab ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_InteractiveConfig extends ProtoAdapter<InteractiveConfig> {
        public ProtoAdapter_InteractiveConfig() {
            super(FieldEncoding.LENGTH_DELIMITED, InteractiveConfig.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public InteractiveConfig decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.hide_recommendation_module(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 2:
                            builder.hide_intro_card(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 3:
                            builder.hide_intro_card_tags(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 4:
                            builder.hide_intro_card_details_module(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 5:
                            builder.hide_desk_guide(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 6:
                            builder.recommendation_module_title_copy(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.more_series_module_copy(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.collection_button_copy(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.unlock_button_copy(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 10:
                            builder.hide_more_series_module(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 11:
                            builder.hide_more_series_bottom_btn(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 12:
                            builder.hide_find_top_tab(ProtoAdapter.BOOL.decode(protoReader));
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
        public int encodedSize(InteractiveConfig interactiveConfig) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Boolean.valueOf(interactiveConfig.hideRecommendationModule)) + protoAdapter.encodedSizeWithTag(2, Boolean.valueOf(interactiveConfig.hideIntroCard)) + protoAdapter.encodedSizeWithTag(3, Boolean.valueOf(interactiveConfig.hideIntroCardTags)) + protoAdapter.encodedSizeWithTag(4, Boolean.valueOf(interactiveConfig.hideIntroCardDetailsModule)) + protoAdapter.encodedSizeWithTag(5, Boolean.valueOf(interactiveConfig.hideDeskGuide));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(6, interactiveConfig.recommendationModuleTitleCopy) + protoAdapter2.encodedSizeWithTag(7, interactiveConfig.moreSeriesModuleCopy) + protoAdapter2.encodedSizeWithTag(8, interactiveConfig.collectionButtonCopy) + protoAdapter2.encodedSizeWithTag(9, interactiveConfig.unlockButtonCopy) + protoAdapter.encodedSizeWithTag(10, Boolean.valueOf(interactiveConfig.hideMoreSeriesModule)) + protoAdapter.encodedSizeWithTag(11, Boolean.valueOf(interactiveConfig.hideMoreSeriesBottomBtn)) + protoAdapter.encodedSizeWithTag(12, Boolean.valueOf(interactiveConfig.hideFindTopTab)) + interactiveConfig.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, InteractiveConfig interactiveConfig) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            protoAdapter.encodeWithTag(protoWriter, 1, Boolean.valueOf(interactiveConfig.hideRecommendationModule));
            protoAdapter.encodeWithTag(protoWriter, 2, Boolean.valueOf(interactiveConfig.hideIntroCard));
            protoAdapter.encodeWithTag(protoWriter, 3, Boolean.valueOf(interactiveConfig.hideIntroCardTags));
            protoAdapter.encodeWithTag(protoWriter, 4, Boolean.valueOf(interactiveConfig.hideIntroCardDetailsModule));
            protoAdapter.encodeWithTag(protoWriter, 5, Boolean.valueOf(interactiveConfig.hideDeskGuide));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 6, interactiveConfig.recommendationModuleTitleCopy);
            protoAdapter2.encodeWithTag(protoWriter, 7, interactiveConfig.moreSeriesModuleCopy);
            protoAdapter2.encodeWithTag(protoWriter, 8, interactiveConfig.collectionButtonCopy);
            protoAdapter2.encodeWithTag(protoWriter, 9, interactiveConfig.unlockButtonCopy);
            protoAdapter.encodeWithTag(protoWriter, 10, Boolean.valueOf(interactiveConfig.hideMoreSeriesModule));
            protoAdapter.encodeWithTag(protoWriter, 11, Boolean.valueOf(interactiveConfig.hideMoreSeriesBottomBtn));
            protoAdapter.encodeWithTag(protoWriter, 12, Boolean.valueOf(interactiveConfig.hideFindTopTab));
            protoWriter.writeBytes(interactiveConfig.unknownFields());
        }
    }

    public InteractiveConfig() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.hide_recommendation_module = this.hideRecommendationModule;
        builder.hide_intro_card = this.hideIntroCard;
        builder.hide_intro_card_tags = this.hideIntroCardTags;
        builder.hide_intro_card_details_module = this.hideIntroCardDetailsModule;
        builder.hide_desk_guide = this.hideDeskGuide;
        builder.recommendation_module_title_copy = this.recommendationModuleTitleCopy;
        builder.more_series_module_copy = this.moreSeriesModuleCopy;
        builder.collection_button_copy = this.collectionButtonCopy;
        builder.unlock_button_copy = this.unlockButtonCopy;
        builder.hide_more_series_module = this.hideMoreSeriesModule;
        builder.hide_more_series_bottom_btn = this.hideMoreSeriesBottomBtn;
        builder.hide_find_top_tab = this.hideFindTopTab;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<InteractiveConfig, Builder> {
        public String collection_button_copy;
        public boolean hide_desk_guide;
        public boolean hide_find_top_tab;
        public boolean hide_intro_card;
        public boolean hide_intro_card_details_module;
        public boolean hide_intro_card_tags;
        public boolean hide_more_series_bottom_btn;
        public boolean hide_more_series_module;
        public boolean hide_recommendation_module;
        public String more_series_module_copy;
        public String recommendation_module_title_copy;
        public String unlock_button_copy;

        @Override // com.squareup.wire.Message.Builder
        public InteractiveConfig build() {
            return new InteractiveConfig(Boolean.valueOf(this.hide_recommendation_module), Boolean.valueOf(this.hide_intro_card), Boolean.valueOf(this.hide_intro_card_tags), Boolean.valueOf(this.hide_intro_card_details_module), Boolean.valueOf(this.hide_desk_guide), this.recommendation_module_title_copy, this.more_series_module_copy, this.collection_button_copy, this.unlock_button_copy, Boolean.valueOf(this.hide_more_series_module), Boolean.valueOf(this.hide_more_series_bottom_btn), Boolean.valueOf(this.hide_find_top_tab), buildUnknownFields());
        }

        public Builder collection_button_copy(String str) {
            this.collection_button_copy = str;
            return this;
        }

        public Builder more_series_module_copy(String str) {
            this.more_series_module_copy = str;
            return this;
        }

        public Builder recommendation_module_title_copy(String str) {
            this.recommendation_module_title_copy = str;
            return this;
        }

        public Builder unlock_button_copy(String str) {
            this.unlock_button_copy = str;
            return this;
        }

        public Builder hide_desk_guide(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.hide_desk_guide = bool.booleanValue();
            return this;
        }

        public Builder hide_find_top_tab(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.hide_find_top_tab = bool.booleanValue();
            return this;
        }

        public Builder hide_intro_card(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.hide_intro_card = bool.booleanValue();
            return this;
        }

        public Builder hide_intro_card_details_module(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.hide_intro_card_details_module = bool.booleanValue();
            return this;
        }

        public Builder hide_intro_card_tags(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.hide_intro_card_tags = bool.booleanValue();
            return this;
        }

        public Builder hide_more_series_bottom_btn(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.hide_more_series_bottom_btn = bool.booleanValue();
            return this;
        }

        public Builder hide_more_series_module(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.hide_more_series_module = bool.booleanValue();
            return this;
        }

        public Builder hide_recommendation_module(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.hide_recommendation_module = bool.booleanValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.hideRecommendationModule), Boolean.valueOf(this.hideIntroCard), Boolean.valueOf(this.hideIntroCardTags), Boolean.valueOf(this.hideIntroCardDetailsModule), Boolean.valueOf(this.hideDeskGuide), this.recommendationModuleTitleCopy, this.moreSeriesModuleCopy, this.collectionButtonCopy, this.unlockButtonCopy, Boolean.valueOf(this.hideMoreSeriesModule), Boolean.valueOf(this.hideMoreSeriesBottomBtn), Boolean.valueOf(this.hideFindTopTab));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", hide_recommendation_module=");
        sb.append(this.hideRecommendationModule);
        sb.append(", hide_intro_card=");
        sb.append(this.hideIntroCard);
        sb.append(", hide_intro_card_tags=");
        sb.append(this.hideIntroCardTags);
        sb.append(", hide_intro_card_details_module=");
        sb.append(this.hideIntroCardDetailsModule);
        sb.append(", hide_desk_guide=");
        sb.append(this.hideDeskGuide);
        if (this.recommendationModuleTitleCopy != null) {
            sb.append(", recommendation_module_title_copy=");
            sb.append(this.recommendationModuleTitleCopy);
        }
        if (this.moreSeriesModuleCopy != null) {
            sb.append(", more_series_module_copy=");
            sb.append(this.moreSeriesModuleCopy);
        }
        if (this.collectionButtonCopy != null) {
            sb.append(", collection_button_copy=");
            sb.append(this.collectionButtonCopy);
        }
        if (this.unlockButtonCopy != null) {
            sb.append(", unlock_button_copy=");
            sb.append(this.unlockButtonCopy);
        }
        sb.append(", hide_more_series_module=");
        sb.append(this.hideMoreSeriesModule);
        sb.append(", hide_more_series_bottom_btn=");
        sb.append(this.hideMoreSeriesBottomBtn);
        sb.append(", hide_find_top_tab=");
        sb.append(this.hideFindTopTab);
        sb.replace(0, 2, "InteractiveConfig{");
        sb.append('}');
        return sb.toString();
    }

    public InteractiveConfig(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hideRecommendationModule = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.hideIntroCard = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.hideIntroCardTags = z3;
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.hideIntroCardDetailsModule = z4;
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.hideDeskGuide = z5;
        this.recommendationModuleTitleCopy = parcel.readString();
        this.moreSeriesModuleCopy = parcel.readString();
        this.collectionButtonCopy = parcel.readString();
        this.unlockButtonCopy = parcel.readString();
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.hideMoreSeriesModule = z6;
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.hideMoreSeriesBottomBtn = z7;
        this.hideFindTopTab = parcel.readByte() != 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InteractiveConfig)) {
            return false;
        }
        InteractiveConfig interactiveConfig = (InteractiveConfig) obj;
        if (unknownFields().equals(interactiveConfig.unknownFields()) && Internal.equals(Boolean.valueOf(this.hideRecommendationModule), Boolean.valueOf(interactiveConfig.hideRecommendationModule)) && Internal.equals(Boolean.valueOf(this.hideIntroCard), Boolean.valueOf(interactiveConfig.hideIntroCard)) && Internal.equals(Boolean.valueOf(this.hideIntroCardTags), Boolean.valueOf(interactiveConfig.hideIntroCardTags)) && Internal.equals(Boolean.valueOf(this.hideIntroCardDetailsModule), Boolean.valueOf(interactiveConfig.hideIntroCardDetailsModule)) && Internal.equals(Boolean.valueOf(this.hideDeskGuide), Boolean.valueOf(interactiveConfig.hideDeskGuide)) && Internal.equals(this.recommendationModuleTitleCopy, interactiveConfig.recommendationModuleTitleCopy) && Internal.equals(this.moreSeriesModuleCopy, interactiveConfig.moreSeriesModuleCopy) && Internal.equals(this.collectionButtonCopy, interactiveConfig.collectionButtonCopy) && Internal.equals(this.unlockButtonCopy, interactiveConfig.unlockButtonCopy) && Internal.equals(Boolean.valueOf(this.hideMoreSeriesModule), Boolean.valueOf(interactiveConfig.hideMoreSeriesModule)) && Internal.equals(Boolean.valueOf(this.hideMoreSeriesBottomBtn), Boolean.valueOf(interactiveConfig.hideMoreSeriesBottomBtn)) && Internal.equals(Boolean.valueOf(this.hideFindTopTab), Boolean.valueOf(interactiveConfig.hideFindTopTab))) {
            return true;
        }
        return false;
    }

    public InteractiveConfig(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, String str, String str2, String str3, String str4, Boolean bool6, Boolean bool7, Boolean bool8) {
        this(bool, bool2, bool3, bool4, bool5, str, str2, str3, str4, bool6, bool7, bool8, ByteString.EMPTY);
    }

    public InteractiveConfig(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, String str, String str2, String str3, String str4, Boolean bool6, Boolean bool7, Boolean bool8, ByteString byteString) {
        super(ADAPTER, byteString);
        this.hideRecommendationModule = bool.booleanValue();
        this.hideIntroCard = bool2.booleanValue();
        this.hideIntroCardTags = bool3.booleanValue();
        this.hideIntroCardDetailsModule = bool4.booleanValue();
        this.hideDeskGuide = bool5.booleanValue();
        this.recommendationModuleTitleCopy = str;
        this.moreSeriesModuleCopy = str2;
        this.collectionButtonCopy = str3;
        this.unlockButtonCopy = str4;
        this.hideMoreSeriesModule = bool6.booleanValue();
        this.hideMoreSeriesBottomBtn = bool7.booleanValue();
        this.hideFindTopTab = bool8.booleanValue();
    }
}
