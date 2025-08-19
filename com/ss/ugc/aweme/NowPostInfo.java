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
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class NowPostInfo extends Message<NowPostInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("back_fuzzy_image")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 11)
    public UrlModel backFuzzyImage;

    @SerializedName("back_image")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 1)
    public UrlModel backImage;

    @SerializedName("back_image_thumbnail")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 2)
    public UrlModel backImageThumbnail;

    @SerializedName("front_fuzzy_image")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 12)
    public UrlModel frontFuzzyImage;

    @SerializedName("front_image")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 3)
    public UrlModel frontImage;

    @SerializedName("front_image_thumbnail")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 4)
    public UrlModel frontImageThumbnail;

    @SerializedName("fuzzy_image")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 5)
    public UrlModel fuzzyImage;

    @SerializedName("image_composite_enlarge_front")
    @WireField(adapter = "com.ss.ugc.aweme.ImageUrlStruct#ADAPTER", tag = 9)
    public ImageUrlStruct imageCompositeEnlargeFront;

    @SerializedName("is_post_today")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public boolean isPostToday;

    @SerializedName("now_status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public int nowStatus;

    @SerializedName("post_pushed_at_sec")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public long postPushedAtSec;
    public static final Parcelable.Creator<NowPostInfo> CREATOR = new C445510HSg(NowPostInfo.class);
    public static final ProtoAdapter<NowPostInfo> ADAPTER = new ProtoAdapter_NowPostInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.backImage, i);
        parcel.writeParcelable(this.backImageThumbnail, i);
        parcel.writeParcelable(this.frontImage, i);
        parcel.writeParcelable(this.frontImageThumbnail, i);
        parcel.writeParcelable(this.fuzzyImage, i);
        parcel.writeInt(this.nowStatus);
        parcel.writeLong(this.postPushedAtSec);
        parcel.writeByte(this.isPostToday ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.imageCompositeEnlargeFront, i);
        parcel.writeParcelable(this.backFuzzyImage, i);
        parcel.writeParcelable(this.frontFuzzyImage, i);
    }

    public static final class ProtoAdapter_NowPostInfo extends ProtoAdapter<NowPostInfo> {
        public ProtoAdapter_NowPostInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, NowPostInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(NowPostInfo nowPostInfo) {
            ProtoAdapter<UrlModel> protoAdapter = UrlModel.ADAPTER;
            return protoAdapter.encodedSizeWithTag(1, nowPostInfo.backImage) + protoAdapter.encodedSizeWithTag(2, nowPostInfo.backImageThumbnail) + protoAdapter.encodedSizeWithTag(3, nowPostInfo.frontImage) + protoAdapter.encodedSizeWithTag(4, nowPostInfo.frontImageThumbnail) + protoAdapter.encodedSizeWithTag(5, nowPostInfo.fuzzyImage) + ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(nowPostInfo.nowStatus)) + ProtoAdapter.INT64.encodedSizeWithTag(7, Long.valueOf(nowPostInfo.postPushedAtSec)) + ProtoAdapter.BOOL.encodedSizeWithTag(8, Boolean.valueOf(nowPostInfo.isPostToday)) + ImageUrlStruct.ADAPTER.encodedSizeWithTag(9, nowPostInfo.imageCompositeEnlargeFront) + protoAdapter.encodedSizeWithTag(11, nowPostInfo.backFuzzyImage) + protoAdapter.encodedSizeWithTag(12, nowPostInfo.frontFuzzyImage) + nowPostInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public NowPostInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.back_image(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 2:
                            builder.back_image_thumbnail(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 3:
                            builder.front_image(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 4:
                            builder.front_image_thumbnail(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.fuzzy_image(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.now_status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.post_pushed_at_sec(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 8:
                            builder.is_post_today(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 9:
                            builder.image_composite_enlarge_front(ImageUrlStruct.ADAPTER.decode(protoReader));
                            break;
                        case 10:
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                        case 11:
                            builder.back_fuzzy_image(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 12:
                            builder.front_fuzzy_image(UrlModel.ADAPTER.decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, NowPostInfo nowPostInfo) {
            ProtoAdapter<UrlModel> protoAdapter = UrlModel.ADAPTER;
            protoAdapter.encodeWithTag(protoWriter, 1, nowPostInfo.backImage);
            protoAdapter.encodeWithTag(protoWriter, 2, nowPostInfo.backImageThumbnail);
            protoAdapter.encodeWithTag(protoWriter, 3, nowPostInfo.frontImage);
            protoAdapter.encodeWithTag(protoWriter, 4, nowPostInfo.frontImageThumbnail);
            protoAdapter.encodeWithTag(protoWriter, 5, nowPostInfo.fuzzyImage);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(nowPostInfo.nowStatus));
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 7, Long.valueOf(nowPostInfo.postPushedAtSec));
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, Boolean.valueOf(nowPostInfo.isPostToday));
            ImageUrlStruct.ADAPTER.encodeWithTag(protoWriter, 9, nowPostInfo.imageCompositeEnlargeFront);
            protoAdapter.encodeWithTag(protoWriter, 11, nowPostInfo.backFuzzyImage);
            protoAdapter.encodeWithTag(protoWriter, 12, nowPostInfo.frontFuzzyImage);
            protoWriter.writeBytes(nowPostInfo.unknownFields());
        }
    }

    public NowPostInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<NowPostInfo, Builder> {
        public UrlModel back_fuzzy_image;
        public UrlModel back_image;
        public UrlModel back_image_thumbnail;
        public UrlModel front_fuzzy_image;
        public UrlModel front_image;
        public UrlModel front_image_thumbnail;
        public UrlModel fuzzy_image;
        public ImageUrlStruct image_composite_enlarge_front;
        public boolean is_post_today;
        public int now_status;
        public long post_pushed_at_sec;

        @Override // com.squareup.wire.Message.Builder
        public NowPostInfo build() {
            return new NowPostInfo(this.back_image, this.back_image_thumbnail, this.front_image, this.front_image_thumbnail, this.fuzzy_image, Integer.valueOf(this.now_status), Long.valueOf(this.post_pushed_at_sec), Boolean.valueOf(this.is_post_today), this.image_composite_enlarge_front, this.back_fuzzy_image, this.front_fuzzy_image, buildUnknownFields());
        }

        public Builder back_fuzzy_image(UrlModel urlModel) {
            this.back_fuzzy_image = urlModel;
            return this;
        }

        public Builder back_image(UrlModel urlModel) {
            this.back_image = urlModel;
            return this;
        }

        public Builder back_image_thumbnail(UrlModel urlModel) {
            this.back_image_thumbnail = urlModel;
            return this;
        }

        public Builder front_fuzzy_image(UrlModel urlModel) {
            this.front_fuzzy_image = urlModel;
            return this;
        }

        public Builder front_image(UrlModel urlModel) {
            this.front_image = urlModel;
            return this;
        }

        public Builder front_image_thumbnail(UrlModel urlModel) {
            this.front_image_thumbnail = urlModel;
            return this;
        }

        public Builder fuzzy_image(UrlModel urlModel) {
            this.fuzzy_image = urlModel;
            return this;
        }

        public Builder image_composite_enlarge_front(ImageUrlStruct imageUrlStruct) {
            this.image_composite_enlarge_front = imageUrlStruct;
            return this;
        }

        public Builder is_post_today(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_post_today = bool.booleanValue();
            return this;
        }

        public Builder now_status(Integer num) {
            if (num == null) {
                return this;
            }
            this.now_status = num.intValue();
            return this;
        }

        public Builder post_pushed_at_sec(Long l) {
            if (l == null) {
                return this;
            }
            this.post_pushed_at_sec = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.back_image = this.backImage;
        builder.back_image_thumbnail = this.backImageThumbnail;
        builder.front_image = this.frontImage;
        builder.front_image_thumbnail = this.frontImageThumbnail;
        builder.fuzzy_image = this.fuzzyImage;
        builder.now_status = this.nowStatus;
        builder.post_pushed_at_sec = this.postPushedAtSec;
        builder.is_post_today = this.isPostToday;
        builder.image_composite_enlarge_front = this.imageCompositeEnlargeFront;
        builder.back_fuzzy_image = this.backFuzzyImage;
        builder.front_fuzzy_image = this.frontFuzzyImage;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.backImage, this.backImageThumbnail, this.frontImage, this.frontImageThumbnail, this.fuzzyImage, Integer.valueOf(this.nowStatus), Long.valueOf(this.postPushedAtSec), Boolean.valueOf(this.isPostToday), this.imageCompositeEnlargeFront, this.backFuzzyImage, this.frontFuzzyImage);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.backImage != null) {
            sb.append(", back_image=");
            sb.append(this.backImage);
        }
        if (this.backImageThumbnail != null) {
            sb.append(", back_image_thumbnail=");
            sb.append(this.backImageThumbnail);
        }
        if (this.frontImage != null) {
            sb.append(", front_image=");
            sb.append(this.frontImage);
        }
        if (this.frontImageThumbnail != null) {
            sb.append(", front_image_thumbnail=");
            sb.append(this.frontImageThumbnail);
        }
        if (this.fuzzyImage != null) {
            sb.append(", fuzzy_image=");
            sb.append(this.fuzzyImage);
        }
        sb.append(", now_status=");
        sb.append(this.nowStatus);
        sb.append(", post_pushed_at_sec=");
        sb.append(this.postPushedAtSec);
        sb.append(", is_post_today=");
        sb.append(this.isPostToday);
        if (this.imageCompositeEnlargeFront != null) {
            sb.append(", image_composite_enlarge_front=");
            sb.append(this.imageCompositeEnlargeFront);
        }
        if (this.backFuzzyImage != null) {
            sb.append(", back_fuzzy_image=");
            sb.append(this.backFuzzyImage);
        }
        if (this.frontFuzzyImage != null) {
            sb.append(", front_fuzzy_image=");
            sb.append(this.frontFuzzyImage);
        }
        sb.replace(0, 2, "NowPostInfo{");
        sb.append('}');
        return sb.toString();
    }

    public NowPostInfo(Parcel parcel) {
        boolean z;
        super(parcel);
        this.backImage = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.backImageThumbnail = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.frontImage = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.frontImageThumbnail = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.fuzzyImage = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.nowStatus = parcel.readInt();
        this.postPushedAtSec = parcel.readLong();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isPostToday = z;
        this.imageCompositeEnlargeFront = (ImageUrlStruct) parcel.readParcelable(ImageUrlStruct.class.getClassLoader());
        this.backFuzzyImage = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.frontFuzzyImage = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NowPostInfo)) {
            return false;
        }
        NowPostInfo nowPostInfo = (NowPostInfo) obj;
        if (unknownFields().equals(nowPostInfo.unknownFields()) && Internal.equals(this.backImage, nowPostInfo.backImage) && Internal.equals(this.backImageThumbnail, nowPostInfo.backImageThumbnail) && Internal.equals(this.frontImage, nowPostInfo.frontImage) && Internal.equals(this.frontImageThumbnail, nowPostInfo.frontImageThumbnail) && Internal.equals(this.fuzzyImage, nowPostInfo.fuzzyImage) && Internal.equals(Integer.valueOf(this.nowStatus), Integer.valueOf(nowPostInfo.nowStatus)) && Internal.equals(Long.valueOf(this.postPushedAtSec), Long.valueOf(nowPostInfo.postPushedAtSec)) && Internal.equals(Boolean.valueOf(this.isPostToday), Boolean.valueOf(nowPostInfo.isPostToday)) && Internal.equals(this.imageCompositeEnlargeFront, nowPostInfo.imageCompositeEnlargeFront) && Internal.equals(this.backFuzzyImage, nowPostInfo.backFuzzyImage) && Internal.equals(this.frontFuzzyImage, nowPostInfo.frontFuzzyImage)) {
            return true;
        }
        return false;
    }

    public NowPostInfo(UrlModel urlModel, UrlModel urlModel2, UrlModel urlModel3, UrlModel urlModel4, UrlModel urlModel5, Integer num, Long l, Boolean bool, ImageUrlStruct imageUrlStruct, UrlModel urlModel6, UrlModel urlModel7) {
        this(urlModel, urlModel2, urlModel3, urlModel4, urlModel5, num, l, bool, imageUrlStruct, urlModel6, urlModel7, ByteString.EMPTY);
    }

    public NowPostInfo(UrlModel urlModel, UrlModel urlModel2, UrlModel urlModel3, UrlModel urlModel4, UrlModel urlModel5, Integer num, Long l, Boolean bool, ImageUrlStruct imageUrlStruct, UrlModel urlModel6, UrlModel urlModel7, ByteString byteString) {
        super(ADAPTER, byteString);
        this.backImage = urlModel;
        this.backImageThumbnail = urlModel2;
        this.frontImage = urlModel3;
        this.frontImageThumbnail = urlModel4;
        this.fuzzyImage = urlModel5;
        this.nowStatus = num.intValue();
        this.postPushedAtSec = l.longValue();
        this.isPostToday = bool.booleanValue();
        this.imageCompositeEnlargeFront = imageUrlStruct;
        this.backFuzzyImage = urlModel6;
        this.frontFuzzyImage = urlModel7;
    }
}
