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
public final class BookBarStruct extends Message<BookBarStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("book_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String bookId;

    @SerializedName("book_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String bookTitle;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String schema;
    public static final Parcelable.Creator<BookBarStruct> CREATOR = new C445510HSg(BookBarStruct.class);
    public static final ProtoAdapter<BookBarStruct> ADAPTER = new ProtoAdapter_BookBarStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.bookId);
        parcel.writeString(this.bookTitle);
        parcel.writeString(this.schema);
    }

    public static final class ProtoAdapter_BookBarStruct extends ProtoAdapter<BookBarStruct> {
        public ProtoAdapter_BookBarStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, BookBarStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BookBarStruct bookBarStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, bookBarStruct.bookId) + protoAdapter.encodedSizeWithTag(2, bookBarStruct.bookTitle) + protoAdapter.encodedSizeWithTag(3, bookBarStruct.schema) + bookBarStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BookBarStruct decode(ProtoReader protoReader) {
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
                                builder.schema(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.book_title(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.book_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BookBarStruct bookBarStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, bookBarStruct.bookId);
            protoAdapter.encodeWithTag(protoWriter, 2, bookBarStruct.bookTitle);
            protoAdapter.encodeWithTag(protoWriter, 3, bookBarStruct.schema);
            protoWriter.writeBytes(bookBarStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BookBarStruct, Builder> {
        public String book_id;
        public String book_title;
        public String schema;

        @Override // com.squareup.wire.Message.Builder
        public BookBarStruct build() {
            return new BookBarStruct(this.book_id, this.book_title, this.schema, buildUnknownFields());
        }

        public Builder book_id(String str) {
            this.book_id = str;
            return this;
        }

        public Builder book_title(String str) {
            this.book_title = str;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }
    }

    public BookBarStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.book_id = this.bookId;
        builder.book_title = this.bookTitle;
        builder.schema = this.schema;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.bookId, this.bookTitle, this.schema);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.bookId != null) {
            sb.append(", book_id=");
            sb.append(this.bookId);
        }
        if (this.bookTitle != null) {
            sb.append(", book_title=");
            sb.append(this.bookTitle);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        sb.replace(0, 2, "BookBarStruct{");
        sb.append('}');
        return sb.toString();
    }

    public BookBarStruct(Parcel parcel) {
        super(parcel);
        this.bookId = parcel.readString();
        this.bookTitle = parcel.readString();
        this.schema = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BookBarStruct)) {
            return false;
        }
        BookBarStruct bookBarStruct = (BookBarStruct) obj;
        if (unknownFields().equals(bookBarStruct.unknownFields()) && Internal.equals(this.bookId, bookBarStruct.bookId) && Internal.equals(this.bookTitle, bookBarStruct.bookTitle) && Internal.equals(this.schema, bookBarStruct.schema)) {
            return true;
        }
        return false;
    }

    public BookBarStruct(String str, String str2, String str3) {
        this(str, str2, str3, ByteString.EMPTY);
    }

    public BookBarStruct(String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.bookId = str;
        this.bookTitle = str2;
        this.schema = str3;
    }
}
