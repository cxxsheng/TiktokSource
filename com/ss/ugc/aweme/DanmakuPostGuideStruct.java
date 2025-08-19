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
public final class DanmakuPostGuideStruct extends Message<DanmakuPostGuideStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("offset")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int offset;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String text;
    public static final Parcelable.Creator<DanmakuPostGuideStruct> CREATOR = new C445510HSg(DanmakuPostGuideStruct.class);
    public static final ProtoAdapter<DanmakuPostGuideStruct> ADAPTER = new ProtoAdapter_DanmakuPostGuideStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.offset);
        parcel.writeString(this.text);
    }

    public static final class ProtoAdapter_DanmakuPostGuideStruct extends ProtoAdapter<DanmakuPostGuideStruct> {
        public ProtoAdapter_DanmakuPostGuideStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, DanmakuPostGuideStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DanmakuPostGuideStruct danmakuPostGuideStruct) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(danmakuPostGuideStruct.offset)) + ProtoAdapter.STRING.encodedSizeWithTag(2, danmakuPostGuideStruct.text) + danmakuPostGuideStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DanmakuPostGuideStruct decode(ProtoReader protoReader) {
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
                            builder.text(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.offset(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DanmakuPostGuideStruct danmakuPostGuideStruct) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(danmakuPostGuideStruct.offset));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, danmakuPostGuideStruct.text);
            protoWriter.writeBytes(danmakuPostGuideStruct.unknownFields());
        }
    }

    public DanmakuPostGuideStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<DanmakuPostGuideStruct, Builder> {
        public int offset;
        public String text;

        @Override // com.squareup.wire.Message.Builder
        public DanmakuPostGuideStruct build() {
            return new DanmakuPostGuideStruct(Integer.valueOf(this.offset), this.text, buildUnknownFields());
        }

        public Builder text(String str) {
            this.text = str;
            return this;
        }

        public Builder offset(Integer num) {
            if (num == null) {
                return this;
            }
            this.offset = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.offset = this.offset;
        builder.text = this.text;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.offset), this.text);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", offset=");
        sb.append(this.offset);
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        sb.replace(0, 2, "DanmakuPostGuideStruct{");
        sb.append('}');
        return sb.toString();
    }

    public DanmakuPostGuideStruct(Parcel parcel) {
        super(parcel);
        this.offset = parcel.readInt();
        this.text = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DanmakuPostGuideStruct)) {
            return false;
        }
        DanmakuPostGuideStruct danmakuPostGuideStruct = (DanmakuPostGuideStruct) obj;
        if (unknownFields().equals(danmakuPostGuideStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.offset), Integer.valueOf(danmakuPostGuideStruct.offset)) && Internal.equals(this.text, danmakuPostGuideStruct.text)) {
            return true;
        }
        return false;
    }

    public DanmakuPostGuideStruct(Integer num, String str) {
        this(num, str, ByteString.EMPTY);
    }

    public DanmakuPostGuideStruct(Integer num, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.offset = num.intValue();
        this.text = str;
    }
}
