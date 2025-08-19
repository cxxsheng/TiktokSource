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
public final class FeedCardSwiperBackgroundItem extends Message<FeedCardSwiperBackgroundItem, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("default_pic_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String defaultPicUrl;

    @SerializedName("height")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int height;

    @SerializedName("poster")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String poster;

    @SerializedName("src")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public List<String> src;

    @SerializedName("video_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String videoId;

    @SerializedName("width")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int width;
    public static final Parcelable.Creator<FeedCardSwiperBackgroundItem> CREATOR = new C445510HSg(FeedCardSwiperBackgroundItem.class);
    public static final ProtoAdapter<FeedCardSwiperBackgroundItem> ADAPTER = new ProtoAdapter_FeedCardSwiperBackgroundItem();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeStringList(this.src);
        parcel.writeInt(this.height);
        parcel.writeInt(this.width);
        parcel.writeString(this.videoId);
        parcel.writeString(this.poster);
        parcel.writeString(this.defaultPicUrl);
    }

    public static final class ProtoAdapter_FeedCardSwiperBackgroundItem extends ProtoAdapter<FeedCardSwiperBackgroundItem> {
        public ProtoAdapter_FeedCardSwiperBackgroundItem() {
            super(FieldEncoding.LENGTH_DELIMITED, FeedCardSwiperBackgroundItem.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FeedCardSwiperBackgroundItem feedCardSwiperBackgroundItem) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(1, feedCardSwiperBackgroundItem.src);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, Integer.valueOf(feedCardSwiperBackgroundItem.height)) + protoAdapter2.encodedSizeWithTag(3, Integer.valueOf(feedCardSwiperBackgroundItem.width)) + protoAdapter.encodedSizeWithTag(4, feedCardSwiperBackgroundItem.videoId) + protoAdapter.encodedSizeWithTag(5, feedCardSwiperBackgroundItem.poster) + protoAdapter.encodedSizeWithTag(6, feedCardSwiperBackgroundItem.defaultPicUrl) + feedCardSwiperBackgroundItem.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FeedCardSwiperBackgroundItem decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.src.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.height(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.width(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.video_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.poster(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.default_pic_url(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, FeedCardSwiperBackgroundItem feedCardSwiperBackgroundItem) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, feedCardSwiperBackgroundItem.src);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 2, Integer.valueOf(feedCardSwiperBackgroundItem.height));
            protoAdapter2.encodeWithTag(protoWriter, 3, Integer.valueOf(feedCardSwiperBackgroundItem.width));
            protoAdapter.encodeWithTag(protoWriter, 4, feedCardSwiperBackgroundItem.videoId);
            protoAdapter.encodeWithTag(protoWriter, 5, feedCardSwiperBackgroundItem.poster);
            protoAdapter.encodeWithTag(protoWriter, 6, feedCardSwiperBackgroundItem.defaultPicUrl);
            protoWriter.writeBytes(feedCardSwiperBackgroundItem.unknownFields());
        }
    }

    public FeedCardSwiperBackgroundItem() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FeedCardSwiperBackgroundItem, Builder> {
        public String default_pic_url;
        public int height;
        public String poster;
        public List<String> src = Internal.newMutableList();
        public String video_id;
        public int width;

        @Override // com.squareup.wire.Message.Builder
        public FeedCardSwiperBackgroundItem build() {
            return new FeedCardSwiperBackgroundItem(this.src, Integer.valueOf(this.height), Integer.valueOf(this.width), this.video_id, this.poster, this.default_pic_url, buildUnknownFields());
        }

        public Builder default_pic_url(String str) {
            this.default_pic_url = str;
            return this;
        }

        public Builder poster(String str) {
            this.poster = str;
            return this;
        }

        public Builder video_id(String str) {
            this.video_id = str;
            return this;
        }

        public Builder src(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.src = list;
            return this;
        }

        public Builder height(Integer num) {
            if (num == null) {
                return this;
            }
            this.height = num.intValue();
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

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.src, Integer.valueOf(this.height), Integer.valueOf(this.width), this.videoId, this.poster, this.defaultPicUrl);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.src = Internal.copyOf("src", this.src);
        builder.height = this.height;
        builder.width = this.width;
        builder.video_id = this.videoId;
        builder.poster = this.poster;
        builder.default_pic_url = this.defaultPicUrl;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<String> list = this.src;
        if (list != null && !list.isEmpty()) {
            sb.append(", src=");
            sb.append(this.src);
        }
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", width=");
        sb.append(this.width);
        if (this.videoId != null) {
            sb.append(", video_id=");
            sb.append(this.videoId);
        }
        if (this.poster != null) {
            sb.append(", poster=");
            sb.append(this.poster);
        }
        if (this.defaultPicUrl != null) {
            sb.append(", default_pic_url=");
            sb.append(this.defaultPicUrl);
        }
        sb.replace(0, 2, "FeedCardSwiperBackgroundItem{");
        sb.append('}');
        return sb.toString();
    }

    public FeedCardSwiperBackgroundItem(Parcel parcel) {
        super(parcel);
        this.src = parcel.createStringArrayList();
        this.height = parcel.readInt();
        this.width = parcel.readInt();
        this.videoId = parcel.readString();
        this.poster = parcel.readString();
        this.defaultPicUrl = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeedCardSwiperBackgroundItem)) {
            return false;
        }
        FeedCardSwiperBackgroundItem feedCardSwiperBackgroundItem = (FeedCardSwiperBackgroundItem) obj;
        if (unknownFields().equals(feedCardSwiperBackgroundItem.unknownFields()) && Internal.equals(this.src, feedCardSwiperBackgroundItem.src) && Internal.equals(Integer.valueOf(this.height), Integer.valueOf(feedCardSwiperBackgroundItem.height)) && Internal.equals(Integer.valueOf(this.width), Integer.valueOf(feedCardSwiperBackgroundItem.width)) && Internal.equals(this.videoId, feedCardSwiperBackgroundItem.videoId) && Internal.equals(this.poster, feedCardSwiperBackgroundItem.poster) && Internal.equals(this.defaultPicUrl, feedCardSwiperBackgroundItem.defaultPicUrl)) {
            return true;
        }
        return false;
    }

    public FeedCardSwiperBackgroundItem(List<String> list, Integer num, Integer num2, String str, String str2, String str3) {
        this(list, num, num2, str, str2, str3, ByteString.EMPTY);
    }

    public FeedCardSwiperBackgroundItem(List<String> list, Integer num, Integer num2, String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.src = Internal.immutableCopyOf("src", list);
        this.height = num.intValue();
        this.width = num2.intValue();
        this.videoId = str;
        this.poster = str2;
        this.defaultPicUrl = str3;
    }
}
