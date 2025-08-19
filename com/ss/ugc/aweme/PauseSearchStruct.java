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
public final class PauseSearchStruct extends Message<PauseSearchStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("icon")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String icon;

    @SerializedName("key_words")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public List<String> keyWords;

    @SerializedName("media_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String mediaType;

    @SerializedName("show_aisearch_entrance")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int showAisearchEntrance;
    public static final Parcelable.Creator<PauseSearchStruct> CREATOR = new C445510HSg(PauseSearchStruct.class);
    public static final ProtoAdapter<PauseSearchStruct> ADAPTER = new ProtoAdapter_PauseSearchStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.icon);
        parcel.writeStringList(this.keyWords);
        parcel.writeInt(this.showAisearchEntrance);
        parcel.writeString(this.mediaType);
    }

    public static final class ProtoAdapter_PauseSearchStruct extends ProtoAdapter<PauseSearchStruct> {
        public ProtoAdapter_PauseSearchStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, PauseSearchStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PauseSearchStruct pauseSearchStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, pauseSearchStruct.icon) + protoAdapter.asRepeated().encodedSizeWithTag(2, pauseSearchStruct.keyWords) + ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(pauseSearchStruct.showAisearchEntrance)) + protoAdapter.encodedSizeWithTag(4, pauseSearchStruct.mediaType) + pauseSearchStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PauseSearchStruct decode(ProtoReader protoReader) {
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
                                    builder.media_type(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.show_aisearch_entrance(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.key_words.add(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, PauseSearchStruct pauseSearchStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, pauseSearchStruct.icon);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, pauseSearchStruct.keyWords);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(pauseSearchStruct.showAisearchEntrance));
            protoAdapter.encodeWithTag(protoWriter, 4, pauseSearchStruct.mediaType);
            protoWriter.writeBytes(pauseSearchStruct.unknownFields());
        }
    }

    public PauseSearchStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<PauseSearchStruct, Builder> {
        public String icon;
        public List<String> key_words = Internal.newMutableList();
        public String media_type;
        public int show_aisearch_entrance;

        @Override // com.squareup.wire.Message.Builder
        public PauseSearchStruct build() {
            return new PauseSearchStruct(this.icon, this.key_words, Integer.valueOf(this.show_aisearch_entrance), this.media_type, buildUnknownFields());
        }

        public Builder icon(String str) {
            this.icon = str;
            return this;
        }

        public Builder media_type(String str) {
            this.media_type = str;
            return this;
        }

        public Builder key_words(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.key_words = list;
            return this;
        }

        public Builder show_aisearch_entrance(Integer num) {
            if (num == null) {
                return this;
            }
            this.show_aisearch_entrance = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.icon, this.keyWords, Integer.valueOf(this.showAisearchEntrance), this.mediaType);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.icon = this.icon;
        builder.key_words = Internal.copyOf("keyWords", this.keyWords);
        builder.show_aisearch_entrance = this.showAisearchEntrance;
        builder.media_type = this.mediaType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        List<String> list = this.keyWords;
        if (list != null && !list.isEmpty()) {
            sb.append(", key_words=");
            sb.append(this.keyWords);
        }
        sb.append(", show_aisearch_entrance=");
        sb.append(this.showAisearchEntrance);
        if (this.mediaType != null) {
            sb.append(", media_type=");
            sb.append(this.mediaType);
        }
        sb.replace(0, 2, "PauseSearchStruct{");
        sb.append('}');
        return sb.toString();
    }

    public PauseSearchStruct(Parcel parcel) {
        super(parcel);
        this.icon = parcel.readString();
        this.keyWords = parcel.createStringArrayList();
        this.showAisearchEntrance = parcel.readInt();
        this.mediaType = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PauseSearchStruct)) {
            return false;
        }
        PauseSearchStruct pauseSearchStruct = (PauseSearchStruct) obj;
        if (unknownFields().equals(pauseSearchStruct.unknownFields()) && Internal.equals(this.icon, pauseSearchStruct.icon) && Internal.equals(this.keyWords, pauseSearchStruct.keyWords) && Internal.equals(Integer.valueOf(this.showAisearchEntrance), Integer.valueOf(pauseSearchStruct.showAisearchEntrance)) && Internal.equals(this.mediaType, pauseSearchStruct.mediaType)) {
            return true;
        }
        return false;
    }

    public PauseSearchStruct(String str, List<String> list, Integer num, String str2) {
        this(str, list, num, str2, ByteString.EMPTY);
    }

    public PauseSearchStruct(String str, List<String> list, Integer num, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.icon = str;
        this.keyWords = Internal.immutableCopyOf("keyWords", list);
        this.showAisearchEntrance = num.intValue();
        this.mediaType = str2;
    }
}
