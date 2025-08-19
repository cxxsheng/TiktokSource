package com.ss.ugc.aweme;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class CommerceConfigDataStruct extends Message<CommerceConfigDataStruct, Builder> {
    public static final ProtoAdapter<CommerceConfigDataStruct> ADAPTER = new ProtoAdapter_CommerceConfigDataStruct();
    public static final long serialVersionUID = 0;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String content;

    @SerializedName("project_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int projectId;

    @SerializedName("project_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String projectName;

    @SerializedName("style_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int styleId;

    @SerializedName("style_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String styleName;

    public static final class ProtoAdapter_CommerceConfigDataStruct extends ProtoAdapter<CommerceConfigDataStruct> {
        public ProtoAdapter_CommerceConfigDataStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, CommerceConfigDataStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CommerceConfigDataStruct commerceConfigDataStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, commerceConfigDataStruct.content);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, Integer.valueOf(commerceConfigDataStruct.projectId)) + protoAdapter2.encodedSizeWithTag(3, Integer.valueOf(commerceConfigDataStruct.styleId)) + protoAdapter.encodedSizeWithTag(4, commerceConfigDataStruct.projectName) + protoAdapter.encodedSizeWithTag(5, commerceConfigDataStruct.styleName) + commerceConfigDataStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CommerceConfigDataStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.style_name(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.project_name(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.style_id(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.project_id(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.content(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CommerceConfigDataStruct commerceConfigDataStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, commerceConfigDataStruct.content);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 2, Integer.valueOf(commerceConfigDataStruct.projectId));
            protoAdapter2.encodeWithTag(protoWriter, 3, Integer.valueOf(commerceConfigDataStruct.styleId));
            protoAdapter.encodeWithTag(protoWriter, 4, commerceConfigDataStruct.projectName);
            protoAdapter.encodeWithTag(protoWriter, 5, commerceConfigDataStruct.styleName);
            protoWriter.writeBytes(commerceConfigDataStruct.unknownFields());
        }
    }

    public CommerceConfigDataStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<CommerceConfigDataStruct, Builder> {
        public String content;
        public int project_id;
        public String project_name;
        public int style_id;
        public String style_name;

        @Override // com.squareup.wire.Message.Builder
        public CommerceConfigDataStruct build() {
            return new CommerceConfigDataStruct(this.content, Integer.valueOf(this.project_id), Integer.valueOf(this.style_id), this.project_name, this.style_name, buildUnknownFields());
        }

        public Builder content(String str) {
            this.content = str;
            return this;
        }

        public Builder project_name(String str) {
            this.project_name = str;
            return this;
        }

        public Builder style_name(String str) {
            this.style_name = str;
            return this;
        }

        public Builder project_id(Integer num) {
            if (num == null) {
                return this;
            }
            this.project_id = num.intValue();
            return this;
        }

        public Builder style_id(Integer num) {
            if (num == null) {
                return this;
            }
            this.style_id = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.content, Integer.valueOf(this.projectId), Integer.valueOf(this.styleId), this.projectName, this.styleName);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.content = this.content;
        builder.project_id = this.projectId;
        builder.style_id = this.styleId;
        builder.project_name = this.projectName;
        builder.style_name = this.styleName;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.content != null) {
            sb.append(", content=");
            sb.append(this.content);
        }
        sb.append(", project_id=");
        sb.append(this.projectId);
        sb.append(", style_id=");
        sb.append(this.styleId);
        if (this.projectName != null) {
            sb.append(", project_name=");
            sb.append(this.projectName);
        }
        if (this.styleName != null) {
            sb.append(", style_name=");
            sb.append(this.styleName);
        }
        sb.replace(0, 2, "CommerceConfigDataStruct{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CommerceConfigDataStruct)) {
            return false;
        }
        CommerceConfigDataStruct commerceConfigDataStruct = (CommerceConfigDataStruct) obj;
        if (unknownFields().equals(commerceConfigDataStruct.unknownFields()) && Internal.equals(this.content, commerceConfigDataStruct.content) && Internal.equals(Integer.valueOf(this.projectId), Integer.valueOf(commerceConfigDataStruct.projectId)) && Internal.equals(Integer.valueOf(this.styleId), Integer.valueOf(commerceConfigDataStruct.styleId)) && Internal.equals(this.projectName, commerceConfigDataStruct.projectName) && Internal.equals(this.styleName, commerceConfigDataStruct.styleName)) {
            return true;
        }
        return false;
    }

    public CommerceConfigDataStruct(String str, Integer num, Integer num2, String str2, String str3) {
        this(str, num, num2, str2, str3, ByteString.EMPTY);
    }

    public CommerceConfigDataStruct(String str, Integer num, Integer num2, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.content = str;
        this.projectId = num.intValue();
        this.styleId = num2.intValue();
        this.projectName = str2;
        this.styleName = str3;
    }
}
