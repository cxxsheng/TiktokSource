package com.ss.ugc.aweme;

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
public final class NearbyVideoAttributeStruct extends Message<NearbyVideoAttributeStruct, Builder> {
    public static final ProtoAdapter<NearbyVideoAttributeStruct> ADAPTER = new ProtoAdapter_NearbyVideoAttributeStruct();
    public static final long serialVersionUID = 0;

    @SerializedName("has_spu_service")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int hasSpuService;

    @SerializedName("is_local_life_video")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int isLocalLifeVideo;

    @SerializedName("snackbar")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String snackbar;

    public static final class ProtoAdapter_NearbyVideoAttributeStruct extends ProtoAdapter<NearbyVideoAttributeStruct> {
        public ProtoAdapter_NearbyVideoAttributeStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, NearbyVideoAttributeStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(NearbyVideoAttributeStruct nearbyVideoAttributeStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, Integer.valueOf(nearbyVideoAttributeStruct.isLocalLifeVideo)) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(nearbyVideoAttributeStruct.hasSpuService)) + ProtoAdapter.STRING.encodedSizeWithTag(3, nearbyVideoAttributeStruct.snackbar) + nearbyVideoAttributeStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public NearbyVideoAttributeStruct decode(ProtoReader protoReader) {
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
                                builder.snackbar(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.has_spu_service(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.is_local_life_video(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, NearbyVideoAttributeStruct nearbyVideoAttributeStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(nearbyVideoAttributeStruct.isLocalLifeVideo));
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(nearbyVideoAttributeStruct.hasSpuService));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, nearbyVideoAttributeStruct.snackbar);
            protoWriter.writeBytes(nearbyVideoAttributeStruct.unknownFields());
        }
    }

    public NearbyVideoAttributeStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<NearbyVideoAttributeStruct, Builder> {
        public int has_spu_service;
        public int is_local_life_video;
        public String snackbar;

        @Override // com.squareup.wire.Message.Builder
        public NearbyVideoAttributeStruct build() {
            return new NearbyVideoAttributeStruct(Integer.valueOf(this.is_local_life_video), Integer.valueOf(this.has_spu_service), this.snackbar, buildUnknownFields());
        }

        public Builder snackbar(String str) {
            this.snackbar = str;
            return this;
        }

        public Builder has_spu_service(Integer num) {
            if (num == null) {
                return this;
            }
            this.has_spu_service = num.intValue();
            return this;
        }

        public Builder is_local_life_video(Integer num) {
            if (num == null) {
                return this;
            }
            this.is_local_life_video = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.is_local_life_video = this.isLocalLifeVideo;
        builder.has_spu_service = this.hasSpuService;
        builder.snackbar = this.snackbar;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.isLocalLifeVideo), Integer.valueOf(this.hasSpuService), this.snackbar);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", is_local_life_video=");
        sb.append(this.isLocalLifeVideo);
        sb.append(", has_spu_service=");
        sb.append(this.hasSpuService);
        if (this.snackbar != null) {
            sb.append(", snackbar=");
            sb.append(this.snackbar);
        }
        sb.replace(0, 2, "NearbyVideoAttributeStruct{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NearbyVideoAttributeStruct)) {
            return false;
        }
        NearbyVideoAttributeStruct nearbyVideoAttributeStruct = (NearbyVideoAttributeStruct) obj;
        if (unknownFields().equals(nearbyVideoAttributeStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.isLocalLifeVideo), Integer.valueOf(nearbyVideoAttributeStruct.isLocalLifeVideo)) && Internal.equals(Integer.valueOf(this.hasSpuService), Integer.valueOf(nearbyVideoAttributeStruct.hasSpuService)) && Internal.equals(this.snackbar, nearbyVideoAttributeStruct.snackbar)) {
            return true;
        }
        return false;
    }

    public NearbyVideoAttributeStruct(Integer num, Integer num2, String str) {
        this(num, num2, str, ByteString.EMPTY);
    }

    public NearbyVideoAttributeStruct(Integer num, Integer num2, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.isLocalLifeVideo = num.intValue();
        this.hasSpuService = num2.intValue();
        this.snackbar = str;
    }
}
