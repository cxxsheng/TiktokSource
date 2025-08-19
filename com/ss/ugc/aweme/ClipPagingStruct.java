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
public final class ClipPagingStruct extends Message<ClipPagingStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("direct")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int direct;

    @SerializedName("has_more")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean hasMore;

    @SerializedName("next_cursor")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int nextCursor;

    @SerializedName("source")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String source;
    public static final Parcelable.Creator<ClipPagingStruct> CREATOR = new C445510HSg(ClipPagingStruct.class);
    public static final ProtoAdapter<ClipPagingStruct> ADAPTER = new ProtoAdapter_ClipPagingStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.hasMore ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.nextCursor);
        parcel.writeInt(this.direct);
        parcel.writeString(this.source);
    }

    public static final class ProtoAdapter_ClipPagingStruct extends ProtoAdapter<ClipPagingStruct> {
        public ProtoAdapter_ClipPagingStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ClipPagingStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ClipPagingStruct clipPagingStruct) {
            int iEncodedSizeWithTag = ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(clipPagingStruct.hasMore));
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(clipPagingStruct.nextCursor)) + protoAdapter.encodedSizeWithTag(3, Integer.valueOf(clipPagingStruct.direct)) + ProtoAdapter.STRING.encodedSizeWithTag(4, clipPagingStruct.source) + clipPagingStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ClipPagingStruct decode(ProtoReader protoReader) {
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
                                    builder.source(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.direct(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.next_cursor(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ClipPagingStruct clipPagingStruct) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(clipPagingStruct.hasMore));
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(clipPagingStruct.nextCursor));
            protoAdapter.encodeWithTag(protoWriter, 3, Integer.valueOf(clipPagingStruct.direct));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, clipPagingStruct.source);
            protoWriter.writeBytes(clipPagingStruct.unknownFields());
        }
    }

    public ClipPagingStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ClipPagingStruct, Builder> {
        public int direct;
        public boolean has_more;
        public int next_cursor;
        public String source;

        @Override // com.squareup.wire.Message.Builder
        public ClipPagingStruct build() {
            return new ClipPagingStruct(Boolean.valueOf(this.has_more), Integer.valueOf(this.next_cursor), Integer.valueOf(this.direct), this.source, buildUnknownFields());
        }

        public Builder source(String str) {
            this.source = str;
            return this;
        }

        public Builder direct(Integer num) {
            if (num == null) {
                return this;
            }
            this.direct = num.intValue();
            return this;
        }

        public Builder has_more(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.has_more = bool.booleanValue();
            return this;
        }

        public Builder next_cursor(Integer num) {
            if (num == null) {
                return this;
            }
            this.next_cursor = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.has_more = this.hasMore;
        builder.next_cursor = this.nextCursor;
        builder.direct = this.direct;
        builder.source = this.source;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.hasMore), Integer.valueOf(this.nextCursor), Integer.valueOf(this.direct), this.source);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", has_more=");
        sb.append(this.hasMore);
        sb.append(", next_cursor=");
        sb.append(this.nextCursor);
        sb.append(", direct=");
        sb.append(this.direct);
        if (this.source != null) {
            sb.append(", source=");
            sb.append(this.source);
        }
        sb.replace(0, 2, "ClipPagingStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ClipPagingStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasMore = z;
        this.nextCursor = parcel.readInt();
        this.direct = parcel.readInt();
        this.source = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClipPagingStruct)) {
            return false;
        }
        ClipPagingStruct clipPagingStruct = (ClipPagingStruct) obj;
        if (unknownFields().equals(clipPagingStruct.unknownFields()) && Internal.equals(Boolean.valueOf(this.hasMore), Boolean.valueOf(clipPagingStruct.hasMore)) && Internal.equals(Integer.valueOf(this.nextCursor), Integer.valueOf(clipPagingStruct.nextCursor)) && Internal.equals(Integer.valueOf(this.direct), Integer.valueOf(clipPagingStruct.direct)) && Internal.equals(this.source, clipPagingStruct.source)) {
            return true;
        }
        return false;
    }

    public ClipPagingStruct(Boolean bool, Integer num, Integer num2, String str) {
        this(bool, num, num2, str, ByteString.EMPTY);
    }

    public ClipPagingStruct(Boolean bool, Integer num, Integer num2, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.hasMore = bool.booleanValue();
        this.nextCursor = num.intValue();
        this.direct = num2.intValue();
        this.source = str;
    }
}
