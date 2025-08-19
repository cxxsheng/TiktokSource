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
public final class RelatedRecom extends Message<RelatedRecom, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("bar_eject")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int barEject;

    @SerializedName("related_bar")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean relatedBar;

    @SerializedName("related_info")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String relatedInfo;

    @SerializedName("related_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String relatedText;
    public static final Parcelable.Creator<RelatedRecom> CREATOR = new C445510HSg(RelatedRecom.class);
    public static final ProtoAdapter<RelatedRecom> ADAPTER = new ProtoAdapter_RelatedRecom();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.relatedBar ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.barEject);
        parcel.writeString(this.relatedText);
        parcel.writeString(this.relatedInfo);
    }

    public static final class ProtoAdapter_RelatedRecom extends ProtoAdapter<RelatedRecom> {
        public ProtoAdapter_RelatedRecom() {
            super(FieldEncoding.LENGTH_DELIMITED, RelatedRecom.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RelatedRecom relatedRecom) {
            int iEncodedSizeWithTag = ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(relatedRecom.relatedBar)) + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(relatedRecom.barEject));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, relatedRecom.relatedText) + protoAdapter.encodedSizeWithTag(4, relatedRecom.relatedInfo) + relatedRecom.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RelatedRecom decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.related_info(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.related_text(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.bar_eject(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.related_bar(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, RelatedRecom relatedRecom) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(relatedRecom.relatedBar));
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(relatedRecom.barEject));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 3, relatedRecom.relatedText);
            protoAdapter.encodeWithTag(protoWriter, 4, relatedRecom.relatedInfo);
            protoWriter.writeBytes(relatedRecom.unknownFields());
        }
    }

    public RelatedRecom() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<RelatedRecom, Builder> {
        public int bar_eject;
        public boolean related_bar;
        public String related_info;
        public String related_text;

        @Override // com.squareup.wire.Message.Builder
        public RelatedRecom build() {
            return new RelatedRecom(Boolean.valueOf(this.related_bar), Integer.valueOf(this.bar_eject), this.related_text, this.related_info, buildUnknownFields());
        }

        public Builder related_info(String str) {
            this.related_info = str;
            return this;
        }

        public Builder related_text(String str) {
            this.related_text = str;
            return this;
        }

        public Builder bar_eject(Integer num) {
            if (num == null) {
                return this;
            }
            this.bar_eject = num.intValue();
            return this;
        }

        public Builder related_bar(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.related_bar = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.related_bar = this.relatedBar;
        builder.bar_eject = this.barEject;
        builder.related_text = this.relatedText;
        builder.related_info = this.relatedInfo;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.relatedBar), Integer.valueOf(this.barEject), this.relatedText, this.relatedInfo);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", related_bar=");
        sb.append(this.relatedBar);
        sb.append(", bar_eject=");
        sb.append(this.barEject);
        if (this.relatedText != null) {
            sb.append(", related_text=");
            sb.append(this.relatedText);
        }
        if (this.relatedInfo != null) {
            sb.append(", related_info=");
            sb.append(this.relatedInfo);
        }
        sb.replace(0, 2, "RelatedRecom{");
        sb.append('}');
        return sb.toString();
    }

    public RelatedRecom(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.relatedBar = z;
        this.barEject = parcel.readInt();
        this.relatedText = parcel.readString();
        this.relatedInfo = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RelatedRecom)) {
            return false;
        }
        RelatedRecom relatedRecom = (RelatedRecom) obj;
        if (unknownFields().equals(relatedRecom.unknownFields()) && Internal.equals(Boolean.valueOf(this.relatedBar), Boolean.valueOf(relatedRecom.relatedBar)) && Internal.equals(Integer.valueOf(this.barEject), Integer.valueOf(relatedRecom.barEject)) && Internal.equals(this.relatedText, relatedRecom.relatedText) && Internal.equals(this.relatedInfo, relatedRecom.relatedInfo)) {
            return true;
        }
        return false;
    }

    public RelatedRecom(Boolean bool, Integer num, String str, String str2) {
        this(bool, num, str, str2, ByteString.EMPTY);
    }

    public RelatedRecom(Boolean bool, Integer num, String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.relatedBar = bool.booleanValue();
        this.barEject = num.intValue();
        this.relatedText = str;
        this.relatedInfo = str2;
    }
}
