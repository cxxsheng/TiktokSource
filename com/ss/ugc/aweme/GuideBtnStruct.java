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
public final class GuideBtnStruct extends Message<GuideBtnStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("buttons")
    @WireField(adapter = "com.ss.ugc.aweme.BtnPropertyStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public List<BtnPropertyStruct> buttons;

    @SerializedName("config")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String config;
    public static final Parcelable.Creator<GuideBtnStruct> CREATOR = new C445510HSg(GuideBtnStruct.class);
    public static final ProtoAdapter<GuideBtnStruct> ADAPTER = new ProtoAdapter_GuideBtnStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.config);
        parcel.writeTypedList(this.buttons);
    }

    public static final class ProtoAdapter_GuideBtnStruct extends ProtoAdapter<GuideBtnStruct> {
        public ProtoAdapter_GuideBtnStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, GuideBtnStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GuideBtnStruct guideBtnStruct) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, guideBtnStruct.config) + BtnPropertyStruct.ADAPTER.asRepeated().encodedSizeWithTag(2, guideBtnStruct.buttons) + guideBtnStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GuideBtnStruct decode(ProtoReader protoReader) {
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
                            builder.buttons.add(BtnPropertyStruct.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.config(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GuideBtnStruct guideBtnStruct) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, guideBtnStruct.config);
            BtnPropertyStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, guideBtnStruct.buttons);
            protoWriter.writeBytes(guideBtnStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GuideBtnStruct, Builder> {
        public List<BtnPropertyStruct> buttons = Internal.newMutableList();
        public String config;

        @Override // com.squareup.wire.Message.Builder
        public GuideBtnStruct build() {
            return new GuideBtnStruct(this.config, this.buttons, buildUnknownFields());
        }

        public Builder config(String str) {
            this.config = str;
            return this;
        }

        public Builder buttons(List<BtnPropertyStruct> list) {
            Internal.checkElementsNotNull(list);
            this.buttons = list;
            return this;
        }
    }

    public GuideBtnStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.config = this.config;
        builder.buttons = Internal.copyOf("buttons", this.buttons);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.config, this.buttons);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.config != null) {
            sb.append(", config=");
            sb.append(this.config);
        }
        List<BtnPropertyStruct> list = this.buttons;
        if (list != null && !list.isEmpty()) {
            sb.append(", buttons=");
            sb.append(this.buttons);
        }
        sb.replace(0, 2, "GuideBtnStruct{");
        sb.append('}');
        return sb.toString();
    }

    public GuideBtnStruct(Parcel parcel) {
        super(parcel);
        this.config = parcel.readString();
        this.buttons = parcel.createTypedArrayList(BtnPropertyStruct.CREATOR);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GuideBtnStruct)) {
            return false;
        }
        GuideBtnStruct guideBtnStruct = (GuideBtnStruct) obj;
        if (unknownFields().equals(guideBtnStruct.unknownFields()) && Internal.equals(this.config, guideBtnStruct.config) && Internal.equals(this.buttons, guideBtnStruct.buttons)) {
            return true;
        }
        return false;
    }

    public GuideBtnStruct(String str, List<BtnPropertyStruct> list) {
        this(str, list, ByteString.EMPTY);
    }

    public GuideBtnStruct(String str, List<BtnPropertyStruct> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.config = str;
        this.buttons = Internal.immutableCopyOf("buttons", list);
    }
}
