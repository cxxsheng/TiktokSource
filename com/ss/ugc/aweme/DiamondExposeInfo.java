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
public final class DiamondExposeInfo extends Message<DiamondExposeInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("backend_type_code_l1")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String backendTypeCodeL1;

    @SerializedName("scene_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String sceneType;
    public static final Parcelable.Creator<DiamondExposeInfo> CREATOR = new C445510HSg(DiamondExposeInfo.class);
    public static final ProtoAdapter<DiamondExposeInfo> ADAPTER = new ProtoAdapter_DiamondExposeInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.backendTypeCodeL1);
        parcel.writeString(this.sceneType);
    }

    public static final class ProtoAdapter_DiamondExposeInfo extends ProtoAdapter<DiamondExposeInfo> {
        public ProtoAdapter_DiamondExposeInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, DiamondExposeInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DiamondExposeInfo diamondExposeInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, diamondExposeInfo.backendTypeCodeL1) + protoAdapter.encodedSizeWithTag(2, diamondExposeInfo.sceneType) + diamondExposeInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DiamondExposeInfo decode(ProtoReader protoReader) {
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
                            builder.scene_type(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.backend_type_code_l1(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DiamondExposeInfo diamondExposeInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, diamondExposeInfo.backendTypeCodeL1);
            protoAdapter.encodeWithTag(protoWriter, 2, diamondExposeInfo.sceneType);
            protoWriter.writeBytes(diamondExposeInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<DiamondExposeInfo, Builder> {
        public String backend_type_code_l1;
        public String scene_type;

        @Override // com.squareup.wire.Message.Builder
        public DiamondExposeInfo build() {
            return new DiamondExposeInfo(this.backend_type_code_l1, this.scene_type, buildUnknownFields());
        }

        public Builder backend_type_code_l1(String str) {
            this.backend_type_code_l1 = str;
            return this;
        }

        public Builder scene_type(String str) {
            this.scene_type = str;
            return this;
        }
    }

    public DiamondExposeInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.backend_type_code_l1 = this.backendTypeCodeL1;
        builder.scene_type = this.sceneType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.backendTypeCodeL1, this.sceneType);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.backendTypeCodeL1 != null) {
            sb.append(", backend_type_code_l1=");
            sb.append(this.backendTypeCodeL1);
        }
        if (this.sceneType != null) {
            sb.append(", scene_type=");
            sb.append(this.sceneType);
        }
        sb.replace(0, 2, "DiamondExposeInfo{");
        sb.append('}');
        return sb.toString();
    }

    public DiamondExposeInfo(Parcel parcel) {
        super(parcel);
        this.backendTypeCodeL1 = parcel.readString();
        this.sceneType = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DiamondExposeInfo)) {
            return false;
        }
        DiamondExposeInfo diamondExposeInfo = (DiamondExposeInfo) obj;
        if (unknownFields().equals(diamondExposeInfo.unknownFields()) && Internal.equals(this.backendTypeCodeL1, diamondExposeInfo.backendTypeCodeL1) && Internal.equals(this.sceneType, diamondExposeInfo.sceneType)) {
            return true;
        }
        return false;
    }

    public DiamondExposeInfo(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public DiamondExposeInfo(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.backendTypeCodeL1 = str;
        this.sceneType = str2;
    }
}
