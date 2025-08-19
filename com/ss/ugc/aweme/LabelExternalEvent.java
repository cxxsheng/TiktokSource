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
public final class LabelExternalEvent extends Message<LabelExternalEvent, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("event_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 1)
    public int eventType;
    public static final Parcelable.Creator<LabelExternalEvent> CREATOR = new C445510HSg(LabelExternalEvent.class);
    public static final ProtoAdapter<LabelExternalEvent> ADAPTER = new ProtoAdapter_LabelExternalEvent();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.eventType);
    }

    public static final class ProtoAdapter_LabelExternalEvent extends ProtoAdapter<LabelExternalEvent> {
        public ProtoAdapter_LabelExternalEvent() {
            super(FieldEncoding.LENGTH_DELIMITED, LabelExternalEvent.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LabelExternalEvent labelExternalEvent) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(labelExternalEvent.eventType)) + labelExternalEvent.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LabelExternalEvent decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.event_type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LabelExternalEvent labelExternalEvent) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(labelExternalEvent.eventType));
            protoWriter.writeBytes(labelExternalEvent.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<LabelExternalEvent, Builder> {
        public int event_type;

        @Override // com.squareup.wire.Message.Builder
        public LabelExternalEvent build() {
            return new LabelExternalEvent(Integer.valueOf(this.event_type), buildUnknownFields());
        }

        public Builder event_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.event_type = num.intValue();
            return this;
        }
    }

    public LabelExternalEvent() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.eventType));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.event_type = this.eventType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", event_type=");
        sb.append(this.eventType);
        sb.replace(0, 2, "LabelExternalEvent{");
        sb.append('}');
        return sb.toString();
    }

    public LabelExternalEvent(Integer num) {
        this(num, ByteString.EMPTY);
    }

    public LabelExternalEvent(Parcel parcel) {
        super(parcel);
        this.eventType = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LabelExternalEvent)) {
            return false;
        }
        LabelExternalEvent labelExternalEvent = (LabelExternalEvent) obj;
        if (unknownFields().equals(labelExternalEvent.unknownFields()) && Internal.equals(Integer.valueOf(this.eventType), Integer.valueOf(labelExternalEvent.eventType))) {
            return true;
        }
        return false;
    }

    public LabelExternalEvent(Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.eventType = num.intValue();
    }
}
