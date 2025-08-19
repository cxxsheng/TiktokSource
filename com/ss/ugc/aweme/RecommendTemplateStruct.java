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
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class RecommendTemplateStruct extends Message<RecommendTemplateStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("template")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String template;

    @SerializedName("template_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int templateId;

    @SerializedName("value_list")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public List<String> valueList;
    public static final Parcelable.Creator<RecommendTemplateStruct> CREATOR = new C445510HSg(RecommendTemplateStruct.class);
    public static final ProtoAdapter<RecommendTemplateStruct> ADAPTER = new ProtoAdapter_RecommendTemplateStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.templateId);
        parcel.writeString(this.template);
        parcel.writeStringList(this.valueList);
    }

    public static final class ProtoAdapter_RecommendTemplateStruct extends ProtoAdapter<RecommendTemplateStruct> {
        public ProtoAdapter_RecommendTemplateStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, RecommendTemplateStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RecommendTemplateStruct recommendTemplateStruct) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(recommendTemplateStruct.templateId));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, recommendTemplateStruct.template) + protoAdapter.asRepeated().encodedSizeWithTag(3, recommendTemplateStruct.valueList) + recommendTemplateStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RecommendTemplateStruct decode(ProtoReader protoReader) {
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
                                builder.value_list.add(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.template(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.template_id(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, RecommendTemplateStruct recommendTemplateStruct) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(recommendTemplateStruct.templateId));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, recommendTemplateStruct.template);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, recommendTemplateStruct.valueList);
            protoWriter.writeBytes(recommendTemplateStruct.unknownFields());
        }
    }

    public RecommendTemplateStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<RecommendTemplateStruct, Builder> {
        public String template;
        public int template_id;
        public List<String> value_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public RecommendTemplateStruct build() {
            return new RecommendTemplateStruct(Integer.valueOf(this.template_id), this.template, this.value_list, buildUnknownFields());
        }

        public Builder template(String str) {
            this.template = str;
            return this;
        }

        public Builder value_list(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.value_list = list;
            return this;
        }

        public Builder template_id(Integer num) {
            if (num == null) {
                return this;
            }
            this.template_id = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.template_id = this.templateId;
        builder.template = this.template;
        builder.value_list = Internal.copyOf("valueList", this.valueList);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.templateId), this.template, this.valueList);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", template_id=");
        sb.append(this.templateId);
        if (this.template != null) {
            sb.append(", template=");
            sb.append(this.template);
        }
        List<String> list = this.valueList;
        if (list != null && !list.isEmpty()) {
            sb.append(", value_list=");
            sb.append(this.valueList);
        }
        sb.replace(0, 2, "RecommendTemplateStruct{");
        sb.append('}');
        return sb.toString();
    }

    public RecommendTemplateStruct(Parcel parcel) {
        super(parcel);
        this.templateId = parcel.readInt();
        this.template = parcel.readString();
        this.valueList = parcel.createStringArrayList();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RecommendTemplateStruct)) {
            return false;
        }
        RecommendTemplateStruct recommendTemplateStruct = (RecommendTemplateStruct) obj;
        if (unknownFields().equals(recommendTemplateStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.templateId), Integer.valueOf(recommendTemplateStruct.templateId)) && Internal.equals(this.template, recommendTemplateStruct.template) && Internal.equals(this.valueList, recommendTemplateStruct.valueList)) {
            return true;
        }
        return false;
    }

    public RecommendTemplateStruct(Integer num, String str, List<String> list) {
        this(num, str, list, ByteString.EMPTY);
    }

    public RecommendTemplateStruct(Integer num, String str, List<String> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.templateId = num.intValue();
        this.template = str;
        this.valueList = Internal.immutableCopyOf("valueList", list);
    }
}
