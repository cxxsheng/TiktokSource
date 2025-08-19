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
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class RecWordStruct extends Message<RecWordStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("card_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int cardType;

    @SerializedName("word_list")
    @WireField(adapter = "com.ss.ugc.aweme.RecWord#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<RecWord> wordList;
    public static final Parcelable.Creator<RecWordStruct> CREATOR = new C445510HSg(RecWordStruct.class);
    public static final ProtoAdapter<RecWordStruct> ADAPTER = new ProtoAdapter_RecWordStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.wordList);
        parcel.writeInt(this.cardType);
    }

    public static final class ProtoAdapter_RecWordStruct extends ProtoAdapter<RecWordStruct> {
        public ProtoAdapter_RecWordStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, RecWordStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RecWordStruct recWordStruct) {
            return RecWord.ADAPTER.asRepeated().encodedSizeWithTag(1, recWordStruct.wordList) + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(recWordStruct.cardType)) + recWordStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RecWordStruct decode(ProtoReader protoReader) {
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
                            builder.card_type(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.word_list.add(RecWord.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, RecWordStruct recWordStruct) {
            RecWord.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, recWordStruct.wordList);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(recWordStruct.cardType));
            protoWriter.writeBytes(recWordStruct.unknownFields());
        }
    }

    public RecWordStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<RecWordStruct, Builder> {
        public int card_type;
        public List<RecWord> word_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public RecWordStruct build() {
            return new RecWordStruct(this.word_list, Integer.valueOf(this.card_type), buildUnknownFields());
        }

        public Builder word_list(List<RecWord> list) {
            Internal.checkElementsNotNull(list);
            this.word_list = list;
            return this;
        }

        public Builder card_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.card_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.word_list = Internal.copyOf("wordList", this.wordList);
        builder.card_type = this.cardType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.wordList, Integer.valueOf(this.cardType));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<RecWord> list = this.wordList;
        if (list != null && !list.isEmpty()) {
            sb.append(", word_list=");
            sb.append(this.wordList);
        }
        sb.append(", card_type=");
        sb.append(this.cardType);
        sb.replace(0, 2, "RecWordStruct{");
        sb.append('}');
        return sb.toString();
    }

    public RecWordStruct(Parcel parcel) {
        super(parcel);
        this.wordList = parcel.createTypedArrayList(RecWord.CREATOR);
        this.cardType = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RecWordStruct)) {
            return false;
        }
        RecWordStruct recWordStruct = (RecWordStruct) obj;
        if (unknownFields().equals(recWordStruct.unknownFields()) && Internal.equals(this.wordList, recWordStruct.wordList) && Internal.equals(Integer.valueOf(this.cardType), Integer.valueOf(recWordStruct.cardType))) {
            return true;
        }
        return false;
    }

    public RecWordStruct(List<RecWord> list, Integer num) {
        this(list, num, ByteString.EMPTY);
    }

    public RecWordStruct(List<RecWord> list, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.wordList = Internal.immutableCopyOf("wordList", list);
        this.cardType = num.intValue();
    }
}
