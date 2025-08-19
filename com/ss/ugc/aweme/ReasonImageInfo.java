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
public final class ReasonImageInfo extends Message<ReasonImageInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("uri")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String uri;

    @SerializedName("url_list")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public List<String> urlList;
    public static final Parcelable.Creator<ReasonImageInfo> CREATOR = new C445510HSg(ReasonImageInfo.class);
    public static final ProtoAdapter<ReasonImageInfo> ADAPTER = new ProtoAdapter_ReasonImageInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.uri);
        parcel.writeStringList(this.urlList);
    }

    public static final class ProtoAdapter_ReasonImageInfo extends ProtoAdapter<ReasonImageInfo> {
        public ProtoAdapter_ReasonImageInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ReasonImageInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ReasonImageInfo reasonImageInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, reasonImageInfo.uri) + protoAdapter.asRepeated().encodedSizeWithTag(2, reasonImageInfo.urlList) + reasonImageInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ReasonImageInfo decode(ProtoReader protoReader) {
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
                            builder.url_list.add(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.uri(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ReasonImageInfo reasonImageInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, reasonImageInfo.uri);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, reasonImageInfo.urlList);
            protoWriter.writeBytes(reasonImageInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ReasonImageInfo, Builder> {
        public String uri;
        public List<String> url_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ReasonImageInfo build() {
            return new ReasonImageInfo(this.uri, this.url_list, buildUnknownFields());
        }

        public Builder uri(String str) {
            this.uri = str;
            return this;
        }

        public Builder url_list(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.url_list = list;
            return this;
        }
    }

    public ReasonImageInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.uri = this.uri;
        builder.url_list = Internal.copyOf("urlList", this.urlList);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.uri, this.urlList);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.uri != null) {
            sb.append(", uri=");
            sb.append(this.uri);
        }
        List<String> list = this.urlList;
        if (list != null && !list.isEmpty()) {
            sb.append(", url_list=");
            sb.append(this.urlList);
        }
        sb.replace(0, 2, "ReasonImageInfo{");
        sb.append('}');
        return sb.toString();
    }

    public ReasonImageInfo(Parcel parcel) {
        super(parcel);
        this.uri = parcel.readString();
        this.urlList = parcel.createStringArrayList();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReasonImageInfo)) {
            return false;
        }
        ReasonImageInfo reasonImageInfo = (ReasonImageInfo) obj;
        if (unknownFields().equals(reasonImageInfo.unknownFields()) && Internal.equals(this.uri, reasonImageInfo.uri) && Internal.equals(this.urlList, reasonImageInfo.urlList)) {
            return true;
        }
        return false;
    }

    public ReasonImageInfo(String str, List<String> list) {
        this(str, list, ByteString.EMPTY);
    }

    public ReasonImageInfo(String str, List<String> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.uri = str;
        this.urlList = Internal.immutableCopyOf("urlList", list);
    }
}
