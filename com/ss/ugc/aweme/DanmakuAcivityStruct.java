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
public final class DanmakuAcivityStruct extends Message<DanmakuAcivityStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int id;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int type;
    public static final Parcelable.Creator<DanmakuAcivityStruct> CREATOR = new C445510HSg(DanmakuAcivityStruct.class);
    public static final ProtoAdapter<DanmakuAcivityStruct> ADAPTER = new ProtoAdapter_DanmakuAcivityStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.id);
        parcel.writeInt(this.type);
    }

    public static final class ProtoAdapter_DanmakuAcivityStruct extends ProtoAdapter<DanmakuAcivityStruct> {
        public ProtoAdapter_DanmakuAcivityStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, DanmakuAcivityStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DanmakuAcivityStruct danmakuAcivityStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, Integer.valueOf(danmakuAcivityStruct.id)) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(danmakuAcivityStruct.type)) + danmakuAcivityStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DanmakuAcivityStruct decode(ProtoReader protoReader) {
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
                            builder.type(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.id(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DanmakuAcivityStruct danmakuAcivityStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(danmakuAcivityStruct.id));
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(danmakuAcivityStruct.type));
            protoWriter.writeBytes(danmakuAcivityStruct.unknownFields());
        }
    }

    public DanmakuAcivityStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<DanmakuAcivityStruct, Builder> {
        public int id;
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public DanmakuAcivityStruct build() {
            return new DanmakuAcivityStruct(Integer.valueOf(this.id), Integer.valueOf(this.type), buildUnknownFields());
        }

        public Builder id(Integer num) {
            if (num == null) {
                return this;
            }
            this.id = num.intValue();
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
        builder.id = this.id;
        builder.type = this.type;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.id), Integer.valueOf(this.type));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", type=");
        sb.append(this.type);
        sb.replace(0, 2, "DanmakuAcivityStruct{");
        sb.append('}');
        return sb.toString();
    }

    public DanmakuAcivityStruct(Parcel parcel) {
        super(parcel);
        this.id = parcel.readInt();
        this.type = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DanmakuAcivityStruct)) {
            return false;
        }
        DanmakuAcivityStruct danmakuAcivityStruct = (DanmakuAcivityStruct) obj;
        if (unknownFields().equals(danmakuAcivityStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.id), Integer.valueOf(danmakuAcivityStruct.id)) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(danmakuAcivityStruct.type))) {
            return true;
        }
        return false;
    }

    public DanmakuAcivityStruct(Integer num, Integer num2) {
        this(num, num2, ByteString.EMPTY);
    }

    public DanmakuAcivityStruct(Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = num.intValue();
        this.type = num2.intValue();
    }
}
