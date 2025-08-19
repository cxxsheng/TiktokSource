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
public final class LabelAction extends Message<LabelAction, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("action_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int actionType;

    @SerializedName("data")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
    public List<String> data;

    @SerializedName("data_ref")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String dataRef;

    @SerializedName("event_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String eventId;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String schema;
    public static final Parcelable.Creator<LabelAction> CREATOR = new C445510HSg(LabelAction.class);
    public static final ProtoAdapter<LabelAction> ADAPTER = new ProtoAdapter_LabelAction();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.eventId);
        parcel.writeInt(this.actionType);
        parcel.writeString(this.schema);
        parcel.writeStringList(this.data);
        parcel.writeString(this.dataRef);
    }

    public static final class ProtoAdapter_LabelAction extends ProtoAdapter<LabelAction> {
        public ProtoAdapter_LabelAction() {
            super(FieldEncoding.LENGTH_DELIMITED, LabelAction.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LabelAction labelAction) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, labelAction.eventId) + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(labelAction.actionType)) + protoAdapter.encodedSizeWithTag(3, labelAction.schema) + protoAdapter.asRepeated().encodedSizeWithTag(4, labelAction.data) + protoAdapter.encodedSizeWithTag(5, labelAction.dataRef) + labelAction.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LabelAction decode(ProtoReader protoReader) {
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
                                        builder.data_ref(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.data.add(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.schema(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.action_type(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.event_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LabelAction labelAction) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, labelAction.eventId);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(labelAction.actionType));
            protoAdapter.encodeWithTag(protoWriter, 3, labelAction.schema);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 4, labelAction.data);
            protoAdapter.encodeWithTag(protoWriter, 5, labelAction.dataRef);
            protoWriter.writeBytes(labelAction.unknownFields());
        }
    }

    public LabelAction() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LabelAction, Builder> {
        public int action_type;
        public List<String> data = Internal.newMutableList();
        public String data_ref;
        public String event_id;
        public String schema;

        @Override // com.squareup.wire.Message.Builder
        public LabelAction build() {
            return new LabelAction(this.event_id, Integer.valueOf(this.action_type), this.schema, this.data, this.data_ref, buildUnknownFields());
        }

        public Builder data_ref(String str) {
            this.data_ref = str;
            return this;
        }

        public Builder event_id(String str) {
            this.event_id = str;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder data(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.data = list;
            return this;
        }

        public Builder action_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.action_type = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.eventId, Integer.valueOf(this.actionType), this.schema, this.data, this.dataRef);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.event_id = this.eventId;
        builder.action_type = this.actionType;
        builder.schema = this.schema;
        builder.data = Internal.copyOf("data", this.data);
        builder.data_ref = this.dataRef;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.eventId != null) {
            sb.append(", event_id=");
            sb.append(this.eventId);
        }
        sb.append(", action_type=");
        sb.append(this.actionType);
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        List<String> list = this.data;
        if (list != null && !list.isEmpty()) {
            sb.append(", data=");
            sb.append(this.data);
        }
        if (this.dataRef != null) {
            sb.append(", data_ref=");
            sb.append(this.dataRef);
        }
        sb.replace(0, 2, "LabelAction{");
        sb.append('}');
        return sb.toString();
    }

    public LabelAction(Parcel parcel) {
        super(parcel);
        this.eventId = parcel.readString();
        this.actionType = parcel.readInt();
        this.schema = parcel.readString();
        this.data = parcel.createStringArrayList();
        this.dataRef = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LabelAction)) {
            return false;
        }
        LabelAction labelAction = (LabelAction) obj;
        if (unknownFields().equals(labelAction.unknownFields()) && Internal.equals(this.eventId, labelAction.eventId) && Internal.equals(Integer.valueOf(this.actionType), Integer.valueOf(labelAction.actionType)) && Internal.equals(this.schema, labelAction.schema) && Internal.equals(this.data, labelAction.data) && Internal.equals(this.dataRef, labelAction.dataRef)) {
            return true;
        }
        return false;
    }

    public LabelAction(String str, Integer num, String str2, List<String> list, String str3) {
        this(str, num, str2, list, str3, ByteString.EMPTY);
    }

    public LabelAction(String str, Integer num, String str2, List<String> list, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.eventId = str;
        this.actionType = num.intValue();
        this.schema = str2;
        this.data = Internal.immutableCopyOf("data", list);
        this.dataRef = str3;
    }
}
