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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class RelatedXiguaGuideStruct extends Message<RelatedXiguaGuideStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 2)
    public UrlModel icon;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String title;
    public static final Parcelable.Creator<RelatedXiguaGuideStruct> CREATOR = new C445510HSg(RelatedXiguaGuideStruct.class);
    public static final ProtoAdapter<RelatedXiguaGuideStruct> ADAPTER = new ProtoAdapter_RelatedXiguaGuideStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.title);
        parcel.writeParcelable(this.icon, i);
    }

    public static final class ProtoAdapter_RelatedXiguaGuideStruct extends ProtoAdapter<RelatedXiguaGuideStruct> {
        public ProtoAdapter_RelatedXiguaGuideStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, RelatedXiguaGuideStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RelatedXiguaGuideStruct relatedXiguaGuideStruct) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, relatedXiguaGuideStruct.title) + UrlModel.ADAPTER.encodedSizeWithTag(2, relatedXiguaGuideStruct.icon) + relatedXiguaGuideStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RelatedXiguaGuideStruct decode(ProtoReader protoReader) {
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
                            builder.icon(UrlModel.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.title(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, RelatedXiguaGuideStruct relatedXiguaGuideStruct) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, relatedXiguaGuideStruct.title);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 2, relatedXiguaGuideStruct.icon);
            protoWriter.writeBytes(relatedXiguaGuideStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<RelatedXiguaGuideStruct, Builder> {
        public UrlModel icon;
        public String title;

        @Override // com.squareup.wire.Message.Builder
        public RelatedXiguaGuideStruct build() {
            return new RelatedXiguaGuideStruct(this.title, this.icon, buildUnknownFields());
        }

        public Builder icon(UrlModel urlModel) {
            this.icon = urlModel;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }
    }

    public RelatedXiguaGuideStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.title = this.title;
        builder.icon = this.icon;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.title, this.icon);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        sb.replace(0, 2, "RelatedXiguaGuideStruct{");
        sb.append('}');
        return sb.toString();
    }

    public RelatedXiguaGuideStruct(Parcel parcel) {
        super(parcel);
        this.title = parcel.readString();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RelatedXiguaGuideStruct)) {
            return false;
        }
        RelatedXiguaGuideStruct relatedXiguaGuideStruct = (RelatedXiguaGuideStruct) obj;
        if (unknownFields().equals(relatedXiguaGuideStruct.unknownFields()) && Internal.equals(this.title, relatedXiguaGuideStruct.title) && Internal.equals(this.icon, relatedXiguaGuideStruct.icon)) {
            return true;
        }
        return false;
    }

    public RelatedXiguaGuideStruct(String str, UrlModel urlModel) {
        this(str, urlModel, ByteString.EMPTY);
    }

    public RelatedXiguaGuideStruct(String str, UrlModel urlModel, ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.icon = urlModel;
    }
}
