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
public final class ActorInfoStruct extends Message<ActorInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("avatar")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 1)
    public UrlModel avatar;

    @SerializedName("name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String name;

    @SerializedName("role")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String role;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int type;
    public static final Parcelable.Creator<ActorInfoStruct> CREATOR = new C445510HSg(ActorInfoStruct.class);
    public static final ProtoAdapter<ActorInfoStruct> ADAPTER = new ProtoAdapter_ActorInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.avatar, i);
        parcel.writeString(this.name);
        parcel.writeString(this.role);
        parcel.writeInt(this.type);
    }

    public static final class ProtoAdapter_ActorInfoStruct extends ProtoAdapter<ActorInfoStruct> {
        public ProtoAdapter_ActorInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ActorInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ActorInfoStruct actorInfoStruct) {
            int iEncodedSizeWithTag = UrlModel.ADAPTER.encodedSizeWithTag(1, actorInfoStruct.avatar);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, actorInfoStruct.name) + protoAdapter.encodedSizeWithTag(3, actorInfoStruct.role) + ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(actorInfoStruct.type)) + actorInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ActorInfoStruct decode(ProtoReader protoReader) {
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
                                    builder.type(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.role(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.name(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.avatar(UrlModel.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ActorInfoStruct actorInfoStruct) {
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 1, actorInfoStruct.avatar);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, actorInfoStruct.name);
            protoAdapter.encodeWithTag(protoWriter, 3, actorInfoStruct.role);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(actorInfoStruct.type));
            protoWriter.writeBytes(actorInfoStruct.unknownFields());
        }
    }

    public ActorInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ActorInfoStruct, Builder> {
        public UrlModel avatar;
        public String name;
        public String role;
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public ActorInfoStruct build() {
            return new ActorInfoStruct(this.avatar, this.name, this.role, Integer.valueOf(this.type), buildUnknownFields());
        }

        public Builder avatar(UrlModel urlModel) {
            this.avatar = urlModel;
            return this;
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }

        public Builder role(String str) {
            this.role = str;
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

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.avatar = this.avatar;
        builder.name = this.name;
        builder.role = this.role;
        builder.type = this.type;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.avatar, this.name, this.role, Integer.valueOf(this.type));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.avatar != null) {
            sb.append(", avatar=");
            sb.append(this.avatar);
        }
        if (this.name != null) {
            sb.append(", name=");
            sb.append(this.name);
        }
        if (this.role != null) {
            sb.append(", role=");
            sb.append(this.role);
        }
        sb.append(", type=");
        sb.append(this.type);
        sb.replace(0, 2, "ActorInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ActorInfoStruct(Parcel parcel) {
        super(parcel);
        this.avatar = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.name = parcel.readString();
        this.role = parcel.readString();
        this.type = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ActorInfoStruct)) {
            return false;
        }
        ActorInfoStruct actorInfoStruct = (ActorInfoStruct) obj;
        if (unknownFields().equals(actorInfoStruct.unknownFields()) && Internal.equals(this.avatar, actorInfoStruct.avatar) && Internal.equals(this.name, actorInfoStruct.name) && Internal.equals(this.role, actorInfoStruct.role) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(actorInfoStruct.type))) {
            return true;
        }
        return false;
    }

    public ActorInfoStruct(UrlModel urlModel, String str, String str2, Integer num) {
        this(urlModel, str, str2, num, ByteString.EMPTY);
    }

    public ActorInfoStruct(UrlModel urlModel, String str, String str2, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.avatar = urlModel;
        this.name = str;
        this.role = str2;
        this.type = num.intValue();
    }
}
