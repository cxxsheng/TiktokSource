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
public final class LVideoCoverStruct extends Message<LVideoCoverStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("cover")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", label = WireField.Label.REQUIRED, tag = 1)
    public UrlModel cover;

    @SerializedName("style")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public long style;
    public static final Parcelable.Creator<LVideoCoverStruct> CREATOR = new C445510HSg(LVideoCoverStruct.class);
    public static final ProtoAdapter<LVideoCoverStruct> ADAPTER = new ProtoAdapter_LVideoCoverStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.cover, i);
        parcel.writeLong(this.style);
    }

    public static final class ProtoAdapter_LVideoCoverStruct extends ProtoAdapter<LVideoCoverStruct> {
        public ProtoAdapter_LVideoCoverStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, LVideoCoverStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LVideoCoverStruct lVideoCoverStruct) {
            return UrlModel.ADAPTER.encodedSizeWithTag(1, lVideoCoverStruct.cover) + ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(lVideoCoverStruct.style)) + lVideoCoverStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LVideoCoverStruct decode(ProtoReader protoReader) {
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
                            builder.style(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.cover(UrlModel.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LVideoCoverStruct lVideoCoverStruct) {
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 1, lVideoCoverStruct.cover);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(lVideoCoverStruct.style));
            protoWriter.writeBytes(lVideoCoverStruct.unknownFields());
        }
    }

    public LVideoCoverStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LVideoCoverStruct, Builder> {
        public UrlModel cover;
        public long style;

        @Override // com.squareup.wire.Message.Builder
        public LVideoCoverStruct build() {
            return new LVideoCoverStruct(this.cover, Long.valueOf(this.style), buildUnknownFields());
        }

        public Builder cover(UrlModel urlModel) {
            this.cover = urlModel;
            return this;
        }

        public Builder style(Long l) {
            if (l == null) {
                return this;
            }
            this.style = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cover = this.cover;
        builder.style = this.style;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.cover, Long.valueOf(this.style));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.cover != null) {
            sb.append(", cover=");
            sb.append(this.cover);
        }
        sb.append(", style=");
        sb.append(this.style);
        sb.replace(0, 2, "LVideoCoverStruct{");
        sb.append('}');
        return sb.toString();
    }

    public LVideoCoverStruct(Parcel parcel) {
        super(parcel);
        this.cover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.style = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LVideoCoverStruct)) {
            return false;
        }
        LVideoCoverStruct lVideoCoverStruct = (LVideoCoverStruct) obj;
        if (unknownFields().equals(lVideoCoverStruct.unknownFields()) && Internal.equals(this.cover, lVideoCoverStruct.cover) && Internal.equals(Long.valueOf(this.style), Long.valueOf(lVideoCoverStruct.style))) {
            return true;
        }
        return false;
    }

    public LVideoCoverStruct(UrlModel urlModel, Long l) {
        this(urlModel, l, ByteString.EMPTY);
    }

    public LVideoCoverStruct(UrlModel urlModel, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cover = urlModel;
        this.style = l.longValue();
    }
}
