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
public final class DouyinSelectRelatedStruct extends Message<DouyinSelectRelatedStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("related_bar_word")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String relatedBarWord;
    public static final Parcelable.Creator<DouyinSelectRelatedStruct> CREATOR = new C445510HSg(DouyinSelectRelatedStruct.class);
    public static final ProtoAdapter<DouyinSelectRelatedStruct> ADAPTER = new ProtoAdapter_DouyinSelectRelatedStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.relatedBarWord);
    }

    public static final class ProtoAdapter_DouyinSelectRelatedStruct extends ProtoAdapter<DouyinSelectRelatedStruct> {
        public ProtoAdapter_DouyinSelectRelatedStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, DouyinSelectRelatedStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DouyinSelectRelatedStruct douyinSelectRelatedStruct) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, douyinSelectRelatedStruct.relatedBarWord) + douyinSelectRelatedStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DouyinSelectRelatedStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.related_bar_word(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DouyinSelectRelatedStruct douyinSelectRelatedStruct) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, douyinSelectRelatedStruct.relatedBarWord);
            protoWriter.writeBytes(douyinSelectRelatedStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<DouyinSelectRelatedStruct, Builder> {
        public String related_bar_word;

        @Override // com.squareup.wire.Message.Builder
        public DouyinSelectRelatedStruct build() {
            return new DouyinSelectRelatedStruct(this.related_bar_word, buildUnknownFields());
        }

        public Builder related_bar_word(String str) {
            this.related_bar_word = str;
            return this;
        }
    }

    public DouyinSelectRelatedStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.relatedBarWord);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.related_bar_word = this.relatedBarWord;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.relatedBarWord != null) {
            sb.append(", related_bar_word=");
            sb.append(this.relatedBarWord);
        }
        sb.replace(0, 2, "DouyinSelectRelatedStruct{");
        sb.append('}');
        return sb.toString();
    }

    public DouyinSelectRelatedStruct(String str) {
        this(str, ByteString.EMPTY);
    }

    public DouyinSelectRelatedStruct(Parcel parcel) {
        super(parcel);
        this.relatedBarWord = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DouyinSelectRelatedStruct)) {
            return false;
        }
        DouyinSelectRelatedStruct douyinSelectRelatedStruct = (DouyinSelectRelatedStruct) obj;
        if (unknownFields().equals(douyinSelectRelatedStruct.unknownFields()) && Internal.equals(this.relatedBarWord, douyinSelectRelatedStruct.relatedBarWord)) {
            return true;
        }
        return false;
    }

    public DouyinSelectRelatedStruct(String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.relatedBarWord = str;
    }
}
