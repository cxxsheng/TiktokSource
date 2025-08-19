package com.ss.ugc.aweme;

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
public final class ImageCardStruct extends Message<ImageCardStruct, Builder> {
    public static final ProtoAdapter<ImageCardStruct> ADAPTER = new ProtoAdapter_ImageCardStruct();
    public static final long serialVersionUID = 0;

    @SerializedName("image_relate_user")
    @WireField(adapter = "com.ss.ugc.aweme.ImageRelateUserStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public List<ImageRelateUserStruct> imageRelateUser;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long type;

    public static final class ProtoAdapter_ImageCardStruct extends ProtoAdapter<ImageCardStruct> {
        public ProtoAdapter_ImageCardStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ImageCardStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ImageCardStruct imageCardStruct) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(imageCardStruct.type)) + ImageRelateUserStruct.ADAPTER.asRepeated().encodedSizeWithTag(2, imageCardStruct.imageRelateUser) + imageCardStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ImageCardStruct decode(ProtoReader protoReader) {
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
                            builder.image_relate_user.add(ImageRelateUserStruct.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.type(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ImageCardStruct imageCardStruct) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(imageCardStruct.type));
            ImageRelateUserStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, imageCardStruct.imageRelateUser);
            protoWriter.writeBytes(imageCardStruct.unknownFields());
        }
    }

    public ImageCardStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ImageCardStruct, Builder> {
        public List<ImageRelateUserStruct> image_relate_user = Internal.newMutableList();
        public long type;

        @Override // com.squareup.wire.Message.Builder
        public ImageCardStruct build() {
            return new ImageCardStruct(Long.valueOf(this.type), this.image_relate_user, buildUnknownFields());
        }

        public Builder image_relate_user(List<ImageRelateUserStruct> list) {
            Internal.checkElementsNotNull(list);
            this.image_relate_user = list;
            return this;
        }

        public Builder type(Long l) {
            if (l == null) {
                return this;
            }
            this.type = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.type = this.type;
        builder.image_relate_user = Internal.copyOf("imageRelateUser", this.imageRelateUser);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.type), this.imageRelateUser);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", type=");
        sb.append(this.type);
        List<ImageRelateUserStruct> list = this.imageRelateUser;
        if (list != null && !list.isEmpty()) {
            sb.append(", image_relate_user=");
            sb.append(this.imageRelateUser);
        }
        sb.replace(0, 2, "ImageCardStruct{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImageCardStruct)) {
            return false;
        }
        ImageCardStruct imageCardStruct = (ImageCardStruct) obj;
        if (unknownFields().equals(imageCardStruct.unknownFields()) && Internal.equals(Long.valueOf(this.type), Long.valueOf(imageCardStruct.type)) && Internal.equals(this.imageRelateUser, imageCardStruct.imageRelateUser)) {
            return true;
        }
        return false;
    }

    public ImageCardStruct(Long l, List<ImageRelateUserStruct> list) {
        this(l, list, ByteString.EMPTY);
    }

    public ImageCardStruct(Long l, List<ImageRelateUserStruct> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = l.longValue();
        this.imageRelateUser = Internal.immutableCopyOf("imageRelateUser", list);
    }
}
