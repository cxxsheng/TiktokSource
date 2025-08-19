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
public final class LabelContainer extends Message<LabelContainer, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("elements")
    @WireField(adapter = "com.ss.ugc.aweme.LabelElement#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public List<LabelElement> elements;

    @SerializedName("event_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String eventId;

    @SerializedName("id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String id;

    @SerializedName("style")
    @WireField(adapter = "com.ss.ugc.aweme.ContainerStyle#ADAPTER", label = WireField.Label.REQUIRED, tag = 3)
    public ContainerStyle style;

    @SerializedName("template")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 2)
    public int template;
    public static final Parcelable.Creator<LabelContainer> CREATOR = new C445510HSg(LabelContainer.class);
    public static final ProtoAdapter<LabelContainer> ADAPTER = new ProtoAdapter_LabelContainer();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.id);
        parcel.writeInt(this.template);
        parcel.writeParcelable(this.style, i);
        parcel.writeTypedList(this.elements);
        parcel.writeString(this.eventId);
    }

    public static final class ProtoAdapter_LabelContainer extends ProtoAdapter<LabelContainer> {
        public ProtoAdapter_LabelContainer() {
            super(FieldEncoding.LENGTH_DELIMITED, LabelContainer.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LabelContainer decode(ProtoReader protoReader) {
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
                                        builder.event_id(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.elements.add(LabelElement.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.style(ContainerStyle.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.template(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LabelContainer labelContainer) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, labelContainer.id) + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(labelContainer.template)) + ContainerStyle.ADAPTER.encodedSizeWithTag(3, labelContainer.style) + LabelElement.ADAPTER.asRepeated().encodedSizeWithTag(4, labelContainer.elements) + protoAdapter.encodedSizeWithTag(5, labelContainer.eventId) + labelContainer.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LabelContainer labelContainer) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, labelContainer.id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(labelContainer.template));
            ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 3, labelContainer.style);
            LabelElement.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, labelContainer.elements);
            protoAdapter.encodeWithTag(protoWriter, 5, labelContainer.eventId);
            protoWriter.writeBytes(labelContainer.unknownFields());
        }
    }

    public LabelContainer() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LabelContainer, Builder> {
        public List<LabelElement> elements = Internal.newMutableList();
        public String event_id;
        public String id;
        public ContainerStyle style;
        public int template;

        @Override // com.squareup.wire.Message.Builder
        public LabelContainer build() {
            return new LabelContainer(this.id, Integer.valueOf(this.template), this.style, this.elements, this.event_id, buildUnknownFields());
        }

        public Builder event_id(String str) {
            this.event_id = str;
            return this;
        }

        public Builder id(String str) {
            this.id = str;
            return this;
        }

        public Builder style(ContainerStyle containerStyle) {
            this.style = containerStyle;
            return this;
        }

        public Builder elements(List<LabelElement> list) {
            Internal.checkElementsNotNull(list);
            this.elements = list;
            return this;
        }

        public Builder template(Integer num) {
            if (num == null) {
                return this;
            }
            this.template = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.id, Integer.valueOf(this.template), this.style, this.elements, this.eventId);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.id = this.id;
        builder.template = this.template;
        builder.style = this.style;
        builder.elements = Internal.copyOf("elements", this.elements);
        builder.event_id = this.eventId;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.id != null) {
            sb.append(", id=");
            sb.append(this.id);
        }
        sb.append(", template=");
        sb.append(this.template);
        if (this.style != null) {
            sb.append(", style=");
            sb.append(this.style);
        }
        List<LabelElement> list = this.elements;
        if (list != null && !list.isEmpty()) {
            sb.append(", elements=");
            sb.append(this.elements);
        }
        if (this.eventId != null) {
            sb.append(", event_id=");
            sb.append(this.eventId);
        }
        sb.replace(0, 2, "LabelContainer{");
        sb.append('}');
        return sb.toString();
    }

    public LabelContainer(Parcel parcel) {
        super(parcel);
        this.id = parcel.readString();
        this.template = parcel.readInt();
        this.style = (ContainerStyle) parcel.readParcelable(ContainerStyle.class.getClassLoader());
        this.elements = parcel.createTypedArrayList(LabelElement.CREATOR);
        this.eventId = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LabelContainer)) {
            return false;
        }
        LabelContainer labelContainer = (LabelContainer) obj;
        if (unknownFields().equals(labelContainer.unknownFields()) && Internal.equals(this.id, labelContainer.id) && Internal.equals(Integer.valueOf(this.template), Integer.valueOf(labelContainer.template)) && Internal.equals(this.style, labelContainer.style) && Internal.equals(this.elements, labelContainer.elements) && Internal.equals(this.eventId, labelContainer.eventId)) {
            return true;
        }
        return false;
    }

    public LabelContainer(String str, Integer num, ContainerStyle containerStyle, List<LabelElement> list, String str2) {
        this(str, num, containerStyle, list, str2, ByteString.EMPTY);
    }

    public LabelContainer(String str, Integer num, ContainerStyle containerStyle, List<LabelElement> list, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.template = num.intValue();
        this.style = containerStyle;
        this.elements = Internal.immutableCopyOf("elements", list);
        this.eventId = str2;
    }
}
