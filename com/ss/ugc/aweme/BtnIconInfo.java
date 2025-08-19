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
public final class BtnIconInfo extends Message<BtnIconInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("icon_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String iconId;

    @SerializedName("icon_url")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 2)
    public UrlModel iconUrl;

    @SerializedName("position")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int position;
    public static final Parcelable.Creator<BtnIconInfo> CREATOR = new C445510HSg(BtnIconInfo.class);
    public static final ProtoAdapter<BtnIconInfo> ADAPTER = new ProtoAdapter_BtnIconInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.iconId);
        parcel.writeParcelable(this.iconUrl, i);
        parcel.writeInt(this.position);
    }

    public static final class ProtoAdapter_BtnIconInfo extends ProtoAdapter<BtnIconInfo> {
        public ProtoAdapter_BtnIconInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, BtnIconInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BtnIconInfo btnIconInfo) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, btnIconInfo.iconId) + UrlModel.ADAPTER.encodedSizeWithTag(2, btnIconInfo.iconUrl) + ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(btnIconInfo.position)) + btnIconInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BtnIconInfo decode(ProtoReader protoReader) {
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
                                builder.position(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.icon_url(UrlModel.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.icon_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BtnIconInfo btnIconInfo) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, btnIconInfo.iconId);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 2, btnIconInfo.iconUrl);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(btnIconInfo.position));
            protoWriter.writeBytes(btnIconInfo.unknownFields());
        }
    }

    public BtnIconInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<BtnIconInfo, Builder> {
        public String icon_id;
        public UrlModel icon_url;
        public int position;

        @Override // com.squareup.wire.Message.Builder
        public BtnIconInfo build() {
            return new BtnIconInfo(this.icon_id, this.icon_url, Integer.valueOf(this.position), buildUnknownFields());
        }

        public Builder icon_id(String str) {
            this.icon_id = str;
            return this;
        }

        public Builder icon_url(UrlModel urlModel) {
            this.icon_url = urlModel;
            return this;
        }

        public Builder position(Integer num) {
            if (num == null) {
                return this;
            }
            this.position = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.icon_id = this.iconId;
        builder.icon_url = this.iconUrl;
        builder.position = this.position;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.iconId, this.iconUrl, Integer.valueOf(this.position));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.iconId != null) {
            sb.append(", icon_id=");
            sb.append(this.iconId);
        }
        if (this.iconUrl != null) {
            sb.append(", icon_url=");
            sb.append(this.iconUrl);
        }
        sb.append(", position=");
        sb.append(this.position);
        sb.replace(0, 2, "BtnIconInfo{");
        sb.append('}');
        return sb.toString();
    }

    public BtnIconInfo(Parcel parcel) {
        super(parcel);
        this.iconId = parcel.readString();
        this.iconUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.position = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BtnIconInfo)) {
            return false;
        }
        BtnIconInfo btnIconInfo = (BtnIconInfo) obj;
        if (unknownFields().equals(btnIconInfo.unknownFields()) && Internal.equals(this.iconId, btnIconInfo.iconId) && Internal.equals(this.iconUrl, btnIconInfo.iconUrl) && Internal.equals(Integer.valueOf(this.position), Integer.valueOf(btnIconInfo.position))) {
            return true;
        }
        return false;
    }

    public BtnIconInfo(String str, UrlModel urlModel, Integer num) {
        this(str, urlModel, num, ByteString.EMPTY);
    }

    public BtnIconInfo(String str, UrlModel urlModel, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.iconId = str;
        this.iconUrl = urlModel;
        this.position = num.intValue();
    }
}
