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
public final class DouyinPCHighlight extends Message<DouyinPCHighlight, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("first_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String firstText;

    @SerializedName("version")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String version;
    public static final Parcelable.Creator<DouyinPCHighlight> CREATOR = new C445510HSg(DouyinPCHighlight.class);
    public static final ProtoAdapter<DouyinPCHighlight> ADAPTER = new ProtoAdapter_DouyinPCHighlight();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.version);
        parcel.writeString(this.firstText);
    }

    public static final class ProtoAdapter_DouyinPCHighlight extends ProtoAdapter<DouyinPCHighlight> {
        public ProtoAdapter_DouyinPCHighlight() {
            super(FieldEncoding.LENGTH_DELIMITED, DouyinPCHighlight.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DouyinPCHighlight douyinPCHighlight) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, douyinPCHighlight.version) + protoAdapter.encodedSizeWithTag(2, douyinPCHighlight.firstText) + douyinPCHighlight.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DouyinPCHighlight decode(ProtoReader protoReader) {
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
                            builder.first_text(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.version(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DouyinPCHighlight douyinPCHighlight) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, douyinPCHighlight.version);
            protoAdapter.encodeWithTag(protoWriter, 2, douyinPCHighlight.firstText);
            protoWriter.writeBytes(douyinPCHighlight.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<DouyinPCHighlight, Builder> {
        public String first_text;
        public String version;

        @Override // com.squareup.wire.Message.Builder
        public DouyinPCHighlight build() {
            return new DouyinPCHighlight(this.version, this.first_text, buildUnknownFields());
        }

        public Builder first_text(String str) {
            this.first_text = str;
            return this;
        }

        public Builder version(String str) {
            this.version = str;
            return this;
        }
    }

    public DouyinPCHighlight() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.version = this.version;
        builder.first_text = this.firstText;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.version, this.firstText);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.version != null) {
            sb.append(", version=");
            sb.append(this.version);
        }
        if (this.firstText != null) {
            sb.append(", first_text=");
            sb.append(this.firstText);
        }
        sb.replace(0, 2, "DouyinPCHighlight{");
        sb.append('}');
        return sb.toString();
    }

    public DouyinPCHighlight(Parcel parcel) {
        super(parcel);
        this.version = parcel.readString();
        this.firstText = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DouyinPCHighlight)) {
            return false;
        }
        DouyinPCHighlight douyinPCHighlight = (DouyinPCHighlight) obj;
        if (unknownFields().equals(douyinPCHighlight.unknownFields()) && Internal.equals(this.version, douyinPCHighlight.version) && Internal.equals(this.firstText, douyinPCHighlight.firstText)) {
            return true;
        }
        return false;
    }

    public DouyinPCHighlight(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public DouyinPCHighlight(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.version = str;
        this.firstText = str2;
    }
}
