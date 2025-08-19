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
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class IconsStruct extends Message<IconsStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("icons")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<UrlModel> icons;
    public static final Parcelable.Creator<IconsStruct> CREATOR = new C445510HSg(IconsStruct.class);
    public static final ProtoAdapter<IconsStruct> ADAPTER = new ProtoAdapter_IconsStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.icons);
    }

    public static final class ProtoAdapter_IconsStruct extends ProtoAdapter<IconsStruct> {
        public ProtoAdapter_IconsStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, IconsStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(IconsStruct iconsStruct) {
            return UrlModel.ADAPTER.asRepeated().encodedSizeWithTag(1, iconsStruct.icons) + iconsStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public IconsStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.icons.add(UrlModel.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, IconsStruct iconsStruct) {
            UrlModel.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, iconsStruct.icons);
            protoWriter.writeBytes(iconsStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<IconsStruct, Builder> {
        public List<UrlModel> icons = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public IconsStruct build() {
            return new IconsStruct(this.icons, buildUnknownFields());
        }

        public Builder icons(List<UrlModel> list) {
            Internal.checkElementsNotNull(list);
            this.icons = list;
            return this;
        }
    }

    public IconsStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.icons);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.icons = Internal.copyOf("icons", this.icons);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<UrlModel> list = this.icons;
        if (list != null && !list.isEmpty()) {
            sb.append(", icons=");
            sb.append(this.icons);
        }
        sb.replace(0, 2, "IconsStruct{");
        sb.append('}');
        return sb.toString();
    }

    public IconsStruct(List<UrlModel> list) {
        this(list, ByteString.EMPTY);
    }

    public IconsStruct(Parcel parcel) {
        super(parcel);
        this.icons = parcel.createTypedArrayList(UrlModel.CREATOR);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof IconsStruct)) {
            return false;
        }
        IconsStruct iconsStruct = (IconsStruct) obj;
        if (unknownFields().equals(iconsStruct.unknownFields()) && Internal.equals(this.icons, iconsStruct.icons)) {
            return true;
        }
        return false;
    }

    public IconsStruct(List<UrlModel> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.icons = Internal.immutableCopyOf("icons", list);
    }
}
