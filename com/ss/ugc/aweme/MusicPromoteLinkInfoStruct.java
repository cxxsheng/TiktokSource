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
public final class MusicPromoteLinkInfoStruct extends Message<MusicPromoteLinkInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("open_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String openUrl;
    public static final Parcelable.Creator<MusicPromoteLinkInfoStruct> CREATOR = new C445510HSg(MusicPromoteLinkInfoStruct.class);
    public static final ProtoAdapter<MusicPromoteLinkInfoStruct> ADAPTER = new ProtoAdapter_MusicPromoteLinkInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.openUrl);
    }

    public static final class ProtoAdapter_MusicPromoteLinkInfoStruct extends ProtoAdapter<MusicPromoteLinkInfoStruct> {
        public ProtoAdapter_MusicPromoteLinkInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, MusicPromoteLinkInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MusicPromoteLinkInfoStruct musicPromoteLinkInfoStruct) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, musicPromoteLinkInfoStruct.openUrl) + musicPromoteLinkInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MusicPromoteLinkInfoStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.open_url(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MusicPromoteLinkInfoStruct musicPromoteLinkInfoStruct) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, musicPromoteLinkInfoStruct.openUrl);
            protoWriter.writeBytes(musicPromoteLinkInfoStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MusicPromoteLinkInfoStruct, Builder> {
        public String open_url;

        @Override // com.squareup.wire.Message.Builder
        public MusicPromoteLinkInfoStruct build() {
            return new MusicPromoteLinkInfoStruct(this.open_url, buildUnknownFields());
        }

        public Builder open_url(String str) {
            this.open_url = str;
            return this;
        }
    }

    public MusicPromoteLinkInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.openUrl);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.open_url = this.openUrl;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.openUrl != null) {
            sb.append(", open_url=");
            sb.append(this.openUrl);
        }
        sb.replace(0, 2, "MusicPromoteLinkInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public MusicPromoteLinkInfoStruct(String str) {
        this(str, ByteString.EMPTY);
    }

    public MusicPromoteLinkInfoStruct(Parcel parcel) {
        super(parcel);
        this.openUrl = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MusicPromoteLinkInfoStruct)) {
            return false;
        }
        MusicPromoteLinkInfoStruct musicPromoteLinkInfoStruct = (MusicPromoteLinkInfoStruct) obj;
        if (unknownFields().equals(musicPromoteLinkInfoStruct.unknownFields()) && Internal.equals(this.openUrl, musicPromoteLinkInfoStruct.openUrl)) {
            return true;
        }
        return false;
    }

    public MusicPromoteLinkInfoStruct(String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.openUrl = str;
    }
}
