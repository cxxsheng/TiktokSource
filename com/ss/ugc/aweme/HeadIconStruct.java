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

/* loaded from: classes37.dex */
public final class HeadIconStruct extends Message<HeadIconStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("height")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int height;

    @SerializedName("icon_url")
    @WireField(adapter = "com.ss.ugc.aweme.ComponentUrlStruct#ADAPTER", tag = 5)
    public ComponentUrlStruct iconUrl;

    @SerializedName("show")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int show;

    @SerializedName("url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String url;

    @SerializedName("width")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int width;
    public static final Parcelable.Creator<HeadIconStruct> CREATOR = new C445510HSg(HeadIconStruct.class);
    public static final ProtoAdapter<HeadIconStruct> ADAPTER = new ProtoAdapter_HeadIconStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.url);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeInt(this.show);
        parcel.writeParcelable(this.iconUrl, i);
    }

    public static final class ProtoAdapter_HeadIconStruct extends ProtoAdapter<HeadIconStruct> {
        public ProtoAdapter_HeadIconStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, HeadIconStruct.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public HeadIconStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.icon_url(ComponentUrlStruct.ADAPTER.decode(protoReader));
                                    }
                                } else {
                                    builder.show(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.height(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.width(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.url(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(HeadIconStruct headIconStruct) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, headIconStruct.url);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(headIconStruct.width)) + protoAdapter.encodedSizeWithTag(3, Integer.valueOf(headIconStruct.height)) + protoAdapter.encodedSizeWithTag(4, Integer.valueOf(headIconStruct.show)) + ComponentUrlStruct.ADAPTER.encodedSizeWithTag(5, headIconStruct.iconUrl) + headIconStruct.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, HeadIconStruct headIconStruct) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, headIconStruct.url);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(headIconStruct.width));
            protoAdapter.encodeWithTag(protoWriter, 3, Integer.valueOf(headIconStruct.height));
            protoAdapter.encodeWithTag(protoWriter, 4, Integer.valueOf(headIconStruct.show));
            ComponentUrlStruct.ADAPTER.encodeWithTag(protoWriter, 5, headIconStruct.iconUrl);
            protoWriter.writeBytes(headIconStruct.unknownFields());
        }
    }

    public HeadIconStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<HeadIconStruct, Builder> {
        public int height;
        public ComponentUrlStruct icon_url;
        public int show;
        public String url;
        public int width;

        @Override // com.squareup.wire.Message.Builder
        public HeadIconStruct build() {
            return new HeadIconStruct(this.url, Integer.valueOf(this.width), Integer.valueOf(this.height), Integer.valueOf(this.show), this.icon_url, buildUnknownFields());
        }

        public Builder icon_url(ComponentUrlStruct componentUrlStruct) {
            this.icon_url = componentUrlStruct;
            return this;
        }

        public Builder url(String str) {
            this.url = str;
            return this;
        }

        public Builder height(Integer num) {
            if (num == null) {
                return this;
            }
            this.height = num.intValue();
            return this;
        }

        public Builder show(Integer num) {
            if (num == null) {
                return this;
            }
            this.show = num.intValue();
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
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.url, Integer.valueOf(this.width), Integer.valueOf(this.height), Integer.valueOf(this.show), this.iconUrl);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.url = this.url;
        builder.width = this.width;
        builder.height = this.height;
        builder.show = this.show;
        builder.icon_url = this.iconUrl;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.url != null) {
            sb.append(", url=");
            sb.append(this.url);
        }
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", show=");
        sb.append(this.show);
        if (this.iconUrl != null) {
            sb.append(", icon_url=");
            sb.append(this.iconUrl);
        }
        sb.replace(0, 2, "HeadIconStruct{");
        sb.append('}');
        return sb.toString();
    }

    public HeadIconStruct(Parcel parcel) {
        super(parcel);
        this.url = parcel.readString();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.show = parcel.readInt();
        this.iconUrl = (ComponentUrlStruct) parcel.readParcelable(ComponentUrlStruct.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HeadIconStruct)) {
            return false;
        }
        HeadIconStruct headIconStruct = (HeadIconStruct) obj;
        if (unknownFields().equals(headIconStruct.unknownFields()) && Internal.equals(this.url, headIconStruct.url) && Internal.equals(Integer.valueOf(this.width), Integer.valueOf(headIconStruct.width)) && Internal.equals(Integer.valueOf(this.height), Integer.valueOf(headIconStruct.height)) && Internal.equals(Integer.valueOf(this.show), Integer.valueOf(headIconStruct.show)) && Internal.equals(this.iconUrl, headIconStruct.iconUrl)) {
            return true;
        }
        return false;
    }

    public HeadIconStruct(String str, Integer num, Integer num2, Integer num3, ComponentUrlStruct componentUrlStruct) {
        this(str, num, num2, num3, componentUrlStruct, ByteString.EMPTY);
    }

    public HeadIconStruct(String str, Integer num, Integer num2, Integer num3, ComponentUrlStruct componentUrlStruct, ByteString byteString) {
        super(ADAPTER, byteString);
        this.url = str;
        this.width = num.intValue();
        this.height = num2.intValue();
        this.show = num3.intValue();
        this.iconUrl = componentUrlStruct;
    }
}
