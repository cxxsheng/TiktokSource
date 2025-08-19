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
public final class MusicCardUrlModel extends Message<MusicCardUrlModel, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("template_prefix")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String templatePrefix;

    @SerializedName("uri")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String uri;

    @SerializedName("urls")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public List<String> urls;
    public static final Parcelable.Creator<MusicCardUrlModel> CREATOR = new C445510HSg(MusicCardUrlModel.class);
    public static final ProtoAdapter<MusicCardUrlModel> ADAPTER = new ProtoAdapter_MusicCardUrlModel();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.uri);
        parcel.writeStringList(this.urls);
        parcel.writeString(this.templatePrefix);
    }

    public static final class ProtoAdapter_MusicCardUrlModel extends ProtoAdapter<MusicCardUrlModel> {
        public ProtoAdapter_MusicCardUrlModel() {
            super(FieldEncoding.LENGTH_DELIMITED, MusicCardUrlModel.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MusicCardUrlModel musicCardUrlModel) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, musicCardUrlModel.uri) + protoAdapter.asRepeated().encodedSizeWithTag(2, musicCardUrlModel.urls) + protoAdapter.encodedSizeWithTag(3, musicCardUrlModel.templatePrefix) + musicCardUrlModel.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MusicCardUrlModel decode(ProtoReader protoReader) {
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
                                builder.template_prefix(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.urls.add(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, MusicCardUrlModel musicCardUrlModel) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, musicCardUrlModel.uri);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, musicCardUrlModel.urls);
            protoAdapter.encodeWithTag(protoWriter, 3, musicCardUrlModel.templatePrefix);
            protoWriter.writeBytes(musicCardUrlModel.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MusicCardUrlModel, Builder> {
        public String template_prefix;
        public String uri;
        public List<String> urls = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public MusicCardUrlModel build() {
            return new MusicCardUrlModel(this.uri, this.urls, this.template_prefix, buildUnknownFields());
        }

        public Builder template_prefix(String str) {
            this.template_prefix = str;
            return this;
        }

        public Builder uri(String str) {
            this.uri = str;
            return this;
        }

        public Builder urls(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.urls = list;
            return this;
        }
    }

    public MusicCardUrlModel() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.uri = this.uri;
        builder.urls = Internal.copyOf("urls", this.urls);
        builder.template_prefix = this.templatePrefix;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.uri, this.urls, this.templatePrefix);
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
        List<String> list = this.urls;
        if (list != null && !list.isEmpty()) {
            sb.append(", urls=");
            sb.append(this.urls);
        }
        if (this.templatePrefix != null) {
            sb.append(", template_prefix=");
            sb.append(this.templatePrefix);
        }
        sb.replace(0, 2, "MusicCardUrlModel{");
        sb.append('}');
        return sb.toString();
    }

    public MusicCardUrlModel(Parcel parcel) {
        super(parcel);
        this.uri = parcel.readString();
        this.urls = parcel.createStringArrayList();
        this.templatePrefix = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MusicCardUrlModel)) {
            return false;
        }
        MusicCardUrlModel musicCardUrlModel = (MusicCardUrlModel) obj;
        if (unknownFields().equals(musicCardUrlModel.unknownFields()) && Internal.equals(this.uri, musicCardUrlModel.uri) && Internal.equals(this.urls, musicCardUrlModel.urls) && Internal.equals(this.templatePrefix, musicCardUrlModel.templatePrefix)) {
            return true;
        }
        return false;
    }

    public MusicCardUrlModel(String str, List<String> list, String str2) {
        this(str, list, str2, ByteString.EMPTY);
    }

    public MusicCardUrlModel(String str, List<String> list, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.uri = str;
        this.urls = Internal.immutableCopyOf("urls", list);
        this.templatePrefix = str2;
    }
}
