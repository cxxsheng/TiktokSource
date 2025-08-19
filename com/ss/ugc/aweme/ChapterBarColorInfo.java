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
public final class ChapterBarColorInfo extends Message<ChapterBarColorInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String color;

    @SerializedName("timestamp")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int timestamp;
    public static final Parcelable.Creator<ChapterBarColorInfo> CREATOR = new C445510HSg(ChapterBarColorInfo.class);
    public static final ProtoAdapter<ChapterBarColorInfo> ADAPTER = new ProtoAdapter_ChapterBarColorInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.color);
        parcel.writeInt(this.timestamp);
    }

    public static final class ProtoAdapter_ChapterBarColorInfo extends ProtoAdapter<ChapterBarColorInfo> {
        public ProtoAdapter_ChapterBarColorInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ChapterBarColorInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ChapterBarColorInfo chapterBarColorInfo) {
            return ProtoAdapter.STRING.encodedSizeWithTag(2, chapterBarColorInfo.color) + ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(chapterBarColorInfo.timestamp)) + chapterBarColorInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ChapterBarColorInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 2) {
                        if (iNextTag != 3) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.timestamp(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.color(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ChapterBarColorInfo chapterBarColorInfo) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, chapterBarColorInfo.color);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(chapterBarColorInfo.timestamp));
            protoWriter.writeBytes(chapterBarColorInfo.unknownFields());
        }
    }

    public ChapterBarColorInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ChapterBarColorInfo, Builder> {
        public String color;
        public int timestamp;

        @Override // com.squareup.wire.Message.Builder
        public ChapterBarColorInfo build() {
            return new ChapterBarColorInfo(this.color, Integer.valueOf(this.timestamp), buildUnknownFields());
        }

        public Builder color(String str) {
            this.color = str;
            return this;
        }

        public Builder timestamp(Integer num) {
            if (num == null) {
                return this;
            }
            this.timestamp = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.color = this.color;
        builder.timestamp = this.timestamp;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.color, Integer.valueOf(this.timestamp));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.color != null) {
            sb.append(", color=");
            sb.append(this.color);
        }
        sb.append(", timestamp=");
        sb.append(this.timestamp);
        sb.replace(0, 2, "ChapterBarColorInfo{");
        sb.append('}');
        return sb.toString();
    }

    public ChapterBarColorInfo(Parcel parcel) {
        super(parcel);
        this.color = parcel.readString();
        this.timestamp = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChapterBarColorInfo)) {
            return false;
        }
        ChapterBarColorInfo chapterBarColorInfo = (ChapterBarColorInfo) obj;
        if (unknownFields().equals(chapterBarColorInfo.unknownFields()) && Internal.equals(this.color, chapterBarColorInfo.color) && Internal.equals(Integer.valueOf(this.timestamp), Integer.valueOf(chapterBarColorInfo.timestamp))) {
            return true;
        }
        return false;
    }

    public ChapterBarColorInfo(String str, Integer num) {
        this(str, num, ByteString.EMPTY);
    }

    public ChapterBarColorInfo(String str, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.color = str;
        this.timestamp = num.intValue();
    }
}
