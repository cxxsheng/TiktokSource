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
public final class FeedCardSwiperBackground extends Message<FeedCardSwiperBackground, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("bg_video")
    @WireField(adapter = "com.ss.ugc.aweme.FeedCardSwiperBackgroundItem#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<FeedCardSwiperBackgroundItem> bgVideo;
    public static final Parcelable.Creator<FeedCardSwiperBackground> CREATOR = new C445510HSg(FeedCardSwiperBackground.class);
    public static final ProtoAdapter<FeedCardSwiperBackground> ADAPTER = new ProtoAdapter_FeedCardSwiperBackground();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.bgVideo);
    }

    public static final class ProtoAdapter_FeedCardSwiperBackground extends ProtoAdapter<FeedCardSwiperBackground> {
        public ProtoAdapter_FeedCardSwiperBackground() {
            super(FieldEncoding.LENGTH_DELIMITED, FeedCardSwiperBackground.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FeedCardSwiperBackground feedCardSwiperBackground) {
            return FeedCardSwiperBackgroundItem.ADAPTER.asRepeated().encodedSizeWithTag(1, feedCardSwiperBackground.bgVideo) + feedCardSwiperBackground.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FeedCardSwiperBackground decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.bg_video.add(FeedCardSwiperBackgroundItem.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FeedCardSwiperBackground feedCardSwiperBackground) {
            FeedCardSwiperBackgroundItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, feedCardSwiperBackground.bgVideo);
            protoWriter.writeBytes(feedCardSwiperBackground.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<FeedCardSwiperBackground, Builder> {
        public List<FeedCardSwiperBackgroundItem> bg_video = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public FeedCardSwiperBackground build() {
            return new FeedCardSwiperBackground(this.bg_video, buildUnknownFields());
        }

        public Builder bg_video(List<FeedCardSwiperBackgroundItem> list) {
            Internal.checkElementsNotNull(list);
            this.bg_video = list;
            return this;
        }
    }

    public FeedCardSwiperBackground() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.bgVideo);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.bg_video = Internal.copyOf("bgVideo", this.bgVideo);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<FeedCardSwiperBackgroundItem> list = this.bgVideo;
        if (list != null && !list.isEmpty()) {
            sb.append(", bg_video=");
            sb.append(this.bgVideo);
        }
        sb.replace(0, 2, "FeedCardSwiperBackground{");
        sb.append('}');
        return sb.toString();
    }

    public FeedCardSwiperBackground(List<FeedCardSwiperBackgroundItem> list) {
        this(list, ByteString.EMPTY);
    }

    public FeedCardSwiperBackground(Parcel parcel) {
        super(parcel);
        this.bgVideo = parcel.createTypedArrayList(FeedCardSwiperBackgroundItem.CREATOR);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeedCardSwiperBackground)) {
            return false;
        }
        FeedCardSwiperBackground feedCardSwiperBackground = (FeedCardSwiperBackground) obj;
        if (unknownFields().equals(feedCardSwiperBackground.unknownFields()) && Internal.equals(this.bgVideo, feedCardSwiperBackground.bgVideo)) {
            return true;
        }
        return false;
    }

    public FeedCardSwiperBackground(List<FeedCardSwiperBackgroundItem> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.bgVideo = Internal.immutableCopyOf("bgVideo", list);
    }
}
