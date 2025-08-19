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
public final class InteractCardStruct extends Message<InteractCardStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("biz_info")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String bizInfo;

    @SerializedName("card_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String cardTitle;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int type;

    @SerializedName("words")
    @WireField(adapter = "com.ss.ugc.aweme.InteractCardWord#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public List<InteractCardWord> words;
    public static final Parcelable.Creator<InteractCardStruct> CREATOR = new C445510HSg(InteractCardStruct.class);
    public static final ProtoAdapter<InteractCardStruct> ADAPTER = new ProtoAdapter_InteractCardStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.type);
        parcel.writeString(this.bizInfo);
        parcel.writeString(this.cardTitle);
        parcel.writeTypedList(this.words);
    }

    public static final class ProtoAdapter_InteractCardStruct extends ProtoAdapter<InteractCardStruct> {
        public ProtoAdapter_InteractCardStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, InteractCardStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(InteractCardStruct interactCardStruct) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(interactCardStruct.type));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, interactCardStruct.bizInfo) + protoAdapter.encodedSizeWithTag(3, interactCardStruct.cardTitle) + InteractCardWord.ADAPTER.asRepeated().encodedSizeWithTag(4, interactCardStruct.words) + interactCardStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public InteractCardStruct decode(ProtoReader protoReader) {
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
                                    builder.words.add(InteractCardWord.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.card_title(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.biz_info(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, InteractCardStruct interactCardStruct) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(interactCardStruct.type));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, interactCardStruct.bizInfo);
            protoAdapter.encodeWithTag(protoWriter, 3, interactCardStruct.cardTitle);
            InteractCardWord.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, interactCardStruct.words);
            protoWriter.writeBytes(interactCardStruct.unknownFields());
        }
    }

    public InteractCardStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<InteractCardStruct, Builder> {
        public String biz_info;
        public String card_title;
        public int type;
        public List<InteractCardWord> words = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public InteractCardStruct build() {
            return new InteractCardStruct(Integer.valueOf(this.type), this.biz_info, this.card_title, this.words, buildUnknownFields());
        }

        public Builder biz_info(String str) {
            this.biz_info = str;
            return this;
        }

        public Builder card_title(String str) {
            this.card_title = str;
            return this;
        }

        public Builder words(List<InteractCardWord> list) {
            Internal.checkElementsNotNull(list);
            this.words = list;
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

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.type), this.bizInfo, this.cardTitle, this.words);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.type = this.type;
        builder.biz_info = this.bizInfo;
        builder.card_title = this.cardTitle;
        builder.words = Internal.copyOf("words", this.words);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", type=");
        sb.append(this.type);
        if (this.bizInfo != null) {
            sb.append(", biz_info=");
            sb.append(this.bizInfo);
        }
        if (this.cardTitle != null) {
            sb.append(", card_title=");
            sb.append(this.cardTitle);
        }
        List<InteractCardWord> list = this.words;
        if (list != null && !list.isEmpty()) {
            sb.append(", words=");
            sb.append(this.words);
        }
        sb.replace(0, 2, "InteractCardStruct{");
        sb.append('}');
        return sb.toString();
    }

    public InteractCardStruct(Parcel parcel) {
        super(parcel);
        this.type = parcel.readInt();
        this.bizInfo = parcel.readString();
        this.cardTitle = parcel.readString();
        this.words = parcel.createTypedArrayList(InteractCardWord.CREATOR);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InteractCardStruct)) {
            return false;
        }
        InteractCardStruct interactCardStruct = (InteractCardStruct) obj;
        if (unknownFields().equals(interactCardStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(interactCardStruct.type)) && Internal.equals(this.bizInfo, interactCardStruct.bizInfo) && Internal.equals(this.cardTitle, interactCardStruct.cardTitle) && Internal.equals(this.words, interactCardStruct.words)) {
            return true;
        }
        return false;
    }

    public InteractCardStruct(Integer num, String str, String str2, List<InteractCardWord> list) {
        this(num, str, str2, list, ByteString.EMPTY);
    }

    public InteractCardStruct(Integer num, String str, String str2, List<InteractCardWord> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = num.intValue();
        this.bizInfo = str;
        this.cardTitle = str2;
        this.words = Internal.immutableCopyOf("words", list);
    }
}
