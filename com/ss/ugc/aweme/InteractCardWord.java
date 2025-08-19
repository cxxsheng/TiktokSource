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
public final class InteractCardWord extends Message<InteractCardWord, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String extra;

    @SerializedName("rec_extra")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String recExtra;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String text;
    public static final Parcelable.Creator<InteractCardWord> CREATOR = new C445510HSg(InteractCardWord.class);
    public static final ProtoAdapter<InteractCardWord> ADAPTER = new ProtoAdapter_InteractCardWord();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.text);
        parcel.writeString(this.extra);
        parcel.writeString(this.recExtra);
    }

    public static final class ProtoAdapter_InteractCardWord extends ProtoAdapter<InteractCardWord> {
        public ProtoAdapter_InteractCardWord() {
            super(FieldEncoding.LENGTH_DELIMITED, InteractCardWord.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(InteractCardWord interactCardWord) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, interactCardWord.text) + protoAdapter.encodedSizeWithTag(2, interactCardWord.extra) + protoAdapter.encodedSizeWithTag(3, interactCardWord.recExtra) + interactCardWord.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public InteractCardWord decode(ProtoReader protoReader) {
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
                                builder.rec_extra(ProtoAdapter.STRING.decode(protoReader));
                            }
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
        public void encode(ProtoWriter protoWriter, InteractCardWord interactCardWord) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, interactCardWord.text);
            protoAdapter.encodeWithTag(protoWriter, 2, interactCardWord.extra);
            protoAdapter.encodeWithTag(protoWriter, 3, interactCardWord.recExtra);
            protoWriter.writeBytes(interactCardWord.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<InteractCardWord, Builder> {
        public String extra;
        public String rec_extra;
        public String text;

        @Override // com.squareup.wire.Message.Builder
        public InteractCardWord build() {
            return new InteractCardWord(this.text, this.extra, this.rec_extra, buildUnknownFields());
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder rec_extra(String str) {
            this.rec_extra = str;
            return this;
        }

        public Builder text(String str) {
            this.text = str;
            return this;
        }
    }

    public InteractCardWord() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.text = this.text;
        builder.extra = this.extra;
        builder.rec_extra = this.recExtra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.text, this.extra, this.recExtra);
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
        if (this.recExtra != null) {
            sb.append(", rec_extra=");
            sb.append(this.recExtra);
        }
        sb.replace(0, 2, "InteractCardWord{");
        sb.append('}');
        return sb.toString();
    }

    public InteractCardWord(Parcel parcel) {
        super(parcel);
        this.text = parcel.readString();
        this.extra = parcel.readString();
        this.recExtra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InteractCardWord)) {
            return false;
        }
        InteractCardWord interactCardWord = (InteractCardWord) obj;
        if (unknownFields().equals(interactCardWord.unknownFields()) && Internal.equals(this.text, interactCardWord.text) && Internal.equals(this.extra, interactCardWord.extra) && Internal.equals(this.recExtra, interactCardWord.recExtra)) {
            return true;
        }
        return false;
    }

    public InteractCardWord(String str, String str2, String str3) {
        this(str, str2, str3, ByteString.EMPTY);
    }

    public InteractCardWord(String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.extra = str2;
        this.recExtra = str3;
    }
}
