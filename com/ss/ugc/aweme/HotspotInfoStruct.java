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
public final class HotspotInfoStruct extends Message<HotspotInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("hotspot_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String hotspotId;

    @SerializedName("hotspot_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String hotspotText;
    public static final Parcelable.Creator<HotspotInfoStruct> CREATOR = new C445510HSg(HotspotInfoStruct.class);
    public static final ProtoAdapter<HotspotInfoStruct> ADAPTER = new ProtoAdapter_HotspotInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.hotspotId);
        parcel.writeString(this.hotspotText);
    }

    public static final class ProtoAdapter_HotspotInfoStruct extends ProtoAdapter<HotspotInfoStruct> {
        public ProtoAdapter_HotspotInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, HotspotInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(HotspotInfoStruct hotspotInfoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, hotspotInfoStruct.hotspotId) + protoAdapter.encodedSizeWithTag(2, hotspotInfoStruct.hotspotText) + hotspotInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public HotspotInfoStruct decode(ProtoReader protoReader) {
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
                            builder.hotspot_text(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.hotspot_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, HotspotInfoStruct hotspotInfoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, hotspotInfoStruct.hotspotId);
            protoAdapter.encodeWithTag(protoWriter, 2, hotspotInfoStruct.hotspotText);
            protoWriter.writeBytes(hotspotInfoStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<HotspotInfoStruct, Builder> {
        public String hotspot_id;
        public String hotspot_text;

        @Override // com.squareup.wire.Message.Builder
        public HotspotInfoStruct build() {
            return new HotspotInfoStruct(this.hotspot_id, this.hotspot_text, buildUnknownFields());
        }

        public Builder hotspot_id(String str) {
            this.hotspot_id = str;
            return this;
        }

        public Builder hotspot_text(String str) {
            this.hotspot_text = str;
            return this;
        }
    }

    public HotspotInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.hotspot_id = this.hotspotId;
        builder.hotspot_text = this.hotspotText;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.hotspotId, this.hotspotText);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.hotspotId != null) {
            sb.append(", hotspot_id=");
            sb.append(this.hotspotId);
        }
        if (this.hotspotText != null) {
            sb.append(", hotspot_text=");
            sb.append(this.hotspotText);
        }
        sb.replace(0, 2, "HotspotInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public HotspotInfoStruct(Parcel parcel) {
        super(parcel);
        this.hotspotId = parcel.readString();
        this.hotspotText = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HotspotInfoStruct)) {
            return false;
        }
        HotspotInfoStruct hotspotInfoStruct = (HotspotInfoStruct) obj;
        if (unknownFields().equals(hotspotInfoStruct.unknownFields()) && Internal.equals(this.hotspotId, hotspotInfoStruct.hotspotId) && Internal.equals(this.hotspotText, hotspotInfoStruct.hotspotText)) {
            return true;
        }
        return false;
    }

    public HotspotInfoStruct(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public HotspotInfoStruct(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.hotspotId = str;
        this.hotspotText = str2;
    }
}
