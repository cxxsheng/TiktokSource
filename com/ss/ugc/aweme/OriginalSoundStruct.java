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
public final class OriginalSoundStruct extends Message<OriginalSoundStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("play_addr")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 1)
    public UrlModel playAddr;
    public static final Parcelable.Creator<OriginalSoundStruct> CREATOR = new C445510HSg(OriginalSoundStruct.class);
    public static final ProtoAdapter<OriginalSoundStruct> ADAPTER = new ProtoAdapter_OriginalSoundStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.playAddr, i);
    }

    public static final class ProtoAdapter_OriginalSoundStruct extends ProtoAdapter<OriginalSoundStruct> {
        public ProtoAdapter_OriginalSoundStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, OriginalSoundStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(OriginalSoundStruct originalSoundStruct) {
            return UrlModel.ADAPTER.encodedSizeWithTag(1, originalSoundStruct.playAddr) + originalSoundStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public OriginalSoundStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.play_addr(UrlModel.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, OriginalSoundStruct originalSoundStruct) {
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 1, originalSoundStruct.playAddr);
            protoWriter.writeBytes(originalSoundStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<OriginalSoundStruct, Builder> {
        public UrlModel play_addr;

        @Override // com.squareup.wire.Message.Builder
        public OriginalSoundStruct build() {
            return new OriginalSoundStruct(this.play_addr, buildUnknownFields());
        }

        public Builder play_addr(UrlModel urlModel) {
            this.play_addr = urlModel;
            return this;
        }
    }

    public OriginalSoundStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.playAddr);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.play_addr = this.playAddr;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.playAddr != null) {
            sb.append(", play_addr=");
            sb.append(this.playAddr);
        }
        sb.replace(0, 2, "OriginalSoundStruct{");
        sb.append('}');
        return sb.toString();
    }

    public OriginalSoundStruct(UrlModel urlModel) {
        this(urlModel, ByteString.EMPTY);
    }

    public OriginalSoundStruct(Parcel parcel) {
        super(parcel);
        this.playAddr = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OriginalSoundStruct)) {
            return false;
        }
        OriginalSoundStruct originalSoundStruct = (OriginalSoundStruct) obj;
        if (unknownFields().equals(originalSoundStruct.unknownFields()) && Internal.equals(this.playAddr, originalSoundStruct.playAddr)) {
            return true;
        }
        return false;
    }

    public OriginalSoundStruct(UrlModel urlModel, ByteString byteString) {
        super(ADAPTER, byteString);
        this.playAddr = urlModel;
    }
}
