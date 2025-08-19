package com.bytedance.user.engagement.hw.search;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class BdIndexData extends Message<BdIndexData, Builder> {
    public static final ProtoAdapter<BdIndexData> ADAPTER = new ProtoAdapter_BdIndexData();
    public static final Float DEFAULT_RANKING_HINT = Float.valueOf(0.0f);
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String content_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String data_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String display_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String expiration_date;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String group_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 7)
    public final List<String> key_words;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String logo_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String metadata_modification_date;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 8)
    public final Float ranking_hint;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String unique_identifier;

    public static final class ProtoAdapter_BdIndexData extends ProtoAdapter<BdIndexData> {
        public ProtoAdapter_BdIndexData() {
            super(FieldEncoding.LENGTH_DELIMITED, BdIndexData.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BdIndexData redact(BdIndexData bdIndexData) {
            Builder builderNewBuilder = bdIndexData.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BdIndexData bdIndexData) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, bdIndexData.unique_identifier) + protoAdapter.encodedSizeWithTag(2, bdIndexData.content_type) + protoAdapter.encodedSizeWithTag(3, bdIndexData.display_name) + protoAdapter.encodedSizeWithTag(4, bdIndexData.description) + protoAdapter.encodedSizeWithTag(5, bdIndexData.logo_url) + protoAdapter.encodedSizeWithTag(6, bdIndexData.metadata_modification_date) + protoAdapter.asRepeated().encodedSizeWithTag(7, bdIndexData.key_words) + ProtoAdapter.FLOAT.encodedSizeWithTag(8, bdIndexData.ranking_hint) + protoAdapter.encodedSizeWithTag(9, bdIndexData.group_id) + protoAdapter.encodedSizeWithTag(10, bdIndexData.data_url) + protoAdapter.encodedSizeWithTag(11, bdIndexData.expiration_date) + bdIndexData.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BdIndexData decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.unique_identifier(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.content_type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.display_name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.description(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.logo_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.metadata_modification_date(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.key_words.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.ranking_hint(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 9:
                            builder.group_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 10:
                            builder.data_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 11:
                            builder.expiration_date(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, BdIndexData bdIndexData) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, bdIndexData.unique_identifier);
            protoAdapter.encodeWithTag(protoWriter, 2, bdIndexData.content_type);
            protoAdapter.encodeWithTag(protoWriter, 3, bdIndexData.display_name);
            protoAdapter.encodeWithTag(protoWriter, 4, bdIndexData.description);
            protoAdapter.encodeWithTag(protoWriter, 5, bdIndexData.logo_url);
            protoAdapter.encodeWithTag(protoWriter, 6, bdIndexData.metadata_modification_date);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 7, bdIndexData.key_words);
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 8, bdIndexData.ranking_hint);
            protoAdapter.encodeWithTag(protoWriter, 9, bdIndexData.group_id);
            protoAdapter.encodeWithTag(protoWriter, 10, bdIndexData.data_url);
            protoAdapter.encodeWithTag(protoWriter, 11, bdIndexData.expiration_date);
            protoWriter.writeBytes(bdIndexData.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BdIndexData, Builder> {
        public String logo_url;
        public String unique_identifier = "";
        public String content_type = "";
        public String display_name = "";
        public String description = "";
        public String metadata_modification_date = "";
        public List<String> key_words = Internal.newMutableList();
        public Float ranking_hint = Float.valueOf(0.0f);
        public String group_id = "";
        public String data_url = "";
        public String expiration_date = "";

        @Override // com.squareup.wire.Message.Builder
        public BdIndexData build() {
            return new BdIndexData(this.unique_identifier, this.content_type, this.display_name, this.description, this.logo_url, this.metadata_modification_date, this.key_words, this.ranking_hint, this.group_id, this.data_url, this.expiration_date, buildUnknownFields());
        }

        public Builder content_type(String str) {
            this.content_type = str;
            return this;
        }

        public Builder data_url(String str) {
            this.data_url = str;
            return this;
        }

        public Builder description(String str) {
            this.description = str;
            return this;
        }

        public Builder display_name(String str) {
            this.display_name = str;
            return this;
        }

        public Builder expiration_date(String str) {
            this.expiration_date = str;
            return this;
        }

        public Builder group_id(String str) {
            this.group_id = str;
            return this;
        }

        public Builder logo_url(String str) {
            this.logo_url = str;
            return this;
        }

        public Builder metadata_modification_date(String str) {
            this.metadata_modification_date = str;
            return this;
        }

        public Builder ranking_hint(Float f) {
            this.ranking_hint = f;
            return this;
        }

        public Builder unique_identifier(String str) {
            this.unique_identifier = str;
            return this;
        }

        public Builder key_words(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.key_words = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.unique_identifier = this.unique_identifier;
        builder.content_type = this.content_type;
        builder.display_name = this.display_name;
        builder.description = this.description;
        builder.logo_url = this.logo_url;
        builder.metadata_modification_date = this.metadata_modification_date;
        builder.key_words = Internal.copyOf("key_words", this.key_words);
        builder.ranking_hint = this.ranking_hint;
        builder.group_id = this.group_id;
        builder.data_url = this.data_url;
        builder.expiration_date = this.expiration_date;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int iHashCode8;
        int iHashCode9;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode10 = unknownFields().hashCode() * 37;
            String str = this.unique_identifier;
            int iHashCode11 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode10 + iHashCode) * 37;
            String str2 = this.content_type;
            if (str2 != null) {
                iHashCode2 = str2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            String str3 = this.display_name;
            if (str3 != null) {
                iHashCode3 = str3.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str4 = this.description;
            if (str4 != null) {
                iHashCode4 = str4.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            String str5 = this.logo_url;
            if (str5 != null) {
                iHashCode5 = str5.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            String str6 = this.metadata_modification_date;
            if (str6 != null) {
                iHashCode6 = str6.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int iHashCode12 = (((i6 + iHashCode6) * 37) + this.key_words.hashCode()) * 37;
            Float f = this.ranking_hint;
            if (f != null) {
                iHashCode7 = f.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i7 = (iHashCode12 + iHashCode7) * 37;
            String str7 = this.group_id;
            if (str7 != null) {
                iHashCode8 = str7.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int i8 = (i7 + iHashCode8) * 37;
            String str8 = this.data_url;
            if (str8 != null) {
                iHashCode9 = str8.hashCode();
            } else {
                iHashCode9 = 0;
            }
            int i9 = (i8 + iHashCode9) * 37;
            String str9 = this.expiration_date;
            if (str9 != null) {
                iHashCode11 = str9.hashCode();
            }
            int i10 = i9 + iHashCode11;
            this.hashCode = i10;
            return i10;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.unique_identifier != null) {
            sb.append(", unique_identifier=");
            sb.append(this.unique_identifier);
        }
        if (this.content_type != null) {
            sb.append(", content_type=");
            sb.append(this.content_type);
        }
        if (this.display_name != null) {
            sb.append(", display_name=");
            sb.append(this.display_name);
        }
        if (this.description != null) {
            sb.append(", description=");
            sb.append(this.description);
        }
        if (this.logo_url != null) {
            sb.append(", logo_url=");
            sb.append(this.logo_url);
        }
        if (this.metadata_modification_date != null) {
            sb.append(", metadata_modification_date=");
            sb.append(this.metadata_modification_date);
        }
        if (!this.key_words.isEmpty()) {
            sb.append(", key_words=");
            sb.append(this.key_words);
        }
        if (this.ranking_hint != null) {
            sb.append(", ranking_hint=");
            sb.append(this.ranking_hint);
        }
        if (this.group_id != null) {
            sb.append(", group_id=");
            sb.append(this.group_id);
        }
        if (this.data_url != null) {
            sb.append(", data_url=");
            sb.append(this.data_url);
        }
        if (this.expiration_date != null) {
            sb.append(", expiration_date=");
            sb.append(this.expiration_date);
        }
        sb.replace(0, 2, "BdIndexData{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BdIndexData)) {
            return false;
        }
        BdIndexData bdIndexData = (BdIndexData) obj;
        if (unknownFields().equals(bdIndexData.unknownFields()) && Internal.equals(this.unique_identifier, bdIndexData.unique_identifier) && Internal.equals(this.content_type, bdIndexData.content_type) && Internal.equals(this.display_name, bdIndexData.display_name) && Internal.equals(this.description, bdIndexData.description) && Internal.equals(this.logo_url, bdIndexData.logo_url) && Internal.equals(this.metadata_modification_date, bdIndexData.metadata_modification_date) && this.key_words.equals(bdIndexData.key_words) && Internal.equals(this.ranking_hint, bdIndexData.ranking_hint) && Internal.equals(this.group_id, bdIndexData.group_id) && Internal.equals(this.data_url, bdIndexData.data_url) && Internal.equals(this.expiration_date, bdIndexData.expiration_date)) {
            return true;
        }
        return false;
    }

    public BdIndexData(String str, String str2, String str3, String str4, String str5, String str6, List<String> list, Float f, String str7, String str8, String str9) {
        this(str, str2, str3, str4, str5, str6, list, f, str7, str8, str9, ByteString.EMPTY);
    }

    public BdIndexData(String str, String str2, String str3, String str4, String str5, String str6, List<String> list, Float f, String str7, String str8, String str9, ByteString byteString) {
        super(ADAPTER, byteString);
        this.unique_identifier = str;
        this.content_type = str2;
        this.display_name = str3;
        this.description = str4;
        this.logo_url = str5;
        this.metadata_modification_date = str6;
        this.key_words = Internal.immutableCopyOf("key_words", list);
        this.ranking_hint = f;
        this.group_id = str7;
        this.data_url = str8;
        this.expiration_date = str9;
    }
}
