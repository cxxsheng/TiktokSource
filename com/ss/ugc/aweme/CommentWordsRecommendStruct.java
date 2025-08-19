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
public final class CommentWordsRecommendStruct extends Message<CommentWordsRecommendStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("zero_comment")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public List<String> zeroComment;
    public static final Parcelable.Creator<CommentWordsRecommendStruct> CREATOR = new C445510HSg(CommentWordsRecommendStruct.class);
    public static final ProtoAdapter<CommentWordsRecommendStruct> ADAPTER = new ProtoAdapter_CommentWordsRecommendStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeStringList(this.zeroComment);
    }

    public static final class ProtoAdapter_CommentWordsRecommendStruct extends ProtoAdapter<CommentWordsRecommendStruct> {
        public ProtoAdapter_CommentWordsRecommendStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, CommentWordsRecommendStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CommentWordsRecommendStruct commentWordsRecommendStruct) {
            return ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(1, commentWordsRecommendStruct.zeroComment) + commentWordsRecommendStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CommentWordsRecommendStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.zero_comment.add(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CommentWordsRecommendStruct commentWordsRecommendStruct) {
            ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 1, commentWordsRecommendStruct.zeroComment);
            protoWriter.writeBytes(commentWordsRecommendStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<CommentWordsRecommendStruct, Builder> {
        public List<String> zero_comment = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public CommentWordsRecommendStruct build() {
            return new CommentWordsRecommendStruct(this.zero_comment, buildUnknownFields());
        }

        public Builder zero_comment(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.zero_comment = list;
            return this;
        }
    }

    public CommentWordsRecommendStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.zeroComment);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.zero_comment = Internal.copyOf("zeroComment", this.zeroComment);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<String> list = this.zeroComment;
        if (list != null && !list.isEmpty()) {
            sb.append(", zero_comment=");
            sb.append(this.zeroComment);
        }
        sb.replace(0, 2, "CommentWordsRecommendStruct{");
        sb.append('}');
        return sb.toString();
    }

    public CommentWordsRecommendStruct(List<String> list) {
        this(list, ByteString.EMPTY);
    }

    public CommentWordsRecommendStruct(Parcel parcel) {
        super(parcel);
        this.zeroComment = parcel.createStringArrayList();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CommentWordsRecommendStruct)) {
            return false;
        }
        CommentWordsRecommendStruct commentWordsRecommendStruct = (CommentWordsRecommendStruct) obj;
        if (unknownFields().equals(commentWordsRecommendStruct.unknownFields()) && Internal.equals(this.zeroComment, commentWordsRecommendStruct.zeroComment)) {
            return true;
        }
        return false;
    }

    public CommentWordsRecommendStruct(List<String> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.zeroComment = Internal.immutableCopyOf("zeroComment", list);
    }
}
