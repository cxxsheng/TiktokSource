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
public final class VideoSharpInfo extends Message<VideoSharpInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("height")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int height;

    @SerializedName("ocr_raw_data")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String ocrRawData;

    @SerializedName("real_height")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int realHeight;

    @SerializedName("real_width")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int realWidth;

    @SerializedName("rect_left_up")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 5)
    public List<Integer> rectLeftUp;

    @SerializedName("rect_right_down")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 6)
    public List<Integer> rectRightDown;

    @SerializedName("width")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int width;
    public static final Parcelable.Creator<VideoSharpInfo> CREATOR = new C445510HSg(VideoSharpInfo.class);
    public static final ProtoAdapter<VideoSharpInfo> ADAPTER = new ProtoAdapter_VideoSharpInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.height);
        parcel.writeInt(this.width);
        parcel.writeInt(this.realHeight);
        parcel.writeInt(this.realWidth);
        parcel.writeList(this.rectLeftUp);
        parcel.writeList(this.rectRightDown);
        parcel.writeString(this.ocrRawData);
    }

    public static final class ProtoAdapter_VideoSharpInfo extends ProtoAdapter<VideoSharpInfo> {
        public ProtoAdapter_VideoSharpInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, VideoSharpInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(VideoSharpInfo videoSharpInfo) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, Integer.valueOf(videoSharpInfo.height)) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(videoSharpInfo.width)) + protoAdapter.encodedSizeWithTag(3, Integer.valueOf(videoSharpInfo.realHeight)) + protoAdapter.encodedSizeWithTag(4, Integer.valueOf(videoSharpInfo.realWidth)) + protoAdapter.asRepeated().encodedSizeWithTag(5, videoSharpInfo.rectLeftUp) + protoAdapter.asRepeated().encodedSizeWithTag(6, videoSharpInfo.rectRightDown) + ProtoAdapter.STRING.encodedSizeWithTag(7, videoSharpInfo.ocrRawData) + videoSharpInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public VideoSharpInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.height(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.width(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.real_height(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.real_width(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.rect_left_up.add(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.rect_right_down.add(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.ocr_raw_data(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, VideoSharpInfo videoSharpInfo) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(videoSharpInfo.height));
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(videoSharpInfo.width));
            protoAdapter.encodeWithTag(protoWriter, 3, Integer.valueOf(videoSharpInfo.realHeight));
            protoAdapter.encodeWithTag(protoWriter, 4, Integer.valueOf(videoSharpInfo.realWidth));
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 5, videoSharpInfo.rectLeftUp);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 6, videoSharpInfo.rectRightDown);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, videoSharpInfo.ocrRawData);
            protoWriter.writeBytes(videoSharpInfo.unknownFields());
        }
    }

    public VideoSharpInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<VideoSharpInfo, Builder> {
        public int height;
        public String ocr_raw_data;
        public int real_height;
        public int real_width;
        public List<Integer> rect_left_up = Internal.newMutableList();
        public List<Integer> rect_right_down = Internal.newMutableList();
        public int width;

        @Override // com.squareup.wire.Message.Builder
        public VideoSharpInfo build() {
            return new VideoSharpInfo(Integer.valueOf(this.height), Integer.valueOf(this.width), Integer.valueOf(this.real_height), Integer.valueOf(this.real_width), this.rect_left_up, this.rect_right_down, this.ocr_raw_data, buildUnknownFields());
        }

        public Builder ocr_raw_data(String str) {
            this.ocr_raw_data = str;
            return this;
        }

        public Builder rect_left_up(List<Integer> list) {
            Internal.checkElementsNotNull(list);
            this.rect_left_up = list;
            return this;
        }

        public Builder rect_right_down(List<Integer> list) {
            Internal.checkElementsNotNull(list);
            this.rect_right_down = list;
            return this;
        }

        public Builder height(Integer num) {
            if (num == null) {
                return this;
            }
            this.height = num.intValue();
            return this;
        }

        public Builder real_height(Integer num) {
            if (num == null) {
                return this;
            }
            this.real_height = num.intValue();
            return this;
        }

        public Builder real_width(Integer num) {
            if (num == null) {
                return this;
            }
            this.real_width = num.intValue();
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
        builder.height = this.height;
        builder.width = this.width;
        builder.real_height = this.realHeight;
        builder.real_width = this.realWidth;
        builder.rect_left_up = Internal.copyOf("rectLeftUp", this.rectLeftUp);
        builder.rect_right_down = Internal.copyOf("rectRightDown", this.rectRightDown);
        builder.ocr_raw_data = this.ocrRawData;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.height), Integer.valueOf(this.width), Integer.valueOf(this.realHeight), Integer.valueOf(this.realWidth), this.rectLeftUp, this.rectRightDown, this.ocrRawData);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", real_height=");
        sb.append(this.realHeight);
        sb.append(", real_width=");
        sb.append(this.realWidth);
        List<Integer> list = this.rectLeftUp;
        if (list != null && !list.isEmpty()) {
            sb.append(", rect_left_up=");
            sb.append(this.rectLeftUp);
        }
        List<Integer> list2 = this.rectRightDown;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", rect_right_down=");
            sb.append(this.rectRightDown);
        }
        if (this.ocrRawData != null) {
            sb.append(", ocr_raw_data=");
            sb.append(this.ocrRawData);
        }
        sb.replace(0, 2, "VideoSharpInfo{");
        sb.append('}');
        return sb.toString();
    }

    public VideoSharpInfo(Parcel parcel) {
        super(parcel);
        this.height = parcel.readInt();
        this.width = parcel.readInt();
        this.realHeight = parcel.readInt();
        this.realWidth = parcel.readInt();
        this.rectLeftUp = parcel.readArrayList(VideoSharpInfo.class.getClassLoader());
        this.rectRightDown = parcel.readArrayList(VideoSharpInfo.class.getClassLoader());
        this.ocrRawData = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VideoSharpInfo)) {
            return false;
        }
        VideoSharpInfo videoSharpInfo = (VideoSharpInfo) obj;
        if (unknownFields().equals(videoSharpInfo.unknownFields()) && Internal.equals(Integer.valueOf(this.height), Integer.valueOf(videoSharpInfo.height)) && Internal.equals(Integer.valueOf(this.width), Integer.valueOf(videoSharpInfo.width)) && Internal.equals(Integer.valueOf(this.realHeight), Integer.valueOf(videoSharpInfo.realHeight)) && Internal.equals(Integer.valueOf(this.realWidth), Integer.valueOf(videoSharpInfo.realWidth)) && Internal.equals(this.rectLeftUp, videoSharpInfo.rectLeftUp) && Internal.equals(this.rectRightDown, videoSharpInfo.rectRightDown) && Internal.equals(this.ocrRawData, videoSharpInfo.ocrRawData)) {
            return true;
        }
        return false;
    }

    public VideoSharpInfo(Integer num, Integer num2, Integer num3, Integer num4, List<Integer> list, List<Integer> list2, String str) {
        this(num, num2, num3, num4, list, list2, str, ByteString.EMPTY);
    }

    public VideoSharpInfo(Integer num, Integer num2, Integer num3, Integer num4, List<Integer> list, List<Integer> list2, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.height = num.intValue();
        this.width = num2.intValue();
        this.realHeight = num3.intValue();
        this.realWidth = num4.intValue();
        this.rectLeftUp = Internal.immutableCopyOf("rectLeftUp", list);
        this.rectRightDown = Internal.immutableCopyOf("rectRightDown", list2);
        this.ocrRawData = str;
    }
}
