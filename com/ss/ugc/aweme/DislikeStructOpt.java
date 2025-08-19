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
public final class DislikeStructOpt extends Message<DislikeStructOpt, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("entitys")
    @WireField(adapter = "com.ss.ugc.aweme.DislikeEntityStructOpt#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public List<DislikeEntityStructOpt> entitys;

    @SerializedName("icon")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String icon;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String text;
    public static final Parcelable.Creator<DislikeStructOpt> CREATOR = new C445510HSg(DislikeStructOpt.class);
    public static final ProtoAdapter<DislikeStructOpt> ADAPTER = new ProtoAdapter_DislikeStructOpt();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.icon);
        parcel.writeString(this.text);
        parcel.writeTypedList(this.entitys);
    }

    public static final class ProtoAdapter_DislikeStructOpt extends ProtoAdapter<DislikeStructOpt> {
        public ProtoAdapter_DislikeStructOpt() {
            super(FieldEncoding.LENGTH_DELIMITED, DislikeStructOpt.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DislikeStructOpt dislikeStructOpt) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, dislikeStructOpt.icon) + protoAdapter.encodedSizeWithTag(2, dislikeStructOpt.text) + DislikeEntityStructOpt.ADAPTER.asRepeated().encodedSizeWithTag(3, dislikeStructOpt.entitys) + dislikeStructOpt.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DislikeStructOpt decode(ProtoReader protoReader) {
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
                                builder.entitys.add(DislikeEntityStructOpt.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.text(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.icon(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DislikeStructOpt dislikeStructOpt) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, dislikeStructOpt.icon);
            protoAdapter.encodeWithTag(protoWriter, 2, dislikeStructOpt.text);
            DislikeEntityStructOpt.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, dislikeStructOpt.entitys);
            protoWriter.writeBytes(dislikeStructOpt.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<DislikeStructOpt, Builder> {
        public List<DislikeEntityStructOpt> entitys = Internal.newMutableList();
        public String icon;
        public String text;

        @Override // com.squareup.wire.Message.Builder
        public DislikeStructOpt build() {
            return new DislikeStructOpt(this.icon, this.text, this.entitys, buildUnknownFields());
        }

        public Builder icon(String str) {
            this.icon = str;
            return this;
        }

        public Builder text(String str) {
            this.text = str;
            return this;
        }

        public Builder entitys(List<DislikeEntityStructOpt> list) {
            Internal.checkElementsNotNull(list);
            this.entitys = list;
            return this;
        }
    }

    public DislikeStructOpt() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.icon = this.icon;
        builder.text = this.text;
        builder.entitys = Internal.copyOf("entitys", this.entitys);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.icon, this.text, this.entitys);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        List<DislikeEntityStructOpt> list = this.entitys;
        if (list != null && !list.isEmpty()) {
            sb.append(", entitys=");
            sb.append(this.entitys);
        }
        sb.replace(0, 2, "DislikeStructOpt{");
        sb.append('}');
        return sb.toString();
    }

    public DislikeStructOpt(Parcel parcel) {
        super(parcel);
        this.icon = parcel.readString();
        this.text = parcel.readString();
        this.entitys = parcel.createTypedArrayList(DislikeEntityStructOpt.CREATOR);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DislikeStructOpt)) {
            return false;
        }
        DislikeStructOpt dislikeStructOpt = (DislikeStructOpt) obj;
        if (unknownFields().equals(dislikeStructOpt.unknownFields()) && Internal.equals(this.icon, dislikeStructOpt.icon) && Internal.equals(this.text, dislikeStructOpt.text) && Internal.equals(this.entitys, dislikeStructOpt.entitys)) {
            return true;
        }
        return false;
    }

    public DislikeStructOpt(String str, String str2, List<DislikeEntityStructOpt> list) {
        this(str, str2, list, ByteString.EMPTY);
    }

    public DislikeStructOpt(String str, String str2, List<DislikeEntityStructOpt> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.icon = str;
        this.text = str2;
        this.entitys = Internal.immutableCopyOf("entitys", list);
    }
}
