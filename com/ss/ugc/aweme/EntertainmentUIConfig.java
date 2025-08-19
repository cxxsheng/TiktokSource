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
public final class EntertainmentUIConfig extends Message<EntertainmentUIConfig, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("block_card_buttons")
    @WireField(adapter = "com.ss.ugc.aweme.EntertainmentButtonInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public List<EntertainmentButtonInfo> blockCardButtons;

    @SerializedName("block_card_info")
    @WireField(adapter = "com.ss.ugc.aweme.EntertainmentBlockCardInfo#ADAPTER", tag = 9)
    public EntertainmentBlockCardInfo blockCardInfo;

    @SerializedName("flow_bottom_buttons")
    @WireField(adapter = "com.ss.ugc.aweme.EntertainmentButtonInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<EntertainmentButtonInfo> flowBottomButtons;

    @SerializedName("guidance_buttons")
    @WireField(adapter = "com.ss.ugc.aweme.EntertainmentButtonInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public List<EntertainmentButtonInfo> guidanceButtons;

    @SerializedName("item_label_info")
    @WireField(adapter = "com.ss.ugc.aweme.EntertainmentItemLabel#ADAPTER", tag = 3)
    public EntertainmentItemLabel itemLabelInfo;

    @SerializedName("land_mask_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public String landMaskText;

    @SerializedName("landscape_block_buttons")
    @WireField(adapter = "com.ss.ugc.aweme.EntertainmentButtonInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 8)
    public List<EntertainmentButtonInfo> landscapeBlockButtons;

    @SerializedName("landscape_preview_buttons")
    @WireField(adapter = "com.ss.ugc.aweme.EntertainmentButtonInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 7)
    public List<EntertainmentButtonInfo> landscapePreviewButtons;

    @SerializedName("mask_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String maskText;

    @SerializedName("preview_config")
    @WireField(adapter = "com.ss.ugc.aweme.PreviewConfig#ADAPTER", tag = 4)
    public PreviewConfig previewConfig;

    @SerializedName("universal_cover_label")
    @WireField(adapter = "com.ss.ugc.aweme.EntertainmentItemLabel#ADAPTER", tag = 6)
    public EntertainmentItemLabel universalCoverLabel;
    public static final Parcelable.Creator<EntertainmentUIConfig> CREATOR = new C445510HSg(EntertainmentUIConfig.class);
    public static final ProtoAdapter<EntertainmentUIConfig> ADAPTER = new ProtoAdapter_EntertainmentUIConfig();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.flowBottomButtons);
        parcel.writeTypedList(this.blockCardButtons);
        parcel.writeParcelable(this.itemLabelInfo, i);
        parcel.writeParcelable(this.previewConfig, i);
        parcel.writeString(this.maskText);
        parcel.writeParcelable(this.universalCoverLabel, i);
        parcel.writeTypedList(this.landscapePreviewButtons);
        parcel.writeTypedList(this.landscapeBlockButtons);
        parcel.writeParcelable(this.blockCardInfo, i);
        parcel.writeString(this.landMaskText);
        parcel.writeTypedList(this.guidanceButtons);
    }

    public static final class ProtoAdapter_EntertainmentUIConfig extends ProtoAdapter<EntertainmentUIConfig> {
        public ProtoAdapter_EntertainmentUIConfig() {
            super(FieldEncoding.LENGTH_DELIMITED, EntertainmentUIConfig.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EntertainmentUIConfig decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.flow_bottom_buttons.add(EntertainmentButtonInfo.ADAPTER.decode(protoReader));
                            break;
                        case 2:
                            builder.block_card_buttons.add(EntertainmentButtonInfo.ADAPTER.decode(protoReader));
                            break;
                        case 3:
                            builder.item_label_info(EntertainmentItemLabel.ADAPTER.decode(protoReader));
                            break;
                        case 4:
                            builder.preview_config(PreviewConfig.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.mask_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.universal_cover_label(EntertainmentItemLabel.ADAPTER.decode(protoReader));
                            break;
                        case 7:
                            builder.landscape_preview_buttons.add(EntertainmentButtonInfo.ADAPTER.decode(protoReader));
                            break;
                        case 8:
                            builder.landscape_block_buttons.add(EntertainmentButtonInfo.ADAPTER.decode(protoReader));
                            break;
                        case 9:
                            builder.block_card_info(EntertainmentBlockCardInfo.ADAPTER.decode(protoReader));
                            break;
                        case 10:
                            builder.land_mask_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 11:
                            builder.guidance_buttons.add(EntertainmentButtonInfo.ADAPTER.decode(protoReader));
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
        public int encodedSize(EntertainmentUIConfig entertainmentUIConfig) {
            ProtoAdapter<EntertainmentButtonInfo> protoAdapter = EntertainmentButtonInfo.ADAPTER;
            int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(1, entertainmentUIConfig.flowBottomButtons) + protoAdapter.asRepeated().encodedSizeWithTag(2, entertainmentUIConfig.blockCardButtons);
            ProtoAdapter<EntertainmentItemLabel> protoAdapter2 = EntertainmentItemLabel.ADAPTER;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, entertainmentUIConfig.itemLabelInfo) + PreviewConfig.ADAPTER.encodedSizeWithTag(4, entertainmentUIConfig.previewConfig);
            ProtoAdapter<String> protoAdapter3 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(5, entertainmentUIConfig.maskText) + protoAdapter2.encodedSizeWithTag(6, entertainmentUIConfig.universalCoverLabel) + protoAdapter.asRepeated().encodedSizeWithTag(7, entertainmentUIConfig.landscapePreviewButtons) + protoAdapter.asRepeated().encodedSizeWithTag(8, entertainmentUIConfig.landscapeBlockButtons) + EntertainmentBlockCardInfo.ADAPTER.encodedSizeWithTag(9, entertainmentUIConfig.blockCardInfo) + protoAdapter3.encodedSizeWithTag(10, entertainmentUIConfig.landMaskText) + protoAdapter.asRepeated().encodedSizeWithTag(11, entertainmentUIConfig.guidanceButtons) + entertainmentUIConfig.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, EntertainmentUIConfig entertainmentUIConfig) {
            ProtoAdapter<EntertainmentButtonInfo> protoAdapter = EntertainmentButtonInfo.ADAPTER;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, entertainmentUIConfig.flowBottomButtons);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, entertainmentUIConfig.blockCardButtons);
            ProtoAdapter<EntertainmentItemLabel> protoAdapter2 = EntertainmentItemLabel.ADAPTER;
            protoAdapter2.encodeWithTag(protoWriter, 3, entertainmentUIConfig.itemLabelInfo);
            PreviewConfig.ADAPTER.encodeWithTag(protoWriter, 4, entertainmentUIConfig.previewConfig);
            ProtoAdapter<String> protoAdapter3 = ProtoAdapter.STRING;
            protoAdapter3.encodeWithTag(protoWriter, 5, entertainmentUIConfig.maskText);
            protoAdapter2.encodeWithTag(protoWriter, 6, entertainmentUIConfig.universalCoverLabel);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 7, entertainmentUIConfig.landscapePreviewButtons);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 8, entertainmentUIConfig.landscapeBlockButtons);
            EntertainmentBlockCardInfo.ADAPTER.encodeWithTag(protoWriter, 9, entertainmentUIConfig.blockCardInfo);
            protoAdapter3.encodeWithTag(protoWriter, 10, entertainmentUIConfig.landMaskText);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 11, entertainmentUIConfig.guidanceButtons);
            protoWriter.writeBytes(entertainmentUIConfig.unknownFields());
        }
    }

    public EntertainmentUIConfig() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<EntertainmentUIConfig, Builder> {
        public EntertainmentBlockCardInfo block_card_info;
        public EntertainmentItemLabel item_label_info;
        public String land_mask_text;
        public String mask_text;
        public PreviewConfig preview_config;
        public EntertainmentItemLabel universal_cover_label;
        public List<EntertainmentButtonInfo> flow_bottom_buttons = Internal.newMutableList();
        public List<EntertainmentButtonInfo> block_card_buttons = Internal.newMutableList();
        public List<EntertainmentButtonInfo> landscape_preview_buttons = Internal.newMutableList();
        public List<EntertainmentButtonInfo> landscape_block_buttons = Internal.newMutableList();
        public List<EntertainmentButtonInfo> guidance_buttons = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public EntertainmentUIConfig build() {
            return new EntertainmentUIConfig(this.flow_bottom_buttons, this.block_card_buttons, this.item_label_info, this.preview_config, this.mask_text, this.universal_cover_label, this.landscape_preview_buttons, this.landscape_block_buttons, this.block_card_info, this.land_mask_text, this.guidance_buttons, buildUnknownFields());
        }

        public Builder block_card_info(EntertainmentBlockCardInfo entertainmentBlockCardInfo) {
            this.block_card_info = entertainmentBlockCardInfo;
            return this;
        }

        public Builder item_label_info(EntertainmentItemLabel entertainmentItemLabel) {
            this.item_label_info = entertainmentItemLabel;
            return this;
        }

        public Builder land_mask_text(String str) {
            this.land_mask_text = str;
            return this;
        }

        public Builder mask_text(String str) {
            this.mask_text = str;
            return this;
        }

        public Builder preview_config(PreviewConfig previewConfig) {
            this.preview_config = previewConfig;
            return this;
        }

        public Builder universal_cover_label(EntertainmentItemLabel entertainmentItemLabel) {
            this.universal_cover_label = entertainmentItemLabel;
            return this;
        }

        public Builder block_card_buttons(List<EntertainmentButtonInfo> list) {
            Internal.checkElementsNotNull(list);
            this.block_card_buttons = list;
            return this;
        }

        public Builder flow_bottom_buttons(List<EntertainmentButtonInfo> list) {
            Internal.checkElementsNotNull(list);
            this.flow_bottom_buttons = list;
            return this;
        }

        public Builder guidance_buttons(List<EntertainmentButtonInfo> list) {
            Internal.checkElementsNotNull(list);
            this.guidance_buttons = list;
            return this;
        }

        public Builder landscape_block_buttons(List<EntertainmentButtonInfo> list) {
            Internal.checkElementsNotNull(list);
            this.landscape_block_buttons = list;
            return this;
        }

        public Builder landscape_preview_buttons(List<EntertainmentButtonInfo> list) {
            Internal.checkElementsNotNull(list);
            this.landscape_preview_buttons = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.flowBottomButtons, this.blockCardButtons, this.itemLabelInfo, this.previewConfig, this.maskText, this.universalCoverLabel, this.landscapePreviewButtons, this.landscapeBlockButtons, this.blockCardInfo, this.landMaskText, this.guidanceButtons);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.flow_bottom_buttons = Internal.copyOf("flowBottomButtons", this.flowBottomButtons);
        builder.block_card_buttons = Internal.copyOf("blockCardButtons", this.blockCardButtons);
        builder.item_label_info = this.itemLabelInfo;
        builder.preview_config = this.previewConfig;
        builder.mask_text = this.maskText;
        builder.universal_cover_label = this.universalCoverLabel;
        builder.landscape_preview_buttons = Internal.copyOf("landscapePreviewButtons", this.landscapePreviewButtons);
        builder.landscape_block_buttons = Internal.copyOf("landscapeBlockButtons", this.landscapeBlockButtons);
        builder.block_card_info = this.blockCardInfo;
        builder.land_mask_text = this.landMaskText;
        builder.guidance_buttons = Internal.copyOf("guidanceButtons", this.guidanceButtons);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<EntertainmentButtonInfo> list = this.flowBottomButtons;
        if (list != null && !list.isEmpty()) {
            sb.append(", flow_bottom_buttons=");
            sb.append(this.flowBottomButtons);
        }
        List<EntertainmentButtonInfo> list2 = this.blockCardButtons;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", block_card_buttons=");
            sb.append(this.blockCardButtons);
        }
        if (this.itemLabelInfo != null) {
            sb.append(", item_label_info=");
            sb.append(this.itemLabelInfo);
        }
        if (this.previewConfig != null) {
            sb.append(", preview_config=");
            sb.append(this.previewConfig);
        }
        if (this.maskText != null) {
            sb.append(", mask_text=");
            sb.append(this.maskText);
        }
        if (this.universalCoverLabel != null) {
            sb.append(", universal_cover_label=");
            sb.append(this.universalCoverLabel);
        }
        List<EntertainmentButtonInfo> list3 = this.landscapePreviewButtons;
        if (list3 != null && !list3.isEmpty()) {
            sb.append(", landscape_preview_buttons=");
            sb.append(this.landscapePreviewButtons);
        }
        List<EntertainmentButtonInfo> list4 = this.landscapeBlockButtons;
        if (list4 != null && !list4.isEmpty()) {
            sb.append(", landscape_block_buttons=");
            sb.append(this.landscapeBlockButtons);
        }
        if (this.blockCardInfo != null) {
            sb.append(", block_card_info=");
            sb.append(this.blockCardInfo);
        }
        if (this.landMaskText != null) {
            sb.append(", land_mask_text=");
            sb.append(this.landMaskText);
        }
        List<EntertainmentButtonInfo> list5 = this.guidanceButtons;
        if (list5 != null && !list5.isEmpty()) {
            sb.append(", guidance_buttons=");
            sb.append(this.guidanceButtons);
        }
        sb.replace(0, 2, "EntertainmentUIConfig{");
        sb.append('}');
        return sb.toString();
    }

    public EntertainmentUIConfig(Parcel parcel) {
        super(parcel);
        Parcelable.Creator<EntertainmentButtonInfo> creator = EntertainmentButtonInfo.CREATOR;
        this.flowBottomButtons = parcel.createTypedArrayList(creator);
        this.blockCardButtons = parcel.createTypedArrayList(creator);
        this.itemLabelInfo = (EntertainmentItemLabel) parcel.readParcelable(EntertainmentItemLabel.class.getClassLoader());
        this.previewConfig = (PreviewConfig) parcel.readParcelable(PreviewConfig.class.getClassLoader());
        this.maskText = parcel.readString();
        this.universalCoverLabel = (EntertainmentItemLabel) parcel.readParcelable(EntertainmentItemLabel.class.getClassLoader());
        this.landscapePreviewButtons = parcel.createTypedArrayList(creator);
        this.landscapeBlockButtons = parcel.createTypedArrayList(creator);
        this.blockCardInfo = (EntertainmentBlockCardInfo) parcel.readParcelable(EntertainmentBlockCardInfo.class.getClassLoader());
        this.landMaskText = parcel.readString();
        this.guidanceButtons = parcel.createTypedArrayList(creator);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EntertainmentUIConfig)) {
            return false;
        }
        EntertainmentUIConfig entertainmentUIConfig = (EntertainmentUIConfig) obj;
        if (unknownFields().equals(entertainmentUIConfig.unknownFields()) && Internal.equals(this.flowBottomButtons, entertainmentUIConfig.flowBottomButtons) && Internal.equals(this.blockCardButtons, entertainmentUIConfig.blockCardButtons) && Internal.equals(this.itemLabelInfo, entertainmentUIConfig.itemLabelInfo) && Internal.equals(this.previewConfig, entertainmentUIConfig.previewConfig) && Internal.equals(this.maskText, entertainmentUIConfig.maskText) && Internal.equals(this.universalCoverLabel, entertainmentUIConfig.universalCoverLabel) && Internal.equals(this.landscapePreviewButtons, entertainmentUIConfig.landscapePreviewButtons) && Internal.equals(this.landscapeBlockButtons, entertainmentUIConfig.landscapeBlockButtons) && Internal.equals(this.blockCardInfo, entertainmentUIConfig.blockCardInfo) && Internal.equals(this.landMaskText, entertainmentUIConfig.landMaskText) && Internal.equals(this.guidanceButtons, entertainmentUIConfig.guidanceButtons)) {
            return true;
        }
        return false;
    }

    public EntertainmentUIConfig(List<EntertainmentButtonInfo> list, List<EntertainmentButtonInfo> list2, EntertainmentItemLabel entertainmentItemLabel, PreviewConfig previewConfig, String str, EntertainmentItemLabel entertainmentItemLabel2, List<EntertainmentButtonInfo> list3, List<EntertainmentButtonInfo> list4, EntertainmentBlockCardInfo entertainmentBlockCardInfo, String str2, List<EntertainmentButtonInfo> list5) {
        this(list, list2, entertainmentItemLabel, previewConfig, str, entertainmentItemLabel2, list3, list4, entertainmentBlockCardInfo, str2, list5, ByteString.EMPTY);
    }

    public EntertainmentUIConfig(List<EntertainmentButtonInfo> list, List<EntertainmentButtonInfo> list2, EntertainmentItemLabel entertainmentItemLabel, PreviewConfig previewConfig, String str, EntertainmentItemLabel entertainmentItemLabel2, List<EntertainmentButtonInfo> list3, List<EntertainmentButtonInfo> list4, EntertainmentBlockCardInfo entertainmentBlockCardInfo, String str2, List<EntertainmentButtonInfo> list5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.flowBottomButtons = Internal.immutableCopyOf("flowBottomButtons", list);
        this.blockCardButtons = Internal.immutableCopyOf("blockCardButtons", list2);
        this.itemLabelInfo = entertainmentItemLabel;
        this.previewConfig = previewConfig;
        this.maskText = str;
        this.universalCoverLabel = entertainmentItemLabel2;
        this.landscapePreviewButtons = Internal.immutableCopyOf("landscapePreviewButtons", list3);
        this.landscapeBlockButtons = Internal.immutableCopyOf("landscapeBlockButtons", list4);
        this.blockCardInfo = entertainmentBlockCardInfo;
        this.landMaskText = str2;
        this.guidanceButtons = Internal.immutableCopyOf("guidanceButtons", list5);
    }
}
