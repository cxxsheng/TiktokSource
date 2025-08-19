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
public final class SeriesInteractive extends Message<SeriesInteractive, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("enable_config")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean enableConfig;

    @SerializedName("interactive_config")
    @WireField(adapter = "com.ss.ugc.aweme.InteractiveConfig#ADAPTER", tag = 2)
    public InteractiveConfig interactiveConfig;
    public static final Parcelable.Creator<SeriesInteractive> CREATOR = new C445510HSg(SeriesInteractive.class);
    public static final ProtoAdapter<SeriesInteractive> ADAPTER = new ProtoAdapter_SeriesInteractive();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.enableConfig ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.interactiveConfig, i);
    }

    public static final class ProtoAdapter_SeriesInteractive extends ProtoAdapter<SeriesInteractive> {
        public ProtoAdapter_SeriesInteractive() {
            super(FieldEncoding.LENGTH_DELIMITED, SeriesInteractive.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SeriesInteractive seriesInteractive) {
            return ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(seriesInteractive.enableConfig)) + InteractiveConfig.ADAPTER.encodedSizeWithTag(2, seriesInteractive.interactiveConfig) + seriesInteractive.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SeriesInteractive decode(ProtoReader protoReader) {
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
                            builder.interactive_config(InteractiveConfig.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.enable_config(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SeriesInteractive seriesInteractive) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(seriesInteractive.enableConfig));
            InteractiveConfig.ADAPTER.encodeWithTag(protoWriter, 2, seriesInteractive.interactiveConfig);
            protoWriter.writeBytes(seriesInteractive.unknownFields());
        }
    }

    public SeriesInteractive() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<SeriesInteractive, Builder> {
        public boolean enable_config;
        public InteractiveConfig interactive_config;

        @Override // com.squareup.wire.Message.Builder
        public SeriesInteractive build() {
            return new SeriesInteractive(Boolean.valueOf(this.enable_config), this.interactive_config, buildUnknownFields());
        }

        public Builder interactive_config(InteractiveConfig interactiveConfig) {
            this.interactive_config = interactiveConfig;
            return this;
        }

        public Builder enable_config(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.enable_config = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.enable_config = this.enableConfig;
        builder.interactive_config = this.interactiveConfig;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.enableConfig), this.interactiveConfig);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", enable_config=");
        sb.append(this.enableConfig);
        if (this.interactiveConfig != null) {
            sb.append(", interactive_config=");
            sb.append(this.interactiveConfig);
        }
        sb.replace(0, 2, "SeriesInteractive{");
        sb.append('}');
        return sb.toString();
    }

    public SeriesInteractive(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.enableConfig = z;
        this.interactiveConfig = (InteractiveConfig) parcel.readParcelable(InteractiveConfig.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SeriesInteractive)) {
            return false;
        }
        SeriesInteractive seriesInteractive = (SeriesInteractive) obj;
        if (unknownFields().equals(seriesInteractive.unknownFields()) && Internal.equals(Boolean.valueOf(this.enableConfig), Boolean.valueOf(seriesInteractive.enableConfig)) && Internal.equals(this.interactiveConfig, seriesInteractive.interactiveConfig)) {
            return true;
        }
        return false;
    }

    public SeriesInteractive(Boolean bool, InteractiveConfig interactiveConfig) {
        this(bool, interactiveConfig, ByteString.EMPTY);
    }

    public SeriesInteractive(Boolean bool, InteractiveConfig interactiveConfig, ByteString byteString) {
        super(ADAPTER, byteString);
        this.enableConfig = bool.booleanValue();
        this.interactiveConfig = interactiveConfig;
    }
}
