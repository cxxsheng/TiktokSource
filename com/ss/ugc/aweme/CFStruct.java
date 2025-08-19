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
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class CFStruct extends Message<CFStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("cf")
    @WireField(adapter = "com.ss.android.ugc.aweme.feed.model.Aweme#ADAPTER", tag = 1)
    public Aweme cf;
    public static final Parcelable.Creator<CFStruct> CREATOR = new C445510HSg(CFStruct.class);
    public static final ProtoAdapter<CFStruct> ADAPTER = new ProtoAdapter_CFStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.cf, i);
    }

    public static final class ProtoAdapter_CFStruct extends ProtoAdapter<CFStruct> {
        public ProtoAdapter_CFStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, CFStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CFStruct cFStruct) {
            return Aweme.ADAPTER.encodedSizeWithTag(1, cFStruct.cf) + cFStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CFStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.cf(Aweme.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CFStruct cFStruct) {
            Aweme.ADAPTER.encodeWithTag(protoWriter, 1, cFStruct.cf);
            protoWriter.writeBytes(cFStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<CFStruct, Builder> {
        public Aweme cf;

        @Override // com.squareup.wire.Message.Builder
        public CFStruct build() {
            return new CFStruct(this.cf, buildUnknownFields());
        }

        public Builder cf(Aweme aweme) {
            this.cf = aweme;
            return this;
        }
    }

    public CFStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.cf);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cf = this.cf;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.cf != null) {
            sb.append(", cf=");
            sb.append(this.cf);
        }
        sb.replace(0, 2, "CFStruct{");
        sb.append('}');
        return sb.toString();
    }

    public CFStruct(Aweme aweme) {
        this(aweme, ByteString.EMPTY);
    }

    public CFStruct(Parcel parcel) {
        super(parcel);
        this.cf = (Aweme) parcel.readParcelable(Aweme.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CFStruct)) {
            return false;
        }
        CFStruct cFStruct = (CFStruct) obj;
        if (unknownFields().equals(cFStruct.unknownFields()) && Internal.equals(this.cf, cFStruct.cf)) {
            return true;
        }
        return false;
    }

    public CFStruct(Aweme aweme, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cf = aweme;
    }
}
