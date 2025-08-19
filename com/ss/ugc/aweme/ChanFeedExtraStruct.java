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
public final class ChanFeedExtraStruct extends Message<ChanFeedExtraStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("sort")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String sort;
    public static final Parcelable.Creator<ChanFeedExtraStruct> CREATOR = new C445510HSg(ChanFeedExtraStruct.class);
    public static final ProtoAdapter<ChanFeedExtraStruct> ADAPTER = new ProtoAdapter_ChanFeedExtraStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.sort);
    }

    public static final class ProtoAdapter_ChanFeedExtraStruct extends ProtoAdapter<ChanFeedExtraStruct> {
        public ProtoAdapter_ChanFeedExtraStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ChanFeedExtraStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ChanFeedExtraStruct chanFeedExtraStruct) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, chanFeedExtraStruct.sort) + chanFeedExtraStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ChanFeedExtraStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.sort(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ChanFeedExtraStruct chanFeedExtraStruct) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, chanFeedExtraStruct.sort);
            protoWriter.writeBytes(chanFeedExtraStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ChanFeedExtraStruct, Builder> {
        public String sort;

        @Override // com.squareup.wire.Message.Builder
        public ChanFeedExtraStruct build() {
            return new ChanFeedExtraStruct(this.sort, buildUnknownFields());
        }

        public Builder sort(String str) {
            this.sort = str;
            return this;
        }
    }

    public ChanFeedExtraStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.sort);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.sort = this.sort;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.sort != null) {
            sb.append(", sort=");
            sb.append(this.sort);
        }
        sb.replace(0, 2, "ChanFeedExtraStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ChanFeedExtraStruct(String str) {
        this(str, ByteString.EMPTY);
    }

    public ChanFeedExtraStruct(Parcel parcel) {
        super(parcel);
        this.sort = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChanFeedExtraStruct)) {
            return false;
        }
        ChanFeedExtraStruct chanFeedExtraStruct = (ChanFeedExtraStruct) obj;
        if (unknownFields().equals(chanFeedExtraStruct.unknownFields()) && Internal.equals(this.sort, chanFeedExtraStruct.sort)) {
            return true;
        }
        return false;
    }

    public ChanFeedExtraStruct(String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.sort = str;
    }
}
