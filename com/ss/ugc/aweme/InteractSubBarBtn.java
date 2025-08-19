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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class InteractSubBarBtn extends Message<InteractSubBarBtn, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String extra;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String text;
    public static final Parcelable.Creator<InteractSubBarBtn> CREATOR = new C445510HSg(InteractSubBarBtn.class);
    public static final ProtoAdapter<InteractSubBarBtn> ADAPTER = new ProtoAdapter_InteractSubBarBtn();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.text);
        parcel.writeString(this.extra);
    }

    public static final class ProtoAdapter_InteractSubBarBtn extends ProtoAdapter<InteractSubBarBtn> {
        public ProtoAdapter_InteractSubBarBtn() {
            super(FieldEncoding.LENGTH_DELIMITED, InteractSubBarBtn.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(InteractSubBarBtn interactSubBarBtn) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, interactSubBarBtn.text) + protoAdapter.encodedSizeWithTag(2, interactSubBarBtn.extra) + interactSubBarBtn.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public InteractSubBarBtn decode(ProtoReader protoReader) {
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
                            builder.extra(ProtoAdapter.STRING.decode(protoReader));
                        }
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
        public void encode(ProtoWriter protoWriter, InteractSubBarBtn interactSubBarBtn) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, interactSubBarBtn.text);
            protoAdapter.encodeWithTag(protoWriter, 2, interactSubBarBtn.extra);
            protoWriter.writeBytes(interactSubBarBtn.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<InteractSubBarBtn, Builder> {
        public String extra;
        public String text;

        @Override // com.squareup.wire.Message.Builder
        public InteractSubBarBtn build() {
            return new InteractSubBarBtn(this.text, this.extra, buildUnknownFields());
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder text(String str) {
            this.text = str;
            return this;
        }
    }

    public InteractSubBarBtn() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.text = this.text;
        builder.extra = this.extra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.text, this.extra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.replace(0, 2, "InteractSubBarBtn{");
        sb.append('}');
        return sb.toString();
    }

    public InteractSubBarBtn(Parcel parcel) {
        super(parcel);
        this.text = parcel.readString();
        this.extra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InteractSubBarBtn)) {
            return false;
        }
        InteractSubBarBtn interactSubBarBtn = (InteractSubBarBtn) obj;
        if (unknownFields().equals(interactSubBarBtn.unknownFields()) && Internal.equals(this.text, interactSubBarBtn.text) && Internal.equals(this.extra, interactSubBarBtn.extra)) {
            return true;
        }
        return false;
    }

    public InteractSubBarBtn(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public InteractSubBarBtn(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.extra = str2;
    }
}
