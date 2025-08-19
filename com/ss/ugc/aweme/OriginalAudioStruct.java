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
public final class OriginalAudioStruct extends Message<OriginalAudioStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("play_url")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 1)
    public UrlModel playUrl;

    @SerializedName("vid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String vid;

    @SerializedName("volume")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 3)
    public double volume;
    public static final Parcelable.Creator<OriginalAudioStruct> CREATOR = new C445510HSg(OriginalAudioStruct.class);
    public static final ProtoAdapter<OriginalAudioStruct> ADAPTER = new ProtoAdapter_OriginalAudioStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.playUrl, i);
        parcel.writeString(this.vid);
        parcel.writeDouble(this.volume);
    }

    public static final class ProtoAdapter_OriginalAudioStruct extends ProtoAdapter<OriginalAudioStruct> {
        public ProtoAdapter_OriginalAudioStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, OriginalAudioStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(OriginalAudioStruct originalAudioStruct) {
            return UrlModel.ADAPTER.encodedSizeWithTag(1, originalAudioStruct.playUrl) + ProtoAdapter.STRING.encodedSizeWithTag(2, originalAudioStruct.vid) + ProtoAdapter.DOUBLE.encodedSizeWithTag(3, Double.valueOf(originalAudioStruct.volume)) + originalAudioStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public OriginalAudioStruct decode(ProtoReader protoReader) {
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
                                builder.volume(ProtoAdapter.DOUBLE.decode(protoReader));
                            }
                        } else {
                            builder.vid(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.play_url(UrlModel.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, OriginalAudioStruct originalAudioStruct) {
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 1, originalAudioStruct.playUrl);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, originalAudioStruct.vid);
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 3, Double.valueOf(originalAudioStruct.volume));
            protoWriter.writeBytes(originalAudioStruct.unknownFields());
        }
    }

    public OriginalAudioStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<OriginalAudioStruct, Builder> {
        public UrlModel play_url;
        public String vid;
        public double volume;

        @Override // com.squareup.wire.Message.Builder
        public OriginalAudioStruct build() {
            return new OriginalAudioStruct(this.play_url, this.vid, Double.valueOf(this.volume), buildUnknownFields());
        }

        public Builder play_url(UrlModel urlModel) {
            this.play_url = urlModel;
            return this;
        }

        public Builder vid(String str) {
            this.vid = str;
            return this;
        }

        public Builder volume(Double d) {
            if (d == null) {
                return this;
            }
            this.volume = d.doubleValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.play_url = this.playUrl;
        builder.vid = this.vid;
        builder.volume = this.volume;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.playUrl, this.vid, Double.valueOf(this.volume));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.playUrl != null) {
            sb.append(", play_url=");
            sb.append(this.playUrl);
        }
        if (this.vid != null) {
            sb.append(", vid=");
            sb.append(this.vid);
        }
        sb.append(", volume=");
        sb.append(this.volume);
        sb.replace(0, 2, "OriginalAudioStruct{");
        sb.append('}');
        return sb.toString();
    }

    public OriginalAudioStruct(Parcel parcel) {
        super(parcel);
        this.playUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.vid = parcel.readString();
        this.volume = parcel.readDouble();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OriginalAudioStruct)) {
            return false;
        }
        OriginalAudioStruct originalAudioStruct = (OriginalAudioStruct) obj;
        if (unknownFields().equals(originalAudioStruct.unknownFields()) && Internal.equals(this.playUrl, originalAudioStruct.playUrl) && Internal.equals(this.vid, originalAudioStruct.vid) && Internal.equals(Double.valueOf(this.volume), Double.valueOf(originalAudioStruct.volume))) {
            return true;
        }
        return false;
    }

    public OriginalAudioStruct(UrlModel urlModel, String str, Double d) {
        this(urlModel, str, d, ByteString.EMPTY);
    }

    public OriginalAudioStruct(UrlModel urlModel, String str, Double d, ByteString byteString) {
        super(ADAPTER, byteString);
        this.playUrl = urlModel;
        this.vid = str;
        this.volume = d.doubleValue();
    }
}
