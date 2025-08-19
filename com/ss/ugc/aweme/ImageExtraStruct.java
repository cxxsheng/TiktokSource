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
public final class ImageExtraStruct extends Message<ImageExtraStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("backup_url_list")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public List<String> backupUrlList;

    @SerializedName("card_data")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String cardData;

    @SerializedName("card_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String cardSchema;

    @SerializedName("navigator_info")
    @WireField(adapter = "com.ss.ugc.aweme.NavigatorInfoStruct#ADAPTER", tag = 4)
    public NavigatorInfoStruct navigatorInfo;
    public static final Parcelable.Creator<ImageExtraStruct> CREATOR = new C445510HSg(ImageExtraStruct.class);
    public static final ProtoAdapter<ImageExtraStruct> ADAPTER = new ProtoAdapter_ImageExtraStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.cardSchema);
        parcel.writeString(this.cardData);
        parcel.writeStringList(this.backupUrlList);
        parcel.writeParcelable(this.navigatorInfo, i);
    }

    public static final class ProtoAdapter_ImageExtraStruct extends ProtoAdapter<ImageExtraStruct> {
        public ProtoAdapter_ImageExtraStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ImageExtraStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ImageExtraStruct imageExtraStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, imageExtraStruct.cardSchema) + protoAdapter.encodedSizeWithTag(2, imageExtraStruct.cardData) + protoAdapter.asRepeated().encodedSizeWithTag(3, imageExtraStruct.backupUrlList) + NavigatorInfoStruct.ADAPTER.encodedSizeWithTag(4, imageExtraStruct.navigatorInfo) + imageExtraStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ImageExtraStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.navigator_info(NavigatorInfoStruct.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.backup_url_list.add(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.card_data(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.card_schema(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ImageExtraStruct imageExtraStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, imageExtraStruct.cardSchema);
            protoAdapter.encodeWithTag(protoWriter, 2, imageExtraStruct.cardData);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, imageExtraStruct.backupUrlList);
            NavigatorInfoStruct.ADAPTER.encodeWithTag(protoWriter, 4, imageExtraStruct.navigatorInfo);
            protoWriter.writeBytes(imageExtraStruct.unknownFields());
        }
    }

    public ImageExtraStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ImageExtraStruct, Builder> {
        public List<String> backup_url_list = Internal.newMutableList();
        public String card_data;
        public String card_schema;
        public NavigatorInfoStruct navigator_info;

        @Override // com.squareup.wire.Message.Builder
        public ImageExtraStruct build() {
            return new ImageExtraStruct(this.card_schema, this.card_data, this.backup_url_list, this.navigator_info, buildUnknownFields());
        }

        public Builder card_data(String str) {
            this.card_data = str;
            return this;
        }

        public Builder card_schema(String str) {
            this.card_schema = str;
            return this;
        }

        public Builder navigator_info(NavigatorInfoStruct navigatorInfoStruct) {
            this.navigator_info = navigatorInfoStruct;
            return this;
        }

        public Builder backup_url_list(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.backup_url_list = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.cardSchema, this.cardData, this.backupUrlList, this.navigatorInfo);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.card_schema = this.cardSchema;
        builder.card_data = this.cardData;
        builder.backup_url_list = Internal.copyOf("backupUrlList", this.backupUrlList);
        builder.navigator_info = this.navigatorInfo;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.cardSchema != null) {
            sb.append(", card_schema=");
            sb.append(this.cardSchema);
        }
        if (this.cardData != null) {
            sb.append(", card_data=");
            sb.append(this.cardData);
        }
        List<String> list = this.backupUrlList;
        if (list != null && !list.isEmpty()) {
            sb.append(", backup_url_list=");
            sb.append(this.backupUrlList);
        }
        if (this.navigatorInfo != null) {
            sb.append(", navigator_info=");
            sb.append(this.navigatorInfo);
        }
        sb.replace(0, 2, "ImageExtraStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ImageExtraStruct(Parcel parcel) {
        super(parcel);
        this.cardSchema = parcel.readString();
        this.cardData = parcel.readString();
        this.backupUrlList = parcel.createStringArrayList();
        this.navigatorInfo = (NavigatorInfoStruct) parcel.readParcelable(NavigatorInfoStruct.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImageExtraStruct)) {
            return false;
        }
        ImageExtraStruct imageExtraStruct = (ImageExtraStruct) obj;
        if (unknownFields().equals(imageExtraStruct.unknownFields()) && Internal.equals(this.cardSchema, imageExtraStruct.cardSchema) && Internal.equals(this.cardData, imageExtraStruct.cardData) && Internal.equals(this.backupUrlList, imageExtraStruct.backupUrlList) && Internal.equals(this.navigatorInfo, imageExtraStruct.navigatorInfo)) {
            return true;
        }
        return false;
    }

    public ImageExtraStruct(String str, String str2, List<String> list, NavigatorInfoStruct navigatorInfoStruct) {
        this(str, str2, list, navigatorInfoStruct, ByteString.EMPTY);
    }

    public ImageExtraStruct(String str, String str2, List<String> list, NavigatorInfoStruct navigatorInfoStruct, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cardSchema = str;
        this.cardData = str2;
        this.backupUrlList = Internal.immutableCopyOf("backupUrlList", list);
        this.navigatorInfo = navigatorInfoStruct;
    }
}
