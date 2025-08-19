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
public final class AwemeLiteFeedFissionStruct extends Message<AwemeLiteFeedFissionStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("invite_token")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String inviteToken;
    public static final Parcelable.Creator<AwemeLiteFeedFissionStruct> CREATOR = new C445510HSg(AwemeLiteFeedFissionStruct.class);
    public static final ProtoAdapter<AwemeLiteFeedFissionStruct> ADAPTER = new ProtoAdapter_AwemeLiteFeedFissionStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.inviteToken);
    }

    public static final class ProtoAdapter_AwemeLiteFeedFissionStruct extends ProtoAdapter<AwemeLiteFeedFissionStruct> {
        public ProtoAdapter_AwemeLiteFeedFissionStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, AwemeLiteFeedFissionStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AwemeLiteFeedFissionStruct awemeLiteFeedFissionStruct) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, awemeLiteFeedFissionStruct.inviteToken) + awemeLiteFeedFissionStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AwemeLiteFeedFissionStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.invite_token(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AwemeLiteFeedFissionStruct awemeLiteFeedFissionStruct) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, awemeLiteFeedFissionStruct.inviteToken);
            protoWriter.writeBytes(awemeLiteFeedFissionStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<AwemeLiteFeedFissionStruct, Builder> {
        public String invite_token;

        @Override // com.squareup.wire.Message.Builder
        public AwemeLiteFeedFissionStruct build() {
            return new AwemeLiteFeedFissionStruct(this.invite_token, buildUnknownFields());
        }

        public Builder invite_token(String str) {
            this.invite_token = str;
            return this;
        }
    }

    public AwemeLiteFeedFissionStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.inviteToken);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.invite_token = this.inviteToken;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.inviteToken != null) {
            sb.append(", invite_token=");
            sb.append(this.inviteToken);
        }
        sb.replace(0, 2, "AwemeLiteFeedFissionStruct{");
        sb.append('}');
        return sb.toString();
    }

    public AwemeLiteFeedFissionStruct(String str) {
        this(str, ByteString.EMPTY);
    }

    public AwemeLiteFeedFissionStruct(Parcel parcel) {
        super(parcel);
        this.inviteToken = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AwemeLiteFeedFissionStruct)) {
            return false;
        }
        AwemeLiteFeedFissionStruct awemeLiteFeedFissionStruct = (AwemeLiteFeedFissionStruct) obj;
        if (unknownFields().equals(awemeLiteFeedFissionStruct.unknownFields()) && Internal.equals(this.inviteToken, awemeLiteFeedFissionStruct.inviteToken)) {
            return true;
        }
        return false;
    }

    public AwemeLiteFeedFissionStruct(String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.inviteToken = str;
    }
}
