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
public final class LVideoPreviewConfig extends Message<LVideoPreviewConfig, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("backgroud_cover")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 3)
    public UrlModel backgroudCover;

    @SerializedName("down_cover")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 2)
    public UrlModel downCover;

    @SerializedName("up_cover")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 1)
    public UrlModel upCover;
    public static final Parcelable.Creator<LVideoPreviewConfig> CREATOR = new C445510HSg(LVideoPreviewConfig.class);
    public static final ProtoAdapter<LVideoPreviewConfig> ADAPTER = new ProtoAdapter_LVideoPreviewConfig();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.upCover, i);
        parcel.writeParcelable(this.downCover, i);
        parcel.writeParcelable(this.backgroudCover, i);
    }

    public static final class ProtoAdapter_LVideoPreviewConfig extends ProtoAdapter<LVideoPreviewConfig> {
        public ProtoAdapter_LVideoPreviewConfig() {
            super(FieldEncoding.LENGTH_DELIMITED, LVideoPreviewConfig.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LVideoPreviewConfig lVideoPreviewConfig) {
            ProtoAdapter<UrlModel> protoAdapter = UrlModel.ADAPTER;
            return protoAdapter.encodedSizeWithTag(1, lVideoPreviewConfig.upCover) + protoAdapter.encodedSizeWithTag(2, lVideoPreviewConfig.downCover) + protoAdapter.encodedSizeWithTag(3, lVideoPreviewConfig.backgroudCover) + lVideoPreviewConfig.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LVideoPreviewConfig decode(ProtoReader protoReader) {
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
                                builder.backgroud_cover(UrlModel.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.down_cover(UrlModel.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.up_cover(UrlModel.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LVideoPreviewConfig lVideoPreviewConfig) {
            ProtoAdapter<UrlModel> protoAdapter = UrlModel.ADAPTER;
            protoAdapter.encodeWithTag(protoWriter, 1, lVideoPreviewConfig.upCover);
            protoAdapter.encodeWithTag(protoWriter, 2, lVideoPreviewConfig.downCover);
            protoAdapter.encodeWithTag(protoWriter, 3, lVideoPreviewConfig.backgroudCover);
            protoWriter.writeBytes(lVideoPreviewConfig.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<LVideoPreviewConfig, Builder> {
        public UrlModel backgroud_cover;
        public UrlModel down_cover;
        public UrlModel up_cover;

        @Override // com.squareup.wire.Message.Builder
        public LVideoPreviewConfig build() {
            return new LVideoPreviewConfig(this.up_cover, this.down_cover, this.backgroud_cover, buildUnknownFields());
        }

        public Builder backgroud_cover(UrlModel urlModel) {
            this.backgroud_cover = urlModel;
            return this;
        }

        public Builder down_cover(UrlModel urlModel) {
            this.down_cover = urlModel;
            return this;
        }

        public Builder up_cover(UrlModel urlModel) {
            this.up_cover = urlModel;
            return this;
        }
    }

    public LVideoPreviewConfig() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.up_cover = this.upCover;
        builder.down_cover = this.downCover;
        builder.backgroud_cover = this.backgroudCover;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.upCover, this.downCover, this.backgroudCover);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.upCover != null) {
            sb.append(", up_cover=");
            sb.append(this.upCover);
        }
        if (this.downCover != null) {
            sb.append(", down_cover=");
            sb.append(this.downCover);
        }
        if (this.backgroudCover != null) {
            sb.append(", backgroud_cover=");
            sb.append(this.backgroudCover);
        }
        sb.replace(0, 2, "LVideoPreviewConfig{");
        sb.append('}');
        return sb.toString();
    }

    public LVideoPreviewConfig(Parcel parcel) {
        super(parcel);
        this.upCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.downCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.backgroudCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LVideoPreviewConfig)) {
            return false;
        }
        LVideoPreviewConfig lVideoPreviewConfig = (LVideoPreviewConfig) obj;
        if (unknownFields().equals(lVideoPreviewConfig.unknownFields()) && Internal.equals(this.upCover, lVideoPreviewConfig.upCover) && Internal.equals(this.downCover, lVideoPreviewConfig.downCover) && Internal.equals(this.backgroudCover, lVideoPreviewConfig.backgroudCover)) {
            return true;
        }
        return false;
    }

    public LVideoPreviewConfig(UrlModel urlModel, UrlModel urlModel2, UrlModel urlModel3) {
        this(urlModel, urlModel2, urlModel3, ByteString.EMPTY);
    }

    public LVideoPreviewConfig(UrlModel urlModel, UrlModel urlModel2, UrlModel urlModel3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.upCover = urlModel;
        this.downCover = urlModel2;
        this.backgroudCover = urlModel3;
    }
}
