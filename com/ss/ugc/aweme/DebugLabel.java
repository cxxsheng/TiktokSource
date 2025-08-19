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
public final class DebugLabel extends Message<DebugLabel, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("debug_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String debugText;
    public static final Parcelable.Creator<DebugLabel> CREATOR = new C445510HSg(DebugLabel.class);
    public static final ProtoAdapter<DebugLabel> ADAPTER = new ProtoAdapter_DebugLabel();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.debugText);
    }

    public static final class ProtoAdapter_DebugLabel extends ProtoAdapter<DebugLabel> {
        public ProtoAdapter_DebugLabel() {
            super(FieldEncoding.LENGTH_DELIMITED, DebugLabel.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DebugLabel debugLabel) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, debugLabel.debugText) + debugLabel.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DebugLabel decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.debug_text(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DebugLabel debugLabel) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, debugLabel.debugText);
            protoWriter.writeBytes(debugLabel.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<DebugLabel, Builder> {
        public String debug_text;

        @Override // com.squareup.wire.Message.Builder
        public DebugLabel build() {
            return new DebugLabel(this.debug_text, buildUnknownFields());
        }

        public Builder debug_text(String str) {
            this.debug_text = str;
            return this;
        }
    }

    public DebugLabel() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.debugText);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.debug_text = this.debugText;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.debugText != null) {
            sb.append(", debug_text=");
            sb.append(this.debugText);
        }
        sb.replace(0, 2, "DebugLabel{");
        sb.append('}');
        return sb.toString();
    }

    public DebugLabel(String str) {
        this(str, ByteString.EMPTY);
    }

    public DebugLabel(Parcel parcel) {
        super(parcel);
        this.debugText = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DebugLabel)) {
            return false;
        }
        DebugLabel debugLabel = (DebugLabel) obj;
        if (unknownFields().equals(debugLabel.unknownFields()) && Internal.equals(this.debugText, debugLabel.debugText)) {
            return true;
        }
        return false;
    }

    public DebugLabel(String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.debugText = str;
    }
}
