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
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class EffectGuideStruct extends Message<EffectGuideStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("effect_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String effectId;

    @SerializedName("effect_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String effectName;

    @SerializedName("icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 2)
    public UrlModel icon;

    @SerializedName("show_guide")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean showGuide;
    public static final Parcelable.Creator<EffectGuideStruct> CREATOR = new C445510HSg(EffectGuideStruct.class);
    public static final ProtoAdapter<EffectGuideStruct> ADAPTER = new ProtoAdapter_EffectGuideStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.showGuide ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.effectId);
        parcel.writeString(this.effectName);
    }

    public static final class ProtoAdapter_EffectGuideStruct extends ProtoAdapter<EffectGuideStruct> {
        public ProtoAdapter_EffectGuideStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, EffectGuideStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EffectGuideStruct effectGuideStruct) {
            int iEncodedSizeWithTag = ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(effectGuideStruct.showGuide)) + UrlModel.ADAPTER.encodedSizeWithTag(2, effectGuideStruct.icon);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, effectGuideStruct.effectId) + protoAdapter.encodedSizeWithTag(4, effectGuideStruct.effectName) + effectGuideStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EffectGuideStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.effect_name(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.effect_id(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.icon(UrlModel.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.show_guide(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, EffectGuideStruct effectGuideStruct) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(effectGuideStruct.showGuide));
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 2, effectGuideStruct.icon);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 3, effectGuideStruct.effectId);
            protoAdapter.encodeWithTag(protoWriter, 4, effectGuideStruct.effectName);
            protoWriter.writeBytes(effectGuideStruct.unknownFields());
        }
    }

    public EffectGuideStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<EffectGuideStruct, Builder> {
        public String effect_id;
        public String effect_name;
        public UrlModel icon;
        public boolean show_guide;

        @Override // com.squareup.wire.Message.Builder
        public EffectGuideStruct build() {
            return new EffectGuideStruct(Boolean.valueOf(this.show_guide), this.icon, this.effect_id, this.effect_name, buildUnknownFields());
        }

        public Builder effect_id(String str) {
            this.effect_id = str;
            return this;
        }

        public Builder effect_name(String str) {
            this.effect_name = str;
            return this;
        }

        public Builder icon(UrlModel urlModel) {
            this.icon = urlModel;
            return this;
        }

        public Builder show_guide(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.show_guide = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.show_guide = this.showGuide;
        builder.icon = this.icon;
        builder.effect_id = this.effectId;
        builder.effect_name = this.effectName;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.showGuide), this.icon, this.effectId, this.effectName);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", show_guide=");
        sb.append(this.showGuide);
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        if (this.effectId != null) {
            sb.append(", effect_id=");
            sb.append(this.effectId);
        }
        if (this.effectName != null) {
            sb.append(", effect_name=");
            sb.append(this.effectName);
        }
        sb.replace(0, 2, "EffectGuideStruct{");
        sb.append('}');
        return sb.toString();
    }

    public EffectGuideStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.showGuide = z;
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.effectId = parcel.readString();
        this.effectName = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EffectGuideStruct)) {
            return false;
        }
        EffectGuideStruct effectGuideStruct = (EffectGuideStruct) obj;
        if (unknownFields().equals(effectGuideStruct.unknownFields()) && Internal.equals(Boolean.valueOf(this.showGuide), Boolean.valueOf(effectGuideStruct.showGuide)) && Internal.equals(this.icon, effectGuideStruct.icon) && Internal.equals(this.effectId, effectGuideStruct.effectId) && Internal.equals(this.effectName, effectGuideStruct.effectName)) {
            return true;
        }
        return false;
    }

    public EffectGuideStruct(Boolean bool, UrlModel urlModel, String str, String str2) {
        this(bool, urlModel, str, str2, ByteString.EMPTY);
    }

    public EffectGuideStruct(Boolean bool, UrlModel urlModel, String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.showGuide = bool.booleanValue();
        this.icon = urlModel;
        this.effectId = str;
        this.effectName = str2;
    }
}
