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
public final class LVideoAdPreviewConfig extends Message<LVideoAdPreviewConfig, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("is_preview")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean isPreview;

    @SerializedName("preview_duration")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long previewDuration;
    public static final Parcelable.Creator<LVideoAdPreviewConfig> CREATOR = new C445510HSg(LVideoAdPreviewConfig.class);
    public static final ProtoAdapter<LVideoAdPreviewConfig> ADAPTER = new ProtoAdapter_LVideoAdPreviewConfig();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.isPreview ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.previewDuration);
    }

    public static final class ProtoAdapter_LVideoAdPreviewConfig extends ProtoAdapter<LVideoAdPreviewConfig> {
        public ProtoAdapter_LVideoAdPreviewConfig() {
            super(FieldEncoding.LENGTH_DELIMITED, LVideoAdPreviewConfig.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LVideoAdPreviewConfig lVideoAdPreviewConfig) {
            return ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(lVideoAdPreviewConfig.isPreview)) + ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(lVideoAdPreviewConfig.previewDuration)) + lVideoAdPreviewConfig.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LVideoAdPreviewConfig decode(ProtoReader protoReader) {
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
                            builder.preview_duration(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.is_preview(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LVideoAdPreviewConfig lVideoAdPreviewConfig) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(lVideoAdPreviewConfig.isPreview));
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(lVideoAdPreviewConfig.previewDuration));
            protoWriter.writeBytes(lVideoAdPreviewConfig.unknownFields());
        }
    }

    public LVideoAdPreviewConfig() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LVideoAdPreviewConfig, Builder> {
        public boolean is_preview;
        public long preview_duration;

        @Override // com.squareup.wire.Message.Builder
        public LVideoAdPreviewConfig build() {
            return new LVideoAdPreviewConfig(Boolean.valueOf(this.is_preview), Long.valueOf(this.preview_duration), buildUnknownFields());
        }

        public Builder is_preview(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_preview = bool.booleanValue();
            return this;
        }

        public Builder preview_duration(Long l) {
            if (l == null) {
                return this;
            }
            this.preview_duration = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.is_preview = this.isPreview;
        builder.preview_duration = this.previewDuration;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.isPreview), Long.valueOf(this.previewDuration));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", is_preview=");
        sb.append(this.isPreview);
        sb.append(", preview_duration=");
        sb.append(this.previewDuration);
        sb.replace(0, 2, "LVideoAdPreviewConfig{");
        sb.append('}');
        return sb.toString();
    }

    public LVideoAdPreviewConfig(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isPreview = z;
        this.previewDuration = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LVideoAdPreviewConfig)) {
            return false;
        }
        LVideoAdPreviewConfig lVideoAdPreviewConfig = (LVideoAdPreviewConfig) obj;
        if (unknownFields().equals(lVideoAdPreviewConfig.unknownFields()) && Internal.equals(Boolean.valueOf(this.isPreview), Boolean.valueOf(lVideoAdPreviewConfig.isPreview)) && Internal.equals(Long.valueOf(this.previewDuration), Long.valueOf(lVideoAdPreviewConfig.previewDuration))) {
            return true;
        }
        return false;
    }

    public LVideoAdPreviewConfig(Boolean bool, Long l) {
        this(bool, l, ByteString.EMPTY);
    }

    public LVideoAdPreviewConfig(Boolean bool, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.isPreview = bool.booleanValue();
        this.previewDuration = l.longValue();
    }
}
