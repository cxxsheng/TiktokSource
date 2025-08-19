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
public final class InteractSubBarContent extends Message<InteractSubBarContent, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String text;
    public static final Parcelable.Creator<InteractSubBarContent> CREATOR = new C445510HSg(InteractSubBarContent.class);
    public static final ProtoAdapter<InteractSubBarContent> ADAPTER = new ProtoAdapter_InteractSubBarContent();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.text);
    }

    public static final class ProtoAdapter_InteractSubBarContent extends ProtoAdapter<InteractSubBarContent> {
        public ProtoAdapter_InteractSubBarContent() {
            super(FieldEncoding.LENGTH_DELIMITED, InteractSubBarContent.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(InteractSubBarContent interactSubBarContent) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, interactSubBarContent.text) + interactSubBarContent.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public InteractSubBarContent decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.text(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, InteractSubBarContent interactSubBarContent) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, interactSubBarContent.text);
            protoWriter.writeBytes(interactSubBarContent.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<InteractSubBarContent, Builder> {
        public String text;

        @Override // com.squareup.wire.Message.Builder
        public InteractSubBarContent build() {
            return new InteractSubBarContent(this.text, buildUnknownFields());
        }

        public Builder text(String str) {
            this.text = str;
            return this;
        }
    }

    public InteractSubBarContent() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.text);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.text = this.text;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        sb.replace(0, 2, "InteractSubBarContent{");
        sb.append('}');
        return sb.toString();
    }

    public InteractSubBarContent(String str) {
        this(str, ByteString.EMPTY);
    }

    public InteractSubBarContent(Parcel parcel) {
        super(parcel);
        this.text = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InteractSubBarContent)) {
            return false;
        }
        InteractSubBarContent interactSubBarContent = (InteractSubBarContent) obj;
        if (unknownFields().equals(interactSubBarContent.unknownFields()) && Internal.equals(this.text, interactSubBarContent.text)) {
            return true;
        }
        return false;
    }

    public InteractSubBarContent(String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
    }
}
