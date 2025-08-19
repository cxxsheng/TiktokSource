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
public final class ChapterData extends Message<ChapterData, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("ad_chapter_index_list")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 5)
    public List<Integer> adChapterIndexList;

    @SerializedName("disable_edit")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public boolean disableEdit;

    @SerializedName("recommend_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String recommendType;
    public static final Parcelable.Creator<ChapterData> CREATOR = new C445510HSg(ChapterData.class);
    public static final ProtoAdapter<ChapterData> ADAPTER = new ProtoAdapter_ChapterData();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.recommendType);
        parcel.writeByte(this.disableEdit ? (byte) 1 : (byte) 0);
        parcel.writeList(this.adChapterIndexList);
    }

    public static final class ProtoAdapter_ChapterData extends ProtoAdapter<ChapterData> {
        public ProtoAdapter_ChapterData() {
            super(FieldEncoding.LENGTH_DELIMITED, ChapterData.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ChapterData chapterData) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, chapterData.recommendType) + ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(chapterData.disableEdit)) + ProtoAdapter.INT32.asRepeated().encodedSizeWithTag(5, chapterData.adChapterIndexList) + chapterData.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ChapterData decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 4) {
                            if (iNextTag != 5) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.ad_chapter_index_list.add(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.disable_edit(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.recommend_type(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ChapterData chapterData) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, chapterData.recommendType);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(chapterData.disableEdit));
            ProtoAdapter.INT32.asRepeated().encodeWithTag(protoWriter, 5, chapterData.adChapterIndexList);
            protoWriter.writeBytes(chapterData.unknownFields());
        }
    }

    public ChapterData() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ChapterData, Builder> {
        public List<Integer> ad_chapter_index_list = Internal.newMutableList();
        public boolean disable_edit;
        public String recommend_type;

        @Override // com.squareup.wire.Message.Builder
        public ChapterData build() {
            return new ChapterData(this.recommend_type, Boolean.valueOf(this.disable_edit), this.ad_chapter_index_list, buildUnknownFields());
        }

        public Builder recommend_type(String str) {
            this.recommend_type = str;
            return this;
        }

        public Builder ad_chapter_index_list(List<Integer> list) {
            Internal.checkElementsNotNull(list);
            this.ad_chapter_index_list = list;
            return this;
        }

        public Builder disable_edit(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.disable_edit = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.recommend_type = this.recommendType;
        builder.disable_edit = this.disableEdit;
        builder.ad_chapter_index_list = Internal.copyOf("adChapterIndexList", this.adChapterIndexList);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.recommendType, Boolean.valueOf(this.disableEdit), this.adChapterIndexList);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.recommendType != null) {
            sb.append(", recommend_type=");
            sb.append(this.recommendType);
        }
        sb.append(", disable_edit=");
        sb.append(this.disableEdit);
        List<Integer> list = this.adChapterIndexList;
        if (list != null && !list.isEmpty()) {
            sb.append(", ad_chapter_index_list=");
            sb.append(this.adChapterIndexList);
        }
        sb.replace(0, 2, "ChapterData{");
        sb.append('}');
        return sb.toString();
    }

    public ChapterData(Parcel parcel) {
        boolean z;
        super(parcel);
        this.recommendType = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.disableEdit = z;
        this.adChapterIndexList = parcel.readArrayList(ChapterData.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChapterData)) {
            return false;
        }
        ChapterData chapterData = (ChapterData) obj;
        if (unknownFields().equals(chapterData.unknownFields()) && Internal.equals(this.recommendType, chapterData.recommendType) && Internal.equals(Boolean.valueOf(this.disableEdit), Boolean.valueOf(chapterData.disableEdit)) && Internal.equals(this.adChapterIndexList, chapterData.adChapterIndexList)) {
            return true;
        }
        return false;
    }

    public ChapterData(String str, Boolean bool, List<Integer> list) {
        this(str, bool, list, ByteString.EMPTY);
    }

    public ChapterData(String str, Boolean bool, List<Integer> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.recommendType = str;
        this.disableEdit = bool.booleanValue();
        this.adChapterIndexList = Internal.immutableCopyOf("adChapterIndexList", list);
    }
}
