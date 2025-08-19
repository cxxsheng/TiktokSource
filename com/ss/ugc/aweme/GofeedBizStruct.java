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
public final class GofeedBizStruct extends Message<GofeedBizStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("item_recall_source")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String itemRecallSource;

    @SerializedName("medium_banner_list")
    @WireField(adapter = "com.ss.ugc.aweme.MediumVideoBannerStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public List<MediumVideoBannerStruct> mediumBannerList;
    public static final Parcelable.Creator<GofeedBizStruct> CREATOR = new C445510HSg(GofeedBizStruct.class);
    public static final ProtoAdapter<GofeedBizStruct> ADAPTER = new ProtoAdapter_GofeedBizStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.itemRecallSource);
        parcel.writeTypedList(this.mediumBannerList);
    }

    public static final class ProtoAdapter_GofeedBizStruct extends ProtoAdapter<GofeedBizStruct> {
        public ProtoAdapter_GofeedBizStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, GofeedBizStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GofeedBizStruct gofeedBizStruct) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, gofeedBizStruct.itemRecallSource) + MediumVideoBannerStruct.ADAPTER.asRepeated().encodedSizeWithTag(2, gofeedBizStruct.mediumBannerList) + gofeedBizStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GofeedBizStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.medium_banner_list.add(MediumVideoBannerStruct.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.item_recall_source(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GofeedBizStruct gofeedBizStruct) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, gofeedBizStruct.itemRecallSource);
            MediumVideoBannerStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, gofeedBizStruct.mediumBannerList);
            protoWriter.writeBytes(gofeedBizStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GofeedBizStruct, Builder> {
        public String item_recall_source;
        public List<MediumVideoBannerStruct> medium_banner_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GofeedBizStruct build() {
            return new GofeedBizStruct(this.item_recall_source, this.medium_banner_list, buildUnknownFields());
        }

        public Builder item_recall_source(String str) {
            this.item_recall_source = str;
            return this;
        }

        public Builder medium_banner_list(List<MediumVideoBannerStruct> list) {
            Internal.checkElementsNotNull(list);
            this.medium_banner_list = list;
            return this;
        }
    }

    public GofeedBizStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.item_recall_source = this.itemRecallSource;
        builder.medium_banner_list = Internal.copyOf("mediumBannerList", this.mediumBannerList);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.itemRecallSource, this.mediumBannerList);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.itemRecallSource != null) {
            sb.append(", item_recall_source=");
            sb.append(this.itemRecallSource);
        }
        List<MediumVideoBannerStruct> list = this.mediumBannerList;
        if (list != null && !list.isEmpty()) {
            sb.append(", medium_banner_list=");
            sb.append(this.mediumBannerList);
        }
        sb.replace(0, 2, "GofeedBizStruct{");
        sb.append('}');
        return sb.toString();
    }

    public GofeedBizStruct(Parcel parcel) {
        super(parcel);
        this.itemRecallSource = parcel.readString();
        this.mediumBannerList = parcel.createTypedArrayList(MediumVideoBannerStruct.CREATOR);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GofeedBizStruct)) {
            return false;
        }
        GofeedBizStruct gofeedBizStruct = (GofeedBizStruct) obj;
        if (unknownFields().equals(gofeedBizStruct.unknownFields()) && Internal.equals(this.itemRecallSource, gofeedBizStruct.itemRecallSource) && Internal.equals(this.mediumBannerList, gofeedBizStruct.mediumBannerList)) {
            return true;
        }
        return false;
    }

    public GofeedBizStruct(String str, List<MediumVideoBannerStruct> list) {
        this(str, list, ByteString.EMPTY);
    }

    public GofeedBizStruct(String str, List<MediumVideoBannerStruct> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.itemRecallSource = str;
        this.mediumBannerList = Internal.immutableCopyOf("mediumBannerList", list);
    }
}
