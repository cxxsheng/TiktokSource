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
public final class LabelDataMap extends Message<LabelDataMap, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("data")
    @WireField(adapter = "com.ss.ugc.aweme.LabelData#ADAPTER", label = WireField.Label.REQUIRED, tag = 2)
    public LabelData data;

    @SerializedName("key")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String key;
    public static final Parcelable.Creator<LabelDataMap> CREATOR = new C445510HSg(LabelDataMap.class);
    public static final ProtoAdapter<LabelDataMap> ADAPTER = new ProtoAdapter_LabelDataMap();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.key);
        parcel.writeParcelable(this.data, i);
    }

    public static final class ProtoAdapter_LabelDataMap extends ProtoAdapter<LabelDataMap> {
        public ProtoAdapter_LabelDataMap() {
            super(FieldEncoding.LENGTH_DELIMITED, LabelDataMap.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LabelDataMap labelDataMap) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, labelDataMap.key) + LabelData.ADAPTER.encodedSizeWithTag(2, labelDataMap.data) + labelDataMap.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LabelDataMap decode(ProtoReader protoReader) {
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
                            builder.data(LabelData.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.key(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LabelDataMap labelDataMap) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, labelDataMap.key);
            LabelData.ADAPTER.encodeWithTag(protoWriter, 2, labelDataMap.data);
            protoWriter.writeBytes(labelDataMap.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<LabelDataMap, Builder> {
        public LabelData data;
        public String key;

        @Override // com.squareup.wire.Message.Builder
        public LabelDataMap build() {
            return new LabelDataMap(this.key, this.data, buildUnknownFields());
        }

        public Builder data(LabelData labelData) {
            this.data = labelData;
            return this;
        }

        public Builder key(String str) {
            this.key = str;
            return this;
        }
    }

    public LabelDataMap() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.key = this.key;
        builder.data = this.data;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.key, this.data);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.key != null) {
            sb.append(", key=");
            sb.append(this.key);
        }
        if (this.data != null) {
            sb.append(", data=");
            sb.append(this.data);
        }
        sb.replace(0, 2, "LabelDataMap{");
        sb.append('}');
        return sb.toString();
    }

    public LabelDataMap(Parcel parcel) {
        super(parcel);
        this.key = parcel.readString();
        this.data = (LabelData) parcel.readParcelable(LabelData.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LabelDataMap)) {
            return false;
        }
        LabelDataMap labelDataMap = (LabelDataMap) obj;
        if (unknownFields().equals(labelDataMap.unknownFields()) && Internal.equals(this.key, labelDataMap.key) && Internal.equals(this.data, labelDataMap.data)) {
            return true;
        }
        return false;
    }

    public LabelDataMap(String str, LabelData labelData) {
        this(str, labelData, ByteString.EMPTY);
    }

    public LabelDataMap(String str, LabelData labelData, ByteString byteString) {
        super(ADAPTER, byteString);
        this.key = str;
        this.data = labelData;
    }
}
