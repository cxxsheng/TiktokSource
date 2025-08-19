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
public final class UserSelectExtraStruct extends Message<UserSelectExtraStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("detail_extra")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String detailExtra;

    @SerializedName("rec_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String recText;
    public static final Parcelable.Creator<UserSelectExtraStruct> CREATOR = new C445510HSg(UserSelectExtraStruct.class);
    public static final ProtoAdapter<UserSelectExtraStruct> ADAPTER = new ProtoAdapter_UserSelectExtraStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.recText);
        parcel.writeString(this.detailExtra);
    }

    public static final class ProtoAdapter_UserSelectExtraStruct extends ProtoAdapter<UserSelectExtraStruct> {
        public ProtoAdapter_UserSelectExtraStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, UserSelectExtraStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UserSelectExtraStruct userSelectExtraStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, userSelectExtraStruct.recText) + protoAdapter.encodedSizeWithTag(2, userSelectExtraStruct.detailExtra) + userSelectExtraStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UserSelectExtraStruct decode(ProtoReader protoReader) {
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
                            builder.detail_extra(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.rec_text(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, UserSelectExtraStruct userSelectExtraStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, userSelectExtraStruct.recText);
            protoAdapter.encodeWithTag(protoWriter, 2, userSelectExtraStruct.detailExtra);
            protoWriter.writeBytes(userSelectExtraStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<UserSelectExtraStruct, Builder> {
        public String detail_extra;
        public String rec_text;

        @Override // com.squareup.wire.Message.Builder
        public UserSelectExtraStruct build() {
            return new UserSelectExtraStruct(this.rec_text, this.detail_extra, buildUnknownFields());
        }

        public Builder detail_extra(String str) {
            this.detail_extra = str;
            return this;
        }

        public Builder rec_text(String str) {
            this.rec_text = str;
            return this;
        }
    }

    public UserSelectExtraStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.rec_text = this.recText;
        builder.detail_extra = this.detailExtra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.recText, this.detailExtra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.recText != null) {
            sb.append(", rec_text=");
            sb.append(this.recText);
        }
        if (this.detailExtra != null) {
            sb.append(", detail_extra=");
            sb.append(this.detailExtra);
        }
        sb.replace(0, 2, "UserSelectExtraStruct{");
        sb.append('}');
        return sb.toString();
    }

    public UserSelectExtraStruct(Parcel parcel) {
        super(parcel);
        this.recText = parcel.readString();
        this.detailExtra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UserSelectExtraStruct)) {
            return false;
        }
        UserSelectExtraStruct userSelectExtraStruct = (UserSelectExtraStruct) obj;
        if (unknownFields().equals(userSelectExtraStruct.unknownFields()) && Internal.equals(this.recText, userSelectExtraStruct.recText) && Internal.equals(this.detailExtra, userSelectExtraStruct.detailExtra)) {
            return true;
        }
        return false;
    }

    public UserSelectExtraStruct(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public UserSelectExtraStruct(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.recText = str;
        this.detailExtra = str2;
    }
}
