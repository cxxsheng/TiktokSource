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
public final class MarketingHint extends Message<MarketingHint, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("hint_icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 2)
    public UrlModel hintIcon;

    @SerializedName("hint_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String hintText;
    public static final Parcelable.Creator<MarketingHint> CREATOR = new C445510HSg(MarketingHint.class);
    public static final ProtoAdapter<MarketingHint> ADAPTER = new ProtoAdapter_MarketingHint();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.hintText);
        parcel.writeParcelable(this.hintIcon, i);
    }

    public static final class ProtoAdapter_MarketingHint extends ProtoAdapter<MarketingHint> {
        public ProtoAdapter_MarketingHint() {
            super(FieldEncoding.LENGTH_DELIMITED, MarketingHint.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MarketingHint marketingHint) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, marketingHint.hintText) + UrlModel.ADAPTER.encodedSizeWithTag(2, marketingHint.hintIcon) + marketingHint.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MarketingHint decode(ProtoReader protoReader) {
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
                            builder.hint_icon(UrlModel.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.hint_text(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MarketingHint marketingHint) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, marketingHint.hintText);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 2, marketingHint.hintIcon);
            protoWriter.writeBytes(marketingHint.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MarketingHint, Builder> {
        public UrlModel hint_icon;
        public String hint_text;

        @Override // com.squareup.wire.Message.Builder
        public MarketingHint build() {
            return new MarketingHint(this.hint_text, this.hint_icon, buildUnknownFields());
        }

        public Builder hint_icon(UrlModel urlModel) {
            this.hint_icon = urlModel;
            return this;
        }

        public Builder hint_text(String str) {
            this.hint_text = str;
            return this;
        }
    }

    public MarketingHint() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.hint_text = this.hintText;
        builder.hint_icon = this.hintIcon;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.hintText, this.hintIcon);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.hintText != null) {
            sb.append(", hint_text=");
            sb.append(this.hintText);
        }
        if (this.hintIcon != null) {
            sb.append(", hint_icon=");
            sb.append(this.hintIcon);
        }
        sb.replace(0, 2, "MarketingHint{");
        sb.append('}');
        return sb.toString();
    }

    public MarketingHint(Parcel parcel) {
        super(parcel);
        this.hintText = parcel.readString();
        this.hintIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MarketingHint)) {
            return false;
        }
        MarketingHint marketingHint = (MarketingHint) obj;
        if (unknownFields().equals(marketingHint.unknownFields()) && Internal.equals(this.hintText, marketingHint.hintText) && Internal.equals(this.hintIcon, marketingHint.hintIcon)) {
            return true;
        }
        return false;
    }

    public MarketingHint(String str, UrlModel urlModel) {
        this(str, urlModel, ByteString.EMPTY);
    }

    public MarketingHint(String str, UrlModel urlModel, ByteString byteString) {
        super(ADAPTER, byteString);
        this.hintText = str;
        this.hintIcon = urlModel;
    }
}
