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

/* loaded from: classes49.dex */
public final class EpisodeTitle extends Message<EpisodeTitle, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("cover_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String coverTitle;

    @SerializedName("cover_title_left")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String coverTitleLeft;

    @SerializedName("cover_title_right")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public String coverTitleRight;

    @SerializedName("derived_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String derivedType;

    @SerializedName("full_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String fullTitle;

    @SerializedName("horizon_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public String horizonTitle;

    @SerializedName("raw_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String rawTitle;

    @SerializedName("seq_and_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String seqAndType;

    @SerializedName("seq_only")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String seqOnly;

    @SerializedName("suffix")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String suffix;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String title;
    public static final Parcelable.Creator<EpisodeTitle> CREATOR = new C445510HSg(EpisodeTitle.class);
    public static final ProtoAdapter<EpisodeTitle> ADAPTER = new ProtoAdapter_EpisodeTitle();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.seqOnly);
        parcel.writeString(this.seqAndType);
        parcel.writeString(this.fullTitle);
        parcel.writeString(this.coverTitle);
        parcel.writeString(this.title);
        parcel.writeString(this.derivedType);
        parcel.writeString(this.suffix);
        parcel.writeString(this.rawTitle);
        parcel.writeString(this.coverTitleLeft);
        parcel.writeString(this.coverTitleRight);
        parcel.writeString(this.horizonTitle);
    }

    public static final class ProtoAdapter_EpisodeTitle extends ProtoAdapter<EpisodeTitle> {
        public ProtoAdapter_EpisodeTitle() {
            super(FieldEncoding.LENGTH_DELIMITED, EpisodeTitle.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EpisodeTitle episodeTitle) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, episodeTitle.seqOnly) + protoAdapter.encodedSizeWithTag(2, episodeTitle.seqAndType) + protoAdapter.encodedSizeWithTag(3, episodeTitle.fullTitle) + protoAdapter.encodedSizeWithTag(4, episodeTitle.coverTitle) + protoAdapter.encodedSizeWithTag(5, episodeTitle.title) + protoAdapter.encodedSizeWithTag(6, episodeTitle.derivedType) + protoAdapter.encodedSizeWithTag(7, episodeTitle.suffix) + protoAdapter.encodedSizeWithTag(8, episodeTitle.rawTitle) + protoAdapter.encodedSizeWithTag(9, episodeTitle.coverTitleLeft) + protoAdapter.encodedSizeWithTag(10, episodeTitle.coverTitleRight) + protoAdapter.encodedSizeWithTag(11, episodeTitle.horizonTitle) + episodeTitle.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EpisodeTitle decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.seq_only(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.seq_and_type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.full_title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.cover_title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.derived_type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.suffix(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.raw_title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.cover_title_left(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 10:
                            builder.cover_title_right(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 11:
                            builder.horizon_title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, EpisodeTitle episodeTitle) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, episodeTitle.seqOnly);
            protoAdapter.encodeWithTag(protoWriter, 2, episodeTitle.seqAndType);
            protoAdapter.encodeWithTag(protoWriter, 3, episodeTitle.fullTitle);
            protoAdapter.encodeWithTag(protoWriter, 4, episodeTitle.coverTitle);
            protoAdapter.encodeWithTag(protoWriter, 5, episodeTitle.title);
            protoAdapter.encodeWithTag(protoWriter, 6, episodeTitle.derivedType);
            protoAdapter.encodeWithTag(protoWriter, 7, episodeTitle.suffix);
            protoAdapter.encodeWithTag(protoWriter, 8, episodeTitle.rawTitle);
            protoAdapter.encodeWithTag(protoWriter, 9, episodeTitle.coverTitleLeft);
            protoAdapter.encodeWithTag(protoWriter, 10, episodeTitle.coverTitleRight);
            protoAdapter.encodeWithTag(protoWriter, 11, episodeTitle.horizonTitle);
            protoWriter.writeBytes(episodeTitle.unknownFields());
        }
    }

    public EpisodeTitle() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<EpisodeTitle, Builder> {
        public String cover_title;
        public String cover_title_left;
        public String cover_title_right;
        public String derived_type;
        public String full_title;
        public String horizon_title;
        public String raw_title;
        public String seq_and_type;
        public String seq_only;
        public String suffix;
        public String title;

        @Override // com.squareup.wire.Message.Builder
        public EpisodeTitle build() {
            return new EpisodeTitle(this.seq_only, this.seq_and_type, this.full_title, this.cover_title, this.title, this.derived_type, this.suffix, this.raw_title, this.cover_title_left, this.cover_title_right, this.horizon_title, buildUnknownFields());
        }

        public Builder cover_title(String str) {
            this.cover_title = str;
            return this;
        }

        public Builder cover_title_left(String str) {
            this.cover_title_left = str;
            return this;
        }

        public Builder cover_title_right(String str) {
            this.cover_title_right = str;
            return this;
        }

        public Builder derived_type(String str) {
            this.derived_type = str;
            return this;
        }

        public Builder full_title(String str) {
            this.full_title = str;
            return this;
        }

        public Builder horizon_title(String str) {
            this.horizon_title = str;
            return this;
        }

        public Builder raw_title(String str) {
            this.raw_title = str;
            return this;
        }

        public Builder seq_and_type(String str) {
            this.seq_and_type = str;
            return this;
        }

        public Builder seq_only(String str) {
            this.seq_only = str;
            return this;
        }

        public Builder suffix(String str) {
            this.suffix = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.seq_only = this.seqOnly;
        builder.seq_and_type = this.seqAndType;
        builder.full_title = this.fullTitle;
        builder.cover_title = this.coverTitle;
        builder.title = this.title;
        builder.derived_type = this.derivedType;
        builder.suffix = this.suffix;
        builder.raw_title = this.rawTitle;
        builder.cover_title_left = this.coverTitleLeft;
        builder.cover_title_right = this.coverTitleRight;
        builder.horizon_title = this.horizonTitle;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.seqOnly, this.seqAndType, this.fullTitle, this.coverTitle, this.title, this.derivedType, this.suffix, this.rawTitle, this.coverTitleLeft, this.coverTitleRight, this.horizonTitle);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.seqOnly != null) {
            sb.append(", seq_only=");
            sb.append(this.seqOnly);
        }
        if (this.seqAndType != null) {
            sb.append(", seq_and_type=");
            sb.append(this.seqAndType);
        }
        if (this.fullTitle != null) {
            sb.append(", full_title=");
            sb.append(this.fullTitle);
        }
        if (this.coverTitle != null) {
            sb.append(", cover_title=");
            sb.append(this.coverTitle);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.derivedType != null) {
            sb.append(", derived_type=");
            sb.append(this.derivedType);
        }
        if (this.suffix != null) {
            sb.append(", suffix=");
            sb.append(this.suffix);
        }
        if (this.rawTitle != null) {
            sb.append(", raw_title=");
            sb.append(this.rawTitle);
        }
        if (this.coverTitleLeft != null) {
            sb.append(", cover_title_left=");
            sb.append(this.coverTitleLeft);
        }
        if (this.coverTitleRight != null) {
            sb.append(", cover_title_right=");
            sb.append(this.coverTitleRight);
        }
        if (this.horizonTitle != null) {
            sb.append(", horizon_title=");
            sb.append(this.horizonTitle);
        }
        sb.replace(0, 2, "EpisodeTitle{");
        sb.append('}');
        return sb.toString();
    }

    public EpisodeTitle(Parcel parcel) {
        super(parcel);
        this.seqOnly = parcel.readString();
        this.seqAndType = parcel.readString();
        this.fullTitle = parcel.readString();
        this.coverTitle = parcel.readString();
        this.title = parcel.readString();
        this.derivedType = parcel.readString();
        this.suffix = parcel.readString();
        this.rawTitle = parcel.readString();
        this.coverTitleLeft = parcel.readString();
        this.coverTitleRight = parcel.readString();
        this.horizonTitle = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EpisodeTitle)) {
            return false;
        }
        EpisodeTitle episodeTitle = (EpisodeTitle) obj;
        if (unknownFields().equals(episodeTitle.unknownFields()) && Internal.equals(this.seqOnly, episodeTitle.seqOnly) && Internal.equals(this.seqAndType, episodeTitle.seqAndType) && Internal.equals(this.fullTitle, episodeTitle.fullTitle) && Internal.equals(this.coverTitle, episodeTitle.coverTitle) && Internal.equals(this.title, episodeTitle.title) && Internal.equals(this.derivedType, episodeTitle.derivedType) && Internal.equals(this.suffix, episodeTitle.suffix) && Internal.equals(this.rawTitle, episodeTitle.rawTitle) && Internal.equals(this.coverTitleLeft, episodeTitle.coverTitleLeft) && Internal.equals(this.coverTitleRight, episodeTitle.coverTitleRight) && Internal.equals(this.horizonTitle, episodeTitle.horizonTitle)) {
            return true;
        }
        return false;
    }

    public EpisodeTitle(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, ByteString.EMPTY);
    }

    public EpisodeTitle(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, ByteString byteString) {
        super(ADAPTER, byteString);
        this.seqOnly = str;
        this.seqAndType = str2;
        this.fullTitle = str3;
        this.coverTitle = str4;
        this.title = str5;
        this.derivedType = str6;
        this.suffix = str7;
        this.rawTitle = str8;
        this.coverTitleLeft = str9;
        this.coverTitleRight = str10;
        this.horizonTitle = str11;
    }
}
