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
public final class BannerCardCover extends Message<BannerCardCover, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("height")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int height;

    @SerializedName("url_list")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public List<String> urlList;

    @SerializedName("width")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int width;
    public static final Parcelable.Creator<BannerCardCover> CREATOR = new C445510HSg(BannerCardCover.class);
    public static final ProtoAdapter<BannerCardCover> ADAPTER = new ProtoAdapter_BannerCardCover();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeStringList(this.urlList);
    }

    public static final class ProtoAdapter_BannerCardCover extends ProtoAdapter<BannerCardCover> {
        public ProtoAdapter_BannerCardCover() {
            super(FieldEncoding.LENGTH_DELIMITED, BannerCardCover.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BannerCardCover bannerCardCover) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, Integer.valueOf(bannerCardCover.width)) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(bannerCardCover.height)) + ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(3, bannerCardCover.urlList) + bannerCardCover.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BannerCardCover decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.url_list.add(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.height(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.width(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BannerCardCover bannerCardCover) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(bannerCardCover.width));
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(bannerCardCover.height));
            ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 3, bannerCardCover.urlList);
            protoWriter.writeBytes(bannerCardCover.unknownFields());
        }
    }

    public BannerCardCover() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<BannerCardCover, Builder> {
        public int height;
        public List<String> url_list = Internal.newMutableList();
        public int width;

        @Override // com.squareup.wire.Message.Builder
        public BannerCardCover build() {
            return new BannerCardCover(Integer.valueOf(this.width), Integer.valueOf(this.height), this.url_list, buildUnknownFields());
        }

        public Builder url_list(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.url_list = list;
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

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.width = this.width;
        builder.height = this.height;
        builder.url_list = Internal.copyOf("urlList", this.urlList);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.width), Integer.valueOf(this.height), this.urlList);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        List<String> list = this.urlList;
        if (list != null && !list.isEmpty()) {
            sb.append(", url_list=");
            sb.append(this.urlList);
        }
        sb.replace(0, 2, "BannerCardCover{");
        sb.append('}');
        return sb.toString();
    }

    public BannerCardCover(Parcel parcel) {
        super(parcel);
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.urlList = parcel.createStringArrayList();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BannerCardCover)) {
            return false;
        }
        BannerCardCover bannerCardCover = (BannerCardCover) obj;
        if (unknownFields().equals(bannerCardCover.unknownFields()) && Internal.equals(Integer.valueOf(this.width), Integer.valueOf(bannerCardCover.width)) && Internal.equals(Integer.valueOf(this.height), Integer.valueOf(bannerCardCover.height)) && Internal.equals(this.urlList, bannerCardCover.urlList)) {
            return true;
        }
        return false;
    }

    public BannerCardCover(Integer num, Integer num2, List<String> list) {
        this(num, num2, list, ByteString.EMPTY);
    }

    public BannerCardCover(Integer num, Integer num2, List<String> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.width = num.intValue();
        this.height = num2.intValue();
        this.urlList = Internal.immutableCopyOf("urlList", list);
    }
}
