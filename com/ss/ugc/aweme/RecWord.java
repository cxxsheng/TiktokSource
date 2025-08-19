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
public final class RecWord extends Message<RecWord, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("create_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long createTime;

    @SerializedName("status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int status;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String text;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int type;

    @SerializedName("user_reaction")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int userReaction;
    public static final Parcelable.Creator<RecWord> CREATOR = new C445510HSg(RecWord.class);
    public static final ProtoAdapter<RecWord> ADAPTER = new ProtoAdapter_RecWord();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.text);
        parcel.writeLong(this.createTime);
        parcel.writeInt(this.type);
        parcel.writeInt(this.status);
        parcel.writeInt(this.userReaction);
    }

    public static final class ProtoAdapter_RecWord extends ProtoAdapter<RecWord> {
        public ProtoAdapter_RecWord() {
            super(FieldEncoding.LENGTH_DELIMITED, RecWord.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RecWord decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.user_reaction(ProtoAdapter.INT32.decode(protoReader));
                                    }
                                } else {
                                    builder.status(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.type(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.create_time(ProtoAdapter.INT64.decode(protoReader));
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
        public int encodedSize(RecWord recWord) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, recWord.text) + ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(recWord.createTime));
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, Integer.valueOf(recWord.type)) + protoAdapter.encodedSizeWithTag(4, Integer.valueOf(recWord.status)) + protoAdapter.encodedSizeWithTag(5, Integer.valueOf(recWord.userReaction)) + recWord.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, RecWord recWord) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, recWord.text);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(recWord.createTime));
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 3, Integer.valueOf(recWord.type));
            protoAdapter.encodeWithTag(protoWriter, 4, Integer.valueOf(recWord.status));
            protoAdapter.encodeWithTag(protoWriter, 5, Integer.valueOf(recWord.userReaction));
            protoWriter.writeBytes(recWord.unknownFields());
        }
    }

    public RecWord() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<RecWord, Builder> {
        public long create_time;
        public int status;
        public String text;
        public int type;
        public int user_reaction;

        @Override // com.squareup.wire.Message.Builder
        public RecWord build() {
            return new RecWord(this.text, Long.valueOf(this.create_time), Integer.valueOf(this.type), Integer.valueOf(this.status), Integer.valueOf(this.user_reaction), buildUnknownFields());
        }

        public Builder text(String str) {
            this.text = str;
            return this;
        }

        public Builder create_time(Long l) {
            if (l == null) {
                return this;
            }
            this.create_time = l.longValue();
            return this;
        }

        public Builder status(Integer num) {
            if (num == null) {
                return this;
            }
            this.status = num.intValue();
            return this;
        }

        public Builder type(Integer num) {
            if (num == null) {
                return this;
            }
            this.type = num.intValue();
            return this;
        }

        public Builder user_reaction(Integer num) {
            if (num == null) {
                return this;
            }
            this.user_reaction = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.text, Long.valueOf(this.createTime), Integer.valueOf(this.type), Integer.valueOf(this.status), Integer.valueOf(this.userReaction));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.text = this.text;
        builder.create_time = this.createTime;
        builder.type = this.type;
        builder.status = this.status;
        builder.user_reaction = this.userReaction;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        sb.append(", create_time=");
        sb.append(this.createTime);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", user_reaction=");
        sb.append(this.userReaction);
        sb.replace(0, 2, "RecWord{");
        sb.append('}');
        return sb.toString();
    }

    public RecWord(Parcel parcel) {
        super(parcel);
        this.text = parcel.readString();
        this.createTime = parcel.readLong();
        this.type = parcel.readInt();
        this.status = parcel.readInt();
        this.userReaction = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RecWord)) {
            return false;
        }
        RecWord recWord = (RecWord) obj;
        if (unknownFields().equals(recWord.unknownFields()) && Internal.equals(this.text, recWord.text) && Internal.equals(Long.valueOf(this.createTime), Long.valueOf(recWord.createTime)) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(recWord.type)) && Internal.equals(Integer.valueOf(this.status), Integer.valueOf(recWord.status)) && Internal.equals(Integer.valueOf(this.userReaction), Integer.valueOf(recWord.userReaction))) {
            return true;
        }
        return false;
    }

    public RecWord(String str, Long l, Integer num, Integer num2, Integer num3) {
        this(str, l, num, num2, num3, ByteString.EMPTY);
    }

    public RecWord(String str, Long l, Integer num, Integer num2, Integer num3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.createTime = l.longValue();
        this.type = num.intValue();
        this.status = num2.intValue();
        this.userReaction = num3.intValue();
    }
}
