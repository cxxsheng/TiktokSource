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
public final class PauseModalInfo extends Message<PauseModalInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("pause_search_info")
    @WireField(adapter = "com.ss.ugc.aweme.PauseSearchStruct#ADAPTER", tag = 3)
    public PauseSearchStruct pauseSearchInfo;

    @SerializedName("related_key_phrases")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public List<String> relatedKeyPhrases;

    @SerializedName("status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int status;
    public static final Parcelable.Creator<PauseModalInfo> CREATOR = new C445510HSg(PauseModalInfo.class);
    public static final ProtoAdapter<PauseModalInfo> ADAPTER = new ProtoAdapter_PauseModalInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeStringList(this.relatedKeyPhrases);
        parcel.writeParcelable(this.pauseSearchInfo, i);
        parcel.writeInt(this.status);
    }

    public static final class ProtoAdapter_PauseModalInfo extends ProtoAdapter<PauseModalInfo> {
        public ProtoAdapter_PauseModalInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, PauseModalInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PauseModalInfo pauseModalInfo) {
            return ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(2, pauseModalInfo.relatedKeyPhrases) + PauseSearchStruct.ADAPTER.encodedSizeWithTag(3, pauseModalInfo.pauseSearchInfo) + ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(pauseModalInfo.status)) + pauseModalInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PauseModalInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 2) {
                        if (iNextTag != 3) {
                            if (iNextTag != 4) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.status(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.pause_search_info(PauseSearchStruct.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.related_key_phrases.add(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, PauseModalInfo pauseModalInfo) {
            ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 2, pauseModalInfo.relatedKeyPhrases);
            PauseSearchStruct.ADAPTER.encodeWithTag(protoWriter, 3, pauseModalInfo.pauseSearchInfo);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(pauseModalInfo.status));
            protoWriter.writeBytes(pauseModalInfo.unknownFields());
        }
    }

    public PauseModalInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<PauseModalInfo, Builder> {
        public PauseSearchStruct pause_search_info;
        public List<String> related_key_phrases = Internal.newMutableList();
        public int status;

        @Override // com.squareup.wire.Message.Builder
        public PauseModalInfo build() {
            return new PauseModalInfo(this.related_key_phrases, this.pause_search_info, Integer.valueOf(this.status), buildUnknownFields());
        }

        public Builder pause_search_info(PauseSearchStruct pauseSearchStruct) {
            this.pause_search_info = pauseSearchStruct;
            return this;
        }

        public Builder related_key_phrases(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.related_key_phrases = list;
            return this;
        }

        public Builder status(Integer num) {
            if (num == null) {
                return this;
            }
            this.status = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.related_key_phrases = Internal.copyOf("relatedKeyPhrases", this.relatedKeyPhrases);
        builder.pause_search_info = this.pauseSearchInfo;
        builder.status = this.status;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.relatedKeyPhrases, this.pauseSearchInfo, Integer.valueOf(this.status));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<String> list = this.relatedKeyPhrases;
        if (list != null && !list.isEmpty()) {
            sb.append(", related_key_phrases=");
            sb.append(this.relatedKeyPhrases);
        }
        if (this.pauseSearchInfo != null) {
            sb.append(", pause_search_info=");
            sb.append(this.pauseSearchInfo);
        }
        sb.append(", status=");
        sb.append(this.status);
        sb.replace(0, 2, "PauseModalInfo{");
        sb.append('}');
        return sb.toString();
    }

    public PauseModalInfo(Parcel parcel) {
        super(parcel);
        this.relatedKeyPhrases = parcel.createStringArrayList();
        this.pauseSearchInfo = (PauseSearchStruct) parcel.readParcelable(PauseSearchStruct.class.getClassLoader());
        this.status = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PauseModalInfo)) {
            return false;
        }
        PauseModalInfo pauseModalInfo = (PauseModalInfo) obj;
        if (unknownFields().equals(pauseModalInfo.unknownFields()) && Internal.equals(this.relatedKeyPhrases, pauseModalInfo.relatedKeyPhrases) && Internal.equals(this.pauseSearchInfo, pauseModalInfo.pauseSearchInfo) && Internal.equals(Integer.valueOf(this.status), Integer.valueOf(pauseModalInfo.status))) {
            return true;
        }
        return false;
    }

    public PauseModalInfo(List<String> list, PauseSearchStruct pauseSearchStruct, Integer num) {
        this(list, pauseSearchStruct, num, ByteString.EMPTY);
    }

    public PauseModalInfo(List<String> list, PauseSearchStruct pauseSearchStruct, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.relatedKeyPhrases = Internal.immutableCopyOf("relatedKeyPhrases", list);
        this.pauseSearchInfo = pauseSearchStruct;
        this.status = num.intValue();
    }
}
