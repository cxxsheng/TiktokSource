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
public final class SelectModelCoverStruct extends Message<SelectModelCoverStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("horizontal_cover")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 2)
    public UrlModel horizontalCover;

    @SerializedName("y_cover")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 3)
    public UrlModel yCover;
    public static final Parcelable.Creator<SelectModelCoverStruct> CREATOR = new C445510HSg(SelectModelCoverStruct.class);
    public static final ProtoAdapter<SelectModelCoverStruct> ADAPTER = new ProtoAdapter_SelectModelCoverStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.horizontalCover, i);
        parcel.writeParcelable(this.yCover, i);
    }

    public static final class ProtoAdapter_SelectModelCoverStruct extends ProtoAdapter<SelectModelCoverStruct> {
        public ProtoAdapter_SelectModelCoverStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, SelectModelCoverStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SelectModelCoverStruct selectModelCoverStruct) {
            ProtoAdapter<UrlModel> protoAdapter = UrlModel.ADAPTER;
            return protoAdapter.encodedSizeWithTag(2, selectModelCoverStruct.horizontalCover) + protoAdapter.encodedSizeWithTag(3, selectModelCoverStruct.yCover) + selectModelCoverStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SelectModelCoverStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 2) {
                        if (iNextTag != 3) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.y_cover(UrlModel.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.horizontal_cover(UrlModel.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SelectModelCoverStruct selectModelCoverStruct) {
            ProtoAdapter<UrlModel> protoAdapter = UrlModel.ADAPTER;
            protoAdapter.encodeWithTag(protoWriter, 2, selectModelCoverStruct.horizontalCover);
            protoAdapter.encodeWithTag(protoWriter, 3, selectModelCoverStruct.yCover);
            protoWriter.writeBytes(selectModelCoverStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SelectModelCoverStruct, Builder> {
        public UrlModel horizontal_cover;
        public UrlModel y_cover;

        @Override // com.squareup.wire.Message.Builder
        public SelectModelCoverStruct build() {
            return new SelectModelCoverStruct(this.horizontal_cover, this.y_cover, buildUnknownFields());
        }

        public Builder horizontal_cover(UrlModel urlModel) {
            this.horizontal_cover = urlModel;
            return this;
        }

        public Builder y_cover(UrlModel urlModel) {
            this.y_cover = urlModel;
            return this;
        }
    }

    public SelectModelCoverStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.horizontal_cover = this.horizontalCover;
        builder.y_cover = this.yCover;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.horizontalCover, this.yCover);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.horizontalCover != null) {
            sb.append(", horizontal_cover=");
            sb.append(this.horizontalCover);
        }
        if (this.yCover != null) {
            sb.append(", y_cover=");
            sb.append(this.yCover);
        }
        sb.replace(0, 2, "SelectModelCoverStruct{");
        sb.append('}');
        return sb.toString();
    }

    public SelectModelCoverStruct(Parcel parcel) {
        super(parcel);
        this.horizontalCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.yCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SelectModelCoverStruct)) {
            return false;
        }
        SelectModelCoverStruct selectModelCoverStruct = (SelectModelCoverStruct) obj;
        if (unknownFields().equals(selectModelCoverStruct.unknownFields()) && Internal.equals(this.horizontalCover, selectModelCoverStruct.horizontalCover) && Internal.equals(this.yCover, selectModelCoverStruct.yCover)) {
            return true;
        }
        return false;
    }

    public SelectModelCoverStruct(UrlModel urlModel, UrlModel urlModel2) {
        this(urlModel, urlModel2, ByteString.EMPTY);
    }

    public SelectModelCoverStruct(UrlModel urlModel, UrlModel urlModel2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.horizontalCover = urlModel;
        this.yCover = urlModel2;
    }
}
