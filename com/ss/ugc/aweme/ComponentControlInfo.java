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
public final class ComponentControlInfo extends Message<ComponentControlInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("data_source_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String dataSourceUrl;
    public static final Parcelable.Creator<ComponentControlInfo> CREATOR = new C445510HSg(ComponentControlInfo.class);
    public static final ProtoAdapter<ComponentControlInfo> ADAPTER = new ProtoAdapter_ComponentControlInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.dataSourceUrl);
    }

    public static final class ProtoAdapter_ComponentControlInfo extends ProtoAdapter<ComponentControlInfo> {
        public ProtoAdapter_ComponentControlInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ComponentControlInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ComponentControlInfo componentControlInfo) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, componentControlInfo.dataSourceUrl) + componentControlInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ComponentControlInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.data_source_url(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ComponentControlInfo componentControlInfo) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, componentControlInfo.dataSourceUrl);
            protoWriter.writeBytes(componentControlInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ComponentControlInfo, Builder> {
        public String data_source_url;

        @Override // com.squareup.wire.Message.Builder
        public ComponentControlInfo build() {
            return new ComponentControlInfo(this.data_source_url, buildUnknownFields());
        }

        public Builder data_source_url(String str) {
            this.data_source_url = str;
            return this;
        }
    }

    public ComponentControlInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.dataSourceUrl);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.data_source_url = this.dataSourceUrl;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.dataSourceUrl != null) {
            sb.append(", data_source_url=");
            sb.append(this.dataSourceUrl);
        }
        sb.replace(0, 2, "ComponentControlInfo{");
        sb.append('}');
        return sb.toString();
    }

    public ComponentControlInfo(String str) {
        this(str, ByteString.EMPTY);
    }

    public ComponentControlInfo(Parcel parcel) {
        super(parcel);
        this.dataSourceUrl = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ComponentControlInfo)) {
            return false;
        }
        ComponentControlInfo componentControlInfo = (ComponentControlInfo) obj;
        if (unknownFields().equals(componentControlInfo.unknownFields()) && Internal.equals(this.dataSourceUrl, componentControlInfo.dataSourceUrl)) {
            return true;
        }
        return false;
    }

    public ComponentControlInfo(String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.dataSourceUrl = str;
    }
}
