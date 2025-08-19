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
public final class ChapterPoint extends Message<ChapterPoint, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String desc;

    @SerializedName("detail")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String detail;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int type;
    public static final Parcelable.Creator<ChapterPoint> CREATOR = new C445510HSg(ChapterPoint.class);
    public static final ProtoAdapter<ChapterPoint> ADAPTER = new ProtoAdapter_ChapterPoint();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.desc);
        parcel.writeString(this.detail);
        parcel.writeInt(this.type);
    }

    public static final class ProtoAdapter_ChapterPoint extends ProtoAdapter<ChapterPoint> {
        public ProtoAdapter_ChapterPoint() {
            super(FieldEncoding.LENGTH_DELIMITED, ChapterPoint.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ChapterPoint chapterPoint) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, chapterPoint.desc) + protoAdapter.encodedSizeWithTag(2, chapterPoint.detail) + ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(chapterPoint.type)) + chapterPoint.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ChapterPoint decode(ProtoReader protoReader) {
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
                                builder.type(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.detail(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.desc(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ChapterPoint chapterPoint) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, chapterPoint.desc);
            protoAdapter.encodeWithTag(protoWriter, 2, chapterPoint.detail);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(chapterPoint.type));
            protoWriter.writeBytes(chapterPoint.unknownFields());
        }
    }

    public ChapterPoint() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ChapterPoint, Builder> {
        public String desc;
        public String detail;
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public ChapterPoint build() {
            return new ChapterPoint(this.desc, this.detail, Integer.valueOf(this.type), buildUnknownFields());
        }

        public Builder desc(String str) {
            this.desc = str;
            return this;
        }

        public Builder detail(String str) {
            this.detail = str;
            return this;
        }

        public Builder type(Integer num) {
            if (num == null) {
                return this;
            }
            this.type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.desc = this.desc;
        builder.detail = this.detail;
        builder.type = this.type;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.desc, this.detail, Integer.valueOf(this.type));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.desc != null) {
            sb.append(", desc=");
            sb.append(this.desc);
        }
        if (this.detail != null) {
            sb.append(", detail=");
            sb.append(this.detail);
        }
        sb.append(", type=");
        sb.append(this.type);
        sb.replace(0, 2, "ChapterPoint{");
        sb.append('}');
        return sb.toString();
    }

    public ChapterPoint(Parcel parcel) {
        super(parcel);
        this.desc = parcel.readString();
        this.detail = parcel.readString();
        this.type = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChapterPoint)) {
            return false;
        }
        ChapterPoint chapterPoint = (ChapterPoint) obj;
        if (unknownFields().equals(chapterPoint.unknownFields()) && Internal.equals(this.desc, chapterPoint.desc) && Internal.equals(this.detail, chapterPoint.detail) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(chapterPoint.type))) {
            return true;
        }
        return false;
    }

    public ChapterPoint(String str, String str2, Integer num) {
        this(str, str2, num, ByteString.EMPTY);
    }

    public ChapterPoint(String str, String str2, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.desc = str;
        this.detail = str2;
        this.type = num.intValue();
    }
}
