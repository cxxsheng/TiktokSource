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
public final class TrendsMusicInfo extends Message<TrendsMusicInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("cover_medium")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 1)
    public UrlModel coverMedium;
    public static final Parcelable.Creator<TrendsMusicInfo> CREATOR = new C445510HSg(TrendsMusicInfo.class);
    public static final ProtoAdapter<TrendsMusicInfo> ADAPTER = new ProtoAdapter_TrendsMusicInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.coverMedium, i);
    }

    public static final class ProtoAdapter_TrendsMusicInfo extends ProtoAdapter<TrendsMusicInfo> {
        public ProtoAdapter_TrendsMusicInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, TrendsMusicInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(TrendsMusicInfo trendsMusicInfo) {
            return UrlModel.ADAPTER.encodedSizeWithTag(1, trendsMusicInfo.coverMedium) + trendsMusicInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public TrendsMusicInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.cover_medium(UrlModel.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, TrendsMusicInfo trendsMusicInfo) {
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 1, trendsMusicInfo.coverMedium);
            protoWriter.writeBytes(trendsMusicInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<TrendsMusicInfo, Builder> {
        public UrlModel cover_medium;

        @Override // com.squareup.wire.Message.Builder
        public TrendsMusicInfo build() {
            return new TrendsMusicInfo(this.cover_medium, buildUnknownFields());
        }

        public Builder cover_medium(UrlModel urlModel) {
            this.cover_medium = urlModel;
            return this;
        }
    }

    public TrendsMusicInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.coverMedium);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cover_medium = this.coverMedium;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.coverMedium != null) {
            sb.append(", cover_medium=");
            sb.append(this.coverMedium);
        }
        sb.replace(0, 2, "TrendsMusicInfo{");
        sb.append('}');
        return sb.toString();
    }

    public TrendsMusicInfo(UrlModel urlModel) {
        this(urlModel, ByteString.EMPTY);
    }

    public TrendsMusicInfo(Parcel parcel) {
        super(parcel);
        this.coverMedium = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TrendsMusicInfo)) {
            return false;
        }
        TrendsMusicInfo trendsMusicInfo = (TrendsMusicInfo) obj;
        if (unknownFields().equals(trendsMusicInfo.unknownFields()) && Internal.equals(this.coverMedium, trendsMusicInfo.coverMedium)) {
            return true;
        }
        return false;
    }

    public TrendsMusicInfo(UrlModel urlModel, ByteString byteString) {
        super(ADAPTER, byteString);
        this.coverMedium = urlModel;
    }
}
