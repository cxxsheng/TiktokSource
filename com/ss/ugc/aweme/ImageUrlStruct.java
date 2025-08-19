package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.view.MotionEventCompat;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class ImageUrlStruct extends Message<ImageUrlStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("clip_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public int clipType;

    @SerializedName("compressed_url_list")
    @WireField(adapter = "com.ss.ugc.aweme.CompressedUrlList#ADAPTER", tag = 18)
    public CompressedUrlList compressedUrlList;

    @SerializedName("download_url_list")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public List<String> downloadUrlList;

    @SerializedName("height")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int height;

    @SerializedName("image_extra")
    @WireField(adapter = "com.ss.ugc.aweme.ImageExtraStruct#ADAPTER", tag = 13)
    public ImageExtraStruct imageExtra;

    @SerializedName("image_sticker_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public String imageStickerId;

    @SerializedName("image_template_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public String imageTemplateId;

    @SerializedName("image_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public int imageType;

    @SerializedName("index")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public int index;

    @SerializedName("interaction_stickers")
    @WireField(adapter = "com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public List<InteractStickerStruct> interactionStickers;

    @SerializedName("is_new_text_mode")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = MotionEventCompat.AXIS_GAS)
    public int isNewTextMode;

    @SerializedName("live_photo_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 19)
    public int livePhotoType;

    @SerializedName("mask_url_list")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 7)
    public List<String> maskUrlList;

    @SerializedName("preview")
    @WireField(adapter = "com.ss.ugc.aweme.ImagePreview#ADAPTER", tag = 21)
    public ImagePreview preview;

    @SerializedName("read_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 14)
    public boolean readText;

    @SerializedName("template_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = MotionEventCompat.AXIS_LTRIGGER)
    public int templateType;

    @SerializedName("uri")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String uri;

    @SerializedName("url_list")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public List<String> urlList;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    @WireField(adapter = "com.ss.android.ugc.aweme.feed.model.Video#ADAPTER", tag = 8)
    public Video video;

    @SerializedName("width")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public int width;
    public static final Parcelable.Creator<ImageUrlStruct> CREATOR = new C445510HSg(ImageUrlStruct.class);
    public static final ProtoAdapter<ImageUrlStruct> ADAPTER = new ProtoAdapter_ImageUrlStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.uri);
        parcel.writeStringList(this.urlList);
        parcel.writeStringList(this.downloadUrlList);
        parcel.writeInt(this.height);
        parcel.writeInt(this.width);
        parcel.writeStringList(this.maskUrlList);
        parcel.writeParcelable(this.video, i);
        parcel.writeInt(this.index);
        parcel.writeInt(this.clipType);
        parcel.writeInt(this.imageType);
        parcel.writeTypedList(this.interactionStickers);
        parcel.writeParcelable(this.imageExtra, i);
        parcel.writeByte(this.readText ? (byte) 1 : (byte) 0);
        parcel.writeString(this.imageStickerId);
        parcel.writeString(this.imageTemplateId);
        parcel.writeInt(this.templateType);
        parcel.writeParcelable(this.compressedUrlList, i);
        parcel.writeInt(this.livePhotoType);
        parcel.writeParcelable(this.preview, i);
        parcel.writeInt(this.isNewTextMode);
    }

    public static final class ProtoAdapter_ImageUrlStruct extends ProtoAdapter<ImageUrlStruct> {
        public ProtoAdapter_ImageUrlStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ImageUrlStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ImageUrlStruct imageUrlStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, imageUrlStruct.uri) + protoAdapter.asRepeated().encodedSizeWithTag(2, imageUrlStruct.urlList) + protoAdapter.asRepeated().encodedSizeWithTag(3, imageUrlStruct.downloadUrlList);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(5, Integer.valueOf(imageUrlStruct.height)) + protoAdapter2.encodedSizeWithTag(6, Integer.valueOf(imageUrlStruct.width)) + protoAdapter.asRepeated().encodedSizeWithTag(7, imageUrlStruct.maskUrlList) + Video.ADAPTER.encodedSizeWithTag(8, imageUrlStruct.video) + protoAdapter2.encodedSizeWithTag(9, Integer.valueOf(imageUrlStruct.index)) + protoAdapter2.encodedSizeWithTag(10, Integer.valueOf(imageUrlStruct.clipType)) + protoAdapter2.encodedSizeWithTag(11, Integer.valueOf(imageUrlStruct.imageType)) + InteractStickerStruct.ADAPTER.asRepeated().encodedSizeWithTag(12, imageUrlStruct.interactionStickers) + ImageExtraStruct.ADAPTER.encodedSizeWithTag(13, imageUrlStruct.imageExtra) + ProtoAdapter.BOOL.encodedSizeWithTag(14, Boolean.valueOf(imageUrlStruct.readText)) + protoAdapter.encodedSizeWithTag(15, imageUrlStruct.imageStickerId) + protoAdapter.encodedSizeWithTag(16, imageUrlStruct.imageTemplateId) + protoAdapter2.encodedSizeWithTag(17, Integer.valueOf(imageUrlStruct.templateType)) + CompressedUrlList.ADAPTER.encodedSizeWithTag(18, imageUrlStruct.compressedUrlList) + protoAdapter2.encodedSizeWithTag(19, Integer.valueOf(imageUrlStruct.livePhotoType)) + ImagePreview.ADAPTER.encodedSizeWithTag(21, imageUrlStruct.preview) + protoAdapter2.encodedSizeWithTag(22, Integer.valueOf(imageUrlStruct.isNewTextMode)) + imageUrlStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ImageUrlStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.uri(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.url_list.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.download_url_list.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                        case 20:
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                        case 5:
                            builder.height(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.width(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.mask_url_list.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.video(Video.ADAPTER.decode(protoReader));
                            break;
                        case 9:
                            builder.index(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 10:
                            builder.clip_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 11:
                            builder.image_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 12:
                            builder.interaction_stickers.add(InteractStickerStruct.ADAPTER.decode(protoReader));
                            break;
                        case 13:
                            builder.image_extra(ImageExtraStruct.ADAPTER.decode(protoReader));
                            break;
                        case 14:
                            builder.read_text(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 15:
                            builder.image_sticker_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 16:
                            builder.image_template_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                            builder.template_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 18:
                            builder.compressed_url_list(CompressedUrlList.ADAPTER.decode(protoReader));
                            break;
                        case 19:
                            builder.live_photo_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 21:
                            builder.preview(ImagePreview.ADAPTER.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_GAS /* 22 */:
                            builder.is_new_text_mode(ProtoAdapter.INT32.decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ImageUrlStruct imageUrlStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, imageUrlStruct.uri);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, imageUrlStruct.urlList);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, imageUrlStruct.downloadUrlList);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 5, Integer.valueOf(imageUrlStruct.height));
            protoAdapter2.encodeWithTag(protoWriter, 6, Integer.valueOf(imageUrlStruct.width));
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 7, imageUrlStruct.maskUrlList);
            Video.ADAPTER.encodeWithTag(protoWriter, 8, imageUrlStruct.video);
            protoAdapter2.encodeWithTag(protoWriter, 9, Integer.valueOf(imageUrlStruct.index));
            protoAdapter2.encodeWithTag(protoWriter, 10, Integer.valueOf(imageUrlStruct.clipType));
            protoAdapter2.encodeWithTag(protoWriter, 11, Integer.valueOf(imageUrlStruct.imageType));
            InteractStickerStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 12, imageUrlStruct.interactionStickers);
            ImageExtraStruct.ADAPTER.encodeWithTag(protoWriter, 13, imageUrlStruct.imageExtra);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 14, Boolean.valueOf(imageUrlStruct.readText));
            protoAdapter.encodeWithTag(protoWriter, 15, imageUrlStruct.imageStickerId);
            protoAdapter.encodeWithTag(protoWriter, 16, imageUrlStruct.imageTemplateId);
            protoAdapter2.encodeWithTag(protoWriter, 17, Integer.valueOf(imageUrlStruct.templateType));
            CompressedUrlList.ADAPTER.encodeWithTag(protoWriter, 18, imageUrlStruct.compressedUrlList);
            protoAdapter2.encodeWithTag(protoWriter, 19, Integer.valueOf(imageUrlStruct.livePhotoType));
            ImagePreview.ADAPTER.encodeWithTag(protoWriter, 21, imageUrlStruct.preview);
            protoAdapter2.encodeWithTag(protoWriter, 22, Integer.valueOf(imageUrlStruct.isNewTextMode));
            protoWriter.writeBytes(imageUrlStruct.unknownFields());
        }
    }

    public ImageUrlStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ImageUrlStruct, Builder> {
        public int clip_type;
        public CompressedUrlList compressed_url_list;
        public int height;
        public ImageExtraStruct image_extra;
        public String image_sticker_id;
        public String image_template_id;
        public int image_type;
        public int index;
        public int is_new_text_mode;
        public int live_photo_type;
        public ImagePreview preview;
        public boolean read_text;
        public int template_type;
        public String uri;
        public Video video;
        public int width;
        public List<String> url_list = Internal.newMutableList();
        public List<String> download_url_list = Internal.newMutableList();
        public List<String> mask_url_list = Internal.newMutableList();
        public List<InteractStickerStruct> interaction_stickers = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ImageUrlStruct build() {
            return new ImageUrlStruct(this, buildUnknownFields());
        }

        public Builder compressed_url_list(CompressedUrlList compressedUrlList) {
            this.compressed_url_list = compressedUrlList;
            return this;
        }

        public Builder image_extra(ImageExtraStruct imageExtraStruct) {
            this.image_extra = imageExtraStruct;
            return this;
        }

        public Builder image_sticker_id(String str) {
            this.image_sticker_id = str;
            return this;
        }

        public Builder image_template_id(String str) {
            this.image_template_id = str;
            return this;
        }

        public Builder preview(ImagePreview imagePreview) {
            this.preview = imagePreview;
            return this;
        }

        public Builder uri(String str) {
            this.uri = str;
            return this;
        }

        public Builder video(Video video) {
            this.video = video;
            return this;
        }

        public Builder download_url_list(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.download_url_list = list;
            return this;
        }

        public Builder interaction_stickers(List<InteractStickerStruct> list) {
            Internal.checkElementsNotNull(list);
            this.interaction_stickers = list;
            return this;
        }

        public Builder mask_url_list(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.mask_url_list = list;
            return this;
        }

        public Builder url_list(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.url_list = list;
            return this;
        }

        public Builder clip_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.clip_type = num.intValue();
            return this;
        }

        public Builder height(Integer num) {
            if (num == null) {
                return this;
            }
            this.height = num.intValue();
            return this;
        }

        public Builder image_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.image_type = num.intValue();
            return this;
        }

        public Builder index(Integer num) {
            if (num == null) {
                return this;
            }
            this.index = num.intValue();
            return this;
        }

        public Builder is_new_text_mode(Integer num) {
            if (num == null) {
                return this;
            }
            this.is_new_text_mode = num.intValue();
            return this;
        }

        public Builder live_photo_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.live_photo_type = num.intValue();
            return this;
        }

        public Builder read_text(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.read_text = bool.booleanValue();
            return this;
        }

        public Builder template_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.template_type = num.intValue();
            return this;
        }

        public Builder width(Integer num) {
            if (num == null) {
                return this;
            }
            this.width = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.uri = this.uri;
        builder.url_list = Internal.copyOf("urlList", this.urlList);
        builder.download_url_list = Internal.copyOf("downloadUrlList", this.downloadUrlList);
        builder.height = this.height;
        builder.width = this.width;
        builder.mask_url_list = Internal.copyOf("maskUrlList", this.maskUrlList);
        builder.video = this.video;
        builder.index = this.index;
        builder.clip_type = this.clipType;
        builder.image_type = this.imageType;
        builder.interaction_stickers = Internal.copyOf("interactionStickers", this.interactionStickers);
        builder.image_extra = this.imageExtra;
        builder.read_text = this.readText;
        builder.image_sticker_id = this.imageStickerId;
        builder.image_template_id = this.imageTemplateId;
        builder.template_type = this.templateType;
        builder.compressed_url_list = this.compressedUrlList;
        builder.live_photo_type = this.livePhotoType;
        builder.preview = this.preview;
        builder.is_new_text_mode = this.isNewTextMode;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.uri, this.urlList, this.downloadUrlList, Integer.valueOf(this.height), Integer.valueOf(this.width), this.maskUrlList, this.video, Integer.valueOf(this.index), Integer.valueOf(this.clipType), Integer.valueOf(this.imageType), this.interactionStickers, this.imageExtra, Boolean.valueOf(this.readText), this.imageStickerId, this.imageTemplateId, Integer.valueOf(this.templateType), this.compressedUrlList, Integer.valueOf(this.livePhotoType), this.preview, Integer.valueOf(this.isNewTextMode));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.uri != null) {
            sb.append(", uri=");
            sb.append(this.uri);
        }
        List<String> list = this.urlList;
        if (list != null && !list.isEmpty()) {
            sb.append(", url_list=");
            sb.append(this.urlList);
        }
        List<String> list2 = this.downloadUrlList;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", download_url_list=");
            sb.append(this.downloadUrlList);
        }
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", width=");
        sb.append(this.width);
        List<String> list3 = this.maskUrlList;
        if (list3 != null && !list3.isEmpty()) {
            sb.append(", mask_url_list=");
            sb.append(this.maskUrlList);
        }
        if (this.video != null) {
            sb.append(", video=");
            sb.append(this.video);
        }
        sb.append(", index=");
        sb.append(this.index);
        sb.append(", clip_type=");
        sb.append(this.clipType);
        sb.append(", image_type=");
        sb.append(this.imageType);
        List<InteractStickerStruct> list4 = this.interactionStickers;
        if (list4 != null && !list4.isEmpty()) {
            sb.append(", interaction_stickers=");
            sb.append(this.interactionStickers);
        }
        if (this.imageExtra != null) {
            sb.append(", image_extra=");
            sb.append(this.imageExtra);
        }
        sb.append(", read_text=");
        sb.append(this.readText);
        if (this.imageStickerId != null) {
            sb.append(", image_sticker_id=");
            sb.append(this.imageStickerId);
        }
        if (this.imageTemplateId != null) {
            sb.append(", image_template_id=");
            sb.append(this.imageTemplateId);
        }
        sb.append(", template_type=");
        sb.append(this.templateType);
        if (this.compressedUrlList != null) {
            sb.append(", compressed_url_list=");
            sb.append(this.compressedUrlList);
        }
        sb.append(", live_photo_type=");
        sb.append(this.livePhotoType);
        if (this.preview != null) {
            sb.append(", preview=");
            sb.append(this.preview);
        }
        sb.append(", is_new_text_mode=");
        sb.append(this.isNewTextMode);
        sb.replace(0, 2, "ImageUrlStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ImageUrlStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        this.uri = parcel.readString();
        this.urlList = parcel.createStringArrayList();
        this.downloadUrlList = parcel.createStringArrayList();
        this.height = parcel.readInt();
        this.width = parcel.readInt();
        this.maskUrlList = parcel.createStringArrayList();
        this.video = (Video) parcel.readParcelable(Video.class.getClassLoader());
        this.index = parcel.readInt();
        this.clipType = parcel.readInt();
        this.imageType = parcel.readInt();
        this.interactionStickers = parcel.createTypedArrayList(InteractStickerStruct.CREATOR);
        this.imageExtra = (ImageExtraStruct) parcel.readParcelable(ImageExtraStruct.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.readText = z;
        this.imageStickerId = parcel.readString();
        this.imageTemplateId = parcel.readString();
        this.templateType = parcel.readInt();
        this.compressedUrlList = (CompressedUrlList) parcel.readParcelable(CompressedUrlList.class.getClassLoader());
        this.livePhotoType = parcel.readInt();
        this.preview = (ImagePreview) parcel.readParcelable(ImagePreview.class.getClassLoader());
        this.isNewTextMode = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImageUrlStruct)) {
            return false;
        }
        ImageUrlStruct imageUrlStruct = (ImageUrlStruct) obj;
        if (unknownFields().equals(imageUrlStruct.unknownFields()) && Internal.equals(this.uri, imageUrlStruct.uri) && Internal.equals(this.urlList, imageUrlStruct.urlList) && Internal.equals(this.downloadUrlList, imageUrlStruct.downloadUrlList) && Internal.equals(Integer.valueOf(this.height), Integer.valueOf(imageUrlStruct.height)) && Internal.equals(Integer.valueOf(this.width), Integer.valueOf(imageUrlStruct.width)) && Internal.equals(this.maskUrlList, imageUrlStruct.maskUrlList) && Internal.equals(this.video, imageUrlStruct.video) && Internal.equals(Integer.valueOf(this.index), Integer.valueOf(imageUrlStruct.index)) && Internal.equals(Integer.valueOf(this.clipType), Integer.valueOf(imageUrlStruct.clipType)) && Internal.equals(Integer.valueOf(this.imageType), Integer.valueOf(imageUrlStruct.imageType)) && Internal.equals(this.interactionStickers, imageUrlStruct.interactionStickers) && Internal.equals(this.imageExtra, imageUrlStruct.imageExtra) && Internal.equals(Boolean.valueOf(this.readText), Boolean.valueOf(imageUrlStruct.readText)) && Internal.equals(this.imageStickerId, imageUrlStruct.imageStickerId) && Internal.equals(this.imageTemplateId, imageUrlStruct.imageTemplateId) && Internal.equals(Integer.valueOf(this.templateType), Integer.valueOf(imageUrlStruct.templateType)) && Internal.equals(this.compressedUrlList, imageUrlStruct.compressedUrlList) && Internal.equals(Integer.valueOf(this.livePhotoType), Integer.valueOf(imageUrlStruct.livePhotoType)) && Internal.equals(this.preview, imageUrlStruct.preview) && Internal.equals(Integer.valueOf(this.isNewTextMode), Integer.valueOf(imageUrlStruct.isNewTextMode))) {
            return true;
        }
        return false;
    }

    public ImageUrlStruct(Builder builder, ByteString byteString) {
        super(ADAPTER, byteString);
        this.uri = builder.uri;
        this.urlList = Internal.immutableCopyOf("urlList", builder.url_list);
        this.downloadUrlList = Internal.immutableCopyOf("downloadUrlList", builder.download_url_list);
        this.height = builder.height;
        this.width = builder.width;
        this.maskUrlList = Internal.immutableCopyOf("maskUrlList", builder.mask_url_list);
        this.video = builder.video;
        this.index = builder.index;
        this.clipType = builder.clip_type;
        this.imageType = builder.image_type;
        this.interactionStickers = Internal.immutableCopyOf("interactionStickers", builder.interaction_stickers);
        this.imageExtra = builder.image_extra;
        this.readText = builder.read_text;
        this.imageStickerId = builder.image_sticker_id;
        this.imageTemplateId = builder.image_template_id;
        this.templateType = builder.template_type;
        this.compressedUrlList = builder.compressed_url_list;
        this.livePhotoType = builder.live_photo_type;
        this.preview = builder.preview;
        this.isNewTextMode = builder.is_new_text_mode;
    }
}
