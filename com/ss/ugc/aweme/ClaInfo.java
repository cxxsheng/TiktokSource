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
public final class ClaInfo extends Message<ClaInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("list")
    @WireField(adapter = "com.ss.ugc.aweme.SubtitleItem#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<SubtitleItem> list;

    @SerializedName("original_language_info")
    @WireField(adapter = "com.ss.ugc.aweme.OriginalLanguageInfo#ADAPTER", tag = 2)
    public OriginalLanguageInfo originalLanguageInfo;
    public static final Parcelable.Creator<ClaInfo> CREATOR = new C445510HSg(ClaInfo.class);
    public static final ProtoAdapter<ClaInfo> ADAPTER = new ProtoAdapter_ClaInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.list);
        parcel.writeParcelable(this.originalLanguageInfo, i);
    }

    public static final class ProtoAdapter_ClaInfo extends ProtoAdapter<ClaInfo> {
        public ProtoAdapter_ClaInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ClaInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ClaInfo claInfo) {
            return SubtitleItem.ADAPTER.asRepeated().encodedSizeWithTag(1, claInfo.list) + OriginalLanguageInfo.ADAPTER.encodedSizeWithTag(2, claInfo.originalLanguageInfo) + claInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ClaInfo decode(ProtoReader protoReader) {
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
                            builder.original_language_info(OriginalLanguageInfo.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.list.add(SubtitleItem.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ClaInfo claInfo) {
            SubtitleItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, claInfo.list);
            OriginalLanguageInfo.ADAPTER.encodeWithTag(protoWriter, 2, claInfo.originalLanguageInfo);
            protoWriter.writeBytes(claInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ClaInfo, Builder> {
        public List<SubtitleItem> list = Internal.newMutableList();
        public OriginalLanguageInfo original_language_info;

        @Override // com.squareup.wire.Message.Builder
        public ClaInfo build() {
            return new ClaInfo(this.list, this.original_language_info, buildUnknownFields());
        }

        public Builder original_language_info(OriginalLanguageInfo originalLanguageInfo) {
            this.original_language_info = originalLanguageInfo;
            return this;
        }

        public Builder list(List<SubtitleItem> list) {
            Internal.checkElementsNotNull(list);
            this.list = list;
            return this;
        }
    }

    public ClaInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.list = Internal.copyOf("list", this.list);
        builder.original_language_info = this.originalLanguageInfo;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.list, this.originalLanguageInfo);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<SubtitleItem> list = this.list;
        if (list != null && !list.isEmpty()) {
            sb.append(", list=");
            sb.append(this.list);
        }
        if (this.originalLanguageInfo != null) {
            sb.append(", original_language_info=");
            sb.append(this.originalLanguageInfo);
        }
        sb.replace(0, 2, "ClaInfo{");
        sb.append('}');
        return sb.toString();
    }

    public ClaInfo(Parcel parcel) {
        super(parcel);
        this.list = parcel.createTypedArrayList(SubtitleItem.CREATOR);
        this.originalLanguageInfo = (OriginalLanguageInfo) parcel.readParcelable(OriginalLanguageInfo.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClaInfo)) {
            return false;
        }
        ClaInfo claInfo = (ClaInfo) obj;
        if (unknownFields().equals(claInfo.unknownFields()) && Internal.equals(this.list, claInfo.list) && Internal.equals(this.originalLanguageInfo, claInfo.originalLanguageInfo)) {
            return true;
        }
        return false;
    }

    public ClaInfo(List<SubtitleItem> list, OriginalLanguageInfo originalLanguageInfo) {
        this(list, originalLanguageInfo, ByteString.EMPTY);
    }

    public ClaInfo(List<SubtitleItem> list, OriginalLanguageInfo originalLanguageInfo, ByteString byteString) {
        super(ADAPTER, byteString);
        this.list = Internal.immutableCopyOf("list", list);
        this.originalLanguageInfo = originalLanguageInfo;
    }
}
