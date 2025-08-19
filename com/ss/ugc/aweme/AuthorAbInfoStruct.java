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
public final class AuthorAbInfoStruct extends Message<AuthorAbInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("disable_fast_comment_friend")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean disableFastCommentFriend;
    public static final Parcelable.Creator<AuthorAbInfoStruct> CREATOR = new C445510HSg(AuthorAbInfoStruct.class);
    public static final ProtoAdapter<AuthorAbInfoStruct> ADAPTER = new ProtoAdapter_AuthorAbInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.disableFastCommentFriend ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_AuthorAbInfoStruct extends ProtoAdapter<AuthorAbInfoStruct> {
        public ProtoAdapter_AuthorAbInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, AuthorAbInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AuthorAbInfoStruct authorAbInfoStruct) {
            return ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(authorAbInfoStruct.disableFastCommentFriend)) + authorAbInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AuthorAbInfoStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.disable_fast_comment_friend(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AuthorAbInfoStruct authorAbInfoStruct) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(authorAbInfoStruct.disableFastCommentFriend));
            protoWriter.writeBytes(authorAbInfoStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<AuthorAbInfoStruct, Builder> {
        public boolean disable_fast_comment_friend;

        @Override // com.squareup.wire.Message.Builder
        public AuthorAbInfoStruct build() {
            return new AuthorAbInfoStruct(Boolean.valueOf(this.disable_fast_comment_friend), buildUnknownFields());
        }

        public Builder disable_fast_comment_friend(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.disable_fast_comment_friend = bool.booleanValue();
            return this;
        }
    }

    public AuthorAbInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.disableFastCommentFriend));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.disable_fast_comment_friend = this.disableFastCommentFriend;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", disable_fast_comment_friend=");
        sb.append(this.disableFastCommentFriend);
        sb.replace(0, 2, "AuthorAbInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public AuthorAbInfoStruct(Boolean bool) {
        this(bool, ByteString.EMPTY);
    }

    public AuthorAbInfoStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.disableFastCommentFriend = z;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AuthorAbInfoStruct)) {
            return false;
        }
        AuthorAbInfoStruct authorAbInfoStruct = (AuthorAbInfoStruct) obj;
        if (unknownFields().equals(authorAbInfoStruct.unknownFields()) && Internal.equals(Boolean.valueOf(this.disableFastCommentFriend), Boolean.valueOf(authorAbInfoStruct.disableFastCommentFriend))) {
            return true;
        }
        return false;
    }

    public AuthorAbInfoStruct(Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.disableFastCommentFriend = bool.booleanValue();
    }
}
