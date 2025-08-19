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
public final class SuggestWords extends Message<SuggestWords, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("disable_display_bar_inner")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int disableDisplayBarInner;

    @SerializedName("suggest_words")
    @WireField(adapter = "com.ss.ugc.aweme.SuggestWord#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<SuggestWord> suggestWords;
    public static final Parcelable.Creator<SuggestWords> CREATOR = new C445510HSg(SuggestWords.class);
    public static final ProtoAdapter<SuggestWords> ADAPTER = new ProtoAdapter_SuggestWords();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.suggestWords);
        parcel.writeInt(this.disableDisplayBarInner);
    }

    public static final class ProtoAdapter_SuggestWords extends ProtoAdapter<SuggestWords> {
        public ProtoAdapter_SuggestWords() {
            super(FieldEncoding.LENGTH_DELIMITED, SuggestWords.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SuggestWords suggestWords) {
            return SuggestWord.ADAPTER.asRepeated().encodedSizeWithTag(1, suggestWords.suggestWords) + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(suggestWords.disableDisplayBarInner)) + suggestWords.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SuggestWords decode(ProtoReader protoReader) {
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
                            builder.disable_display_bar_inner(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.suggest_words.add(SuggestWord.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SuggestWords suggestWords) {
            SuggestWord.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, suggestWords.suggestWords);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(suggestWords.disableDisplayBarInner));
            protoWriter.writeBytes(suggestWords.unknownFields());
        }
    }

    public SuggestWords() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<SuggestWords, Builder> {
        public int disable_display_bar_inner;
        public List<SuggestWord> suggest_words = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public SuggestWords build() {
            return new SuggestWords(this.suggest_words, Integer.valueOf(this.disable_display_bar_inner), buildUnknownFields());
        }

        public Builder suggest_words(List<SuggestWord> list) {
            Internal.checkElementsNotNull(list);
            this.suggest_words = list;
            return this;
        }

        public Builder disable_display_bar_inner(Integer num) {
            if (num == null) {
                return this;
            }
            this.disable_display_bar_inner = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.suggest_words = Internal.copyOf("suggestWords", this.suggestWords);
        builder.disable_display_bar_inner = this.disableDisplayBarInner;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.suggestWords, Integer.valueOf(this.disableDisplayBarInner));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<SuggestWord> list = this.suggestWords;
        if (list != null && !list.isEmpty()) {
            sb.append(", suggest_words=");
            sb.append(this.suggestWords);
        }
        sb.append(", disable_display_bar_inner=");
        sb.append(this.disableDisplayBarInner);
        sb.replace(0, 2, "SuggestWords{");
        sb.append('}');
        return sb.toString();
    }

    public SuggestWords(Parcel parcel) {
        super(parcel);
        this.suggestWords = parcel.createTypedArrayList(SuggestWord.CREATOR);
        this.disableDisplayBarInner = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SuggestWords)) {
            return false;
        }
        SuggestWords suggestWords = (SuggestWords) obj;
        if (unknownFields().equals(suggestWords.unknownFields()) && Internal.equals(this.suggestWords, suggestWords.suggestWords) && Internal.equals(Integer.valueOf(this.disableDisplayBarInner), Integer.valueOf(suggestWords.disableDisplayBarInner))) {
            return true;
        }
        return false;
    }

    public SuggestWords(List<SuggestWord> list, Integer num) {
        this(list, num, ByteString.EMPTY);
    }

    public SuggestWords(List<SuggestWord> list, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.suggestWords = Internal.immutableCopyOf("suggestWords", list);
        this.disableDisplayBarInner = num.intValue();
    }
}
