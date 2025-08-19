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
public final class AlbumAdScene extends Message<AlbumAdScene, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("ad_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int adType;

    @SerializedName("open")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 1)
    public boolean open;

    @SerializedName("skip_ad_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int skipAdType;
    public static final Parcelable.Creator<AlbumAdScene> CREATOR = new C445510HSg(AlbumAdScene.class);
    public static final ProtoAdapter<AlbumAdScene> ADAPTER = new ProtoAdapter_AlbumAdScene();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.open ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.adType);
        parcel.writeInt(this.skipAdType);
    }

    public static final class ProtoAdapter_AlbumAdScene extends ProtoAdapter<AlbumAdScene> {
        public ProtoAdapter_AlbumAdScene() {
            super(FieldEncoding.LENGTH_DELIMITED, AlbumAdScene.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AlbumAdScene albumAdScene) {
            int iEncodedSizeWithTag = ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(albumAdScene.open));
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(albumAdScene.adType)) + protoAdapter.encodedSizeWithTag(3, Integer.valueOf(albumAdScene.skipAdType)) + albumAdScene.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AlbumAdScene decode(ProtoReader protoReader) {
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
                                builder.skip_ad_type(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.ad_type(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.open(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AlbumAdScene albumAdScene) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(albumAdScene.open));
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(albumAdScene.adType));
            protoAdapter.encodeWithTag(protoWriter, 3, Integer.valueOf(albumAdScene.skipAdType));
            protoWriter.writeBytes(albumAdScene.unknownFields());
        }
    }

    public AlbumAdScene() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AlbumAdScene, Builder> {
        public int ad_type;
        public boolean open;
        public int skip_ad_type;

        @Override // com.squareup.wire.Message.Builder
        public AlbumAdScene build() {
            return new AlbumAdScene(Boolean.valueOf(this.open), Integer.valueOf(this.ad_type), Integer.valueOf(this.skip_ad_type), buildUnknownFields());
        }

        public Builder ad_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.ad_type = num.intValue();
            return this;
        }

        public Builder open(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.open = bool.booleanValue();
            return this;
        }

        public Builder skip_ad_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.skip_ad_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.open = this.open;
        builder.ad_type = this.adType;
        builder.skip_ad_type = this.skipAdType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.open), Integer.valueOf(this.adType), Integer.valueOf(this.skipAdType));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", open=");
        sb.append(this.open);
        sb.append(", ad_type=");
        sb.append(this.adType);
        sb.append(", skip_ad_type=");
        sb.append(this.skipAdType);
        sb.replace(0, 2, "AlbumAdScene{");
        sb.append('}');
        return sb.toString();
    }

    public AlbumAdScene(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.open = z;
        this.adType = parcel.readInt();
        this.skipAdType = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AlbumAdScene)) {
            return false;
        }
        AlbumAdScene albumAdScene = (AlbumAdScene) obj;
        if (unknownFields().equals(albumAdScene.unknownFields()) && Internal.equals(Boolean.valueOf(this.open), Boolean.valueOf(albumAdScene.open)) && Internal.equals(Integer.valueOf(this.adType), Integer.valueOf(albumAdScene.adType)) && Internal.equals(Integer.valueOf(this.skipAdType), Integer.valueOf(albumAdScene.skipAdType))) {
            return true;
        }
        return false;
    }

    public AlbumAdScene(Boolean bool, Integer num, Integer num2) {
        this(bool, num, num2, ByteString.EMPTY);
    }

    public AlbumAdScene(Boolean bool, Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.open = bool.booleanValue();
        this.adType = num.intValue();
        this.skipAdType = num2.intValue();
    }
}
