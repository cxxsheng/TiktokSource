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

/* loaded from: classes49.dex */
public final class ItemCommentEggMaterialData extends Message<ItemCommentEggMaterialData, Builder> {
    public static final ProtoAdapter<ItemCommentEggMaterialData> ADAPTER = new ProtoAdapter_ItemCommentEggMaterialData();
    public static final long serialVersionUID = 0;

    @SerializedName("egg_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String eggId;

    @SerializedName("file_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String fileType;

    @SerializedName("material_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String materialUrl;

    @SerializedName("open_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String openUrl;

    @SerializedName("regex")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String regex;

    @SerializedName("web_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String webUrl;

    public static final class ProtoAdapter_ItemCommentEggMaterialData extends ProtoAdapter<ItemCommentEggMaterialData> {
        public ProtoAdapter_ItemCommentEggMaterialData() {
            super(FieldEncoding.LENGTH_DELIMITED, ItemCommentEggMaterialData.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ItemCommentEggMaterialData itemCommentEggMaterialData) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, itemCommentEggMaterialData.fileType) + protoAdapter.encodedSizeWithTag(2, itemCommentEggMaterialData.materialUrl) + protoAdapter.encodedSizeWithTag(3, itemCommentEggMaterialData.openUrl) + protoAdapter.encodedSizeWithTag(4, itemCommentEggMaterialData.webUrl) + protoAdapter.encodedSizeWithTag(5, itemCommentEggMaterialData.regex) + protoAdapter.encodedSizeWithTag(6, itemCommentEggMaterialData.eggId) + itemCommentEggMaterialData.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ItemCommentEggMaterialData decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.file_type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.material_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.open_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.web_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.regex(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.egg_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ItemCommentEggMaterialData itemCommentEggMaterialData) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, itemCommentEggMaterialData.fileType);
            protoAdapter.encodeWithTag(protoWriter, 2, itemCommentEggMaterialData.materialUrl);
            protoAdapter.encodeWithTag(protoWriter, 3, itemCommentEggMaterialData.openUrl);
            protoAdapter.encodeWithTag(protoWriter, 4, itemCommentEggMaterialData.webUrl);
            protoAdapter.encodeWithTag(protoWriter, 5, itemCommentEggMaterialData.regex);
            protoAdapter.encodeWithTag(protoWriter, 6, itemCommentEggMaterialData.eggId);
            protoWriter.writeBytes(itemCommentEggMaterialData.unknownFields());
        }
    }

    public ItemCommentEggMaterialData() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ItemCommentEggMaterialData, Builder> {
        public String egg_id;
        public String file_type;
        public String material_url;
        public String open_url;
        public String regex;
        public String web_url;

        @Override // com.squareup.wire.Message.Builder
        public ItemCommentEggMaterialData build() {
            return new ItemCommentEggMaterialData(this.file_type, this.material_url, this.open_url, this.web_url, this.regex, this.egg_id, buildUnknownFields());
        }

        public Builder egg_id(String str) {
            this.egg_id = str;
            return this;
        }

        public Builder file_type(String str) {
            this.file_type = str;
            return this;
        }

        public Builder material_url(String str) {
            this.material_url = str;
            return this;
        }

        public Builder open_url(String str) {
            this.open_url = str;
            return this;
        }

        public Builder regex(String str) {
            this.regex = str;
            return this;
        }

        public Builder web_url(String str) {
            this.web_url = str;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.fileType, this.materialUrl, this.openUrl, this.webUrl, this.regex, this.eggId);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.file_type = this.fileType;
        builder.material_url = this.materialUrl;
        builder.open_url = this.openUrl;
        builder.web_url = this.webUrl;
        builder.regex = this.regex;
        builder.egg_id = this.eggId;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.fileType != null) {
            sb.append(", file_type=");
            sb.append(this.fileType);
        }
        if (this.materialUrl != null) {
            sb.append(", material_url=");
            sb.append(this.materialUrl);
        }
        if (this.openUrl != null) {
            sb.append(", open_url=");
            sb.append(this.openUrl);
        }
        if (this.webUrl != null) {
            sb.append(", web_url=");
            sb.append(this.webUrl);
        }
        if (this.regex != null) {
            sb.append(", regex=");
            sb.append(this.regex);
        }
        if (this.eggId != null) {
            sb.append(", egg_id=");
            sb.append(this.eggId);
        }
        sb.replace(0, 2, "ItemCommentEggMaterialData{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ItemCommentEggMaterialData)) {
            return false;
        }
        ItemCommentEggMaterialData itemCommentEggMaterialData = (ItemCommentEggMaterialData) obj;
        if (unknownFields().equals(itemCommentEggMaterialData.unknownFields()) && Internal.equals(this.fileType, itemCommentEggMaterialData.fileType) && Internal.equals(this.materialUrl, itemCommentEggMaterialData.materialUrl) && Internal.equals(this.openUrl, itemCommentEggMaterialData.openUrl) && Internal.equals(this.webUrl, itemCommentEggMaterialData.webUrl) && Internal.equals(this.regex, itemCommentEggMaterialData.regex) && Internal.equals(this.eggId, itemCommentEggMaterialData.eggId)) {
            return true;
        }
        return false;
    }

    public ItemCommentEggMaterialData(String str, String str2, String str3, String str4, String str5, String str6) {
        this(str, str2, str3, str4, str5, str6, ByteString.EMPTY);
    }

    public ItemCommentEggMaterialData(String str, String str2, String str3, String str4, String str5, String str6, ByteString byteString) {
        super(ADAPTER, byteString);
        this.fileType = str;
        this.materialUrl = str2;
        this.openUrl = str3;
        this.webUrl = str4;
        this.regex = str5;
        this.eggId = str6;
    }
}
