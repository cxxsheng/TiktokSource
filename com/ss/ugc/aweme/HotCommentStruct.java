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
public final class HotCommentStruct extends Message<HotCommentStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("cid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String cid;

    @SerializedName("digg_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int diggCount;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String text;
    public static final Parcelable.Creator<HotCommentStruct> CREATOR = new C445510HSg(HotCommentStruct.class);
    public static final ProtoAdapter<HotCommentStruct> ADAPTER = new ProtoAdapter_HotCommentStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.cid);
        parcel.writeString(this.text);
        parcel.writeInt(this.diggCount);
    }

    public static final class ProtoAdapter_HotCommentStruct extends ProtoAdapter<HotCommentStruct> {
        public ProtoAdapter_HotCommentStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, HotCommentStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(HotCommentStruct hotCommentStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, hotCommentStruct.cid) + protoAdapter.encodedSizeWithTag(2, hotCommentStruct.text) + ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(hotCommentStruct.diggCount)) + hotCommentStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public HotCommentStruct decode(ProtoReader protoReader) {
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
                                builder.digg_count(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.text(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.cid(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, HotCommentStruct hotCommentStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, hotCommentStruct.cid);
            protoAdapter.encodeWithTag(protoWriter, 2, hotCommentStruct.text);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(hotCommentStruct.diggCount));
            protoWriter.writeBytes(hotCommentStruct.unknownFields());
        }
    }

    public HotCommentStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<HotCommentStruct, Builder> {
        public String cid;
        public int digg_count;
        public String text;

        @Override // com.squareup.wire.Message.Builder
        public HotCommentStruct build() {
            return new HotCommentStruct(this.cid, this.text, Integer.valueOf(this.digg_count), buildUnknownFields());
        }

        public Builder cid(String str) {
            this.cid = str;
            return this;
        }

        public Builder text(String str) {
            this.text = str;
            return this;
        }

        public Builder digg_count(Integer num) {
            if (num == null) {
                return this;
            }
            this.digg_count = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cid = this.cid;
        builder.text = this.text;
        builder.digg_count = this.diggCount;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.cid, this.text, Integer.valueOf(this.diggCount));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.cid != null) {
            sb.append(", cid=");
            sb.append(this.cid);
        }
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        sb.append(", digg_count=");
        sb.append(this.diggCount);
        sb.replace(0, 2, "HotCommentStruct{");
        sb.append('}');
        return sb.toString();
    }

    public HotCommentStruct(Parcel parcel) {
        super(parcel);
        this.cid = parcel.readString();
        this.text = parcel.readString();
        this.diggCount = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HotCommentStruct)) {
            return false;
        }
        HotCommentStruct hotCommentStruct = (HotCommentStruct) obj;
        if (unknownFields().equals(hotCommentStruct.unknownFields()) && Internal.equals(this.cid, hotCommentStruct.cid) && Internal.equals(this.text, hotCommentStruct.text) && Internal.equals(Integer.valueOf(this.diggCount), Integer.valueOf(hotCommentStruct.diggCount))) {
            return true;
        }
        return false;
    }

    public HotCommentStruct(String str, String str2, Integer num) {
        this(str, str2, num, ByteString.EMPTY);
    }

    public HotCommentStruct(String str, String str2, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cid = str;
        this.text = str2;
        this.diggCount = num.intValue();
    }
}
