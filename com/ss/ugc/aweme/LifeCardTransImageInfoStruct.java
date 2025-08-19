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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class LifeCardTransImageInfoStruct extends Message<LifeCardTransImageInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String desc;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String extra;

    @SerializedName("poi_info")
    @WireField(adapter = "com.ss.ugc.aweme.LifeCardImagePoiInfo#ADAPTER", tag = 1)
    public LifeCardImagePoiInfo poiInfo;

    @SerializedName("spu_info")
    @WireField(adapter = "com.ss.ugc.aweme.LifeCardSpuInfo#ADAPTER", tag = 6)
    public LifeCardSpuInfo spuInfo;

    @SerializedName("tab_info")
    @WireField(adapter = "com.ss.ugc.aweme.LifeCardImageTabInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public List<LifeCardImageTabInfo> tabInfo;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String title;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int type;
    public static final Parcelable.Creator<LifeCardTransImageInfoStruct> CREATOR = new C445510HSg(LifeCardTransImageInfoStruct.class);
    public static final ProtoAdapter<LifeCardTransImageInfoStruct> ADAPTER = new ProtoAdapter_LifeCardTransImageInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.poiInfo, i);
        parcel.writeTypedList(this.tabInfo);
        parcel.writeInt(this.type);
        parcel.writeString(this.title);
        parcel.writeString(this.desc);
        parcel.writeParcelable(this.spuInfo, i);
        parcel.writeString(this.extra);
    }

    public static final class ProtoAdapter_LifeCardTransImageInfoStruct extends ProtoAdapter<LifeCardTransImageInfoStruct> {
        public ProtoAdapter_LifeCardTransImageInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, LifeCardTransImageInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LifeCardTransImageInfoStruct lifeCardTransImageInfoStruct) {
            int iEncodedSizeWithTag = LifeCardImagePoiInfo.ADAPTER.encodedSizeWithTag(1, lifeCardTransImageInfoStruct.poiInfo) + LifeCardImageTabInfo.ADAPTER.asRepeated().encodedSizeWithTag(2, lifeCardTransImageInfoStruct.tabInfo) + ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(lifeCardTransImageInfoStruct.type));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(4, lifeCardTransImageInfoStruct.title) + protoAdapter.encodedSizeWithTag(5, lifeCardTransImageInfoStruct.desc) + LifeCardSpuInfo.ADAPTER.encodedSizeWithTag(6, lifeCardTransImageInfoStruct.spuInfo) + protoAdapter.encodedSizeWithTag(7, lifeCardTransImageInfoStruct.extra) + lifeCardTransImageInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LifeCardTransImageInfoStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.poi_info(LifeCardImagePoiInfo.ADAPTER.decode(protoReader));
                            break;
                        case 2:
                            builder.tab_info.add(LifeCardImageTabInfo.ADAPTER.decode(protoReader));
                            break;
                        case 3:
                            builder.type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.desc(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.spu_info(LifeCardSpuInfo.ADAPTER.decode(protoReader));
                            break;
                        case 7:
                            builder.extra(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, LifeCardTransImageInfoStruct lifeCardTransImageInfoStruct) {
            LifeCardImagePoiInfo.ADAPTER.encodeWithTag(protoWriter, 1, lifeCardTransImageInfoStruct.poiInfo);
            LifeCardImageTabInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, lifeCardTransImageInfoStruct.tabInfo);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(lifeCardTransImageInfoStruct.type));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 4, lifeCardTransImageInfoStruct.title);
            protoAdapter.encodeWithTag(protoWriter, 5, lifeCardTransImageInfoStruct.desc);
            LifeCardSpuInfo.ADAPTER.encodeWithTag(protoWriter, 6, lifeCardTransImageInfoStruct.spuInfo);
            protoAdapter.encodeWithTag(protoWriter, 7, lifeCardTransImageInfoStruct.extra);
            protoWriter.writeBytes(lifeCardTransImageInfoStruct.unknownFields());
        }
    }

    public LifeCardTransImageInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LifeCardTransImageInfoStruct, Builder> {
        public String desc;
        public String extra;
        public LifeCardImagePoiInfo poi_info;
        public LifeCardSpuInfo spu_info;
        public List<LifeCardImageTabInfo> tab_info = Internal.newMutableList();
        public String title;
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public LifeCardTransImageInfoStruct build() {
            return new LifeCardTransImageInfoStruct(this.poi_info, this.tab_info, Integer.valueOf(this.type), this.title, this.desc, this.spu_info, this.extra, buildUnknownFields());
        }

        public Builder desc(String str) {
            this.desc = str;
            return this;
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder poi_info(LifeCardImagePoiInfo lifeCardImagePoiInfo) {
            this.poi_info = lifeCardImagePoiInfo;
            return this;
        }

        public Builder spu_info(LifeCardSpuInfo lifeCardSpuInfo) {
            this.spu_info = lifeCardSpuInfo;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder tab_info(List<LifeCardImageTabInfo> list) {
            Internal.checkElementsNotNull(list);
            this.tab_info = list;
            return this;
        }

        public Builder type(Integer num) {
            if (num == null) {
                return this;
            }
            this.type = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.poiInfo, this.tabInfo, Integer.valueOf(this.type), this.title, this.desc, this.spuInfo, this.extra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.poi_info = this.poiInfo;
        builder.tab_info = Internal.copyOf("tabInfo", this.tabInfo);
        builder.type = this.type;
        builder.title = this.title;
        builder.desc = this.desc;
        builder.spu_info = this.spuInfo;
        builder.extra = this.extra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.poiInfo != null) {
            sb.append(", poi_info=");
            sb.append(this.poiInfo);
        }
        List<LifeCardImageTabInfo> list = this.tabInfo;
        if (list != null && !list.isEmpty()) {
            sb.append(", tab_info=");
            sb.append(this.tabInfo);
        }
        sb.append(", type=");
        sb.append(this.type);
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.desc != null) {
            sb.append(", desc=");
            sb.append(this.desc);
        }
        if (this.spuInfo != null) {
            sb.append(", spu_info=");
            sb.append(this.spuInfo);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.replace(0, 2, "LifeCardTransImageInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public LifeCardTransImageInfoStruct(Parcel parcel) {
        super(parcel);
        this.poiInfo = (LifeCardImagePoiInfo) parcel.readParcelable(LifeCardImagePoiInfo.class.getClassLoader());
        this.tabInfo = parcel.createTypedArrayList(LifeCardImageTabInfo.CREATOR);
        this.type = parcel.readInt();
        this.title = parcel.readString();
        this.desc = parcel.readString();
        this.spuInfo = (LifeCardSpuInfo) parcel.readParcelable(LifeCardSpuInfo.class.getClassLoader());
        this.extra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LifeCardTransImageInfoStruct)) {
            return false;
        }
        LifeCardTransImageInfoStruct lifeCardTransImageInfoStruct = (LifeCardTransImageInfoStruct) obj;
        if (unknownFields().equals(lifeCardTransImageInfoStruct.unknownFields()) && Internal.equals(this.poiInfo, lifeCardTransImageInfoStruct.poiInfo) && Internal.equals(this.tabInfo, lifeCardTransImageInfoStruct.tabInfo) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(lifeCardTransImageInfoStruct.type)) && Internal.equals(this.title, lifeCardTransImageInfoStruct.title) && Internal.equals(this.desc, lifeCardTransImageInfoStruct.desc) && Internal.equals(this.spuInfo, lifeCardTransImageInfoStruct.spuInfo) && Internal.equals(this.extra, lifeCardTransImageInfoStruct.extra)) {
            return true;
        }
        return false;
    }

    public LifeCardTransImageInfoStruct(LifeCardImagePoiInfo lifeCardImagePoiInfo, List<LifeCardImageTabInfo> list, Integer num, String str, String str2, LifeCardSpuInfo lifeCardSpuInfo, String str3) {
        this(lifeCardImagePoiInfo, list, num, str, str2, lifeCardSpuInfo, str3, ByteString.EMPTY);
    }

    public LifeCardTransImageInfoStruct(LifeCardImagePoiInfo lifeCardImagePoiInfo, List<LifeCardImageTabInfo> list, Integer num, String str, String str2, LifeCardSpuInfo lifeCardSpuInfo, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.poiInfo = lifeCardImagePoiInfo;
        this.tabInfo = Internal.immutableCopyOf("tabInfo", list);
        this.type = num.intValue();
        this.title = str;
        this.desc = str2;
        this.spuInfo = lifeCardSpuInfo;
        this.extra = str3;
    }
}
