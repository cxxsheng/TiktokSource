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
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class UserVirtualEmotionStruct extends Message<UserVirtualEmotionStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 2)
    public UrlModel icon;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String text;
    public static final Parcelable.Creator<UserVirtualEmotionStruct> CREATOR = new C445510HSg(UserVirtualEmotionStruct.class);
    public static final ProtoAdapter<UserVirtualEmotionStruct> ADAPTER = new ProtoAdapter_UserVirtualEmotionStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.text);
        parcel.writeParcelable(this.icon, i);
    }

    public static final class ProtoAdapter_UserVirtualEmotionStruct extends ProtoAdapter<UserVirtualEmotionStruct> {
        public ProtoAdapter_UserVirtualEmotionStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, UserVirtualEmotionStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UserVirtualEmotionStruct userVirtualEmotionStruct) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, userVirtualEmotionStruct.text) + UrlModel.ADAPTER.encodedSizeWithTag(2, userVirtualEmotionStruct.icon) + userVirtualEmotionStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UserVirtualEmotionStruct decode(ProtoReader protoReader) {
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
                            builder.icon(UrlModel.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, UserVirtualEmotionStruct userVirtualEmotionStruct) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, userVirtualEmotionStruct.text);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 2, userVirtualEmotionStruct.icon);
            protoWriter.writeBytes(userVirtualEmotionStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<UserVirtualEmotionStruct, Builder> {
        public UrlModel icon;
        public String text;

        @Override // com.squareup.wire.Message.Builder
        public UserVirtualEmotionStruct build() {
            return new UserVirtualEmotionStruct(this.text, this.icon, buildUnknownFields());
        }

        public Builder icon(UrlModel urlModel) {
            this.icon = urlModel;
            return this;
        }

        public Builder text(String str) {
            this.text = str;
            return this;
        }
    }

    public UserVirtualEmotionStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.text = this.text;
        builder.icon = this.icon;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.text, this.icon);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        sb.replace(0, 2, "UserVirtualEmotionStruct{");
        sb.append('}');
        return sb.toString();
    }

    public UserVirtualEmotionStruct(Parcel parcel) {
        super(parcel);
        this.text = parcel.readString();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UserVirtualEmotionStruct)) {
            return false;
        }
        UserVirtualEmotionStruct userVirtualEmotionStruct = (UserVirtualEmotionStruct) obj;
        if (unknownFields().equals(userVirtualEmotionStruct.unknownFields()) && Internal.equals(this.text, userVirtualEmotionStruct.text) && Internal.equals(this.icon, userVirtualEmotionStruct.icon)) {
            return true;
        }
        return false;
    }

    public UserVirtualEmotionStruct(String str, UrlModel urlModel) {
        this(str, urlModel, ByteString.EMPTY);
    }

    public UserVirtualEmotionStruct(String str, UrlModel urlModel, ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.icon = urlModel;
    }
}
