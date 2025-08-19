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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class VSBarStruct extends Message<VSBarStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String content;
    public static final Parcelable.Creator<VSBarStruct> CREATOR = new C445510HSg(VSBarStruct.class);
    public static final ProtoAdapter<VSBarStruct> ADAPTER = new ProtoAdapter_VSBarStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.content);
    }

    public static final class ProtoAdapter_VSBarStruct extends ProtoAdapter<VSBarStruct> {
        public ProtoAdapter_VSBarStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, VSBarStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(VSBarStruct vSBarStruct) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, vSBarStruct.content) + vSBarStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public VSBarStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.content(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, VSBarStruct vSBarStruct) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, vSBarStruct.content);
            protoWriter.writeBytes(vSBarStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<VSBarStruct, Builder> {
        public String content;

        @Override // com.squareup.wire.Message.Builder
        public VSBarStruct build() {
            return new VSBarStruct(this.content, buildUnknownFields());
        }

        public Builder content(String str) {
            this.content = str;
            return this;
        }
    }

    public VSBarStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.content);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.content = this.content;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.content != null) {
            sb.append(", content=");
            sb.append(this.content);
        }
        sb.replace(0, 2, "VSBarStruct{");
        sb.append('}');
        return sb.toString();
    }

    public VSBarStruct(String str) {
        this(str, ByteString.EMPTY);
    }

    public VSBarStruct(Parcel parcel) {
        super(parcel);
        this.content = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VSBarStruct)) {
            return false;
        }
        VSBarStruct vSBarStruct = (VSBarStruct) obj;
        if (unknownFields().equals(vSBarStruct.unknownFields()) && Internal.equals(this.content, vSBarStruct.content)) {
            return true;
        }
        return false;
    }

    public VSBarStruct(String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.content = str;
    }
}
