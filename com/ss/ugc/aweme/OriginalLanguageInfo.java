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
public final class OriginalLanguageInfo extends Message<OriginalLanguageInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("can_translate_realtime")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean canTranslateRealtime;

    @SerializedName("lang")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String lang;

    @SerializedName("language_code")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String languageCode;

    @SerializedName("language_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int languageId;
    public static final Parcelable.Creator<OriginalLanguageInfo> CREATOR = new C445510HSg(OriginalLanguageInfo.class);
    public static final ProtoAdapter<OriginalLanguageInfo> ADAPTER = new ProtoAdapter_OriginalLanguageInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.canTranslateRealtime ? (byte) 1 : (byte) 0);
        parcel.writeString(this.languageCode);
        parcel.writeInt(this.languageId);
        parcel.writeString(this.lang);
    }

    public static final class ProtoAdapter_OriginalLanguageInfo extends ProtoAdapter<OriginalLanguageInfo> {
        public ProtoAdapter_OriginalLanguageInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, OriginalLanguageInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(OriginalLanguageInfo originalLanguageInfo) {
            int iEncodedSizeWithTag = ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(originalLanguageInfo.canTranslateRealtime));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, originalLanguageInfo.languageCode) + ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(originalLanguageInfo.languageId)) + protoAdapter.encodedSizeWithTag(4, originalLanguageInfo.lang) + originalLanguageInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public OriginalLanguageInfo decode(ProtoReader protoReader) {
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
                                    builder.lang(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.language_id(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.language_code(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.can_translate_realtime(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, OriginalLanguageInfo originalLanguageInfo) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(originalLanguageInfo.canTranslateRealtime));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, originalLanguageInfo.languageCode);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(originalLanguageInfo.languageId));
            protoAdapter.encodeWithTag(protoWriter, 4, originalLanguageInfo.lang);
            protoWriter.writeBytes(originalLanguageInfo.unknownFields());
        }
    }

    public OriginalLanguageInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<OriginalLanguageInfo, Builder> {
        public boolean can_translate_realtime;
        public String lang;
        public String language_code;
        public int language_id;

        @Override // com.squareup.wire.Message.Builder
        public OriginalLanguageInfo build() {
            return new OriginalLanguageInfo(Boolean.valueOf(this.can_translate_realtime), this.language_code, Integer.valueOf(this.language_id), this.lang, buildUnknownFields());
        }

        public Builder lang(String str) {
            this.lang = str;
            return this;
        }

        public Builder language_code(String str) {
            this.language_code = str;
            return this;
        }

        public Builder can_translate_realtime(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.can_translate_realtime = bool.booleanValue();
            return this;
        }

        public Builder language_id(Integer num) {
            if (num == null) {
                return this;
            }
            this.language_id = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.can_translate_realtime = this.canTranslateRealtime;
        builder.language_code = this.languageCode;
        builder.language_id = this.languageId;
        builder.lang = this.lang;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.canTranslateRealtime), this.languageCode, Integer.valueOf(this.languageId), this.lang);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", can_translate_realtime=");
        sb.append(this.canTranslateRealtime);
        if (this.languageCode != null) {
            sb.append(", language_code=");
            sb.append(this.languageCode);
        }
        sb.append(", language_id=");
        sb.append(this.languageId);
        if (this.lang != null) {
            sb.append(", lang=");
            sb.append(this.lang);
        }
        sb.replace(0, 2, "OriginalLanguageInfo{");
        sb.append('}');
        return sb.toString();
    }

    public OriginalLanguageInfo(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.canTranslateRealtime = z;
        this.languageCode = parcel.readString();
        this.languageId = parcel.readInt();
        this.lang = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OriginalLanguageInfo)) {
            return false;
        }
        OriginalLanguageInfo originalLanguageInfo = (OriginalLanguageInfo) obj;
        if (unknownFields().equals(originalLanguageInfo.unknownFields()) && Internal.equals(Boolean.valueOf(this.canTranslateRealtime), Boolean.valueOf(originalLanguageInfo.canTranslateRealtime)) && Internal.equals(this.languageCode, originalLanguageInfo.languageCode) && Internal.equals(Integer.valueOf(this.languageId), Integer.valueOf(originalLanguageInfo.languageId)) && Internal.equals(this.lang, originalLanguageInfo.lang)) {
            return true;
        }
        return false;
    }

    public OriginalLanguageInfo(Boolean bool, String str, Integer num, String str2) {
        this(bool, str, num, str2, ByteString.EMPTY);
    }

    public OriginalLanguageInfo(Boolean bool, String str, Integer num, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.canTranslateRealtime = bool.booleanValue();
        this.languageCode = str;
        this.languageId = num.intValue();
        this.lang = str2;
    }
}
